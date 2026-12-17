package org.bukkit.event.player;

import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class PlayerBedLeaveEvent extends PlayerEvent {

    private Block bed;

    public PlayerBedLeaveEvent(Player who, Block bed) {
        super(Type.PLAYER_BED_LEAVE, who);
        this.bed = bed;
    }

    public Block getBed() {
        return bed;
    }
}
