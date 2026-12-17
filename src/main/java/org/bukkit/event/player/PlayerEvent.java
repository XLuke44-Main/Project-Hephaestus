package org.bukkit.event.player;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class PlayerEvent extends Event {
    protected Player player;

    public PlayerEvent(final Event.Type type, final Player who) {
        super(type);
        player = who;
    }

    public final Player getPlayer() {
        return player;
    }
}
