package com.verdantartifice.primalmagick.common.blocks.trees;

import com.verdantartifice.primalmagick.common.worldgen.features.ConfiguredFeaturesPM;
import net.minecraft.world.level.block.grower.TreeGrower;

import net.minecraft.util.random.WeightedList;

public class TreeGrowersPM {
    public static final TreeGrower SUNWOOD = new TreeGrower("primalmagick:sunwood", WeightedList.of(ConfiguredFeaturesPM.TREE_SUNWOOD_FULL), WeightedList.of(), WeightedList.of(), ConfiguredFeaturesPM.TREE_SUNWOOD_FULL);
    public static final TreeGrower MOONWOOD = new TreeGrower("primalmagick:moonwood", WeightedList.of(ConfiguredFeaturesPM.TREE_MOONWOOD_FULL), WeightedList.of(), WeightedList.of(), ConfiguredFeaturesPM.TREE_MOONWOOD_FULL);
    public static final TreeGrower HALLOWOOD = new TreeGrower("primalmagick:hallowood", WeightedList.of(ConfiguredFeaturesPM.TREE_HALLOWOOD), WeightedList.of(), WeightedList.of(), ConfiguredFeaturesPM.TREE_HALLOWOOD);
}
