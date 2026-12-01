package com.verdantartifice.primalmagick.datagen.tags;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.spells.SpellPropertiesPM;
import com.verdantartifice.primalmagick.common.spells.SpellProperty;
import com.verdantartifice.primalmagick.common.tags.SpellPropertyTagsPM;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class SpellPropertyTagsProviderPMNeoforge extends TagsProvider<SpellProperty> {
    public SpellPropertyTagsProviderPMNeoforge(PackOutput output, CompletableFuture<Provider> future) {
        super(output, RegistryKeysPM.SPELL_PROPERTIES, future, Constants.MOD_ID);
    }

    @Override
    @NotNull
    public String getName() {
        return "Primal Magick Spell Property Tags";
    }

    @Override
    protected void addTags(@NotNull HolderLookup.Provider pProvider) {
        this.tag(SpellPropertyTagsPM.AMPLIFIABLE).add(SpellPropertiesPM.POWER.getKey(), SpellPropertiesPM.DURATION.getKey(), SpellPropertiesPM.BURST_POWER.getKey(), SpellPropertiesPM.NON_ZERO_DURATION.getKey());
    }
}
