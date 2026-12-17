package org.bukkit.inventory;

import org.bukkit.Material;

import java.util.HashMap;

public interface Inventory {

    public int getSize();

    public String getName();

    public ItemStack getItem(int index);

    public void setItem(int index, ItemStack item);

    public HashMap<Integer, ItemStack> addItem(ItemStack... items);

    public HashMap<Integer, ItemStack> removeItem(ItemStack... items);

    public ItemStack[] getContents();

    public void setContents(ItemStack[] items);

    public boolean contains(int materialId);

    public boolean contains(Material material);

    public boolean contains(ItemStack item);

    public boolean contains(int materialId, int amount);

    public boolean contains(Material material, int amount);

    public boolean contains(ItemStack item, int amount);

    public HashMap<Integer, ? extends ItemStack> all(int materialId);

    public HashMap<Integer, ? extends ItemStack> all(Material material);

    public HashMap<Integer, ? extends ItemStack> all(ItemStack item);

    public int first(int materialId);

    public int first(Material material);

    public int first(ItemStack item);

    public int firstEmpty();

    public void remove(int materialId);

    public void remove(Material material);

    public void remove(ItemStack item);

    public void clear(int index);

    public void clear();
}
