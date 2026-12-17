package org.bukkit.event.player;

import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;

public class PlayerPickupItemEvent extends PlayerEvent implements Cancellable {
    private final Item item;
    private boolean cancel = false;
    private int remaining;

    public PlayerPickupItemEvent(final Player player, final Item item, int remaining) {
        super(Type.PLAYER_PICKUP_ITEM, player);
        this.item = item;
        this.remaining = remaining;
    }

    public Item getItem() {
        return item;
    }

    public int getRemaining() {
        return remaining;
    }

    public boolean isCancelled() {
        return cancel;
    }

    public void setCancelled(boolean cancel) {
        this.cancel = cancel;
    }
}
