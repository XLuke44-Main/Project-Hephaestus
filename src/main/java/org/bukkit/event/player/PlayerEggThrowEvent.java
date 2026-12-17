package org.bukkit.event.player;

import org.bukkit.entity.CreatureType;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Player;

public class PlayerEggThrowEvent extends PlayerEvent {
    private Egg egg;
    private boolean hatching;
    private CreatureType hatchType;
    private byte numHatches;

    public PlayerEggThrowEvent(Player player, Egg egg, boolean hatching, byte numHatches, CreatureType hatchType) {
        super(Type.PLAYER_EGG_THROW, player);
        this.egg = egg;
        this.hatching = hatching;
        this.numHatches = numHatches;
        this.hatchType = hatchType;
    }

    public Egg getEgg() {
        return egg;
    }

    public boolean isHatching() {
        return hatching;
    }

    public void setHatching(boolean hatching) {
        this.hatching = hatching;
    }

    public CreatureType getHatchType() {
        return CreatureType.fromName(hatchType.getName());
    }

    public void setHatchType(CreatureType hatchType) {
        this.hatchType = hatchType;
    }

    public byte getNumHatches() {
        return numHatches;
    }

    public void setNumHatches(byte numHatches) {
        this.numHatches = numHatches;
    }
}
