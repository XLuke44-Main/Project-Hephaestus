package org.bukkit.event.player;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

public class PlayerInteractEntityEvent extends PlayerEvent implements Cancellable {
    protected Entity clickedEntity;
    boolean cancelled = false;

    public PlayerInteractEntityEvent(Player who, Entity clickedEntity) {
        super(Type.PLAYER_INTERACT_ENTITY, who);
        this.clickedEntity = clickedEntity;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }

    public Entity getRightClicked() {
        return this.clickedEntity;
    }
}
