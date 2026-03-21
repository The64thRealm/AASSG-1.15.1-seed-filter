package com.the64threalm.LootChecks;

import kaptainwutax.featureutils.loot.ChestContent;

import java.util.ArrayList;
import java.util.List;

// holds a bunch of loot requirements to be iterated through
public class LootFilter {

    List<LootRequirement> lootRequirements = new ArrayList<>();

    public List<LootRequirement> getLootRequirements() {
        return lootRequirements;
    }

    public void setLootRequirements(List<LootRequirement> lootRequirements) {
        this.lootRequirements = lootRequirements;
    }

    public List<Boolean> filterLoot(List<ChestContent> loot) {
        List<Boolean> satisfied = new ArrayList<>(lootRequirements.size());

        for (LootRequirement lootRequirement : lootRequirements) {
            satisfied.add(lootRequirement.isSatisfied(loot));
        }

        return satisfied;
    }
}
