package com.verdantartifice.primalmagick.common.items.misc;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

public class IgnyxItemNeoforge extends IgnyxItem{
    public IgnyxItemNeoforge(Properties properties) {
        super(properties.component(DataComponents.COOKING_FUEL, new CookingFuel(new ResolvableInt.Constant(BURN_TICKS), new ResolvableFloat.Constant(1.0F))));
    }
}
