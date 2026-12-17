package org.bukkit.event.server;

import org.bukkit.plugin.Plugin;

public class PluginEvent extends ServerEvent {
    private final Plugin plugin;

    public PluginEvent(final Type type, final Plugin plugin) {
        super(type);

        this.plugin = plugin;
    }

    public Plugin getPlugin() {
        return plugin;
    }
}
