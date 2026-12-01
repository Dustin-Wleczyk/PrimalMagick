package com.verdantartifice.primalmagick.datagen.loot_modifiers;

import com.google.common.collect.ImmutableMap;
import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.enchantments.EnchantmentsPM;
import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.loot.conditions.MatchBlockTag;
import com.verdantartifice.primalmagick.common.loot.modifiers.AddItemModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.BloodNotesModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.BloodyFleshModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.BonusNuggetModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.BountyFarmingModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.BountyFishingModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.EssenceThiefModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.FourLeafCloverModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.GuillotineModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.RelicFragmentsModifier;
import com.verdantartifice.primalmagick.common.loot.modifiers.ReplaceItemModifier;
import com.verdantartifice.primalmagick.common.tags.BlockExtensionTags;
import com.verdantartifice.primalmagick.common.tags.BlockTagsPM;
import com.verdantartifice.primalmagick.common.tags.CommonTags;
import com.verdantartifice.primalmagick.common.tags.EntityTypeTagsPM;
import com.verdantartifice.primalmagick.common.tags.ItemExtensionTags;
import net.minecraft.advancements.predicates.DataComponentMatchers;
import net.minecraft.advancements.predicates.EnchantmentPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.advancements.predicates.entity.FishingHookPredicate;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.MinMaxBounds;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.predicates.DataComponentPredicates;
import net.minecraft.core.component.predicates.EnchantmentsPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext.EntityTarget;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import java.util.Arrays;
import java.util.Optional;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithEnchantedBonusCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Data provider for all the mod's loot modifiers.
 * 
 * @author Daedalus4096
 */
public class LootModifierProviderNeoforge extends GlobalLootModifierProvider {
    public LootModifierProviderNeoforge(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
        super(packOutput, registries, Constants.MOD_ID);
    }

    private static Optional<Holder<LootItemCondition>> condition(LootItemCondition... conditions) {
        if (conditions.length == 0) {
            return Optional.empty();
        }
        if (conditions.length == 1) {
            return Optional.of(Holder.direct(conditions[0]));
        }
        return Optional.of(Holder.direct(AllOfCondition.allOf(HolderSet.direct(Arrays.stream(conditions).map(Holder::direct).toList()))));
    }

    @Override
    protected void start() {
        HolderLookup.RegistryLookup<Enchantment> enchantLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        this.add("bloody_flesh", new BloodyFleshModifier(
                condition(
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build(),
                        LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantLookup, 0.5F, 0.1F).build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.DROPS_BLOODY_FLESH));
        this.add("bounty_farming", new BountyFarmingModifier(
                condition(
                        MatchBlockTag.builder(BlockTagsPM.BOUNTY_CROPS).build(),
                        MatchTool.toolMatches(ItemPredicate.Builder.item().withComponents(DataComponentMatchers.Builder.components()
                                .partial(DataComponentPredicates.ENCHANTMENTS, EnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate(enchantLookup.getOrThrow(EnchantmentsPM.BOUNTY), MinMaxBounds.Ints.atLeast(1))))).build())).build()
                ), LootModifier.DEFAULT_PRIORITY, 0.25F));
        this.add("bounty_fishing", new BountyFishingModifier(
                condition(
                        LootItemEntityPropertyCondition.hasProperties(EntityTarget.THIS, EntityPredicate.Builder.entity().put(FishingHookPredicate.CODEC, FishingHookPredicate.inOpenWater(true))).build(),
                        MatchTool.toolMatches(ItemPredicate.Builder.item().withComponents(DataComponentMatchers.Builder.components()
                                .partial(DataComponentPredicates.ENCHANTMENTS, EnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate(enchantLookup.getOrThrow(EnchantmentsPM.BOUNTY), MinMaxBounds.Ints.atLeast(1))))).build())).build()
                ), LootModifier.DEFAULT_PRIORITY, 0.25F));
        this.add("lucky_strike", new BonusNuggetModifier(
                condition(
                        MatchTool.toolMatches(ItemPredicate.Builder.item().withComponents(DataComponentMatchers.Builder.components()
                                .partial(DataComponentPredicates.ENCHANTMENTS, EnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate(enchantLookup.getOrThrow(EnchantmentsPM.LUCKY_STRIKE), MinMaxBounds.Ints.atLeast(1))))).build())).build()
                ), LootModifier.DEFAULT_PRIORITY, ImmutableMap.<TagKey<Block>, TagKey<Item>>builder()
                    .put(CommonTags.Blocks.ORES_IRON, CommonTags.Items.NUGGETS_IRON)
                    .put(CommonTags.Blocks.ORES_GOLD, CommonTags.Items.NUGGETS_GOLD)
                    .put(CommonTags.Blocks.ORES_QUARTZ, ItemExtensionTags.NUGGETS_QUARTZ)
                    .put(CommonTags.Blocks.ORES_COPPER, ItemExtensionTags.NUGGETS_COPPER)
                    .put(BlockExtensionTags.ORES_TIN, ItemExtensionTags.NUGGETS_TIN)
                    .put(BlockExtensionTags.ORES_LEAD, ItemExtensionTags.NUGGETS_LEAD)
                    .put(BlockExtensionTags.ORES_SILVER, ItemExtensionTags.NUGGETS_SILVER)
                    .put(BlockExtensionTags.ORES_URANIUM, ItemExtensionTags.NUGGETS_URANIUM)
                    .build()
                , 0.5F));
        this.add("blood_notes_high", new BloodNotesModifier(
                condition(
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.DROPS_BLOOD_NOTES_HIGH));
        this.add("blood_notes_low", new BloodNotesModifier(
                condition(
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build(),
                        LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantLookup, 0.25F, 0.25F).build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.DROPS_BLOOD_NOTES_LOW));
        this.add("relic_fragments_high", new RelicFragmentsModifier(
                condition(
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.DROPS_RELIC_FRAGMENTS_HIGH, 3, 5));
        this.add("relic_fragments_low", new RelicFragmentsModifier(
                condition(
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build(),
                        LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantLookup, 0.1F, 0.05F).build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.DROPS_RELIC_FRAGMENTS_LOW, 1, 1));
        this.add("four_leaf_clover_short_grass", new FourLeafCloverModifier(
                condition(
                        MatchBlock.blockMatches(this.registries.lookupOrThrow(Registries.BLOCK), Blocks.SHORT_GRASS).build(),
                        LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantLookup, 0.004F, 0.003F).build()
                ), LootModifier.DEFAULT_PRIORITY));
        this.add("four_leaf_clover_tall_grass", new FourLeafCloverModifier(
                condition(
                        MatchBlock.blockMatches(this.registries.lookupOrThrow(Registries.BLOCK), Blocks.TALL_GRASS).build(),
                        LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantLookup, 0.004F, 0.003F).build()
                ), LootModifier.DEFAULT_PRIORITY));
        this.add("humming_artifact_abandoned_mineshaft", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.ABANDONED_MINESHAFT.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.6F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_ancient_city", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.ANCIENT_CITY.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(1.0F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_bastion_treasure", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.BASTION_TREASURE.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(1.0F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_buried_treasure", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.BURIED_TREASURE.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.8F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_desert_pyramid", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.DESERT_PYRAMID.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.6F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_end_city_treasure", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.END_CITY_TREASURE.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(1.0F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_igloo_chest", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.IGLOO_CHEST.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.6F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_jungle_temple", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.JUNGLE_TEMPLE.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.6F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_nether_fortress", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.NETHER_BRIDGE.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.8F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_pillager_outpost", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.PILLAGER_OUTPOST.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.8F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_shipwreck_treasure", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.SHIPWRECK_TREASURE.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.6F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_simple_dungeon", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.SIMPLE_DUNGEON.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.4F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_stronghold_library", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.STRONGHOLD_LIBRARY.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.8F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_underwater_ruin_big", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.UNDERWATER_RUIN_BIG.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.8F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("humming_artifact_woodland_mansion", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.WOODLAND_MANSION.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(1.0F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get()));
        this.add("essence_thief", new EssenceThiefModifier(
                condition(
                        // TODO Use the MatchTool loot predicate if the tool parameter is ever included for entity kills
                        LootItemKilledByPlayerCondition.killedByPlayer().build(),
                        LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(enchantLookup, 0.1F, 0.05F).build()
                ), LootModifier.DEFAULT_PRIORITY));
        this.add("guillotine_zombie_head", new GuillotineModifier(
                condition(
                        // TODO Use the MatchTool loot predicate if the tool parameter is ever included for entity kills
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.GUILLOTINE_ZOMBIE_HEAD, Items.ZOMBIE_HEAD, 0.1F));
        this.add("guillotine_skeleton_skull", new GuillotineModifier(
                condition(
                        // TODO Use the MatchTool loot predicate if the tool parameter is ever included for entity kills
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.GUILLOTINE_SKELETON_SKULL, Items.SKELETON_SKULL, 0.1F));
        this.add("guillotine_creeper_head", new GuillotineModifier(
                condition(
                        // TODO Use the MatchTool loot predicate if the tool parameter is ever included for entity kills
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.GUILLOTINE_CREEPER_HEAD, Items.CREEPER_HEAD, 0.1F));
        this.add("guillotine_dragon_head", new GuillotineModifier(
                condition(
                        // TODO Use the MatchTool loot predicate if the tool parameter is ever included for entity kills
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.GUILLOTINE_DRAGON_HEAD, Items.DRAGON_HEAD, 0.1F));
        this.add("guillotine_wither_skeleton_skull", new GuillotineModifier(
                condition(
                        // TODO Use the MatchTool loot predicate if the tool parameter is ever included for entity kills
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.GUILLOTINE_WITHER_SKELETON_SKULL, Items.WITHER_SKELETON_SKULL, 0.1F));
        this.add("guillotine_piglin_head", new GuillotineModifier(
                condition(
                        // TODO Use the MatchTool loot predicate if the tool parameter is ever included for entity kills
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.GUILLOTINE_PIGLIN_HEAD, Items.PIGLIN_HEAD, 0.1F));
        this.add("guillotine_player_head", new GuillotineModifier(
                condition(
                        // TODO Use the MatchTool loot predicate if the tool parameter is ever included for entity kills
                        // TODO Match target entity tag in loot condition if/when vanilla entity type tags are resolved before loot conditions
                        LootItemKilledByPlayerCondition.killedByPlayer().build()
                ), LootModifier.DEFAULT_PRIORITY, EntityTypeTagsPM.GUILLOTINE_PLAYER_HEAD, Items.PLAYER_HEAD, 0.1F));

        this.add("lore_fragment_desert_well_archaeology", new ReplaceItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.DESERT_WELL_ARCHAEOLOGY.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.1F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get()));
        this.add("lore_fragment_desert_pyramid_archaeology", new ReplaceItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.DESERT_PYRAMID_ARCHAEOLOGY.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.1F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get()));
        this.add("lore_fragment_trail_ruins_archaeology_common", new ReplaceItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_COMMON.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.02F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get()));
        this.add("lore_fragment_trail_ruins_archaeology_rare", new ReplaceItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.TRAIL_RUINS_ARCHAEOLOGY_RARE.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.1F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get()));
        this.add("lore_fragment_ocean_ruin_warm_archaeology", new ReplaceItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.OCEAN_RUIN_WARM_ARCHAEOLOGY.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.1F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get()));
        this.add("lore_fragment_ocean_ruin_cold_archaeology", new ReplaceItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.OCEAN_RUIN_COLD_ARCHAEOLOGY.identifier()).build(),
                        LootItemRandomChanceCondition.randomChance(0.1F).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get()));
        this.add("lore_fragment_underwater_ruin_small_chest", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.UNDERWATER_RUIN_SMALL.identifier()).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get(), UniformInt.of(1, 3)));
        this.add("lore_fragment_underwater_ruin_big_chest", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.UNDERWATER_RUIN_BIG.identifier()).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get(), UniformInt.of(2, 6)));
        this.add("lore_fragment_desert_pyramid_chest", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.DESERT_PYRAMID.identifier()).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get(), UniformInt.of(2, 6)));
        this.add("lore_fragment_jungle_temple_chest", new AddItemModifier(
                condition(
                        LootTableIdCondition.builder(BuiltInLootTables.JUNGLE_TEMPLE.identifier()).build()
                ), LootModifier.DEFAULT_PRIORITY, ItemsPM.LORE_TABLET_FRAGMENT.get(), UniformInt.of(2, 6)));
    }
}
