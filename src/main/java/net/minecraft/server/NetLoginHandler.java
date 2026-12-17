package net.minecraft.server;

import legacyminecraft.hephaestus.HephaestusConfig;
import legacyminecraft.hephaestus.util.Release2Beta;
import projecthephaestus.ConnectionType;
import projecthephaestus.johnymuffin.LoginProcessHandler;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.craftbukkit.CraftServer;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.logging.Logger;

import static legacyminecraft.hephaestus.util.Release2Beta.deserializeAddress;

public class NetLoginHandler extends NetHandler {
    public static Logger a = Logger.getLogger("Minecraft");
    public NetworkManager networkManager;
    public boolean c = false;
    private final MinecraftServer server;
    private int f;
    private String g;
    private Packet1Login h;
    private ConnectionType connectionType = ConnectionType.NORMAL;
    private boolean usingReleaseToBeta;
    private boolean receivedLoginPacket;
    private int rawConnectionType;
    private boolean receivedKeepAlive;
    private final String msgKickShutdown;

    public NetLoginHandler(MinecraftServer minecraftServer, Socket socket, String name) {
        this.server = minecraftServer;
        this.networkManager = new NetworkManager(socket, name, this);
        this.networkManager.f = 0;
        this.msgKickShutdown = HephaestusConfig.getInstance().getConfigString("message.kick.shutdown");
    }

    public Socket getSocket() {
        return this.networkManager.socket;
    }

    public void a() {
        if (this.h != null) {
            this.b(this.h);
            this.h = null;
        }
        if (this.f++ == 600) {
            this.disconnect("Took too long to log in");
        } else {
            this.networkManager.b();
        }
    }

    public void disconnect(String reason) {
        try {
            a.info("Disconnecting " + this.b() + ": " + reason);
            this.networkManager.queue(new Packet255KickDisconnect(reason));
            this.networkManager.d();
            this.c = true;
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void a(Packet2Handshake packet2Handshake) {
        this.networkManager.queue(new Packet2Handshake("-"));
    }

    public void a(Packet0KeepAlive packet0KeepAlive) {
        receivedKeepAlive = true;
    }

    public void a(Packet1Login packet1Login) {
        if (receivedLoginPacket) {
            disconnect("Multiple login packets received.");
            return;
        }
        receivedLoginPacket = true;
        this.g = packet1Login.name;
        if (packet1Login.a != 14) {
            if (packet1Login.a > 14) {
                disconnect("Outdated server! I'm still on Beta 1.7.3");
            } else {
                disconnect("Outdated client! Please use Beta 1.7.3");
            }
            return;
        }

        if (packet1Login.d == (byte) -999 || packet1Login.d == (byte) 25 || packet1Login.d == (byte) 26) {
            connectionType = ConnectionType.RELEASE2BETA_IP_FORWARDING;
        } else if (packet1Login.d == (byte) 1) {
            connectionType = ConnectionType.RELEASE2BETA;
        } else if (packet1Login.d == (byte) 2) {
            connectionType = ConnectionType.BUNGEECORD_IP_FORWARDING;
        }
        rawConnectionType = packet1Login.d;

        boolean bungeeMode = HephaestusConfig.getInstance().getConfigBoolean("settings.bungeecord.bungee-mode.enable", false);
        if (bungeeMode && connectionType != ConnectionType.BUNGEECORD_IP_FORWARDING) {
            a.info(packet1Login.name + " is not using BungeeCord, disconnecting.");
            disconnect(HephaestusConfig.getInstance().getConfigString("settings.bungeecord.bungee-mode.kick-message"));
            return;
        }

        if (connectionType == ConnectionType.RELEASE2BETA_IP_FORWARDING || connectionType == ConnectionType.BUNGEECORD_IP_FORWARDING) {
            boolean forwardingEnabled = HephaestusConfig.getInstance().getConfigBoolean("settings.release2beta.enable-ip-pass-through", false);
            if (!forwardingEnabled) {
                a.info(packet1Login.name + " is attempting proxy IP forwarding, but IP forwarding is disabled.");
                disconnect(ChatColor.RED + "IP forwarding is disabled on this server.");
                return;
            }

            String trustedProxy = String.valueOf(HephaestusConfig.getInstance().getConfigOption("settings.release2beta.proxy-ip", "127.0.0.1"));
            if (!getSocket().getInetAddress().getHostAddress().equalsIgnoreCase(trustedProxy)) {
                a.info(packet1Login.name + " is attempting to connect through an unauthorized proxy.");
                disconnect(ChatColor.RED + "The proxy you are connecting through is not authorized.");
                return;
            }

            InetSocketAddress forwardedAddress = deserializeAddress(packet1Login.c);
            a.info(packet1Login.name + " connected through a trusted proxy using forwarded address " + forwardedAddress.getAddress().getHostAddress());
            networkManager.setSocketAddress(forwardedAddress);
            usingReleaseToBeta = connectionType == ConnectionType.RELEASE2BETA_IP_FORWARDING;
        }

        if (((CraftServer) Bukkit.getServer()).isShuttingdown()) {
            disconnect(msgKickShutdown);
            return;
        }

        new LoginProcessHandler(this, packet1Login, this.server.server);
    }

    public void b(Packet1Login packet1Login) {
        EntityPlayer entityPlayer = this.server.serverConfigurationManager.a(this, packet1Login.name);
        if (entityPlayer != null) {
            this.server.serverConfigurationManager.b(entityPlayer);
            a.info(this.b() + " logged in with entity id " + entityPlayer.id + " at ([" + entityPlayer.world.worldData.name + "] " + entityPlayer.locX + ", " + entityPlayer.locY + ", " + entityPlayer.locZ + ")");
            WorldServer world = (WorldServer) entityPlayer.world;
            ChunkCoordinates spawn = world.getSpawn();
            NetServerHandler handler = new NetServerHandler(this.server, this.networkManager, entityPlayer);
            handler.setUsingReleaseToBeta(usingReleaseToBeta);
            handler.setConnectionType(connectionType);
            handler.setRawConnectionType(rawConnectionType);
            handler.setReceivedKeepAlive(receivedKeepAlive);
            handler.sendPacket(new Packet1Login("", entityPlayer.id, world.getSeed(), (byte) world.worldProvider.dimension));
            handler.sendPacket(new Packet6SpawnPosition(spawn.x, spawn.y, spawn.z));
            this.server.serverConfigurationManager.a(entityPlayer, world);
            this.server.serverConfigurationManager.c(entityPlayer);
            handler.a(entityPlayer.locX, entityPlayer.locY, entityPlayer.locZ, entityPlayer.yaw, entityPlayer.pitch);
            this.server.networkListenThread.a(handler);
            handler.sendPacket(new Packet4UpdateTime(entityPlayer.getPlayerTime()));
            entityPlayer.syncInventory();
            if (HephaestusConfig.getInstance().getBoolean("settings.support.modloader.enable", false)) {
                ModLoaderMp.HandleAllLogins(entityPlayer);
            }
        }
        this.c = true;
    }

    public void a(String reason, Object[] args) {
        a.info(this.b() + " lost connection");
        this.c = true;
    }

    public void a(Packet packet) {
        disconnect("Protocol error");
    }

    public String b() {
        return this.g != null ? this.g + " [" + this.networkManager.getSocketAddress().toString() + "]" : this.networkManager.getSocketAddress().toString();
    }

    public String getUsername() {
        return this.g;
    }

    public boolean c() {
        return true;
    }

    public static Packet1Login a(NetLoginHandler netLoginHandler, Packet1Login packet1Login) {
        return netLoginHandler.h = packet1Login;
    }
}
