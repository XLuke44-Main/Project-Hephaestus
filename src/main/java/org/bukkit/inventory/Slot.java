package org.bukkit.inventory;

public interface Slot {

    public Inventory getInventory();

    public int getIndex();

    public ItemStack getItem();
}
