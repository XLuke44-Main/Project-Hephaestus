package org.bukkit.event.player;

import net.minecraft.server.EntityPlayer;
import org.bukkit.Location;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;

public class PlayerTeleportEvent extends PlayerMoveEvent {
    public PlayerTeleportEvent(Player player, Location from, Location to) {
        super(Type.PLAYER_TELEPORT, player, from, to);
        blockCrossDimensionDupe();  
    }

    public PlayerTeleportEvent(final Event.Type type, Player player, Location from, Location to) {
        super(type, player, from, to);
        blockCrossDimensionDupe();  
    }

    private void blockCrossDimensionDupe() {
        if (this.getFrom().getWorld() != this.getTo().getWorld()) {
            EntityPlayer entity = ((CraftPlayer) this.getPlayer()).getHandle();
            if (entity.activeContainer == entity.defaultContainer)
                return;
            System.out.println("[Hephaestus] Force closing " + player.getName() + "'s inventory as they have teleported to a different world. This is to prevent a dupe bug.");
            entity.y();
        }
    }

}
