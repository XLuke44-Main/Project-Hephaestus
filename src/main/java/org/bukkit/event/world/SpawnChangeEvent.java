package org.bukkit.event.world;

import org.bukkit.Location;
import org.bukkit.World;

public class SpawnChangeEvent extends WorldEvent {
    private Location previousLocation;

    public SpawnChangeEvent(World world, Location previousLocation) {
        super(Type.SPAWN_CHANGE, world);
        this.previousLocation = previousLocation;
    }

    public Location getPreviousLocation() {
        return previousLocation;
    }
}
