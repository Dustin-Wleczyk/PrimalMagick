package com.verdantartifice.primalmagick.datagen.tags;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.crafting.RecipeSerializersPM;
import com.verdantartifice.primalmagick.common.tags.RecipeSerializerTagsExt;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Data provider for all the mod's recipe serializer tags, both original tags and modifications to other mod tags.
 * 
 * @author Daedalus4096
 */
public class RecipeSerializerTagsProviderPMNeoforge extends TagsProvider<RecipeSerializer<?>> {
    public RecipeSerializerTagsProviderPMNeoforge(PackOutput output, CompletableFuture<Provider> future) {
        super(output, Registries.RECIPE_SERIALIZER, future, Constants.MOD_ID);
    }

    @Override
    protected void addTags(@NotNull HolderLookup.Provider pProvider) {
        this.tag(RecipeSerializerTagsExt.CREATE_AUTOMATION_IGNORE)
                .addOptional(RecipeSerializersPM.SHAPED_ARCANE.getKey())
                .addOptional(RecipeSerializersPM.SHAPELESS_ARCANE.getKey())
                .addOptional(RecipeSerializersPM.SHAPELESS_ARCANE_TAG.getKey())
                .addOptional(RecipeSerializersPM.RITUAL.getKey())
                .addOptional(RecipeSerializersPM.RUNECARVING.getKey())
                .addOptional(RecipeSerializersPM.CONCOCTING.getKey())
                .addOptional(RecipeSerializersPM.DISSOLUTION.getKey())
                .addOptional(RecipeSerializersPM.DISSOLUTION_TAG.getKey());
    }
}
