package com.verdantartifice.primalmagick.common.trading;

import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;


public class VillagerTradesPM {
    public static final ResourceKey<VillagerTrade> LIBRARIAN_1_MYSTICAL_RELIC_FRAGMENT_EMERALD = key("librarian/1/mystical_relic_fragment_emerald");
    public static final ResourceKey<VillagerTrade> LIBRARIAN_2_EMERALD_OBSERVATION_NOTES = key("librarian/2/emerald_observation_notes");
    public static final ResourceKey<VillagerTrade> LIBRARIAN_3_MYSTICAL_RELIC_EMERALD = key("librarian/3/mystical_relic_emerald");
    public static final ResourceKey<VillagerTrade> LIBRARIAN_4_EMERALD_THEORY_NOTES = key("librarian/4/emerald_theory_notes");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_OBSERVATION_NOTES = key("wandering_trader/emerald_observation_notes");
    public static final ResourceKey<VillagerTrade> WANDERING_TRADER_EMERALD_THEORY_NOTES = key("wandering_trader/emerald_theory_notes");
    public static final ResourceKey<VillagerTrade> FRIENDLY_WITCH_EMERALD_MYSTICAL_RELIC_FRAGMENT = key("friendly_witch/emerald_mystical_relic_fragment");
    public static final ResourceKey<VillagerTrade> FRIENDLY_WITCH_EMERALD_BLOOD_NOTES = key("friendly_witch/emerald_blood_notes");
    public static final ResourceKey<VillagerTrade> FRIENDLY_WITCH_EMERALD_SHEEP_TOME = key("friendly_witch/emerald_sheep_tome");

    public static void bootstrap(BootstrapContext<VillagerTrade> context) {
        register(context, LIBRARIAN_1_MYSTICAL_RELIC_FRAGMENT_EMERALD,
                VillagerTrade.builder(new TradeCost(ItemsPM.MYSTICAL_RELIC_FRAGMENT.get(), 3), new ItemStackTemplate(Items.EMERALD), 12, 2, 0.05F).build());
        register(context, LIBRARIAN_2_EMERALD_OBSERVATION_NOTES,
                VillagerTrade.builder(new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(ItemsPM.OBSERVATION_NOTES.get()), 12, 5, 0.05F).build());
        register(context, LIBRARIAN_3_MYSTICAL_RELIC_EMERALD,
                VillagerTrade.builder(new TradeCost(ItemsPM.MYSTICAL_RELIC.get(), 1), new ItemStackTemplate(Items.EMERALD, 5), 12, 20, 0.05F).build());
        register(context, LIBRARIAN_4_EMERALD_THEORY_NOTES,
                VillagerTrade.builder(new TradeCost(Items.EMERALD, 16), new ItemStackTemplate(ItemsPM.THEORY_NOTES.get()), 12, 15, 0.05F).build());
        register(context, WANDERING_TRADER_EMERALD_OBSERVATION_NOTES,
                VillagerTrade.builder(new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(ItemsPM.OBSERVATION_NOTES.get()), 12, 5, 0.05F).build());
        register(context, WANDERING_TRADER_EMERALD_THEORY_NOTES,
                VillagerTrade.builder(new TradeCost(Items.EMERALD, 16), new ItemStackTemplate(ItemsPM.THEORY_NOTES.get()), 12, 15, 0.05F).build());
        register(context, FRIENDLY_WITCH_EMERALD_MYSTICAL_RELIC_FRAGMENT,
                VillagerTrade.builder(new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(ItemsPM.MYSTICAL_RELIC_FRAGMENT.get()), 12, 5, 0.05F).build());
        register(context, FRIENDLY_WITCH_EMERALD_BLOOD_NOTES,
                VillagerTrade.builder(new TradeCost(Items.EMERALD, 4), new ItemStackTemplate(ItemsPM.BLOOD_NOTES.get()), 12, 5, 0.05F).build());
        register(context, FRIENDLY_WITCH_EMERALD_SHEEP_TOME,
                VillagerTrade.builder(new TradeCost(Items.EMERALD, 8), new ItemStackTemplate(ItemsPM.SHEEP_TOME.get()), 12, 5, 0.05F).build());
    }

    public static Holder.Reference<VillagerTrade> register(BootstrapContext<VillagerTrade> context, ResourceKey<VillagerTrade> resourceKey, VillagerTrade villagerTrade) {
        return context.register(resourceKey, villagerTrade);
    }

    private static ResourceKey<VillagerTrade> key(String name) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, ResourceUtils.loc(name));
    }
}
