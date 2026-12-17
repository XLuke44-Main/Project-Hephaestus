package org.bukkit.event.world;

import org.bukkit.World;
import org.bukkit.event.Event;

public class WorldEvent extends Event {
    private final World world;

    public WorldEvent(final Type type, final World world) {
        super(type);

        this.world = world;
    }

    public World getWorld() {
        return world;
    }
}
