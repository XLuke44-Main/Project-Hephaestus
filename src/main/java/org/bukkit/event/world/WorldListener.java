package org.bukkit.event.world;

import org.bukkit.event.Listener;

public class WorldListener implements Listener {

    public void onChunkLoad(ChunkLoadEvent event) {}

    public void onChunkPopulate(ChunkPopulateEvent event) {}

    public void onChunkUnload(ChunkUnloadEvent event) {}

    public void onSpawnChange(SpawnChangeEvent event) {}

    public void onPortalCreate(PortalCreateEvent event) {}

    public void onWorldSave(WorldSaveEvent event) {}

    public void onWorldInit(WorldInitEvent event) {
    }

    public void onWorldLoad(WorldLoadEvent event) {}

    public void onWorldUnload(WorldUnloadEvent event) { }
}
