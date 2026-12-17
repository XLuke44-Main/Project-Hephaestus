package org.bukkit.event.block;

import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.event.Cancellable;

public class BlockFormEvent extends BlockEvent implements Cancellable {
    private boolean cancelled;
    private BlockState newState;

    public BlockFormEvent(Block block, BlockState newState) {
        super(Type.BLOCK_FORM, block);
        this.block = block;
        this.newState = newState;
        this.cancelled = false;
    }

    public BlockFormEvent(Type type, Block block, BlockState newState) {
        super(type, block);
        this.block = block;
        this.newState = newState;
        this.cancelled = false;
    }

    public BlockState getNewState() {
        return newState;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }
}
