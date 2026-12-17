package org.bukkit.event.block;

import org.bukkit.block.Block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BlockPistonExtendEvent extends BlockPistonEvent {
    private int length;
    private List<Block> blocks;

    public BlockPistonExtendEvent(Block block, int length) {
        super(Type.BLOCK_PISTON_EXTEND, block);

        this.length = length;
    }

    public int getLength() {
        return this.length;
    }

    public List<Block> getBlocks() {
        if (blocks == null) {
            ArrayList<Block> tmp = new ArrayList<Block>();
            for (int i = 0; i < this.getLength(); i++) {
                tmp.add(block.getRelative(getDirection(), i + 1));
            }
            blocks = Collections.unmodifiableList(tmp);
        }
        return blocks;
    }
}
