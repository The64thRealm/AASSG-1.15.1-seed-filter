package com.the64threalm;

import com.the64threalm.LootChecks.LootFilter;
import kaptainwutax.featureutils.loot.ChestContent;
import kaptainwutax.featureutils.structure.Stronghold;
import kaptainwutax.featureutils.structure.generator.piece.stronghold.Library;
import kaptainwutax.featureutils.structure.generator.structure.StrongholdGenerator;
import kaptainwutax.mcutils.rand.ChunkRand;
import kaptainwutax.mcutils.util.pos.CPos;

import java.util.ArrayList;
import java.util.List;

public class SeedFilter {
    private ChunkRand chunkRand = new ChunkRand();

    public boolean filterStructures(long structureSeed, List<StructureRequirement> structureRequirementsToBeAddedTo) {
        // TODO filter out loot and structures
        return false;
    }

    public boolean checkStrongholdLoot(long structureSeed, CPos endPortalChunkPos, List<StructureRequirement> structureRequirements, LootFilter filter) {
        StrongholdGenerator strongholdGenerator = new StrongholdGenerator(ProjectSettings.VERSION);
        strongholdGenerator.populateStructure(structureSeed, endPortalChunkPos.getX(), endPortalChunkPos.getZ(), chunkRand);

        Stronghold stronghold = new Stronghold(ProjectSettings.VERSION);
        stronghold

        strongholdGenerator.

        List<ChestContent> strongholdLoot = new ArrayList<>();

        for (Stronghold.Piece piece : strongholdGenerator.pieceList) {
            if (piece instanceof Library library) {
                library.
            }
        }

        filter.filterLoot();
        // TODO add stronghold chest loot filter to structureRequirements data
        return true;
    }

    public boolean filterBiomes(long biomeSeed, List<StructureRequirement> structureRequirements) {
        return structureRequirements.stream().allMatch((requirement) -> requirement.isSatisfied(biomeSeed));
    }
}
