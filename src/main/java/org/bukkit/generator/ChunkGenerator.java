package org.bukkit.generator;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class ChunkGenerator {

    public abstract byte[] generate(World world, Random random, int x, int z);

    public boolean canSpawn(World world, int x, int z) {
        Block highest = world.getBlockAt(x, world.getHighestBlockYAt(x, z), z);

        switch (world.getEnvironment()) {
            case NETHER:
                return true;
            case SKYLANDS:
                return highest.getType() != Material.AIR
                        && highest.getType() != Material.WATER
                        && highest.getType() != Material.LAVA;
            case NORMAL:
            default:
                return highest.getType() == Material.SAND
                        || highest.getType() == Material.GRAVEL;
        }
    }

    public List<BlockPopulator> getDefaultPopulators(World world) {
        return new ArrayList<BlockPopulator>();
    }

    public Location getFixedSpawnLocation(World world, Random random) {
        return null;
    }
}
