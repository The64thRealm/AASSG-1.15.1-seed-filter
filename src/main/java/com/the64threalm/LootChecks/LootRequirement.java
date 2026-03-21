package com.the64threalm.LootChecks;

import kaptainwutax.featureutils.loot.ChestContent;

import java.util.List;

public abstract class LootRequirement {
    public abstract boolean isSatisfied(List<ChestContent> loot);
}
