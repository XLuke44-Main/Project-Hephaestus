package org.bukkit.event.player;

import org.bukkit.entity.Player;

public class PlayerItemHeldEvent extends PlayerEvent {
    private int previous;
    private int current;

    public PlayerItemHeldEvent(final Player player, final int previous, final int current) {
        super(Type.PLAYER_ITEM_HELD, player);
        this.previous = previous;
        this.current = current;
    }

    public int getPreviousSlot() {
        return previous;
    }

    public int getNewSlot() {
        return current;
    }
}
