package com.verdantartifice.primalmagick.datagen;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.runes.RuneEnchantmentDefinitions;
import com.verdantartifice.primalmagick.datagen.loot_tables.BlockLootTables;
import com.verdantartifice.primalmagick.datagen.loot_tables.EntityLootTables;
import com.verdantartifice.primalmagick.datagen.loot_tables.LibraryLootTables;
import com.verdantartifice.primalmagick.datagen.loot_tables.TheorycraftingRewardLootTables;
import com.verdantartifice.primalmagick.datagen.loot_tables.TreefolkBarteringLootTables;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import com.verdantartifice.primalmagick.common.armortrim.TrimMaterialsPM;
import com.verdantartifice.primalmagick.common.armortrim.TrimPatternsPM;
import com.verdantartifice.primalmagick.common.books.BookLanguagesPM;
import com.verdantartifice.primalmagick.common.books.BooksPM;
import com.verdantartifice.primalmagick.common.books.CulturesPM;
import com.verdantartifice.primalmagick.common.damagesource.DamageTypesPM;
import com.verdantartifice.primalmagick.common.enchantments.EnchantmentsPM;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.research.ResearchDisciplines;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.theorycrafting.ProjectTemplates;
import com.verdantartifice.primalmagick.common.tips.TipDefinitionsPM;
import com.verdantartifice.primalmagick.common.trading.TradeSetsPM;
import com.verdantartifice.primalmagick.common.trading.VillagerTradesPM;
import com.verdantartifice.primalmagick.common.worldgen.biome_modifiers.BiomeModifiersPMNeoforge;
import com.verdantartifice.primalmagick.common.worldgen.features.ConfiguredFeaturesPM;
import com.verdantartifice.primalmagick.common.worldgen.features.PlacedFeaturesPM;
import com.verdantartifice.primalmagick.common.worldgen.structures.StructureSetsPM;
import com.verdantartifice.primalmagick.common.worldgen.structures.StructuresPM;
import com.verdantartifice.primalmagick.datagen.advancements.StoryAdvancementsPM;
import com.verdantartifice.primalmagick.datagen.recipes.RecipesNeoforge;
import com.verdantartifice.primalmagick.test.TestEnvironmentsPM;
import com.verdantartifice.primalmagick.test.TestInstancesPM;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.NeoForgeRegistries;


public final class RegistryDataGeneratorNeoforge {
    private RegistryDataGeneratorNeoforge() {}

    static void gather(GatherDataRegistryEntriesEvent event) {
        event
            .add(Registries.FEATURE, ConfiguredFeaturesPM::bootstrap)
            .add(Registries.PLACED_FEATURE, PlacedFeaturesPM::bootstrap)
            .add(Registries.STRUCTURE, StructuresPM::bootstrap)
            .add(Registries.STRUCTURE_SET, StructureSetsPM::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, BiomeModifiersPMNeoforge::bootstrap)
            .add(Registries.TRIM_MATERIAL, TrimMaterialsPM::bootstrap)
            .add(Registries.TRIM_PATTERN, TrimPatternsPM::bootstrap)
            .add(Registries.DAMAGE_TYPE, DamageTypesPM::bootstrap)
            .add(Registries.ENCHANTMENT, EnchantmentsPM::bootstrap)
            .add(Registries.VILLAGER_TRADE, VillagerTradesPM::bootstrap)
            .add(Registries.TRADE_SET, TradeSetsPM::bootstrap)
            .add(RegistryKeysPM.RESEARCH_DISCIPLINES, ResearchDisciplines::bootstrap)
            .add(RegistryKeysPM.RESEARCH_ENTRIES, ResearchEntries::bootstrap)
            .add(RegistryKeysPM.PROJECT_TEMPLATES, ProjectTemplates::bootstrap)
            .add(RegistryKeysPM.BOOKS, BooksPM::bootstrap)
            .add(RegistryKeysPM.BOOK_LANGUAGES, BookLanguagesPM::bootstrap)
            .add(RegistryKeysPM.CULTURES, CulturesPM::bootstrap)
            .add(RegistryKeysPM.TIPS, TipDefinitionsPM::bootstrap)
            .add(Registries.TEST_ENVIRONMENT, TestEnvironmentsPM::bootstrap)
            .add(Registries.TEST_INSTANCE, TestInstancesPM::bootstrap)
            .add(Registries.ADVANCEMENT, StoryAdvancementsPM::bootstrap)
            .add(RecipesNeoforge.bootstrap())
            .lootTable(BlockLootTables.getSubProviderEntry(), EntityLootTables.getSubProviderEntry(),
                    TreefolkBarteringLootTables.getSubProviderEntry(), TheorycraftingRewardLootTables.getSubProviderEntry(),
                    LibraryLootTables.getSubProviderEntry());
        event.gatherFor("minecraft", Constants.MOD_ID).add(RegistryKeysPM.RUNE_ENCHANTMENT_DEFINITIONS, RuneEnchantmentDefinitions::bootstrap);
    }
}
