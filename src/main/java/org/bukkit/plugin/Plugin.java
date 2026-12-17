package org.bukkit.plugin;

import com.avaje.ebean.EbeanServer;
import org.bukkit.Server;
import org.bukkit.command.CommandExecutor;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.util.config.Configuration;

import java.io.File;

public interface Plugin extends CommandExecutor {

    public File getDataFolder();

    public PluginDescriptionFile getDescription();

    public Configuration getConfiguration();

    public PluginLoader getPluginLoader();

    public Server getServer();

    public boolean isEnabled();

    public void onDisable();

    public void onLoad();

    public void onEnable();

    public boolean isNaggable();

    public void setNaggable(boolean canNag);

    public EbeanServer getDatabase();

    public ChunkGenerator getDefaultWorldGenerator(String worldName, String id);
}
