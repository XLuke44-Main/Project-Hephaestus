package org.bukkit.event.weather;

import org.bukkit.World;
import org.bukkit.event.Event;

public class WeatherEvent extends Event {
    protected World world;

    public WeatherEvent(final Event.Type type, final World where) {
        super(type);
        world = where;
    }

    public final World getWorld() {
        return world;
    }
}
