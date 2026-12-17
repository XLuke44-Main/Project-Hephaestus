package org.bukkit.entity;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.permissions.Permissible;

public interface HumanEntity extends LivingEntity, AnimalTamer, Permissible {

    public String getName();

    public PlayerInventory getInventory();

    public ItemStack getItemInHand();

    public void setItemInHand(ItemStack item);

    public boolean isSleeping();

    public int getSleepTicks();
}
