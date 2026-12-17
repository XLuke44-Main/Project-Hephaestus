package org.bukkit.event.entity;

import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;

public class EntityTargetEvent extends EntityEvent implements Cancellable {
    private boolean cancel;
    private Entity target;
    private TargetReason reason;

    public EntityTargetEvent(Entity entity, Entity target, TargetReason reason) {
        super(Type.ENTITY_TARGET, entity);
        this.target = target;
        this.cancel = false;
        this.reason = reason;
    }

    public boolean isCancelled() {
        return cancel;
    }

    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public TargetReason getReason() {
        return reason;
    }

    public Entity getTarget() {
        return target;
    }

    public void setTarget(Entity target) {
        this.target = target;
    }

    public enum TargetReason {

        TARGET_DIED,

        CLOSEST_PLAYER,

        TARGET_ATTACKED_ENTITY,

        PIG_ZOMBIE_TARGET,

        FORGOT_TARGET,

        TARGET_ATTACKED_OWNER,

        OWNER_ATTACKED_TARGET,

        RANDOM_TARGET,

        CUSTOM
    }
}
