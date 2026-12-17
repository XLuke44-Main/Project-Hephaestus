package org.bukkit.event.entity;

import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class EntityPortalEnterEvent extends EntityEvent {

    private Location location;

    public EntityPortalEnterEvent(Entity entity, Location location) {
        super(Type.ENTITY_PORTAL_ENTER, entity);
        this.location = location;
    }

    public Location getLocation() {
        return location;
    }
}
