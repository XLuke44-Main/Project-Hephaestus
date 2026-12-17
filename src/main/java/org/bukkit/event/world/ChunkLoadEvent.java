package org.bukkit.event.world;

import org.bukkit.Chunk;

public class ChunkLoadEvent extends ChunkEvent {
    private final boolean newChunk;

    public ChunkLoadEvent(final Chunk chunk, final boolean newChunk) {
        super(Type.CHUNK_LOAD, chunk);
        this.newChunk = newChunk;
    }

    public boolean isNewChunk() {
        return newChunk;
    }
}
