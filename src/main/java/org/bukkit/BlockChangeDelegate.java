package org.bukkit;

/* @author sk89q */
public interface BlockChangeDelegate {

    public boolean setRawTypeId(int x, int y, int z, int typeId);

    public boolean setRawTypeIdAndData(int x, int y, int z, int typeId, int data);

    public int getTypeId(int x, int y, int z);
}
