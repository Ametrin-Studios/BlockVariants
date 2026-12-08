package com.ametrin.block_variants.registry;

import com.ametrinstudios.ametrin.data.DataProviderExtensions;
import com.google.common.collect.Maps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ColorCollection;

import java.util.Comparator;
import java.util.Map;

public final class BVBlockFamilies {
    public static final Map<Block, BlockFamily> MAP = Maps.newTreeMap(Comparator.comparing(DataProviderExtensions::getBlockKey));

    public static final BlockFamily TERRACOTTA = familyBuilder(Blocks.TERRACOTTA)
            .stairs(BVColoredBlocks.TERRACOTTA_STAIRS.get())
            .slab(BVColoredBlocks.TERRACOTTA_SLAB.get())
            .wall(BVColoredBlocks.TERRACOTTA_WALL.get())
            .generateStonecutterRecipe()
            .getFamily();

    public static final ColorCollection<BlockFamily> DYED_TERRACOTTA = ColorCollection.VALUES
            .map(
                    color -> familyBuilder(Blocks.DYED_TERRACOTTA.pick(color))
                            .stairs(BVColoredBlocks.DYED_TERRACOTTA_STAIRS.pick(color).get())
                            .slab(BVColoredBlocks.DYED_TERRACOTTA_SLAB.pick(color).get())
                            .wall(BVColoredBlocks.DYED_TERRACOTTA_WALL.pick(color).get())
                            .generateStonecutterRecipe()
                            .getFamily()
            );

    public static final ColorCollection<BlockFamily> GLAZED_TERRACOTTA = ColorCollection.VALUES
            .map(
                    color -> familyBuilder(Blocks.GLAZED_TERRACOTTA.pick(color))
                            .stairs(BVColoredBlocks.GLAZED_TERRACOTTA_STAIRS.pick(color).get())
                            .slab(BVColoredBlocks.GLAZED_TERRACOTTA_SLAB.pick(color).get())
                            .wall(BVColoredBlocks.GLAZED_TERRACOTTA_WALL.pick(color).get())
                            .generateStonecutterRecipe()
                            .getFamily()
            );


    private static BlockFamily logFamily(BlockFamily.Builder builder) {
        var family = builder.getFamily();
        validateLogFamily(family);
        return family;
    }

    private static BlockFamily woodFamily(BlockFamily.Builder builder) {
        var family = builder.getFamily();
        validateWoodFamily(family);
        return family;
    }

    private static BlockFamily.Builder familyBuilder(Block base) {
        var builder = new BlockFamily.Builder(base);
        var blockFamily = MAP.put(base, builder.getFamily());
        if (blockFamily != null) {
            throw new IllegalStateException("Duplicate family definition for " + BuiltInRegistries.BLOCK.getKey(base));
        } else {
            return builder;
        }
    }

    public static void validateLogFamily(BlockFamily family) {
        var variants = family.getVariants();
        if (!variants.containsKey(BlockFamily.Variant.STAIRS)) {
            throw new UnsupportedOperationException("missing stairs");
        }
        if (!variants.containsKey(BlockFamily.Variant.SLAB)) {
            throw new UnsupportedOperationException("missing slab");
        }
    }

    public static void validateWoodFamily(BlockFamily family) {
        var variants = family.getVariants();
        if (!variants.containsKey(BlockFamily.Variant.STAIRS)) {
            throw new UnsupportedOperationException("missing stairs");
        }
        if (!variants.containsKey(BlockFamily.Variant.SLAB)) {
            throw new UnsupportedOperationException("missing slab");
        }
        if (!variants.containsKey(BlockFamily.Variant.WALL)) {
            throw new UnsupportedOperationException("missing wall");
        }
        if (!variants.containsKey(BlockFamily.Variant.FENCE)) {
            throw new UnsupportedOperationException("missing fence");
        }
        if (!variants.containsKey(BlockFamily.Variant.FENCE_GATE)) {
            throw new UnsupportedOperationException("missing fence gate");
        }
    }
}
