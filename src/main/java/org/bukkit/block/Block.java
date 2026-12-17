package org.bukkit.block;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;

public interface Block {

    byte getData();

    @Deprecated Block getFace(BlockFace face);

    @Deprecated Block getFace(BlockFace face, int distance);

    Block getRelative(int modX, int modY, int modZ);

    Block getRelative(BlockFace face);

    Block getRelative(BlockFace face, int distance);

    Material getType();

    int getTypeId();

    byte getLightLevel();

    World getWorld();

    int getX();

    int getY();

    int getZ();

    Location getLocation();

    Chunk getChunk();

    void setData(byte data);

    void setData(byte data, boolean applyPhyiscs);

    void setType(Material type);

    boolean setTypeId(int type);

    boolean setTypeId(int type, boolean applyPhysics);

    boolean setTypeIdAndData(int type, byte data, boolean applyPhyiscs);

    BlockFace getFace(Block block);

    BlockState getState();

    Biome getBiome();

    boolean isBlockPowered();

    boolean isBlockIndirectlyPowered();

    boolean isBlockFacePowered(BlockFace face);

    boolean isBlockFaceIndirectlyPowered(BlockFace face);

    int getBlockPower(BlockFace face);

    int getBlockPower();

    boolean isEmpty();

    boolean isLiquid();

    double getTemperature();

    double getHumidity();

    PistonMoveReaction getPistonMoveReaction();
}
