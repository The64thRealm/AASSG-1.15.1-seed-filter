package com.the64threalm;

import kaptainwutax.mcutils.util.pos.CPos;

import java.util.ArrayList;

public record StructureRequirementEntry(StructureEntry structureEntry, ArrayList<CPos> chunkPositions) {
    StructureRequirementEntry(StructureRequirementEntry other) { this(other.structureEntry, new ArrayList<>(other.chunkPositions)); }
}
