package org.bukkit.craftbukkit.entity;

import net.minecraft.server.EntityWolf;
import net.minecraft.server.PathEntity;
import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.entity.AnimalTamer;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wolf;

public class CraftWolf extends CraftAnimals implements Wolf {
    private AnimalTamer owner;

    public CraftWolf(CraftServer server, EntityWolf wolf) {
        super(server, wolf);
    }

    public boolean isAngry() {
        return getHandle().isAngry();
    }

    public void setAngry(boolean angry) {
        getHandle().setAngry(angry);
    }

    public boolean isSitting() {
        return getHandle().isSitting();
    }

    public void setSitting(boolean sitting) {
        getHandle().setSitting(sitting);

        setPath((PathEntity) null);
    }

    public boolean isTamed() {
        return getHandle().isTamed();
    }

    public void setTamed(boolean tame) {
        getHandle().setTamed(tame);
    }

    public AnimalTamer getOwner() {

        if (owner == null) {

            owner = getServer().getPlayer(getOwnerName());
        }
        return owner;
    }

    public void setOwner(AnimalTamer tamer) {
        owner = tamer;
        if (owner != null) {
            setTamed(true);                    
            setPath((PathEntity) null);                 

            if (owner instanceof Player) {
                setOwnerName(((Player) owner).getName());
            } else {
                setOwnerName("");
            }
        } else {
            setTamed(false);                        
            setOwnerName("");                  
        }
    }

    String getOwnerName() {
        return getHandle().getOwnerName();
    }

    void setOwnerName(String ownerName) {
        getHandle().setOwnerName(ownerName);
    }

    private void setPath(PathEntity pathentity) {
        getHandle().setPathEntity(pathentity);
    }

    @Override
    public EntityWolf getHandle() {

        return (EntityWolf) entity;
    }

    @Override
    public String toString() {
        return "CraftWolf[anger=" + isAngry() + ",owner=" + getOwner() + ",tame=" + isTamed() + ",sitting=" + isSitting() + "]";
    }
}
