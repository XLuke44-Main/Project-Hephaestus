package org.bukkit;

import com.avaje.ebean.config.ServerConfig;
import org.bukkit.command.CommandMap;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.inventory.Recipe;
import org.bukkit.map.MapView;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.ServicesManager;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Logger;

public interface Server {

    public String getGameVersion();

    public static final String BROADCAST_CHANNEL_ADMINISTRATIVE = "bukkit.broadcast.admin";

    public static final String BROADCAST_CHANNEL_USERS = "bukkit.broadcast.user";

    public String getName();

    public String getServerEnvironment();

    public String getHephaestusVersion();

    public String getHephaestusReleaseType();

    public String getVersion();

    public Player[] getOnlinePlayers();

    public int getMaxPlayers();

    public int getPort();

    public int getViewDistance();

    public String getIp();

    public String getServerName();

    public String getServerId();

    public boolean getAllowNether();

    public boolean hasWhitelist();

    public void setWhitelist(boolean value);

    public Set<OfflinePlayer> getWhitelistedPlayers();

    public void reloadWhitelist();

    public int broadcastMessage(String message);

    public String getUpdateFolder();

    public Player getPlayer(String name);

    public Player getPlayer(UUID uuid);

    public Player getPlayerExact(String name);

    public List<Player> matchPlayer(String name);

    public PluginManager getPluginManager();

    public BukkitScheduler getScheduler();

    public ServicesManager getServicesManager();

    public List<World> getWorlds();

    public World createWorld(String name, World.Environment environment);

    public World createWorld(String name, World.Environment environment, long seed);

    public World createWorld(String name, World.Environment environment, ChunkGenerator generator);

    public World createWorld(String name, World.Environment environment, long seed, ChunkGenerator generator);

    public boolean unloadWorld(String name, boolean save);

    public boolean unloadWorld(World world, boolean save);

    public World getWorld(String name);

    public World getWorld(UUID uid);

    public MapView getMap(short id);

    public MapView createMap(World world);

    public void reload();

    public Logger getLogger();

    public PluginCommand getPluginCommand(String name);

    public CommandMap getCommandMap();

    public void savePlayers();

    public boolean dispatchCommand(CommandSender sender, String commandLine);

    public void configureDbConfig(ServerConfig config);

    public boolean addRecipe(Recipe recipe);

    public Map<String, String[]> getCommandAliases();

    public int getSpawnRadius();

    public void setSpawnRadius(int value);

    public boolean getOnlineMode();

    public boolean getAllowFlight();

    public void shutdown();

    public int broadcast(String message, String permission);

    public OfflinePlayer getOfflinePlayer(String name);

    public Set<String> getIPBans();

    public void banIP(String address);

    public void unbanIP(String address);

    public Set<OfflinePlayer> getBannedPlayers();

}
