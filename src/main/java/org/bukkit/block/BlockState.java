package org.bukkit.block;

import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.material.MaterialData;

public interface BlockState {

    Block getBlock();

    MaterialData getData();

    Material getType();

    int getTypeId();

    byte getLightLevel();

    World getWorld();

    int getX();

    int getY();

    int getZ();

    Chunk getChunk();

    void setData(MaterialData data);

    void setType(Material type);

    boolean setTypeId(int type);

    boolean update();

    boolean update(boolean force);

    public byte getRawData();
}
