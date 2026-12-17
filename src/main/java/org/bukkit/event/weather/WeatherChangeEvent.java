package org.bukkit.event.weather;

import org.bukkit.World;
import org.bukkit.event.Cancellable;

public class WeatherChangeEvent extends WeatherEvent implements Cancellable {

    private boolean canceled;
    private boolean to;

    public WeatherChangeEvent(World world, boolean to) {
        super(Type.WEATHER_CHANGE, world);
        this.to = to;
    }

    public boolean isCancelled() {
        return canceled;
    }

    public void setCancelled(boolean cancel) {
        canceled = cancel;
    }

    public boolean toWeatherState() {
        return to;
    }
}
