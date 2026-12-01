package com.verdantartifice.primalmagick.common.advancements.criterion;

import net.minecraft.world.phys.Vec3;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.LocationPredicate;
import net.minecraft.advancements.triggers.SimpleCriterionTrigger;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.Validatable;
import net.minecraft.world.level.storage.loot.ValidationContextSource;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Advancement criterion that is triggered when the player scans a given world location with a
 * device such as the arcanometer.
 * 
 * @author Daedalus4096
 */
public class ScanLocationTrigger extends SimpleCriterionTrigger<ScanLocationTrigger.TriggerInstance> {
    @NotNull
    public Codec<ScanLocationTrigger.TriggerInstance> codec() {
        return ScanLocationTrigger.TriggerInstance.CODEC;
    }
    
    public void trigger(ServerPlayer pPlayer, BlockPos pPos, ItemStack pStack) {
        ServerLevel serverLevel = pPlayer.level();
        BlockState blockState = serverLevel.getBlockState(pPos);
        LootParams lootParams = (new LootParams.Builder(serverLevel)).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pPos)).withParameter(LootContextParams.THIS_ENTITY, pPlayer).withParameter(LootContextParams.BLOCK_STATE, blockState).withParameter(LootContextParams.TOOL, pStack).create(LootContextParamSets.ADVANCEMENT_LOCATION);
        LootContext lootContext = (new LootContext.Builder(lootParams)).create(Optional.empty());
        this.trigger(pPlayer, triggerInstance -> triggerInstance.matches(lootContext));
    }
    
    public record TriggerInstance(Optional<Holder<LootItemCondition>> player, Optional<Holder<LootItemCondition>> location) implements SimpleCriterionTrigger.SimpleInstance {
        public static final Codec<ScanLocationTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                LootItemCondition.CODEC.optionalFieldOf("player").forGetter(TriggerInstance::player),
                LootItemCondition.CODEC.optionalFieldOf("location").forGetter(TriggerInstance::location)
            ).apply(instance, TriggerInstance::new));

        private static ScanLocationTrigger.TriggerInstance itemUsedOnLocation(LocationPredicate.Builder pLocation, ItemPredicate.Builder pTool) {
            Holder<LootItemCondition> predicate = Holder.direct(AllOfCondition.allOf(LocationCheck.checkLocation(pLocation), MatchTool.toolMatches(pTool)).build());
            return new ScanLocationTrigger.TriggerInstance(Optional.empty(), Optional.of(predicate));
        }

        public static Criterion<ScanLocationTrigger.TriggerInstance> itemUsedOnBlock(LocationPredicate.Builder pLocation, ItemPredicate.Builder pTool) {
            return CriteriaTriggersPM.SCAN_LOCATION.get().createCriterion(itemUsedOnLocation(pLocation, pTool));
        }

        public boolean matches(LootContext pContext) {
            return this.location.isEmpty() || this.location.get().value().test(pContext);
        }

        public void validate(@NotNull ValidationContextSource contextSource) {
            SimpleCriterionTrigger.SimpleInstance.super.validate(contextSource);
            Validatable.validateHolder(contextSource.context(LootContextParamSets.ADVANCEMENT_LOCATION), "location", this.location);
        }

        @NotNull
        public Optional<Holder<LootItemCondition>> player() {
            return this.player;
        }
    }
}
