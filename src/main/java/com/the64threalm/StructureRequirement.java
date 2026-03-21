package com.the64threalm;

import kaptainwutax.biomeutils.source.BiomeSource;
import kaptainwutax.mcutils.state.Dimension;
import kaptainwutax.mcutils.util.pos.CPos;

import java.util.ArrayList;

public class StructureRequirement {
    private String name;
    private boolean satisfiedExternally; // true if satisfied by stronghold
    private ArrayList<StructureRequirementEntry> requiredStructures = new ArrayList<>();

    private long currentWorldSeed = 0L;
    private BiomeSource[] cachedBiomeSources = new BiomeSource[Dimension.values().length];

    public StructureRequirement(String name) {
        this.name = name;
    }

    public StructureRequirement(StructureRequirement other) {
        this(other.name);
        this.satisfiedExternally = other.satisfiedExternally;

        this.currentWorldSeed = other.currentWorldSeed;
        this.cachedBiomeSources = new BiomeSource[Dimension.values().length];

        System.arraycopy(other.cachedBiomeSources, 0, this.cachedBiomeSources, 0, Dimension.values().length);

        this.requiredStructures = new ArrayList<>(other.requiredStructures.size());
        for (StructureRequirementEntry structureRequirementEntry : other.requiredStructures) {
            this.requiredStructures.add(new StructureRequirementEntry(structureRequirementEntry));
        }
    }

    // returns true if at least one of the required structures is spawnable
    public boolean isSatisfied(long worldSeed) {
        if (satisfiedExternally) {
            return true;
        }

        for (StructureRequirementEntry requiredStructure : requiredStructures) {
            for (CPos chunk : requiredStructure.chunkPositions()) {
                BiomeSource biomeSource = getBiomeSource(requiredStructure.structureEntry().dimension(), worldSeed);

                if (requiredStructure.structureEntry().structure().canSpawn(chunk, biomeSource)) {
                    return true;
                }
            }
        }

        return false;
    }

    // returns a list of the structures that are spawnable that are a part of this requirement
    public ArrayList<StructureRequirementEntry> getSatisfiedStructures(long worldSeed) {
        ArrayList<StructureRequirementEntry> satisfied = new ArrayList<>();

        for (StructureRequirementEntry requiredStructure : requiredStructures) {
            ArrayList<CPos> satisfiedChunks = new ArrayList<>();

            for (CPos chunk : requiredStructure.chunkPositions()) {
                BiomeSource biomeSource = getBiomeSource(requiredStructure.structureEntry().dimension(), worldSeed);

                if (requiredStructure.structureEntry().structure().canSpawn(chunk, biomeSource)) {
                    satisfiedChunks.add(chunk);
                }
            }

            if (!satisfiedChunks.isEmpty()) {
                satisfied.add(new StructureRequirementEntry(requiredStructure.structureEntry(), satisfiedChunks));
            }
        }

        return satisfied;
    }

    private BiomeSource getBiomeSource(Dimension dimension, long worldSeed) {
        if (worldSeed != currentWorldSeed) {
            cachedBiomeSources = new BiomeSource[Dimension.values().length];
            currentWorldSeed = worldSeed;
        }

        if (cachedBiomeSources[dimension.getId()] == null) {
            cachedBiomeSources[dimension.getId()] = BiomeSource.of(dimension, ProjectSettings.VERSION, worldSeed);
        }
        return cachedBiomeSources[dimension.getId()];
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isSatisfiedExternally() {
        return satisfiedExternally;
    }

    public void setSatisfiedExternally(boolean satisfiedExternally) {
        this.satisfiedExternally = satisfiedExternally;
    }

    public ArrayList<StructureRequirementEntry> getRequiredStructures() {
        return requiredStructures;
    }

    public void addStructureRequirement(StructureRequirementEntry structureRequirementEntry) {
        requiredStructures.add(structureRequirementEntry);
    }

    public void setRequiredStructures(ArrayList<StructureRequirementEntry> requiredStructures) {
        this.requiredStructures = requiredStructures;
    }
}
