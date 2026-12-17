package org.bukkit.event.vehicle;

import org.bukkit.entity.Vehicle;

public class VehicleCollisionEvent extends VehicleEvent {
    public VehicleCollisionEvent(Type type, Vehicle vehicle) {
        super(type, vehicle);
    }
}
