package com.verdantartifice.primalmagick.datagen.tags;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.entities.EntityTypesPM;
import com.verdantartifice.primalmagick.common.tags.CommonTags;
import com.verdantartifice.primalmagick.common.tags.EntityTypeTagsPM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityTypes;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Data provider for all the mod's entity type tags, both original tags and modifications to vanilla tags.
 * 
 * @author Daedalus4096
 */
public class EntityTypeTagsProviderPMNeoforge extends EntityTypeTagsProvider {
    public EntityTypeTagsProviderPMNeoforge(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider, Constants.MOD_ID);
    }

    @Override
    @NotNull
    public String getName() {
        return "Primal Magick Entity Type Tags";
    }

    @Override
    protected void addTags(@NotNull HolderLookup.Provider lookupProvider) {
        // Add entries to vanilla tags
        this.tag(EntityTypeTags.IMPACT_PROJECTILES).add(EntityTypesPM.MANA_ARROW.getKey(), EntityTypesPM.PRIMALITE_TRIDENT.getKey(), EntityTypesPM.HEXIUM_TRIDENT.getKey(),
                EntityTypesPM.HALLOWSTEEL_TRIDENT.getKey(), EntityTypesPM.FORBIDDEN_TRIDENT.getKey(), EntityTypesPM.APPLE.getKey());
        
        // Add entries to Forge tags
        this.tag(CommonTags.EntityTypes.BOSSES).add(EntityTypesPM.INNER_DEMON.getKey());
        
        // Create custom tags
        this.tag(EntityTypeTagsPM.ENCHANTED_GOLEMS).add(EntityTypesPM.PRIMALITE_GOLEM.getKey(), EntityTypesPM.HEXIUM_GOLEM.getKey(), EntityTypesPM.HALLOWSTEEL_GOLEM.getKey());
        this.tag(EntityTypeTagsPM.PIXIES).add(EntityTypesPM.BASIC_EARTH_PIXIE.getKey(), EntityTypesPM.GRAND_EARTH_PIXIE.getKey(), EntityTypesPM.MAJESTIC_EARTH_PIXIE.getKey(),
                EntityTypesPM.BASIC_SEA_PIXIE.getKey(), EntityTypesPM.GRAND_SEA_PIXIE.getKey(), EntityTypesPM.MAJESTIC_SEA_PIXIE.getKey(),
                EntityTypesPM.BASIC_SKY_PIXIE.getKey(), EntityTypesPM.GRAND_SKY_PIXIE.getKey(), EntityTypesPM.MAJESTIC_SKY_PIXIE.getKey(),
                EntityTypesPM.BASIC_SUN_PIXIE.getKey(), EntityTypesPM.GRAND_SUN_PIXIE.getKey(), EntityTypesPM.MAJESTIC_SUN_PIXIE.getKey(),
                EntityTypesPM.BASIC_MOON_PIXIE.getKey(), EntityTypesPM.GRAND_MOON_PIXIE.getKey(), EntityTypesPM.MAJESTIC_MOON_PIXIE.getKey(),
                EntityTypesPM.BASIC_BLOOD_PIXIE.getKey(), EntityTypesPM.GRAND_BLOOD_PIXIE.getKey(), EntityTypesPM.MAJESTIC_BLOOD_PIXIE.getKey(),
                EntityTypesPM.BASIC_INFERNAL_PIXIE.getKey(), EntityTypesPM.GRAND_INFERNAL_PIXIE.getKey(), EntityTypesPM.MAJESTIC_INFERNAL_PIXIE.getKey(),
                EntityTypesPM.BASIC_VOID_PIXIE.getKey(), EntityTypesPM.GRAND_VOID_PIXIE.getKey(), EntityTypesPM.MAJESTIC_VOID_PIXIE.getKey(),
                EntityTypesPM.BASIC_HALLOWED_PIXIE.getKey(), EntityTypesPM.GRAND_HALLOWED_PIXIE.getKey(), EntityTypesPM.MAJESTIC_HALLOWED_PIXIE.getKey(),
                EntityTypesPM.BASIC_GUARDIAN_PIXIE.getKey(), EntityTypesPM.GRAND_GUARDIAN_PIXIE.getKey(), EntityTypesPM.MAJESTIC_GUARDIAN_PIXIE.getKey());
        
        this.tag(EntityTypeTagsPM.BLOOD_ROSE_IMMUNE).add(EntityTypes.BEE.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.FLYING_CREATURES).addTag(EntityTypeTagsPM.PIXIES).add(EntityTypes.ALLAY.builtInRegistryHolder().key(), EntityTypes.BAT.builtInRegistryHolder().key(), EntityTypes.BEE.builtInRegistryHolder().key(), EntityTypes.BLAZE.builtInRegistryHolder().key(), EntityTypes.CHICKEN.builtInRegistryHolder().key(), EntityTypes.ENDER_DRAGON.builtInRegistryHolder().key(),
                EntityTypes.GHAST.builtInRegistryHolder().key(), EntityTypes.PARROT.builtInRegistryHolder().key(), EntityTypes.PHANTOM.builtInRegistryHolder().key(), EntityTypes.VEX.builtInRegistryHolder().key(), EntityTypes.WITHER.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.GOLEMS).addTag(EntityTypeTagsPM.ENCHANTED_GOLEMS).add(EntityTypes.IRON_GOLEM.builtInRegistryHolder().key(), EntityTypes.SNOW_GOLEM.builtInRegistryHolder().key());
        
        this.tag(EntityTypeTagsPM.POLYMORPH_ALLOW).add(EntityTypes.IRON_GOLEM.builtInRegistryHolder().key(), EntityTypes.SNOW_GOLEM.builtInRegistryHolder().key(), EntityTypes.VILLAGER.builtInRegistryHolder().key()).addTag(EntityTypeTagsPM.ENCHANTED_GOLEMS);
        this.tag(EntityTypeTagsPM.POLYMORPH_BAN).addTag(CommonTags.EntityTypes.BOSSES).add(EntityTypes.WARDEN.builtInRegistryHolder().key(), EntityTypes.WOLF.builtInRegistryHolder().key());
        
        this.tag(EntityTypeTagsPM.DROPS_BLOODY_FLESH).add(EntityTypes.EVOKER.builtInRegistryHolder().key(), EntityTypes.ILLUSIONER.builtInRegistryHolder().key(), EntityTypes.PILLAGER.builtInRegistryHolder().key(), EntityTypes.VILLAGER.builtInRegistryHolder().key(), EntityTypes.VINDICATOR.builtInRegistryHolder().key(),
                EntityTypes.WANDERING_TRADER.builtInRegistryHolder().key(), EntityTypes.WITCH.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.DROPS_BLOOD_NOTES_HIGH).add(EntityTypes.EVOKER.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.DROPS_BLOOD_NOTES_LOW).add(EntityTypes.ILLUSIONER.builtInRegistryHolder().key(), EntityTypes.WITCH.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.DROPS_RELIC_FRAGMENTS_HIGH).add(EntityTypes.EVOKER.builtInRegistryHolder().key(), EntityTypes.ILLUSIONER.builtInRegistryHolder().key(), EntityTypes.WITCH.builtInRegistryHolder().key(), EntityTypes.ELDER_GUARDIAN.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.DROPS_RELIC_FRAGMENTS_LOW).add(EntityTypes.CREEPER.builtInRegistryHolder().key(), EntityTypes.DROWNED.builtInRegistryHolder().key(), EntityTypes.ENDERMAN.builtInRegistryHolder().key(), EntityTypes.GHAST.builtInRegistryHolder().key(), EntityTypes.GUARDIAN.builtInRegistryHolder().key(), EntityTypes.HUSK.builtInRegistryHolder().key(),
                EntityTypes.PHANTOM.builtInRegistryHolder().key(), EntityTypes.PIGLIN.builtInRegistryHolder().key(), EntityTypes.PIGLIN_BRUTE.builtInRegistryHolder().key(), EntityTypes.PILLAGER.builtInRegistryHolder().key(), EntityTypes.SKELETON.builtInRegistryHolder().key(), EntityTypes.STRAY.builtInRegistryHolder().key(), EntityTypes.VINDICATOR.builtInRegistryHolder().key(), EntityTypes.WITHER_SKELETON.builtInRegistryHolder().key(),
                EntityTypes.ZOMBIE.builtInRegistryHolder().key(), EntityTypes.ZOMBIE_VILLAGER.builtInRegistryHolder().key(), EntityTypes.ZOMBIFIED_PIGLIN.builtInRegistryHolder().key(), EntityTypesPM.TREEFOLK.getKey());
        
        this.tag(EntityTypeTagsPM.GUILLOTINE_ZOMBIE_HEAD).add(EntityTypes.ZOMBIE.builtInRegistryHolder().key(), EntityTypes.DROWNED.builtInRegistryHolder().key(), EntityTypes.HUSK.builtInRegistryHolder().key(), EntityTypes.ZOMBIE_VILLAGER.builtInRegistryHolder().key(), EntityTypes.ZOMBIFIED_PIGLIN.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.GUILLOTINE_SKELETON_SKULL).add(EntityTypes.SKELETON.builtInRegistryHolder().key(), EntityTypes.STRAY.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.GUILLOTINE_CREEPER_HEAD).add(EntityTypes.CREEPER.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.GUILLOTINE_DRAGON_HEAD).add(EntityTypes.ENDER_DRAGON.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.GUILLOTINE_WITHER_SKELETON_SKULL).add(EntityTypes.WITHER_SKELETON.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.GUILLOTINE_PIGLIN_HEAD).add(EntityTypes.PIGLIN.builtInRegistryHolder().key(), EntityTypes.PIGLIN_BRUTE.builtInRegistryHolder().key());
        this.tag(EntityTypeTagsPM.GUILLOTINE_PLAYER_HEAD).add(EntityTypes.PLAYER.builtInRegistryHolder().key());
    }
}
