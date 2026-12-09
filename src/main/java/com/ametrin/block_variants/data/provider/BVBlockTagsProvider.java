package com.ametrin.block_variants.data.provider;

import com.ametrin.block_variants.BlockVariants;
import com.ametrin.block_variants.registry.BVBlockItemIds;
import com.ametrin.block_variants.registry.BVBuildingBlocks;
import com.ametrin.block_variants.registry.BVOtherBlocks;
import com.ametrin.block_variants.registry.BVTags;
import com.ametrinstudios.ametrin.data.provider.ExtendedBlockTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.references.BlockItemId;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public final class BVBlockTagsProvider extends ExtendedBlockTagsProvider {
    public BVBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, BlockVariants.MOD_ID);

        blockTagProviderRules.add((block, name) -> {
            if (name.contains("wool")) {
                tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS).add(block.key());
            }
        });
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void addTags(HolderLookup.Provider holderLookup) {
        runRules(BlockVariants.getAllBlocks());

        new BVBlockItemTagsProvider(tags -> BlockItemTagsProvider.wrapForBlocks(tag(tags.block()))).run();

        tagEnabledBlockFamilies(BVBuildingBlocks.FAMILIES.values());

        {
            tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(BVOtherBlocks.GOLD_GRATE.key())
                    .addAll(BVBlockItemIds.DYED_TERRACOTTA_STAIRS.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.DYED_TERRACOTTA_SLAB.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.DYED_TERRACOTTA_WALL.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.GLAZED_TERRACOTTA_STAIRS.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.GLAZED_TERRACOTTA_SLAB.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.GLAZED_TERRACOTTA_WALL.asList().stream().map(BlockItemId::block))
                    // minecraft:walls seems to be part of mineable with pickaxe
                    .remove(BVTags.Blocks.WOOL_WALLS);
        } // needs Pickaxe

        tag(BlockTags.SHEARS_MAJOR_BREAKING_SPEED).addTag(BVTags.Blocks.WOOL_WALLS);

        tag(BlockTags.NEEDS_IRON_TOOL).add(
                BVOtherBlocks.GOLD_BARS.key(),
                BVOtherBlocks.GOLD_CHAIN.key(),
                BVOtherBlocks.GOLD_GRATE.key()
        );
    }
}