package org.bukkit.event.player;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.util.Vector;

public class PlayerVelocityEvent extends PlayerEvent implements Cancellable {

    private boolean cancel = false;
    private Vector velocity;

    public PlayerVelocityEvent(final Player player, final Vector velocity) {
        super(Type.PLAYER_VELOCITY, player);
        this.velocity = velocity;
    }

    PlayerVelocityEvent(final Event.Type type, final Player player, final Vector velocity) {
        super(type, player);
        this.velocity = velocity;
    }

    public boolean isCancelled() {
        return cancel;
    }

    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public Vector getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector velocity) {
        this.velocity = velocity;
    }
}
