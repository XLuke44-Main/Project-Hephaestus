package org.bukkit.event.block;

import org.bukkit.block.Block;
import org.bukkit.event.Event;

public class BlockEvent extends Event {
    protected Block block;

    public BlockEvent(final Event.Type type, final Block theBlock) {
        super(type);
        block = theBlock;
    }

    public final Block getBlock() {
        return block;
    }
}
