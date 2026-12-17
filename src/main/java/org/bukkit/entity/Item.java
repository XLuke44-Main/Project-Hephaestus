package org.bukkit.entity;

import org.bukkit.inventory.ItemStack;

/* @author Cogito */
public interface Item extends Entity {

    public ItemStack getItemStack();

    public void setItemStack(ItemStack stack);
}
