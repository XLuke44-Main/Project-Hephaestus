package org.bukkit.event.world;

import org.bukkit.Chunk;
import org.bukkit.generator.BlockPopulator;

public class ChunkPopulateEvent extends ChunkEvent {
    public ChunkPopulateEvent(final Chunk chunk) {
        super(Type.CHUNK_POPULATED, chunk);
    }
}
