package com.the64threalm;

import kaptainwutax.mcutils.rand.ChunkRand;
import kaptainwutax.mcutils.util.pos.CPos;

public class SeedFilter {
    private ChunkRand chunkRand;

    public boolean filterStructures(long structureSeed, CPos endPortalChunkPos) {
        return true;
    }

    public boolean filterBiomes(long biomeSeed, CPos endPortalChunkPos) {
        return true;
    }
}
