package org.bukkit.event.entity;

import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;

import java.util.List;

public class EntityExplodeEvent extends EntityEvent implements Cancellable {
    private boolean cancel;
    private Location location;
    private List<Block> blocks;
    private float yield = 0.3F;

    public EntityExplodeEvent(Entity what, Location location, List<Block> blocks) {
        super(Type.ENTITY_EXPLODE, what);
        this.location = location;
        this.cancel = false;
        this.blocks = blocks;
    }

    public boolean isCancelled() {
        return cancel;
    }

    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public List<Block> blockList() {
        return blocks;
    }

    public Location getLocation() {
        return location;
    }

    public float getYield() {
        return yield;
    }

    public void setYield(float yield) {
        this.yield = yield;
    }
}
