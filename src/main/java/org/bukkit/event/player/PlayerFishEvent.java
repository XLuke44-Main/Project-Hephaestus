package org.bukkit.event.player;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

public class PlayerFishEvent extends PlayerEvent implements Cancellable {
    private final Entity entity;
    private boolean cancel = false;
    private State state;

    public PlayerFishEvent(final Player player, final Entity entity, State state) {
        super(Type.PLAYER_FISH, player);
        this.entity = entity;
        this.state = state;
    }

    public Entity getCaught() {
        return entity;
    }

    public boolean isCancelled() {
        return cancel;
    }

    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }

    public State getState() {
        return state;
    }

    public enum State {

        FISHING,

        CAUGHT_FISH,

        CAUGHT_ENTITY,

        IN_GROUND,

        FAILED_ATTEMPT,
    }
}
