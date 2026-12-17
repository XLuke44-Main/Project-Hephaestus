package org.bukkit.event.painting;

import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Painting;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class PaintingPlaceEvent extends PaintingEvent implements Cancellable {

    private boolean cancelled;

    private Player player;
    private Block block;
    private BlockFace blockFace;

    public PaintingPlaceEvent(final Painting painting, final Player player, Block block, BlockFace blockFace) {
        super(Event.Type.PAINTING_PLACE, painting);
        this.player = player;
        this.block = block;
        this.blockFace = blockFace;
    }

    public Player getPlayer() {
        return player;
    }

    public Block getBlock() {
        return block;
    }

    public BlockFace getBlockFace() {
        return blockFace;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }
}
