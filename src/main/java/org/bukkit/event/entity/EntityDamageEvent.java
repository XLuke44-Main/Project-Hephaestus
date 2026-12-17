package org.bukkit.event.entity;

import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class EntityDamageEvent extends EntityEvent implements Cancellable {

    private int damage;
    private boolean cancelled;
    private DamageCause cause;

    public EntityDamageEvent(Entity damagee, DamageCause cause, int damage) {
        this(Event.Type.ENTITY_DAMAGE, damagee, cause, damage);
    }

    protected EntityDamageEvent(Event.Type type, Entity damagee, DamageCause cause, int damage) {
        super(type, damagee);
        this.cause = cause;
        this.damage = damage;

        damagee.setLastDamageCause(this);
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancel) {
        cancelled = cancel;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public DamageCause getCause() {
        return cause;
    }

    public enum DamageCause {

        CONTACT,

        ENTITY_ATTACK,

        PROJECTILE,

        SUFFOCATION,

        FALL,

        FIRE,

        FIRE_TICK,

        LAVA,

        DROWNING,

        BLOCK_EXPLOSION,

        TNT_EXPLOSION,

        BED_EXPLOSION,

        PLUGIN_EXPLOSION,

        ENTITY_EXPLOSION,

        VOID,

        LIGHTNING,

        SUICIDE,

        CUSTOM
    }
}
