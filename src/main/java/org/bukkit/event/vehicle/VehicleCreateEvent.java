package org.bukkit.event.vehicle;

import org.bukkit.entity.Vehicle;

/* @author sk89q */
public class VehicleCreateEvent extends VehicleEvent {
    public VehicleCreateEvent(Vehicle vehicle) {
        super(Type.VEHICLE_CREATE, vehicle);
    }
}
