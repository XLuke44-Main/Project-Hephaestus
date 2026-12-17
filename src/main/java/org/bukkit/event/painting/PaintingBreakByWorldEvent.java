package org.bukkit.event.painting;

import org.bukkit.entity.Painting;

public class PaintingBreakByWorldEvent extends PaintingBreakEvent {
    public PaintingBreakByWorldEvent(final Painting painting) {
        super(painting, RemoveCause.WORLD);
    }
}
