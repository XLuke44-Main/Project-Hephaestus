package org.bukkit.inventory;

public interface PlayerInventory extends Inventory {

    public ItemStack[] getArmorContents();

    public ItemStack getHelmet();

    public ItemStack getChestplate();

    public ItemStack getLeggings();

    public ItemStack getBoots();

    public void setArmorContents(ItemStack[] items);

    public void setHelmet(ItemStack helmet);

    public void setChestplate(ItemStack chestplate);

    public void setLeggings(ItemStack leggings);

    public void setBoots(ItemStack boots);

    public ItemStack getItemInHand();

    public void setItemInHand(ItemStack stack);

    public int getHeldItemSlot();
}
