package org.bukkit.entity;

import org.bukkit.Location;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.util.Vector;

import java.util.List;
import java.util.UUID;

public interface Entity {

    public Location getLocation();

    public void setVelocity(Vector velocity);

    public Vector getVelocity();

    public World getWorld();

    public boolean teleport(Location location);

    public boolean teleport(Entity destination);

    public List<org.bukkit.entity.Entity> getNearbyEntities(double x, double y, double z);

    public int getEntityId();

    public int getFireTicks();

    public int getMaxFireTicks();

    public void setFireTicks(int ticks);

    public void remove();

    public boolean isDead();

    public Server getServer();

    public abstract Entity getPassenger();

    public abstract boolean setPassenger(Entity passenger);

    public abstract boolean isEmpty();

    public abstract boolean eject();

    public float getFallDistance();

    public void setFallDistance(float distance);

    public void setLastDamageCause(EntityDamageEvent event);

    public EntityDamageEvent getLastDamageCause();

    public UUID getUniqueId();
}
