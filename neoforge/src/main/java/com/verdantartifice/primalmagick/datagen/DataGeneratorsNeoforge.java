package com.verdantartifice.primalmagick.datagen;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.datagen.affinities.AffinityProvider;
import com.verdantartifice.primalmagick.datagen.atlas.SpriteSourceProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.books.StyleGuideProvider;
import com.verdantartifice.primalmagick.datagen.lang.LanguageProviderEnUs;
import com.verdantartifice.primalmagick.datagen.linguistics.GridDefinitionProvider;
import com.verdantartifice.primalmagick.datagen.loot_modifiers.LootModifierProviderNeoforge;
import com.verdantartifice.primalmagick.datagen.models.EquipmentAssetProviderPM;
import com.verdantartifice.primalmagick.datagen.models.ModelProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.sounds.SoundDefinitionsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.BiomeTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.BlockTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.EnchantmentTagsProviderPM;
import com.verdantartifice.primalmagick.datagen.tags.EnchantmentTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.EntityTypeTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.ItemTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.MobEffectTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.RecipeSerializerTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.SpellPropertyTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.VillagerTradesTagsProviderPM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import com.verdantartifice.primalmagick.datagen.tags.BookLanguageTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.DamageTypeTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.ResearchEntryTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.StructureTagsProviderPMNeoforge;

import java.util.concurrent.CompletableFuture;

/**
 * Handlers for events related to data file generation.
 * 
 * @author Daedalus4096
 */
@EventBusSubscriber(modid = Constants.MOD_ID)
public class DataGeneratorsNeoforge {
    @SubscribeEvent
    public static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
        RegistryDataGeneratorNeoforge.gather(event);
    }

    @SubscribeEvent
    public static void onGatherClientData(GatherDataEvent.Client event) {
        // Add all the mod's client data providers to the generator for processing
        DataGenerator generator = event.getGenerator();
        CompletableFuture<HolderLookup.Provider> registryLookupFuture = event.getWorldLookupProvider();
        event.addProvider(new SpriteSourceProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new SoundDefinitionsProviderPMNeoforge(generator.getPackOutput()));
        event.addProvider(new StyleGuideProvider(generator.getPackOutput()));
        event.addProvider(new ModelProviderPMNeoforge(generator.getPackOutput(), Constants.MOD_ID));
        event.addProvider(new EquipmentAssetProviderPM(generator.getPackOutput()));
        event.addProvider(new LanguageProviderEnUs(generator.getPackOutput(), registryLookupFuture));

        // Add all the mod's server data providers to the generator for processing
        event.addProvider(new BlockTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new ItemTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new EntityTypeTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new BiomeTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new SpellPropertyTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new RecipeSerializerTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new MobEffectTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new EnchantmentTagsProviderPM(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new VillagerTradesTagsProviderPM(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new EnchantmentTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new AffinityProvider(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new LootModifierProviderNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new GridDefinitionProvider(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new DamageTypeTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new StructureTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new BookLanguageTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
        event.addProvider(new ResearchEntryTagsProviderPMNeoforge(generator.getPackOutput(), registryLookupFuture));
    }
}
