package org.bukkit.event.player;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

public class PlayerAnimationEvent extends PlayerEvent implements Cancellable {

    private PlayerAnimationType animationType;
    private boolean isCancelled = false;

    public PlayerAnimationEvent(final Player player) {
        super(Type.PLAYER_ANIMATION, player);

        animationType = PlayerAnimationType.ARM_SWING;
    }

    public PlayerAnimationType getAnimationType() {
        return animationType;
    }

    public boolean isCancelled() {
        return this.isCancelled;
    }

    public void setCancelled(boolean cancel) {
        this.isCancelled = cancel;
    }
}
