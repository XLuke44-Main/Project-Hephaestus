package org.bukkit.event.block;

import org.bukkit.block.Block;
import org.bukkit.block.BlockState;

public class BlockSpreadEvent extends BlockFormEvent {
    private Block source;

    public BlockSpreadEvent(Block block, Block source, BlockState newState) {
        super(Type.BLOCK_SPREAD, block, newState);
        this.source = source;
    }

    public Block getSource() {
        return source;
    }
}
