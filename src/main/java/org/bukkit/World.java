package org.bukkit;

import org.bukkit.block.Biome;
import org.bukkit.block.Block;
import org.bukkit.entity.*;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface World {

    public Block getBlockAt(int x, int y, int z);

    public Block getBlockAt(Location location);

    public int getBlockTypeIdAt(int x, int y, int z);

    public int getBlockTypeIdAt(Location location);

    public int getHighestBlockYAt(int x, int z);

    public int getHighestBlockYAt(Location location);

    public Block getHighestBlockAt(int x, int z);

    public Block getHighestBlockAt(Location location);

    public Chunk getChunkAt(int x, int z);

    public Chunk getChunkAt(Location location);

    public Chunk getChunkAt(Block block);

    public boolean isChunkLoaded(Chunk chunk);

    public Chunk[] getLoadedChunks();

    public void loadChunk(Chunk chunk);

    public boolean isChunkLoaded(int x, int z);

    public void loadChunk(int x, int z);

    public boolean loadChunk(int x, int z, boolean generate);

    public boolean unloadChunk(Chunk chunk);

    public boolean unloadChunk(int x, int z);

    public boolean unloadChunk(int x, int z, boolean save);

    public boolean unloadChunk(int x, int z, boolean save, boolean safe);

    public boolean unloadChunkRequest(int x, int z);

    public boolean unloadChunkRequest(int x, int z, boolean safe);

    public boolean regenerateChunk(int x, int z);

    public boolean refreshChunk(int x, int z);

    public Item dropItem(Location location, ItemStack item);

    public Item dropItemNaturally(Location location, ItemStack item);

    public Arrow spawnArrow(Location location, Vector velocity, float speed, float spread);

    public boolean generateTree(Location location, TreeType type);

    public boolean generateTree(Location loc, TreeType type, BlockChangeDelegate delegate);

    public LivingEntity spawnCreature(Location loc, CreatureType type);

    public LightningStrike strikeLightning(Location loc);

    public LightningStrike strikeLightningEffect(Location loc);

    public List<Entity> getEntities();

    public List<LivingEntity> getLivingEntities();

    public List<Player> getPlayers();

    public String getName();

    public UUID getUID();

    @Deprecated
    public long getId();

    public Location getSpawnLocation();

    public boolean setSpawnLocation(int x, int y, int z);

    public long getTime();

    public void setTime(long time);

    public long getFullTime();

    public void setFullTime(long time);

    public boolean hasStorm();

    public void setStorm(boolean hasStorm);

    public int getWeatherDuration();

    public void setWeatherDuration(int duration);

    public boolean isThundering();

    public void setThundering(boolean thundering);

    public int getThunderDuration();

    public void setThunderDuration(int duration);

    public boolean createExplosion(double x, double y, double z, float power);

    public boolean createExplosion(double x, double y, double z, float power, boolean setFire);

    public boolean createExplosion(double x, double y, double z, float power, boolean setFire, EntityDamageEvent.DamageCause customDamageCause);

    public boolean createExplosion(Location loc, float power);

    public boolean createExplosion(Location loc, float power, boolean setFire);

    public boolean createExplosion(Location loc, float power, boolean setFire, EntityDamageEvent.DamageCause customDamageCause);

    public Environment getEnvironment();

    public long getSeed();

    public boolean getPVP();

    public void setPVP(boolean pvp);

    public ChunkGenerator getGenerator();

    public void save();

    public List<BlockPopulator> getPopulators();

    public <T extends Entity> T spawn(Location location, Class<T> clazz) throws IllegalArgumentException;

    public void playEffect(Location location, Effect effect, int data);

    public void playEffect(Location location, Effect effect, int data, int radius);

    public ChunkSnapshot getEmptyChunkSnapshot(int x, int z, boolean includeBiome, boolean includeBiomeTempRain);

    public void setSpawnFlags(boolean allowMonsters, boolean allowAnimals);

    public boolean getAllowAnimals();

    public boolean getAllowMonsters();

    public Biome getBiome(int x, int z);

    public double getTemperature(int x, int z);

    public double getHumidity(int x, int z);

    public int getMaxHeight();

    public boolean getKeepSpawnInMemory();

    public void setKeepSpawnInMemory(boolean keepLoaded);

    public boolean isAutoSave();

    public void setAutoSave(boolean value);

    public enum Environment {

        NORMAL(0),

        NETHER(-1),

        SKYLANDS(1);

        private final int id;
        private static final Map<Integer, Environment> lookup = new HashMap<Integer, Environment>();

        private Environment(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }

        public static Environment getEnvironment(int id) {
            return lookup.get(id);
        }

        static {
            for (Environment env : values()) {
                lookup.put(env.getId(), env);
            }
        }
    }
}
