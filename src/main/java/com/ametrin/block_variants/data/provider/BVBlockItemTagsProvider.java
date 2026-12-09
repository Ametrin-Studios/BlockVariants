package com.ametrin.block_variants.data.provider;

import com.ametrin.block_variants.BlockVariants;
import com.ametrin.block_variants.registry.*;
import com.ametrinstudios.ametrin.data.family.TagMaterial;
import com.ametrinstudios.ametrin.data.provider.ExtendedBlockItemTagsProvider;
import com.ametrinstudios.ametrin.registry.AmetrinTags;
import net.minecraft.data.BlockFamily;
import net.minecraft.references.BlockItemId;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.BlockItemTags;

import java.util.function.Function;

import static com.ametrinstudios.ametrin.data.DataProviderExtensions.getBlockItemId;

public class BVBlockItemTagsProvider extends ExtendedBlockItemTagsProvider {

    protected BVBlockItemTagsProvider(Function<BlockItemTagId, CombinedAppender> tagSupplier) {
        super(tagSupplier);
    }

    @Override
    protected void run() {
        runRules(BlockVariants.getAllBlocks());
        BVBlockFamilies.MAP.values().forEach(family -> this.tagBlockFamily(family, TagMaterial.GENERIC));
        tagEnabledBlockFamilies(BVBuildingBlocks.FAMILIES.values());

        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.SMOOTH_SANDSTONE_WALL), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.SMOOTH_RED_SANDSTONE_WALL), TagMaterial.GENERIC);

        tagVariant(BlockFamily.Variant.STAIRS, getBlockItemId(BVOtherBlocks.CUT_SANDSTONE_STAIRS), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.CUT_SANDSTONE_WALL), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.STAIRS, getBlockItemId(BVOtherBlocks.CUT_RED_SANDSTONE_STAIRS), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.CUT_RED_SANDSTONE_WALL), TagMaterial.GENERIC);

        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.POLISHED_ANDESITE_WALL), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.POLISHED_DIORITE_WALL), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.POLISHED_GRANITE_WALL), TagMaterial.GENERIC);

        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.STONE_WALL), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.STAIRS, getBlockItemId(BVOtherBlocks.SMOOTH_STONE_STAIRS), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.SMOOTH_STONE_WALL), TagMaterial.GENERIC);

        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.PRISMARINE_BRICK_WALL), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.DARK_PRISMARINE_WALL), TagMaterial.GENERIC);
        tagVariant(BlockFamily.Variant.WALL, getBlockItemId(BVOtherBlocks.PURPUR_WALL), TagMaterial.GENERIC);

        tagVariant(BlockFamily.Variant.FENCE_GATE, getBlockItemId(BVBuildingBlocks.NETHER_BRICK_FENCE_GATE), TagMaterial.NETHER_BRICKS);

        tag(BVTags.BlockItems.WOOL_WALLS).addAll(BVBlockItemIds.WOOL_WALL.asList());
        tagColorCollection(BVBlockItemIds.WOOL_WALL);
        tagColorCollection(BVBlockItemIds.CONCRETE_WALL);
        tagColorCollection(BVBlockItemIds.DYED_TERRACOTTA_STAIRS);
        tagColorCollection(BVBlockItemIds.DYED_TERRACOTTA_SLAB);
        tagColorCollection(BVBlockItemIds.DYED_TERRACOTTA_WALL);
        tagColorCollection(BVBlockItemIds.GLAZED_TERRACOTTA_STAIRS);
        tagColorCollection(BVBlockItemIds.GLAZED_TERRACOTTA_SLAB);
        tagColorCollection(BVBlockItemIds.GLAZED_TERRACOTTA_WALL);

        tag(BVTags.BlockItems.WOODEN_WALLS).addTag(AmetrinTags.BlockItems.WOODEN_WALLS);

        tag(BlockItemTags.WALLS)
                .addTag(BVTags.BlockItems.WOOL_WALLS)
                .addTag(BVTags.BlockItems.CONCRETE_WALLS)
        ;

        tag(BVTags.BlockItems.CONCRETE_WALLS)
                .addAll(BVBlockItemIds.CONCRETE_WALL.asList())
        ;

        // this includes mineable with pickaxe
        tag(BlockItemTags.BARS).add(
                BlockItemId.create(BVOtherBlocks.GOLD_BARS.getId(), BVOtherBlocks.GOLD_BARS.getId())
        );

        // this includes mineable with pickaxe
        tag(BlockItemTags.CHAINS).add(
                BlockItemId.create(BVOtherBlocks.GOLD_CHAIN.getId(), BVOtherBlocks.GOLD_CHAIN.getId())
        );
    }
}
