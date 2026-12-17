package org.bukkit.event.block;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.Cancellable;
import org.bukkit.material.PistonBaseMaterial;

public abstract class BlockPistonEvent extends BlockEvent implements Cancellable                                                                                                                                                              {
    private boolean cancelled;

    public BlockPistonEvent(Type type, Block block) {
        super(type, block);
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public boolean isSticky() {
        return block.getType() == Material.PISTON_STICKY_BASE;
    }

    public BlockFace getDirection() {

        return ((PistonBaseMaterial) block.getState().getData()).getFacing();
    }
}
