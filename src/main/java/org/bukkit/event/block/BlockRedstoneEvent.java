package org.bukkit.event.block;

import org.bukkit.block.Block;

public class BlockRedstoneEvent extends BlockEvent {
    private int oldCurrent;
    private int newCurrent;

    public BlockRedstoneEvent(Block block, int oldCurrent, int newCurrent) {
        super(Type.REDSTONE_CHANGE, block);
        this.oldCurrent = oldCurrent;
        this.newCurrent = newCurrent;
    }

    public int getOldCurrent() {
        return oldCurrent;
    }

    public int getNewCurrent() {
        return newCurrent;
    }

    public void setNewCurrent(int newCurrent) {
        this.newCurrent = newCurrent;
    }
}
