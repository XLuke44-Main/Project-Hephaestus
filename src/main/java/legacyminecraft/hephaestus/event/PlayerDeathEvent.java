package legacyminecraft.hephaestus.event;

import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class PlayerDeathEvent extends EntityDeathEvent {
    private String deathMessage = "";
    private boolean keepInventory = false;

    public PlayerDeathEvent(Entity what, List<ItemStack> drops) {
        super(what, drops);
    }

    public void setDeathMessage(String deathMessage) {
        this.deathMessage = deathMessage;
    }

    public String getDeathMessage() {
        return deathMessage;
    }

    public void setKeepInventory(boolean keepInventory) {
        this.keepInventory = keepInventory;
    }

    public boolean getKeepInventory() {
        return keepInventory;
    }

}
