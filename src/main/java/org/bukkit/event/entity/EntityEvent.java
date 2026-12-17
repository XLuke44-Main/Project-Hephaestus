package org.bukkit.event.entity;

import org.bukkit.entity.Entity;
import org.bukkit.event.Event;

public class EntityEvent extends Event {
    protected Entity entity;

    public EntityEvent(final Event.Type type, final Entity what) {
        super(type);
        entity = what;
    }

    public final Entity getEntity() {
        return entity;
    }
}
