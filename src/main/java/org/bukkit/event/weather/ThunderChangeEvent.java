package org.bukkit.event.weather;

import org.bukkit.World;
import org.bukkit.event.Cancellable;

public class ThunderChangeEvent extends WeatherEvent implements Cancellable {

    private boolean canceled;
    private boolean to;

    public ThunderChangeEvent(World world, boolean to) {
        super(Type.THUNDER_CHANGE, world);
        this.to = to;
    }

    public boolean isCancelled() {
        return canceled;
    }

    public void setCancelled(boolean cancel) {
        canceled = cancel;
    }

    public boolean toThunderState() {
        return to;
    }
}
