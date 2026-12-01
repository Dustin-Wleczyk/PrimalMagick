package com.verdantartifice.primalmagick.datagen.loot_tables;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.DyeColor;
import com.verdantartifice.primalmagick.common.loot.LootTablesPM;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.StructureTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootTable.Builder;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction;
import net.minecraft.world.level.storage.loot.functions.ExplorationMapFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetNameFunction;
import net.minecraft.world.level.storage.loot.functions.SetStewEffectFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.BiConsumer;

/**
 * Data provider for all the mod's theorycrafting reward loot tables.
 * 
 * @author Daedalus4096
 */
public class TheorycraftingRewardLootTables extends AbstractGameplayLootTableSubProvider {
    public TheorycraftingRewardLootTables(LootTableSubProvider.Context registries) {
        super(registries, LootTablesPM::theorycrafting);
    }
    
    @Override
    protected void addTables(BiConsumer<ResourceKey<LootTable>, Builder> writer) {
        this.registerLootTable(writer, LootTablesPM.THEORYCRAFTING_TRADE, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(Items.IRON_CHESTPLATE).setWeight(7))
                .add(LootItem.lootTableItem(Items.IRON_LEGGINGS).setWeight(9))
                .add(LootItem.lootTableItem(Items.RABBIT_STEW).setWeight(64))
                .add(LootItem.lootTableItem(Items.COOKED_PORKCHOP).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(5))))
                .add(LootItem.lootTableItem(Items.COOKED_CHICKEN).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(8))))
                .add(LootItem.lootTableItem(Items.MAP).setWeight(9))
                .add(LootItem.lootTableItem(Items.REDSTONE).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2))))
                .add(LootItem.lootTableItem(Items.BREAD).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(6))))
                .add(LootItem.lootTableItem(Items.APPLE).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(4))))
                .add(LootItem.lootTableItem(Items.COOKED_COD).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(6))))
                .add(LootItem.lootTableItem(Items.ARROW).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(16))))
                .add(LootItem.lootTableItem(Items.FLINT).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(10))))
                .add(LootItem.lootTableItem(Items.LEATHER_LEGGINGS).setWeight(21))
                .add(LootItem.lootTableItem(Items.LEATHER_CHESTPLATE).setWeight(9))
                .add(LootItem.lootTableItem(Items.BOOK).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(1, 15))))
                .add(LootItem.lootTableItem(Items.BOOKSHELF).setWeight(7))
                .add(LootItem.lootTableItem(Items.BRICK).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(10))))
                .add(LootItem.lootTableItem(Items.CHISELED_STONE_BRICKS).setWeight(64).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(4))))
                .add(LootItem.lootTableItem(Items.SHEARS).setWeight(32))
                .add(LootItem.lootTableItem(Items.WOOL.pick(DyeColor.WHITE)).setWeight(64))
                .add(LootItem.lootTableItem(Items.STONE_AXE).setWeight(64))
                .add(LootItem.lootTableItem(Items.STONE_SHOVEL).setWeight(64))
                .add(LootItem.lootTableItem(Items.STONE_PICKAXE).setWeight(64))
                .add(LootItem.lootTableItem(Items.STONE_SWORD).setWeight(64))));
        this.registerLootTable(writer, LootTablesPM.THEORYCRAFTING_PROSPEROUS_TRADE, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(Items.BELL).setWeight(1))
                .add(LootItem.lootTableItem(Items.SHIELD).setWeight(7))
                .add(LootItem.lootTableItem(Items.COOKED_MUTTON).setWeight(36).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(5))))
                .add(LootItem.lootTableItem(Items.COOKED_BEEF).setWeight(36).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(8))))
                .add(LootItem.lootTableItem(Items.MAP).setWeight(3).apply(ExplorationMapFunction.makeExplorationMap(this.registries.lookup(Registries.STRUCTURE).getOrThrow(StructureTags.ON_TREASURE_MAPS)).setMapDecoration(MapDecorationTypes.RED_X).setZoom((byte)1).setSkipKnownStructures(true)).apply(SetNameFunction.setName(Component.translatable("filled_map.buried_treasure"), SetNameFunction.Target.ITEM_NAME)))
                .add(LootItem.lootTableItem(Items.MAP).setWeight(3).apply(ExplorationMapFunction.makeExplorationMap(this.registries.lookup(Registries.STRUCTURE).getOrThrow(StructureTags.ON_OCEAN_MONUMENT_MAPS)).setMapDecoration(MapDecorationTypes.RED_X).setZoom((byte)1).setSkipKnownStructures(true)).apply(SetNameFunction.setName(Component.translatable("filled_map.monument"), SetNameFunction.Target.ITEM_NAME)))
                .add(LootItem.lootTableItem(Items.MAP).setWeight(3).apply(ExplorationMapFunction.makeExplorationMap(this.registries.lookup(Registries.STRUCTURE).getOrThrow(StructureTags.ON_WOODLAND_MANSION_MAPS)).setMapDecoration(MapDecorationTypes.RED_X).setZoom((byte)1).setSkipKnownStructures(true)).apply(SetNameFunction.setName(Component.translatable("filled_map.mansion"), SetNameFunction.Target.ITEM_NAME)))
                .add(LootItem.lootTableItem(Items.LAPIS_LAZULI).setWeight(36))
                .add(LootItem.lootTableItem(Items.GLOWSTONE).setWeight(9))
                .add(LootItem.lootTableItem(Items.COOKIE).setWeight(12).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(18))))
                .add(LootItem.lootTableItem(Items.CAKE).setWeight(36))
                .add(LootItem.lootTableItem(Items.COOKED_SALMON).setWeight(36).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(6))))
                .add(LootItem.lootTableItem(Items.BOW).setWeight(18))
                .add(LootItem.lootTableItem(Items.CROSSBOW).setWeight(12))
                .add(LootItem.lootTableItem(Items.LEATHER_HORSE_ARMOR).setWeight(6))
                .add(LootItem.lootTableItem(Items.BOOK).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(16, 30))))
                .add(LootItem.lootTableItem(Items.LANTERN).setWeight(36))
                .add(LootItem.lootTableItem(Items.GLASS).setWeight(36).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(4))))
                .add(LootItem.lootTableItem(Items.DRIPSTONE_BLOCK).setWeight(36).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(4))))
                .add(LootItem.lootTableItem(Items.BED.pick(DyeColor.WHITE)).setWeight(12))
                .add(LootItem.lootTableItem(Items.IRON_AXE).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.IRON_SHOVEL).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.IRON_PICKAXE).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.IRON_SWORD).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))));
        this.registerLootTable(writer, LootTablesPM.THEORYCRAFTING_RICH_TRADE, LootTable.lootTable().withPool(LootPool.lootPool()
                .add(LootItem.lootTableItem(Items.DIAMOND_LEGGINGS).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.DIAMOND_CHESTPLATE).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.SUSPICIOUS_STEW).setWeight(70).apply(SetStewEffectFunction.stewEffect().withEffect(MobEffects.NIGHT_VISION, ContextIntProviders.between(7, 10)).withEffect(MobEffects.JUMP_BOOST, ContextIntProviders.between(7, 10)).withEffect(MobEffects.SATURATION, ContextIntProviders.between(7, 10))))
                .add(LootItem.lootTableItem(Items.ITEM_FRAME).setWeight(10))
                .add(LootItem.lootTableItem(Items.GLOBE_BANNER_PATTERN).setWeight(9))
                .add(LootItem.lootTableItem(Items.ENDER_PEARL).setWeight(14))
                .add(LootItem.lootTableItem(Items.EXPERIENCE_BOTTLE).setWeight(23))
                .add(LootItem.lootTableItem(Items.GOLDEN_CARROT).setWeight(23).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(3))))
                .add(LootItem.lootTableItem(Items.GLISTERING_MELON_SLICE).setWeight(18).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(3))))
                .add(LootItem.lootTableItem(Items.FISHING_ROD).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.BOW).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.CROSSBOW).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.SADDLE).setWeight(12))
                .add(LootItem.lootTableItem(Items.BOOK).setWeight(2).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(31, 45))))
                .add(LootItem.lootTableItem(Items.NAME_TAG).setWeight(4))
                .add(LootItem.lootTableItem(Items.QUARTZ_BLOCK).setWeight(70))
                .add(LootItem.lootTableItem(Items.PAINTING).setWeight(35).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(3))))
                .add(LootItem.lootTableItem(Items.DIAMOND_AXE).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.DIAMOND_SHOVEL).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.DIAMOND_PICKAXE).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))
                .add(LootItem.lootTableItem(Items.DIAMOND_SWORD).setWeight(3).apply(EnchantWithLevelsFunction.enchantWithLevels(this.registries.lookup(Registries.ENCHANTMENT), ContextIntProviders.between(5, 19))))));
    }
    
    public static LootTableProvider.SubProviderEntry getSubProviderEntry() {
        return new LootTableProvider.SubProviderEntry(TheorycraftingRewardLootTables::new, LootContextParamSets.ADVANCEMENT_REWARD);
    }
}
