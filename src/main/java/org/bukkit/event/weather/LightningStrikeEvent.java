package org.bukkit.event.weather;

import org.bukkit.World;
import org.bukkit.entity.LightningStrike;
import org.bukkit.event.Cancellable;

public class LightningStrikeEvent extends WeatherEvent implements Cancellable {

    private boolean canceled;
    private LightningStrike bolt;
    private World world;

    public LightningStrikeEvent(World world, LightningStrike bolt) {
        super(Type.LIGHTNING_STRIKE, world);
        this.bolt = bolt;
        this.world = world;
    }

    public boolean isCancelled() {
        return canceled;
    }

    public void setCancelled(boolean cancel) {
        canceled = cancel;
    }

    public LightningStrike getLightning() {
        return bolt;
    }
}
