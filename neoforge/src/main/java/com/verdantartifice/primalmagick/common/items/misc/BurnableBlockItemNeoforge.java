package com.verdantartifice.primalmagick.common.items.misc;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

public class BurnableBlockItemNeoforge extends BurnableBlockItem {
    public BurnableBlockItemNeoforge(Block blockIn, int burnTicks, Properties builder) {
        super(blockIn, burnTicks, builder.component(DataComponents.COOKING_FUEL, new CookingFuel(new ResolvableInt.Constant(burnTicks), new ResolvableFloat.Constant(1.0F))));
    }
}
