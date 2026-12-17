package org.bukkit.event.server;

import org.bukkit.event.Event;
import org.bukkit.map.MapView;

public class MapInitializeEvent extends ServerEvent {
    private final MapView mapView;

    public MapInitializeEvent(MapView mapView) {
        super(Event.Type.MAP_INITIALIZE);
        this.mapView = mapView;
    }

    public MapView getMap() {
        return mapView;
    }
}
