package org.bukkit.inventory;

import org.bukkit.Material;
import org.bukkit.material.MaterialData;

public class ItemStack {
    private int type;
    private int amount = 0;
    private MaterialData data = null;
    private short durability = 0;

    public ItemStack(final int type) {
        this(type, 0);
    }

    public ItemStack(final Material type) {
        this(type, 0);
    }

    public ItemStack(final int type, final int amount) {
        this(type, amount, (short) 0);
    }

    public ItemStack(final Material type, final int amount) {
        this(type.getId(), amount);
    }

    public ItemStack(final int type, final int amount, final short damage) {
        this(type, amount, damage, null);
    }

    public ItemStack(final Material type, final int amount, final short damage) {
        this(type.getId(), amount, damage);
    }

    public ItemStack(final int type, final int amount, final short damage, final Byte data) {
        this.type = type;
        this.amount = amount;
        this.durability = damage;
        if (data != null) {
            createData(data);
            this.durability = data;
        }
    }

    public ItemStack(final Material type, final int amount, final short damage, final Byte data) {
        this(type.getId(), amount, damage, data);
    }

    public Material getType() {
        return Material.getMaterial(type);
    }

    public void setType(Material type) {
        setTypeId(type.getId());
    }

    public int getTypeId() {
        return type;
    }

    public void setTypeId(int type) {
        this.type = type;
        createData((byte) 0);
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public MaterialData getData() {
        if (Material.getMaterial(getTypeId()).getData() != null) {
            data = Material.getMaterial(getTypeId()).getNewData((byte) this.durability);
        }

        return data;
    }

    public void setData(MaterialData data) {
        Material mat = getType();

        if ((mat == null) || (mat.getData() == null)) {
            this.data = data;
        } else {
            if ((data.getClass() == mat.getData()) || (data.getClass() == MaterialData.class)) {
                this.data = data;
            } else {
                throw new IllegalArgumentException("Provided data is not of type " + mat.getData().getName() + ", found " + data.getClass().getName());
            }
        }
    }

    public void setDurability(final short durability) {
        this.durability = durability;
    }

    public short getDurability() {
        return durability;
    }

    public int getMaxStackSize() {
        return -1;
    }

    private void createData(final byte data) {
        Material mat = Material.getMaterial(type);

        if (mat == null) {
            this.data = new MaterialData(type, data);
        } else {
            this.data = mat.getNewData(data);
        }
    }

    @Override
    public String toString() {
        return "ItemStack{" + getType().name() + " x " + getAmount() + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof ItemStack)) {
            return false;
        }

        ItemStack item = (ItemStack) obj;

        return item.getAmount() == getAmount() && item.getTypeId() == getTypeId();
    }

    @Override
    public ItemStack clone() {
        return new ItemStack(type, amount, durability);
    }

    @Override
    public int hashCode() {
        int hash = 11;

        hash = hash * 19 + 7 * getTypeId();  
        hash = hash * 7 + 23 * getAmount();  
        return hash;
    }
}
