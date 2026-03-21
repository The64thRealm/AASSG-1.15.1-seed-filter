package com.the64threalm.LootChecks;

import kaptainwutax.featureutils.loot.ChestContent;
import kaptainwutax.featureutils.loot.item.Item;
import kaptainwutax.featureutils.loot.item.ItemStack;
import kaptainwutax.mcutils.util.data.Pair;

import java.util.List;

public class EnchantmentLootRequirement extends LootRequirement {

    private final String enchantmentName;
    private final int minLevel;
    private final int maxLevel;

    public EnchantmentLootRequirement(String enchantmentName, int minLevel, int maxLevel) {
        this.enchantmentName = enchantmentName;
        this.minLevel = minLevel;
        this.maxLevel = maxLevel;
    }

    public EnchantmentLootRequirement(String enchantmentName) {
        this.enchantmentName = enchantmentName;
        this.minLevel = Integer.MIN_VALUE;
        this.maxLevel = Integer.MAX_VALUE;
    }

    @Override
    public boolean isSatisfied(List<ChestContent> loot) {
        for (ChestContent chestContent : loot) {
            for (ItemStack itemStack : chestContent.getItems()) {
                if (itemStack.getItem().getEnchantments().stream().anyMatch(
                        (enchantment) ->
                                enchantment.getFirst().equals(this.enchantmentName)
                                        && enchantment.getSecond() >= this.minLevel
                                        && enchantment.getSecond() <= this.maxLevel)) {
                    return true;
                }
            }
        }

        return false;
    }
}
