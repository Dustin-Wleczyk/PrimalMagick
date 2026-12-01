package com.verdantartifice.primalmagick.datagen.tags;

import net.minecraft.world.item.DyeColor;
import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.items.armor.WardingModuleItem;
import com.verdantartifice.primalmagick.common.tags.CommonTags;
import com.verdantartifice.primalmagick.common.tags.ItemExtensionTags;
import com.verdantartifice.primalmagick.common.tags.ItemTagsPM;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Data provider for all the mod's item tags, both original tags and modifications to vanilla tags.
 * 
 * @author Daedalus4096
 */
public class ItemTagsProviderPMNeoforge extends TagsProvider<Item> {
    public ItemTagsProviderPMNeoforge(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, Registries.ITEM, lookupProvider, Constants.MOD_ID);
    }

    @Override
    @NotNull
    public String getName() {
        return "Primal Magick Item Tags";
    }

    @Override
    protected void addTags(@NotNull HolderLookup.Provider lookupProvider) {
        // Add entries to vanilla tags
        this.tag(ItemTags.ARROWS).add(ItemsPM.MANA_ARROW_EARTH.getKey(), ItemsPM.MANA_ARROW_SEA.getKey(), ItemsPM.MANA_ARROW_SKY.getKey(), ItemsPM.MANA_ARROW_SUN.getKey(), ItemsPM.MANA_ARROW_MOON.getKey(), ItemsPM.MANA_ARROW_BLOOD.getKey(), ItemsPM.MANA_ARROW_INFERNAL.getKey(), ItemsPM.MANA_ARROW_VOID.getKey(), ItemsPM.MANA_ARROW_HALLOWED.getKey());
        this.tag(ItemTags.AXES).add(ItemsPM.PRIMALITE_AXE.getKey(), ItemsPM.HEXIUM_AXE.getKey(), ItemsPM.HALLOWSTEEL_AXE.getKey(), ItemsPM.PRIMAL_AXE.getKey());
        this.tag(ItemTags.BEACON_PAYMENT_ITEMS).addTag(ItemTagsPM.INGOTS_PRIMALITE).addTag(ItemTagsPM.INGOTS_HEXIUM).addTag(ItemTagsPM.INGOTS_HALLOWSTEEL);
        this.tag(ItemTags.BOOKSHELF_BOOKS).add(ItemsPM.GRIMOIRE.getKey(), ItemsPM.CREATIVE_GRIMOIRE.getKey(), ItemsPM.STATIC_BOOK.getKey(), ItemsPM.STATIC_BOOK_UNCOMMON.getKey(), ItemsPM.STATIC_BOOK_RARE.getKey());
        this.tag(ItemTags.CLUSTER_MAX_HARVESTABLES).add(ItemsPM.PRIMALITE_PICKAXE.getKey(), ItemsPM.HEXIUM_PICKAXE.getKey(), ItemsPM.HALLOWSTEEL_PICKAXE.getKey(), ItemsPM.PRIMAL_PICKAXE.getKey());
        this.tag(ItemTags.FREEZE_IMMUNE_WEARABLES).addTag(ItemTagsPM.ROBES);
        this.tag(ItemTags.HOES).add(ItemsPM.PRIMALITE_HOE.getKey(), ItemsPM.HEXIUM_HOE.getKey(), ItemsPM.HALLOWSTEEL_HOE.getKey(), ItemsPM.PRIMAL_HOE.getKey());
        this.tag(ItemTags.LOGS_THAT_BURN).addTag(ItemTagsPM.MOONWOOD_LOGS).addTag(ItemTagsPM.SUNWOOD_LOGS).addTag(ItemTagsPM.HALLOWOOD_LOGS);
        this.tag(ItemTags.LEAVES).add(ItemsPM.MOONWOOD_LEAVES.getKey(), ItemsPM.SUNWOOD_LEAVES.getKey(), ItemsPM.HALLOWOOD_LEAVES.getKey());
        this.tag(ItemTags.LECTERN_BOOKS).add(Items.ENCHANTED_BOOK.builtInRegistryHolder().key(), ItemsPM.GRIMOIRE.getKey(), ItemsPM.CREATIVE_GRIMOIRE.getKey(), ItemsPM.STATIC_BOOK.getKey(), ItemsPM.STATIC_BOOK_UNCOMMON.getKey(), ItemsPM.STATIC_BOOK_RARE.getKey());
        this.tag(ItemTags.MEAT).add(ItemsPM.SALTED_COOKED_BEEF.getKey(), ItemsPM.SALTED_COOKED_CHICKEN.getKey(), ItemsPM.SALTED_COOKED_MUTTON.getKey(), ItemsPM.SALTED_COOKED_PORKCHOP.getKey(), ItemsPM.SALTED_COOKED_RABBIT.getKey(), ItemsPM.BLOODY_FLESH.getKey());
        this.tag(ItemTags.PICKAXES).add(ItemsPM.PRIMALITE_PICKAXE.getKey(), ItemsPM.HEXIUM_PICKAXE.getKey(), ItemsPM.HALLOWSTEEL_PICKAXE.getKey(), ItemsPM.PRIMAL_PICKAXE.getKey());
        this.tag(ItemTags.PLANKS).add(ItemsPM.MOONWOOD_PLANKS.getKey(), ItemsPM.SUNWOOD_PLANKS.getKey(), ItemsPM.HALLOWOOD_PLANKS.getKey());
        this.tag(ItemTags.SAPLINGS).add(ItemsPM.MOONWOOD_SAPLING.getKey(), ItemsPM.SUNWOOD_SAPLING.getKey(), ItemsPM.HALLOWOOD_SAPLING.getKey());
        this.tag(ItemTags.SHOVELS).add(ItemsPM.PRIMALITE_SHOVEL.getKey(), ItemsPM.HEXIUM_SHOVEL.getKey(), ItemsPM.HALLOWSTEEL_SHOVEL.getKey(), ItemsPM.PRIMAL_SHOVEL.getKey());
        this.tag(ItemTags.SWORDS).add(ItemsPM.PRIMALITE_SWORD.getKey(), ItemsPM.HEXIUM_SWORD.getKey(), ItemsPM.HALLOWSTEEL_SWORD.getKey(), ItemsPM.FORBIDDEN_SWORD.getKey());
        this.tag(ItemTags.TRIMMABLE_ARMOR).addTag(ItemTagsPM.RUNIC_TRIMMABLE_ARMOR).add(ItemsPM.PRIMALITE_CHEST.getKey(), ItemsPM.PRIMALITE_FEET.getKey(), ItemsPM.PRIMALITE_HEAD.getKey(), ItemsPM.PRIMALITE_LEGS.getKey(), ItemsPM.HEXIUM_CHEST.getKey(), ItemsPM.HEXIUM_FEET.getKey(), ItemsPM.HEXIUM_HEAD.getKey(), ItemsPM.HEXIUM_LEGS.getKey(), ItemsPM.HALLOWSTEEL_CHEST.getKey(), ItemsPM.HALLOWSTEEL_FEET.getKey(), ItemsPM.HALLOWSTEEL_HEAD.getKey(), ItemsPM.HALLOWSTEEL_LEGS.getKey());
        this.tag(ItemTags.WALLS).add(ItemsPM.MARBLE_WALL.getKey(), ItemsPM.MARBLE_BRICK_WALL.getKey(), ItemsPM.MARBLE_ENCHANTED_WALL.getKey(), ItemsPM.MARBLE_ENCHANTED_BRICK_WALL.getKey(), ItemsPM.MARBLE_SMOKED_WALL.getKey(), ItemsPM.MARBLE_SMOKED_BRICK_WALL.getKey());
        this.tag(ItemTags.WOODEN_SLABS).add(ItemsPM.MOONWOOD_SLAB.getKey(), ItemsPM.SUNWOOD_SLAB.getKey(), ItemsPM.HALLOWOOD_SLAB.getKey());
        this.tag(ItemTags.WOODEN_STAIRS).add(ItemsPM.MOONWOOD_STAIRS.getKey(), ItemsPM.SUNWOOD_STAIRS.getKey(), ItemsPM.HALLOWOOD_STAIRS.getKey());

        this.tag(ItemTags.HEAD_ARMOR).addTag(ItemTagsPM.ROBES_HELMETS).add(ItemsPM.PRIMALITE_HEAD.getKey(), ItemsPM.HEXIUM_HEAD.getKey(), ItemsPM.HALLOWSTEEL_HEAD.getKey());
        this.tag(ItemTags.CHEST_ARMOR).addTag(ItemTagsPM.ROBES_CHESTPLATES).add(ItemsPM.PRIMALITE_CHEST.getKey(), ItemsPM.HEXIUM_CHEST.getKey(), ItemsPM.HALLOWSTEEL_CHEST.getKey());
        this.tag(ItemTags.LEG_ARMOR).addTag(ItemTagsPM.ROBES_LEGGINGS).add(ItemsPM.PRIMALITE_LEGS.getKey(), ItemsPM.HEXIUM_LEGS.getKey(), ItemsPM.HALLOWSTEEL_LEGS.getKey());
        this.tag(ItemTags.FOOT_ARMOR).addTag(ItemTagsPM.ROBES_BOOTS).add(ItemsPM.PRIMALITE_FEET.getKey(), ItemsPM.HEXIUM_FEET.getKey(), ItemsPM.HALLOWSTEEL_FEET.getKey());

        this.tag(ItemTags.BOW_ENCHANTABLE).addTag(CommonTags.Items.TOOLS_BOW);
        this.tag(ItemTags.CROSSBOW_ENCHANTABLE).addTag(CommonTags.Items.TOOLS_CROSSBOW);
        this.tag(ItemTags.DURABILITY_ENCHANTABLE).addTag(CommonTags.Items.TOOLS_BOW).addTag(CommonTags.Items.TOOLS_CROSSBOW).addTag(CommonTags.Items.TOOLS_FISHING_ROD).addTag(CommonTags.Items.TOOLS_SPEAR).addTag(CommonTags.Items.TOOLS_SHIELD);
        this.tag(ItemTags.FISHING_ENCHANTABLE).addTag(CommonTags.Items.TOOLS_FISHING_ROD);
        this.tag(ItemTags.TRIDENT_ENCHANTABLE).addTag(CommonTags.Items.TOOLS_SPEAR);

        // Add entries to Forge tags
        this.tag(CommonTags.Items.ARMORS).addTag(ItemTagsPM.ROBES_HELMETS).add(ItemsPM.PRIMALITE_HEAD.getKey(), ItemsPM.HEXIUM_HEAD.getKey(), ItemsPM.HALLOWSTEEL_HEAD.getKey());
        this.tag(CommonTags.Items.ARMORS).addTag(ItemTagsPM.ROBES_CHESTPLATES).add(ItemsPM.PRIMALITE_CHEST.getKey(), ItemsPM.HEXIUM_CHEST.getKey(), ItemsPM.HALLOWSTEEL_CHEST.getKey());
        this.tag(CommonTags.Items.ARMORS).addTag(ItemTagsPM.ROBES_LEGGINGS).add(ItemsPM.PRIMALITE_LEGS.getKey(), ItemsPM.HEXIUM_LEGS.getKey(), ItemsPM.HALLOWSTEEL_LEGS.getKey());
        this.tag(CommonTags.Items.ARMORS).addTag(ItemTagsPM.ROBES_BOOTS).add(ItemsPM.PRIMALITE_FEET.getKey(), ItemsPM.HEXIUM_FEET.getKey(), ItemsPM.HALLOWSTEEL_FEET.getKey());
        this.tag(CommonTags.Items.DUSTS).addTag(ItemExtensionTags.DUSTS_IRON).addTag(ItemExtensionTags.DUSTS_GOLD).addTag(ItemExtensionTags.DUSTS_COPPER).addOptionalTag(ItemExtensionTags.DUSTS_TIN).addOptionalTag(ItemExtensionTags.DUSTS_LEAD).addOptionalTag(ItemExtensionTags.DUSTS_SILVER).addOptionalTag(ItemExtensionTags.DUSTS_URANIUM);
        this.tag(CommonTags.Items.INGOTS).addTag(ItemTagsPM.INGOTS_PRIMALITE).addTag(ItemTagsPM.INGOTS_HEXIUM).addTag(ItemTagsPM.INGOTS_HALLOWSTEEL);
        this.tag(CommonTags.Items.NUGGETS).addTag(ItemTagsPM.NUGGETS_PRIMALITE).addTag(ItemTagsPM.NUGGETS_HEXIUM).addTag(ItemTagsPM.NUGGETS_HALLOWSTEEL).addTag(ItemExtensionTags.NUGGETS_QUARTZ);
        this.tag(CommonTags.Items.ORE_RATES_DENSE).add(ItemsPM.ROCK_SALT_ORE.getKey());
        this.tag(CommonTags.Items.ORE_RATES_SINGULAR).add(ItemsPM.QUARTZ_ORE.getKey());
        this.tag(CommonTags.Items.ORES).addTag(ItemExtensionTags.ORES_ROCK_SALT).addOptionalTag(ItemExtensionTags.ORES_TIN).addOptionalTag(ItemExtensionTags.ORES_LEAD).addOptionalTag(ItemExtensionTags.ORES_SILVER).addOptionalTag(ItemExtensionTags.ORES_URANIUM);
        this.tag(CommonTags.Items.ORES_QUARTZ).add(ItemsPM.QUARTZ_ORE.getKey());
        this.tag(CommonTags.Items.ORES_IN_GROUND_STONE).add(ItemsPM.QUARTZ_ORE.getKey(), ItemsPM.ROCK_SALT_ORE.getKey());
        this.tag(CommonTags.Items.RAW_MATERIALS).addOptionalTag(ItemExtensionTags.RAW_MATERIALS_TIN).addOptionalTag(ItemExtensionTags.RAW_MATERIALS_LEAD).addOptionalTag(ItemExtensionTags.RAW_MATERIALS_SILVER).addOptionalTag(ItemExtensionTags.RAW_MATERIALS_URANIUM);
        this.tag(CommonTags.Items.STORAGE_BLOCKS).add(ItemsPM.IGNYX_BLOCK.getKey()).addTag(ItemTagsPM.STORAGE_BLOCKS_PRIMALITE).addTag(ItemTagsPM.STORAGE_BLOCKS_HEXIUM).addTag(ItemTagsPM.STORAGE_BLOCKS_HALLOWSTEEL);
        this.tag(CommonTags.Items.TOOLS_BOW).add(ItemsPM.PRIMALITE_BOW.getKey(), ItemsPM.HEXIUM_BOW.getKey(), ItemsPM.HALLOWSTEEL_BOW.getKey(), ItemsPM.FORBIDDEN_BOW.getKey());
        this.tag(CommonTags.Items.TOOLS_FISHING_ROD).add(ItemsPM.PRIMALITE_FISHING_ROD.getKey(), ItemsPM.HEXIUM_FISHING_ROD.getKey(), ItemsPM.HALLOWSTEEL_FISHING_ROD.getKey(), ItemsPM.PRIMAL_FISHING_ROD.getKey());
        this.tag(CommonTags.Items.TOOLS_SHIELD).add(ItemsPM.PRIMALITE_SHIELD.getKey(), ItemsPM.HEXIUM_SHIELD.getKey(), ItemsPM.HALLOWSTEEL_SHIELD.getKey(), ItemsPM.SACRED_SHIELD.getKey());
        this.tag(CommonTags.Items.TOOLS_SPEAR).add(ItemsPM.PRIMALITE_TRIDENT.getKey(), ItemsPM.HEXIUM_TRIDENT.getKey(), ItemsPM.HALLOWSTEEL_TRIDENT.getKey(), ItemsPM.FORBIDDEN_TRIDENT.getKey());
        
        this.tag(CommonTags.Items.GLASS_BLOCKS).add(ItemsPM.STAINED_SKYGLASS_BLACK.getKey(), ItemsPM.STAINED_SKYGLASS_BLUE.getKey(), ItemsPM.STAINED_SKYGLASS_BROWN.getKey(), ItemsPM.STAINED_SKYGLASS_CYAN.getKey(), ItemsPM.STAINED_SKYGLASS_GRAY.getKey(), ItemsPM.STAINED_SKYGLASS_GREEN.getKey(), ItemsPM.STAINED_SKYGLASS_LIGHT_BLUE.getKey(), ItemsPM.STAINED_SKYGLASS_LIGHT_GRAY.getKey(), ItemsPM.STAINED_SKYGLASS_LIME.getKey(), ItemsPM.STAINED_SKYGLASS_MAGENTA.getKey(), ItemsPM.STAINED_SKYGLASS_ORANGE.getKey(), ItemsPM.STAINED_SKYGLASS_PINK.getKey(), ItemsPM.STAINED_SKYGLASS_PURPLE.getKey(), ItemsPM.STAINED_SKYGLASS_RED.getKey(), ItemsPM.STAINED_SKYGLASS_WHITE.getKey(), ItemsPM.STAINED_SKYGLASS_YELLOW.getKey());
        this.tag(CommonTags.Items.GLASS_BLOCKS_COLORLESS).add(ItemsPM.SKYGLASS.getKey());

        this.tag(CommonTags.Items.GLASS_PANES).add(ItemsPM.STAINED_SKYGLASS_PANE_BLACK.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_BLUE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_BROWN.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_CYAN.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_GRAY.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_GREEN.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_LIGHT_BLUE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_LIGHT_GRAY.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_LIME.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_MAGENTA.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_ORANGE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_PINK.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_PURPLE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_RED.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_WHITE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_YELLOW.getKey());
        this.tag(CommonTags.Items.GLASS_PANES_COLORLESS).add(ItemsPM.SKYGLASS_PANE.getKey());

        // Add entries to Forge extension tags
        this.tag(ItemExtensionTags.DUSTS_COPPER).add(ItemsPM.COPPER_GRIT.getKey());
        this.tag(ItemExtensionTags.DUSTS_GOLD).add(ItemsPM.GOLD_GRIT.getKey());
        this.tag(ItemExtensionTags.DUSTS_IRON).add(ItemsPM.IRON_GRIT.getKey());
        this.tag(ItemExtensionTags.MILK).add(Items.MILK_BUCKET.builtInRegistryHolder().key());
        this.tag(ItemExtensionTags.NUGGETS_QUARTZ).add(ItemsPM.QUARTZ_NUGGET.getKey());
        this.tag(ItemExtensionTags.ORES_ROCK_SALT).add(ItemsPM.ROCK_SALT_ORE.getKey());

        // Create custom tags
        this.tag(ItemTagsPM.ANALYSIS_TABLE_FORBIDDEN).add(Items.DRAGON_EGG.builtInRegistryHolder().key(), ItemsPM.HALLOWED_ORB.getKey());
        this.tag(ItemTagsPM.COLORED_SHULKER_BOXES).add(Items.DYED_SHULKER_BOX.pick(DyeColor.BLACK).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.BLUE).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.BROWN).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.CYAN).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.GRAY).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.GREEN).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.LIGHT_BLUE).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.LIGHT_GRAY).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.LIME).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.MAGENTA).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.ORANGE).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.PINK).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.PURPLE).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.RED).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.WHITE).builtInRegistryHolder().key(), Items.DYED_SHULKER_BOX.pick(DyeColor.YELLOW).builtInRegistryHolder().key());
        this.tag(ItemTagsPM.CONCRETE).add(Items.CONCRETE.pick(DyeColor.BLACK).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.BLUE).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.BROWN).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.CYAN).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.GRAY).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.GREEN).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.LIGHT_BLUE).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.LIGHT_GRAY).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.LIME).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.MAGENTA).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.ORANGE).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.PINK).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.PURPLE).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.RED).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.WHITE).builtInRegistryHolder().key(), Items.CONCRETE.pick(DyeColor.YELLOW).builtInRegistryHolder().key());
        this.tag(ItemTagsPM.CORAL_BLOCKS).add(Items.BRAIN_CORAL_BLOCK.builtInRegistryHolder().key(), Items.BUBBLE_CORAL_BLOCK.builtInRegistryHolder().key(), Items.FIRE_CORAL_BLOCK.builtInRegistryHolder().key(), Items.HORN_CORAL_BLOCK.builtInRegistryHolder().key(), Items.TUBE_CORAL_BLOCK.builtInRegistryHolder().key());
        this.tag(ItemTagsPM.DEAD_CORAL_BLOCKS).add(Items.DEAD_BRAIN_CORAL_BLOCK.builtInRegistryHolder().key(), Items.DEAD_BUBBLE_CORAL_BLOCK.builtInRegistryHolder().key(), Items.DEAD_FIRE_CORAL_BLOCK.builtInRegistryHolder().key(), Items.DEAD_HORN_CORAL_BLOCK.builtInRegistryHolder().key(), Items.DEAD_TUBE_CORAL_BLOCK.builtInRegistryHolder().key());
        this.tag(ItemTagsPM.DEAD_CORAL_PLANTS).add(Items.DEAD_BRAIN_CORAL.builtInRegistryHolder().key(), Items.DEAD_BUBBLE_CORAL.builtInRegistryHolder().key(), Items.DEAD_FIRE_CORAL.builtInRegistryHolder().key(), Items.DEAD_HORN_CORAL.builtInRegistryHolder().key(), Items.DEAD_TUBE_CORAL.builtInRegistryHolder().key());
        this.tag(ItemTagsPM.DEAD_CORALS).addTag(ItemTagsPM.DEAD_CORAL_PLANTS).add(Items.DEAD_BRAIN_CORAL_FAN.builtInRegistryHolder().key(), Items.DEAD_BUBBLE_CORAL_FAN.builtInRegistryHolder().key(), Items.DEAD_FIRE_CORAL_FAN.builtInRegistryHolder().key(), Items.DEAD_HORN_CORAL_FAN.builtInRegistryHolder().key(), Items.DEAD_TUBE_CORAL_FAN.builtInRegistryHolder().key());
        this.tag(ItemTagsPM.DEEP_STONE).add(Items.DEEPSLATE.builtInRegistryHolder().key(), Items.POLISHED_DEEPSLATE.builtInRegistryHolder().key(), Items.INFESTED_DEEPSLATE.builtInRegistryHolder().key(), Items.TUFF.builtInRegistryHolder().key());
        this.tag(ItemTagsPM.ENCHANTING_TABLES).add(Items.ENCHANTING_TABLE.builtInRegistryHolder().key());
        TagAppender.<Item>forBuilder(this.getOrCreateRawBuilder(ItemTagsPM.ENCHANTING_TABLES)).addOptional(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("quark", "matrix_enchanter")));
        this.tag(ItemTagsPM.ESSENCES).addTag(ItemTagsPM.ESSENCES_DUSTS).addTag(ItemTagsPM.ESSENCES_SHARDS).addTag(ItemTagsPM.ESSENCES_CRYSTALS).addTag(ItemTagsPM.ESSENCES_CLUSTERS);
        this.tag(ItemTagsPM.HALLOWOOD_LOGS).add(ItemsPM.HALLOWOOD_LOG.getKey(), ItemsPM.STRIPPED_HALLOWOOD_LOG.getKey(), ItemsPM.HALLOWOOD_WOOD.getKey(), ItemsPM.STRIPPED_HALLOWOOD_WOOD.getKey());
        this.tag(ItemTagsPM.INFERNAL_SUPERCHARGE_FUEL).add(ItemsPM.IGNYX.getKey(), ItemsPM.IGNYX_BLOCK.getKey());
        this.tag(ItemTagsPM.MAGICKAL_CLOTH).add(ItemsPM.SPELLCLOTH.getKey(), ItemsPM.HEXWEAVE.getKey(), ItemsPM.SAINTSWOOL.getKey());
        this.tag(ItemTagsPM.MANA_ORBS).add(ItemsPM.MANA_ORB_APPRENTICE.getKey(), ItemsPM.MANA_ORB_ADEPT.getKey(), ItemsPM.MANA_ORB_WIZARD.getKey(), ItemsPM.MANA_ORB_ARCHMAGE.getKey());
        this.tag(ItemTagsPM.MOONWOOD_LOGS).add(ItemsPM.MOONWOOD_LOG.getKey(), ItemsPM.STRIPPED_MOONWOOD_LOG.getKey(), ItemsPM.MOONWOOD_WOOD.getKey(), ItemsPM.STRIPPED_MOONWOOD_WOOD.getKey());
        this.tag(ItemTagsPM.NO_REPAIR).add(ItemsPM.EARTHSHATTER_HAMMER.getKey());
        this.tag(ItemTagsPM.RITUAL_CANDLES).add(ItemsPM.RITUAL_CANDLE_BLACK.getKey(), ItemsPM.RITUAL_CANDLE_BLUE.getKey(), ItemsPM.RITUAL_CANDLE_BROWN.getKey(), ItemsPM.RITUAL_CANDLE_CYAN.getKey(), ItemsPM.RITUAL_CANDLE_GRAY.getKey(), ItemsPM.RITUAL_CANDLE_GREEN.getKey(), ItemsPM.RITUAL_CANDLE_LIGHT_BLUE.getKey(), ItemsPM.RITUAL_CANDLE_LIGHT_GRAY.getKey(), ItemsPM.RITUAL_CANDLE_LIME.getKey(), ItemsPM.RITUAL_CANDLE_MAGENTA.getKey(), ItemsPM.RITUAL_CANDLE_ORANGE.getKey(), ItemsPM.RITUAL_CANDLE_PINK.getKey(), ItemsPM.RITUAL_CANDLE_PURPLE.getKey(), ItemsPM.RITUAL_CANDLE_RED.getKey(), ItemsPM.RITUAL_CANDLE_WHITE.getKey(), ItemsPM.RITUAL_CANDLE_YELLOW.getKey());
        this.tag(ItemTagsPM.RUNE_BASES).add(Items.STONE_SLAB.builtInRegistryHolder().key());
        this.tag(ItemTagsPM.RUNE_ETCHINGS).addTag(CommonTags.Items.GEMS_LAPIS);
        this.tag(ItemTagsPM.RUNIC_TRIMMABLE_ARMOR).addTag(ItemTagsPM.ROBES);
        this.tag(ItemTagsPM.RUNIC_TRIM_MATERIALS).add(ItemsPM.RUNE_EARTH.getKey(), ItemsPM.RUNE_SEA.getKey(), ItemsPM.RUNE_SKY.getKey(), ItemsPM.RUNE_SUN.getKey(), ItemsPM.RUNE_MOON.getKey(), ItemsPM.RUNE_BLOOD.getKey(), ItemsPM.RUNE_INFERNAL.getKey(), ItemsPM.RUNE_VOID.getKey(), ItemsPM.RUNE_HALLOWED.getKey());
        this.tag(ItemTagsPM.SHULKER_BOXES).addTag(ItemTagsPM.COLORED_SHULKER_BOXES).add(Items.SHULKER_BOX.builtInRegistryHolder().key());
        this.tag(ItemTagsPM.SKYGLASS).add(ItemsPM.SKYGLASS.getKey()).addTag(ItemTagsPM.STAINED_SKYGLASS);
        this.tag(ItemTagsPM.SKYGLASS_PANES).add(ItemsPM.SKYGLASS_PANE.getKey()).addTag(ItemTagsPM.STAINED_SKYGLASS_PANES);
        this.tag(ItemTagsPM.SPELLTOMES).add(ItemsPM.SPELLTOME_APPRENTICE.getKey(), ItemsPM.SPELLTOME_ADEPT.getKey(), ItemsPM.SPELLTOME_WIZARD.getKey(), ItemsPM.SPELLTOME_ARCHMAGE.getKey());
        this.tag(ItemTagsPM.STAINED_SKYGLASS).add(ItemsPM.STAINED_SKYGLASS_BLACK.getKey(), ItemsPM.STAINED_SKYGLASS_BLUE.getKey(), ItemsPM.STAINED_SKYGLASS_BROWN.getKey(), ItemsPM.STAINED_SKYGLASS_CYAN.getKey(), ItemsPM.STAINED_SKYGLASS_GRAY.getKey(), ItemsPM.STAINED_SKYGLASS_GREEN.getKey(), ItemsPM.STAINED_SKYGLASS_LIGHT_BLUE.getKey(), ItemsPM.STAINED_SKYGLASS_LIGHT_GRAY.getKey(), ItemsPM.STAINED_SKYGLASS_LIME.getKey(), ItemsPM.STAINED_SKYGLASS_MAGENTA.getKey(), ItemsPM.STAINED_SKYGLASS_ORANGE.getKey(), ItemsPM.STAINED_SKYGLASS_PINK.getKey(), ItemsPM.STAINED_SKYGLASS_PURPLE.getKey(), ItemsPM.STAINED_SKYGLASS_RED.getKey(), ItemsPM.STAINED_SKYGLASS_WHITE.getKey(), ItemsPM.STAINED_SKYGLASS_YELLOW.getKey());
        this.tag(ItemTagsPM.STAINED_SKYGLASS_PANES).add(ItemsPM.STAINED_SKYGLASS_PANE_BLACK.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_BLUE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_BROWN.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_CYAN.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_GRAY.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_GREEN.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_LIGHT_BLUE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_LIGHT_GRAY.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_LIME.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_MAGENTA.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_ORANGE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_PINK.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_PURPLE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_RED.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_WHITE.getKey(), ItemsPM.STAINED_SKYGLASS_PANE_YELLOW.getKey());
        this.tag(ItemTagsPM.STATIC_BOOKS).add(ItemsPM.STATIC_BOOK.getKey(), ItemsPM.STATIC_BOOK_UNCOMMON.getKey(), ItemsPM.STATIC_BOOK_RARE.getKey(), ItemsPM.STATIC_TABLET.getKey());
        this.tag(ItemTagsPM.SUNWOOD_LOGS).add(ItemsPM.SUNWOOD_LOG.getKey(), ItemsPM.STRIPPED_SUNWOOD_LOG.getKey(), ItemsPM.SUNWOOD_WOOD.getKey(), ItemsPM.STRIPPED_SUNWOOD_WOOD.getKey());
        this.tag(ItemTagsPM.SURFACE_STONE).add(Items.ANDESITE.builtInRegistryHolder().key(), Items.DIORITE.builtInRegistryHolder().key(), Items.GRANITE.builtInRegistryHolder().key(), Items.INFESTED_STONE.builtInRegistryHolder().key(), Items.STONE.builtInRegistryHolder().key(), Items.POLISHED_ANDESITE.builtInRegistryHolder().key(), Items.POLISHED_DIORITE.builtInRegistryHolder().key(), Items.POLISHED_GRANITE.builtInRegistryHolder().key());
        this.tag(ItemTagsPM.TREEFOLK_LOVED).add(Items.BONE_MEAL.builtInRegistryHolder().key());
        this.tag(ItemTagsPM.WRITING_IMPLEMENTS).add(ItemsPM.ENCHANTED_INK_AND_QUILL.getKey(), ItemsPM.SEASCRIBE_PEN.getKey());

        this.tag(ItemTagsPM.CASTER_CORES).addTag(ItemTagsPM.CASTER_CORES_WAND).addTag(ItemTagsPM.CASTER_CORES_STAFF);
        this.tag(ItemTagsPM.CASTER_CORES_WAND).add(ItemsPM.HEARTWOOD_WAND_CORE_ITEM.getKey(), ItemsPM.OBSIDIAN_WAND_CORE_ITEM.getKey(), ItemsPM.CORAL_WAND_CORE_ITEM.getKey(), ItemsPM.BAMBOO_WAND_CORE_ITEM.getKey(), ItemsPM.SUNWOOD_WAND_CORE_ITEM.getKey(), ItemsPM.MOONWOOD_WAND_CORE_ITEM.getKey(), ItemsPM.BONE_WAND_CORE_ITEM.getKey(), ItemsPM.BLAZE_ROD_WAND_CORE_ITEM.getKey(), ItemsPM.PURPUR_WAND_CORE_ITEM.getKey(), ItemsPM.PRIMAL_WAND_CORE_ITEM.getKey(), ItemsPM.DARK_PRIMAL_WAND_CORE_ITEM.getKey(), ItemsPM.PURE_PRIMAL_WAND_CORE_ITEM.getKey());
        this.tag(ItemTagsPM.CASTER_CORES_STAFF).add(ItemsPM.HEARTWOOD_STAFF_CORE_ITEM.getKey(), ItemsPM.OBSIDIAN_STAFF_CORE_ITEM.getKey(), ItemsPM.CORAL_STAFF_CORE_ITEM.getKey(), ItemsPM.BAMBOO_STAFF_CORE_ITEM.getKey(), ItemsPM.SUNWOOD_STAFF_CORE_ITEM.getKey(), ItemsPM.MOONWOOD_STAFF_CORE_ITEM.getKey(), ItemsPM.BONE_STAFF_CORE_ITEM.getKey(), ItemsPM.BLAZE_ROD_STAFF_CORE_ITEM.getKey(), ItemsPM.PURPUR_STAFF_CORE_ITEM.getKey(), ItemsPM.PRIMAL_STAFF_CORE_ITEM.getKey(), ItemsPM.DARK_PRIMAL_STAFF_CORE_ITEM.getKey(), ItemsPM.PURE_PRIMAL_STAFF_CORE_ITEM.getKey());
        this.tag(ItemTagsPM.CASTER_CAPS).add(ItemsPM.IRON_WAND_CAP_ITEM.getKey(), ItemsPM.GOLD_WAND_CAP_ITEM.getKey(), ItemsPM.PRIMALITE_WAND_CAP_ITEM.getKey(), ItemsPM.HEXIUM_WAND_CAP_ITEM.getKey(), ItemsPM.HALLOWSTEEL_WAND_CAP_ITEM.getKey());
        this.tag(ItemTagsPM.CASTER_GEMS).add(ItemsPM.APPRENTICE_WAND_GEM_ITEM.getKey(), ItemsPM.ADEPT_WAND_GEM_ITEM.getKey(), ItemsPM.WIZARD_WAND_GEM_ITEM.getKey(), ItemsPM.ARCHMAGE_WAND_GEM_ITEM.getKey(), ItemsPM.CREATIVE_WAND_GEM_ITEM.getKey());

        // FIXME Use the WARDABLE_ARMOR tag as the source of truth if/when the RegisterItemDecorationsEvent is made to fire *after* tag data loads
        var wardableArmorTag = this.tag(ItemTagsPM.WARDABLE_ARMOR);
        WardingModuleItem.getApplicableItems().forEach(itemSupplier -> wardableArmorTag.add(itemSupplier.get().builtInRegistryHolder().key()));
        
        this.tag(ItemTagsPM.FOOD_BAKED_POTATO).add(Items.BAKED_POTATO.builtInRegistryHolder().key(), ItemsPM.SALTED_BAKED_POTATO.getKey());
        this.tag(ItemTagsPM.FOOD_COOKED_BEEF).add(Items.COOKED_BEEF.builtInRegistryHolder().key(), ItemsPM.SALTED_COOKED_BEEF.getKey());
        
        this.tag(ItemTagsPM.ROBES).addTag(ItemTagsPM.ROBES_HELMETS).addTag(ItemTagsPM.ROBES_CHESTPLATES).addTag(ItemTagsPM.ROBES_LEGGINGS).addTag(ItemTagsPM.ROBES_BOOTS);
        this.tag(ItemTagsPM.ROBES_HELMETS).add(ItemsPM.IMBUED_WOOL_HEAD.getKey(), ItemsPM.SPELLCLOTH_HEAD.getKey(), ItemsPM.HEXWEAVE_HEAD.getKey(), ItemsPM.SAINTSWOOL_HEAD.getKey());
        this.tag(ItemTagsPM.ROBES_CHESTPLATES).add(ItemsPM.IMBUED_WOOL_CHEST.getKey(), ItemsPM.SPELLCLOTH_CHEST.getKey(), ItemsPM.HEXWEAVE_CHEST.getKey(), ItemsPM.SAINTSWOOL_CHEST.getKey());
        this.tag(ItemTagsPM.ROBES_LEGGINGS).add(ItemsPM.IMBUED_WOOL_LEGS.getKey(), ItemsPM.SPELLCLOTH_LEGS.getKey(), ItemsPM.HEXWEAVE_LEGS.getKey(), ItemsPM.SAINTSWOOL_LEGS.getKey());
        this.tag(ItemTagsPM.ROBES_BOOTS).add(ItemsPM.IMBUED_WOOL_FEET.getKey(), ItemsPM.SPELLCLOTH_FEET.getKey(), ItemsPM.HEXWEAVE_FEET.getKey(), ItemsPM.SAINTSWOOL_FEET.getKey());
        
        this.tag(ItemTagsPM.ESSENCES_DUSTS).addTag(ItemTagsPM.ESSENCES_TERRESTRIAL_DUSTS).addTag(ItemTagsPM.ESSENCES_FORBIDDEN_DUSTS).add(ItemsPM.ESSENCE_DUST_HALLOWED.getKey());
        this.tag(ItemTagsPM.ESSENCES_TERRESTRIAL_DUSTS).add(ItemsPM.ESSENCE_DUST_EARTH.getKey(), ItemsPM.ESSENCE_DUST_SEA.getKey(), ItemsPM.ESSENCE_DUST_SKY.getKey(), ItemsPM.ESSENCE_DUST_SUN.getKey(), ItemsPM.ESSENCE_DUST_MOON.getKey());
        this.tag(ItemTagsPM.ESSENCES_FORBIDDEN_DUSTS).add(ItemsPM.ESSENCE_DUST_BLOOD.getKey(), ItemsPM.ESSENCE_DUST_INFERNAL.getKey(), ItemsPM.ESSENCE_DUST_VOID.getKey());
        this.tag(ItemTagsPM.ESSENCES_SHARDS).addTag(ItemTagsPM.ESSENCES_TERRESTRIAL_SHARDS).addTag(ItemTagsPM.ESSENCES_FORBIDDEN_SHARDS).add(ItemsPM.ESSENCE_SHARD_HALLOWED.getKey());
        this.tag(ItemTagsPM.ESSENCES_TERRESTRIAL_SHARDS).add(ItemsPM.ESSENCE_SHARD_EARTH.getKey(), ItemsPM.ESSENCE_SHARD_SEA.getKey(), ItemsPM.ESSENCE_SHARD_SKY.getKey(), ItemsPM.ESSENCE_SHARD_SUN.getKey(), ItemsPM.ESSENCE_SHARD_MOON.getKey());
        this.tag(ItemTagsPM.ESSENCES_FORBIDDEN_SHARDS).add(ItemsPM.ESSENCE_SHARD_BLOOD.getKey(), ItemsPM.ESSENCE_SHARD_INFERNAL.getKey(), ItemsPM.ESSENCE_SHARD_VOID.getKey());
        this.tag(ItemTagsPM.ESSENCES_CRYSTALS).addTag(ItemTagsPM.ESSENCES_TERRESTRIAL_CRYSTALS).addTag(ItemTagsPM.ESSENCES_FORBIDDEN_CRYSTALS).add(ItemsPM.ESSENCE_CRYSTAL_HALLOWED.getKey());
        this.tag(ItemTagsPM.ESSENCES_TERRESTRIAL_CRYSTALS).add(ItemsPM.ESSENCE_CRYSTAL_EARTH.getKey(), ItemsPM.ESSENCE_CRYSTAL_SEA.getKey(), ItemsPM.ESSENCE_CRYSTAL_SKY.getKey(), ItemsPM.ESSENCE_CRYSTAL_SUN.getKey(), ItemsPM.ESSENCE_CRYSTAL_MOON.getKey());
        this.tag(ItemTagsPM.ESSENCES_FORBIDDEN_CRYSTALS).add(ItemsPM.ESSENCE_CRYSTAL_BLOOD.getKey(), ItemsPM.ESSENCE_CRYSTAL_INFERNAL.getKey(), ItemsPM.ESSENCE_CRYSTAL_VOID.getKey());
        this.tag(ItemTagsPM.ESSENCES_CLUSTERS).addTag(ItemTagsPM.ESSENCES_TERRESTRIAL_CLUSTERS).addTag(ItemTagsPM.ESSENCES_FORBIDDEN_CLUSTERS).add(ItemsPM.ESSENCE_CLUSTER_HALLOWED.getKey());
        this.tag(ItemTagsPM.ESSENCES_TERRESTRIAL_CLUSTERS).add(ItemsPM.ESSENCE_CLUSTER_EARTH.getKey(), ItemsPM.ESSENCE_CLUSTER_SEA.getKey(), ItemsPM.ESSENCE_CLUSTER_SKY.getKey(), ItemsPM.ESSENCE_CLUSTER_SUN.getKey(), ItemsPM.ESSENCE_CLUSTER_MOON.getKey());
        this.tag(ItemTagsPM.ESSENCES_FORBIDDEN_CLUSTERS).add(ItemsPM.ESSENCE_CLUSTER_BLOOD.getKey(), ItemsPM.ESSENCE_CLUSTER_INFERNAL.getKey(), ItemsPM.ESSENCE_CLUSTER_VOID.getKey());

        this.tag(ItemTagsPM.INGOTS_HALLOWSTEEL).add(ItemsPM.HALLOWSTEEL_INGOT.getKey());
        this.tag(ItemTagsPM.INGOTS_HEXIUM).add(ItemsPM.HEXIUM_INGOT.getKey());
        this.tag(ItemTagsPM.INGOTS_PRIMALITE).add(ItemsPM.PRIMALITE_INGOT.getKey());
        this.tag(ItemTagsPM.NUGGETS_HALLOWSTEEL).add(ItemsPM.HALLOWSTEEL_NUGGET.getKey());
        this.tag(ItemTagsPM.NUGGETS_HEXIUM).add(ItemsPM.HEXIUM_NUGGET.getKey());
        this.tag(ItemTagsPM.NUGGETS_PRIMALITE).add(ItemsPM.PRIMALITE_NUGGET.getKey());
        this.tag(ItemTagsPM.STORAGE_BLOCKS_HALLOWSTEEL).add(ItemsPM.HALLOWSTEEL_BLOCK.getKey());
        this.tag(ItemTagsPM.STORAGE_BLOCKS_HEXIUM).add(ItemsPM.HEXIUM_BLOCK.getKey());
        this.tag(ItemTagsPM.STORAGE_BLOCKS_PRIMALITE).add(ItemsPM.PRIMALITE_BLOCK.getKey());

        this.tag(ItemTagsPM.SPELLCLOTH).add(ItemsPM.SPELLCLOTH.getKey());
        this.tag(ItemTagsPM.HEXWEAVE).add(ItemsPM.HEXWEAVE.getKey());
        this.tag(ItemTagsPM.SAINTSWOOL).add(ItemsPM.SAINTSWOOL.getKey());

        this.tag(ItemTagsPM.MELEE_ENCHANTABLE).addTag(ItemTags.WEAPON_ENCHANTABLE).addTag(ItemTags.TRIDENT_ENCHANTABLE).addTag(ItemTagsPM.STAFF_ENCHANTABLE);
        this.tag(ItemTagsPM.ARCHERY_ENCHANTABLE).addTag(ItemTags.BOW_ENCHANTABLE).addTag(ItemTags.CROSSBOW_ENCHANTABLE);
        this.tag(ItemTagsPM.SHIELD_ENCHANTABLE).addTag(CommonTags.Items.TOOLS_SHIELD);
        this.tag(ItemTagsPM.STAFF_ENCHANTABLE).add(ItemsPM.MODULAR_STAFF.getKey());
        this.tag(ItemTagsPM.WAND_ENCHANTABLE).addTag(ItemTagsPM.STAFF_ENCHANTABLE).add(ItemsPM.MUNDANE_WAND.getKey(), ItemsPM.MODULAR_WAND.getKey());
        this.tag(ItemTagsPM.HOE_ENCHANTABLE).addTag(ItemTags.HOES);
        this.tag(ItemTagsPM.BOUNTY_ENCHANTABLE).addTag(ItemTags.FISHING_ENCHANTABLE).addTag(ItemTagsPM.HOE_ENCHANTABLE);
        this.tag(ItemTagsPM.RENDING_ENCHANTABLE).addTag(ItemTags.SHARP_WEAPON_ENCHANTABLE).addTag(ItemTags.TRIDENT_ENCHANTABLE);
        this.tag(ItemTagsPM.ESSENCE_THIEF_ENCHANTABLE).addTag(ItemTags.WEAPON_ENCHANTABLE).addTag(ItemTags.TRIDENT_ENCHANTABLE).addTag(ItemTagsPM.WAND_ENCHANTABLE);
        this.tag(ItemTagsPM.MANA_EFFICIENCY_ENCHANTABLE).addTag(ItemTagsPM.WAND_ENCHANTABLE).addTag(ItemTagsPM.SPELLTOMES).addTag(ItemTagsPM.MANA_ORBS).addTag(ItemTagsPM.ROBES);
        this.tag(ItemTagsPM.SPELL_POWER_ENCHANTABLE).addTag(ItemTagsPM.WAND_ENCHANTABLE).addTag(ItemTagsPM.SPELLTOMES);
        this.tag(ItemTagsPM.PONDERING_ENCHANTABLE).addTag(ItemTagsPM.MANA_ORBS);
    }
}
