package org.bukkit.event.painting;

import org.bukkit.entity.Painting;
import org.bukkit.event.Event;

public class PaintingEvent extends Event {

    protected Painting painting;

    protected PaintingEvent(final Type type, final Painting painting) {
        super(type);
        this.painting = painting;
    }

    public Painting getPainting() {
        return painting;
    }
}
