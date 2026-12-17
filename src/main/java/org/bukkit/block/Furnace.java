package org.bukkit.block;

/* @author sk89q */
public interface Furnace extends BlockState, ContainerBlock {

    public short getBurnTime();

    public void setBurnTime(short burnTime);

    public short getCookTime();

    public void setCookTime(short cookTime);
}
