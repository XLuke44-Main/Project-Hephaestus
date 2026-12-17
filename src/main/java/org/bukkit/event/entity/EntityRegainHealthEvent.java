package org.bukkit.event.entity;

import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class EntityRegainHealthEvent extends EntityEvent implements Cancellable {

    private boolean cancelled;
    private int amount;
    private RegainReason regainReason;

    public EntityRegainHealthEvent(Entity entity, int amount, RegainReason regainReason) {
        super(Event.Type.ENTITY_REGAIN_HEALTH, entity);
        this.amount = amount;
        this.regainReason = regainReason;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancel) {
        cancelled = cancel;
    }

    public RegainReason getRegainReason() {
        return regainReason;
    }

    public enum RegainReason {

        REGEN,

        EATING,

        CUSTOM
    }
}
