package org.bukkit.block;

import org.bukkit.entity.CreatureType;

/* @author sk89q | @author Cogito */
public interface CreatureSpawner extends BlockState {

    public CreatureType getCreatureType();

    public void setCreatureType(CreatureType creatureType);

    public String getCreatureTypeId();

    public void setCreatureTypeId(String creatureType);

    public int getDelay();

    public void setDelay(int delay);
}
