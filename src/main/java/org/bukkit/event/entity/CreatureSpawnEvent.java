package org.bukkit.event.entity;

import org.bukkit.Location;
import org.bukkit.entity.CreatureType;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;

public class CreatureSpawnEvent extends EntityEvent implements Cancellable {

    private Location location;
    private boolean canceled;
    private CreatureType creatureType;
    private SpawnReason spawnReason;

    public CreatureSpawnEvent(Entity spawnee, CreatureType mobtype, Location loc, SpawnReason spawnReason) {
        super(Type.CREATURE_SPAWN, spawnee);
        this.creatureType = mobtype;
        this.location = loc;
        this.spawnReason = spawnReason;
    }

    public boolean isCancelled() {
        return canceled;
    }

    public void setCancelled(boolean cancel) {
        canceled = cancel;
    }

    public Location getLocation() {
        return location;
    }

    public CreatureType getCreatureType() {
        return creatureType;
    }

    public SpawnReason getSpawnReason() {
        return spawnReason;
    }

    public enum SpawnReason {

        NATURAL,

        SPAWNER,

        EGG,

        LIGHTNING,

        BED,

        CUSTOM
    }
}
