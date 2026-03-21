package com.the64threalm;

import kaptainwutax.featureutils.structure.RegionStructure;
import kaptainwutax.mcutils.state.Dimension;

public record StructureEntry(RegionStructure<?, ?> structure, Dimension dimension) {}
