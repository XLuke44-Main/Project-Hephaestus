package org.bukkit.event.vehicle;

import org.bukkit.event.Listener;

/* @author sk89q */
public class VehicleListener implements Listener {
    public VehicleListener() {}

    public void onVehicleCreate(VehicleCreateEvent event) {}

    public void onVehicleDamage(VehicleDamageEvent event) {}

    public void onVehicleBlockCollision(VehicleBlockCollisionEvent event) {}

    public void onVehicleEntityCollision(VehicleEntityCollisionEvent event) {}

    public void onVehicleEnter(VehicleEnterEvent event) {}

    public void onVehicleExit(VehicleExitEvent event) {}

    public void onVehicleMove(VehicleMoveEvent event) {}

    public void onVehicleDestroy(VehicleDestroyEvent event) {}

    public void onVehicleUpdate(VehicleUpdateEvent event) {}
}
