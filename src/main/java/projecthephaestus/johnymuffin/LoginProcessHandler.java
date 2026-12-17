package projecthephaestus.johnymuffin;

import legacyminecraft.hephaestus.HephaestusConfig;
import legacyminecraft.hephaestus.HephaestusPlugin;
import net.minecraft.server.NetLoginHandler;
import net.minecraft.server.Packet1Login;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerConnectionInitializationEvent;
import org.bukkit.event.player.PlayerPreLoginEvent;
import org.bukkit.plugin.Plugin;

import java.net.InetSocketAddress;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class LoginProcessHandler {
    private final NetLoginHandler netLoginHandler;
    private final Packet1Login packet1Login;
    private final CraftServer server;
    private boolean loginCancelled;
    private boolean loginSuccessful;
    private long startTime;
    private final Set<ConnectionPause> connectionPauses = new HashSet<ConnectionPause>();
    private final String msgKickAlreadyOnline;

    public LoginProcessHandler(NetLoginHandler netLoginHandler, Packet1Login packet1Login, CraftServer server) {
        this.netLoginHandler = netLoginHandler;
        this.packet1Login = packet1Login;
        this.server = server;
        this.msgKickAlreadyOnline = HephaestusConfig.getInstance().getConfigString("message.kick.already-online");
        beginLogin();
        runLoginTimer(System.currentTimeMillis() / 1000L);
    }

    private void beginLogin() {
        PlayerConnectionInitializationEvent event = new PlayerConnectionInitializationEvent(
                packet1Login.name,
                netLoginHandler.getSocket().getInetAddress(),
                this
        );
        server.getPluginManager().callEvent(event);
        if (loginCancelled) {
            return;
        }

        UUID uuid = UUIDManager.getInstance().getUUIDFromUsername(packet1Login.name);
        if (uuid == null) {
            uuid = UUIDManager.generateOfflineUUID(packet1Login.name);
            UUIDManager.getInstance().receivedUUID(packet1Login.name, uuid, Long.MAX_VALUE);
        }
        userUUIDReceived(uuid);
    }

    private void runLoginTimer(long connectionStartTime) {
        Bukkit.getScheduler().scheduleAsyncDelayedTask(new HephaestusPlugin(), () -> {
            int currentRunningTime = (int) (System.currentTimeMillis() / 1000L - connectionStartTime);
            if (!loginSuccessful && !loginCancelled) {
                System.out.println("[Hephaestus] Login for " + packet1Login.name + " remains paused. Active plugin pauses: " + getConnectionPauseNames(true));
                if (currentRunningTime >= 20) {
                    cancelLoginProcess("Login Process Handler Timeout");
                    System.out.println("[Hephaestus] Login for " + packet1Login.name + " exceeded the 20 second timeout. Active plugin pauses: " + getConnectionPauseNames(true));
                } else {
                    runLoginTimer(connectionStartTime);
                }
            }
        }, 20 * 5);
    }

    public synchronized void userUUIDReceived(UUID uuid) {
        if (loginSuccessful || loginCancelled) {
            return;
        }
        if (HephaestusConfig.getInstance().getConfigBoolean("settings.check-username-validity.enabled", true) && !isUsernameValid()) {
            return;
        }
        UUIDManager.getInstance().receivedUUID(packet1Login.name, uuid, Long.MAX_VALUE);
        connectPlayer(uuid);
    }

    public boolean isUsernameValid() {
        String username = packet1Login.name;
        if (username.isEmpty()) {
            cancelLoginProcess("A username is required.");
            return false;
        }
        String regex = String.valueOf(HephaestusConfig.getInstance().getConfigOption("settings.check-username-validity.regex", "[a-zA-Z0-9_?]*"));
        int minimumLength = Integer.parseInt(String.valueOf(HephaestusConfig.getInstance().getConfigOption("settings.check-username-validity.min-length", 3)));
        int maximumLength = Integer.parseInt(String.valueOf(HephaestusConfig.getInstance().getConfigOption("settings.check-username-validity.max-length", 16)));
        if (username.length() > maximumLength) {
            cancelLoginProcess("Your username is too long. Maximum length: " + maximumLength);
            return false;
        }
        if (username.length() < minimumLength) {
            cancelLoginProcess("Your username is too short. Minimum length: " + minimumLength);
            return false;
        }
        if (!username.matches(regex)) {
            cancelLoginProcess("Your username contains unsupported characters.");
            return false;
        }
        return true;
    }

    private void connectPlayer(UUID uuid) {
        String username = packet1Login.name;
        for (Player player : server.getOnlinePlayers()) {
            if (player.getName().equalsIgnoreCase(username) || player.getUniqueId().equals(uuid)) {
                cancelLoginProcess(msgKickAlreadyOnline);
                System.out.println("[Hephaestus] Blocked duplicate connection for " + username + "; the matching player is " + player.getName() + ".");
                return;
            }
        }

        if (loginSuccessful || loginCancelled || netLoginHandler.getSocket() == null) {
            return;
        }

        PlayerPreLoginEvent event = new PlayerPreLoginEvent(
                packet1Login.name,
                ((InetSocketAddress) netLoginHandler.networkManager.getSocketAddress()).getAddress(),
                this
        );
        server.getPluginManager().callEvent(event);
        if (event.getResult() != PlayerPreLoginEvent.Result.ALLOWED) {
            cancelLoginProcess(event.getKickMessage());
            return;
        }

        if (isPlayerConnectionPaused()) {
            startTime = System.currentTimeMillis() / 1000L;
        } else {
            loginSuccessful = true;
            NetLoginHandler.a(netLoginHandler, packet1Login);
        }
    }

    public void cancelLoginProcess(String reason) {
        if (!loginCancelled && !loginSuccessful) {
            loginCancelled = true;
            netLoginHandler.disconnect(reason);
        }
    }

    public ConnectionPause addConnectionInterrupt(Plugin plugin, String connectionPauseName) {
        ConnectionPause pause = new ConnectionPause(plugin.getDescription().getName(), connectionPauseName, this);
        connectionPauses.add(pause);
        return pause;
    }

    @Deprecated
    public void removeConnectionPause(ConnectionPause connectionPause) {
        removeConnectionInterrupt(connectionPause);
    }

    public void removeConnectionInterrupt(ConnectionPause connectionPause) {
        if (!connectionPauses.contains(connectionPause)) {
            System.out.println("[Hephaestus] Plugin " + connectionPause.getPluginName() + " attempted to remove an unregistered connection pause for " + packet1Login.name + ".");
            return;
        }
        connectionPause.setActive(false);
        if (!isPlayerConnectionPaused()) {
            long endTime = System.currentTimeMillis() / 1000L;
            int timeTaken = (int) (endTime - startTime);
            if (loginCancelled) {
                System.out.println("[Hephaestus] Login for " + packet1Login.name + " was cancelled after " + timeTaken + " seconds. Plugin pauses: " + getConnectionPauseNames(false));
                return;
            }
            loginSuccessful = true;
            System.out.println("[Hephaestus] Login for " + packet1Login.name + " resumed after " + timeTaken + " seconds. Plugin pauses: " + getConnectionPauseNames(false));
            NetLoginHandler.a(netLoginHandler, packet1Login);
        }
    }

    public ConnectionPause[] getActiveConnectionPauses() {
        Set<ConnectionPause> activePauses = new HashSet<ConnectionPause>();
        for (ConnectionPause pause : connectionPauses) {
            if (pause.isActive()) {
                activePauses.add(pause);
            }
        }
        return activePauses.toArray(new ConnectionPause[activePauses.size()]);
    }

    public String getConnectionPauseNames(boolean activeOnly) {
        StringBuilder pauseNames = new StringBuilder();
        for (ConnectionPause pause : connectionPauses) {
            if (!activeOnly || pause.isActive()) {
                pauseNames.append(pause.getPluginName())
                        .append(":")
                        .append(pause.getConnectionPauseName())
                        .append(":")
                        .append(pause.isActive() ? "Running" : "Complete")
                        .append(":")
                        .append(pause.getRunningTime())
                        .append("-Seconds, ");
            }
        }
        return pauseNames.toString();
    }

    public boolean isPlayerConnectionPaused() {
        for (ConnectionPause pause : connectionPauses) {
            if (pause.isActive()) {
                return true;
            }
        }
        return false;
    }

    public void setLoginSuccessful(boolean loginSuccessful) {
        this.loginSuccessful = loginSuccessful;
    }
}
