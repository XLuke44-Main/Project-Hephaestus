package legacyminecraft.hephaestus;

import legacyminecraft.hephaestus.utility.PerformanceStatistic;
import legacyminecraft.hephaestus.watchdog.WatchDogThread;
import projecthephaestus.johnymuffin.UUIDManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.NetServerHandler;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public final class HephaestusServer {
    private boolean serverInitialized;
    private WatchDogThread watchDogThread;
    private final List<String> hiddenCommands = new ArrayList<String>();
    private final Map<String, PerformanceStatistic> listenerPerformance = new HashMap<String, PerformanceStatistic>();
    private final Map<String, PerformanceStatistic> taskPerformance = new HashMap<String, PerformanceStatistic>();
    private final HephaestusConfig config;

    public HephaestusServer() {
        this.config = HephaestusConfig.getInstance();
        addHiddenCommands(Arrays.asList("login", "l", "register", "reg", "unregister", "changepassword", "changepw"));
    }

    public synchronized void initializeServer() {
        if (serverInitialized) {
            throw new UnsupportedOperationException("Server already initialized");
        }
        getLogger().info("[Hephaestus] Initializing Project Hephaestus modules.");
        UUIDManager.getInstance();
        if (config.getBoolean("settings.watchdog.enable", true)) {
            watchDogThread = new WatchDogThread(Thread.currentThread());
            getLogger().info("[Hephaestus] Starting watchdog.");
            watchDogThread.start();
            watchDogThread.tickUpdate();
        }
        serverInitialized = true;
        getLogger().info("[Hephaestus] Project Hephaestus modules initialized.");
    }

    public synchronized void shutdownServer() {
        if (!serverInitialized) {
            return;
        }
        getLogger().info("[Hephaestus] Shutting down Project Hephaestus modules.");
        UUIDManager.getInstance().saveJsonArray();
        if (watchDogThread != null) {
            watchDogThread.interrupt();
            watchDogThread = null;
        }
        serverInitialized = false;
    }

    public Logger getLogger() {
        return MinecraftServer.log;
    }

    public WatchDogThread getWatchDogThread() {
        return watchDogThread;
    }

    public boolean isCommandHidden(String commandName) {
        return hiddenCommands.contains(commandName.toLowerCase());
    }

    public void addHiddenCommand(String commandName) {
        String normalized = commandName.toLowerCase();
        if (hiddenCommands.contains(normalized)) {
            Logger.getLogger(NetServerHandler.class.getName()).warning("Hidden command list already contains " + normalized);
            return;
        }
        hiddenCommands.add(normalized);
    }

    public void addHiddenCommands(List<String> commands) {
        for (String command : commands) {
            addHiddenCommand(command);
        }
    }

    public Map<String, PerformanceStatistic> getListenerPerformance() {
        return listenerPerformance;
    }

    public Map<String, PerformanceStatistic> getTaskPerformance() {
        return taskPerformance;
    }

    public Map<String, PerformanceStatistic> getSortedPerformance(Map<String, PerformanceStatistic> values) {
        return values.entrySet().stream()
                .sorted(Map.Entry.<String, PerformanceStatistic>comparingByValue(
                        Comparator.comparingLong(PerformanceStatistic::getAverageExecutionTime).reversed()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (first, second) -> first,
                        LinkedHashMap::new
                ));
    }

    public Map<String, PerformanceStatistic> getSortedListenerPerformance() {
        return getSortedPerformance(listenerPerformance);
    }

    public Map<String, PerformanceStatistic> getSortedTaskPerformance() {
        return getSortedPerformance(taskPerformance);
    }

    public HephaestusConfig getConfig() {
        return config;
    }
}
