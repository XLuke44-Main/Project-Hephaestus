package org.bukkit.event.entity;

import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class EntityDeathEvent extends EntityEvent {
    private List<ItemStack> drops;

    public EntityDeathEvent(final Entity what, final List<ItemStack> drops) {
        super(Type.ENTITY_DEATH, what);
        this.drops = drops;
    }

    public List<ItemStack> getDrops() {
        return drops;
    }
}
