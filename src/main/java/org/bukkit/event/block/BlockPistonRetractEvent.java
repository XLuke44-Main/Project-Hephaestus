package org.bukkit.event.block;

import org.bukkit.Location;
import org.bukkit.block.Block;

public class BlockPistonRetractEvent extends BlockPistonEvent {
    public BlockPistonRetractEvent(Block block) {
        super(Type.BLOCK_PISTON_RETRACT, block);
    }

    public Location getRetractLocation() {
        return getBlock().getRelative(getDirection(), 2).getLocation();
    }
}
