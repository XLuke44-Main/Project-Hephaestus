package org.bukkit.event.vehicle;

import org.bukkit.Location;
import org.bukkit.entity.Vehicle;

/* @author sk89q */
public class VehicleMoveEvent extends VehicleEvent {
    private Location from;
    private Location to;

    public VehicleMoveEvent(Vehicle vehicle, Location from, Location to) {
        super(Type.VEHICLE_MOVE, vehicle);

        this.from = from;
        this.to = to;
    }

    public Location getFrom() {
        return from;
    }

    public Location getTo() {
        return to;
    }
}
