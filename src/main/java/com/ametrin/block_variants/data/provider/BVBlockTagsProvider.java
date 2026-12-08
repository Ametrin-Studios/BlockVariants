package com.ametrin.block_variants.data.provider;

import com.ametrin.block_variants.BlockVariants;
import com.ametrin.block_variants.registry.*;
import com.ametrinstudios.ametrin.data.provider.ExtendedBlockTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BlockItemTagsProvider;
import net.minecraft.references.BlockItemId;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.registries.DeferredBlock;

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

        {
            tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(
                            BVOtherBlocks.CUT_SANDSTONE_STAIRS.key(),
                            BVOtherBlocks.CUT_RED_SANDSTONE_STAIRS.key(),
                            BVColoredBlocks.TERRACOTTA_STAIRS.key(),

                            BVColoredBlocks.TERRACOTTA_SLAB.key(),

                            BVOtherBlocks.POLISHED_DIORITE_WALL.key(),
                            BVOtherBlocks.POLISHED_GRANITE_WALL.key(),
                            BVOtherBlocks.POLISHED_ANDESITE_WALL.key(),
                            BVOtherBlocks.STONE_WALL.key(),
                            BVOtherBlocks.SMOOTH_STONE_STAIRS.key(),
                            BVOtherBlocks.SMOOTH_STONE_WALL.key(),
                            BVOtherBlocks.SMOOTH_SANDSTONE_WALL.key(),
                            BVOtherBlocks.SMOOTH_RED_SANDSTONE_WALL.key(),
                            BVOtherBlocks.CUT_SANDSTONE_WALL.key(),
                            BVOtherBlocks.CUT_RED_SANDSTONE_WALL.key(),
                            BVBuildingBlocks.QUARTZ_WALL.key(),
                            BVBuildingBlocks.SMOOTH_QUARTZ_WALL.key(),
                            BVOtherBlocks.PRISMARINE_BRICK_WALL.key(),
                            BVOtherBlocks.DARK_PRISMARINE_WALL.key(),
                            BVOtherBlocks.PURPUR_WALL.key(),
                            BVColoredBlocks.TERRACOTTA_WALL.key(),

                            BVBuildingBlocks.NETHER_BRICK_FENCE_GATE.key(),
                            BVBuildingBlocks.CRACKED_NETHER_BRICK_FENCE.key(),
                            BVBuildingBlocks.CRACKED_NETHER_BRICK_FENCE_GATE.key(),
                            BVBuildingBlocks.RED_NETHER_BRICK_FENCE.key(),
                            BVBuildingBlocks.RED_NETHER_BRICK_FENCE_GATE.key(),

                            BVOtherBlocks.GOLD_GRATE.key()
                    )
                    .add(BVBuildingBlocks.QUARTZ_WALL.key())
                    .addAll(BVBuildingBlocks.QUARTZ_BRICKS.set().variants().values().stream().map(DeferredBlock::key))
                    .add(BVBuildingBlocks.SMOOTH_QUARTZ_WALL.key())
                    .addAll(BVBuildingBlocks.CHISELED_QUARTZ_BLOCK.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.NETHERRACK.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.BASALT.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.POLISHED_BASALT.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.SMOOTH_BASALT.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.END_STONE.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.DRIPSTONE_BLOCK.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.AMETHYST_BLOCK.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.CRACKED_STONE_BRICKS.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.CALCITE.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.DEEPSLATE.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.CRACKED_DEEPSLATE_BRICKS.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.CRACKED_DEEPSLATE_TILES.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.CRACKED_NETHER_BRICKS.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.OBSIDIAN.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.CRYING_OBSIDIAN.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBuildingBlocks.PACKED_MUD.set().variants().values().stream().map(DeferredBlock::key))
                    .addAll(BVBlockItemIds.DYED_TERRACOTTA_STAIRS.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.DYED_TERRACOTTA_SLAB.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.DYED_TERRACOTTA_WALL.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.GLAZED_TERRACOTTA_STAIRS.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.GLAZED_TERRACOTTA_SLAB.asList().stream().map(BlockItemId::block))
                    .addAll(BVBlockItemIds.GLAZED_TERRACOTTA_WALL.asList().stream().map(BlockItemId::block))
                    // minecraft:walls seems to be part of mineable with pickaxe
                    .remove(BVTags.Blocks.WOOL_WALLS);
        } // needs Pickaxe

        {
            var minableWithAxe = tag(BlockTags.MINEABLE_WITH_AXE);
            minableWithAxe.addAll(BVBuildingBlocks.BAMBOO_BLOCK.set().variants().values().stream().map(DeferredBlock::key));
            minableWithAxe.addAll(BVBuildingBlocks.STRIPPED_BAMBOO_BLOCK.set().variants().values().stream().map(DeferredBlock::key));
            minableWithAxe.addAll(BVBlockItemIds.allWooden().map(BlockItemId::block));
        } // needs Axe

        tag(BlockTags.SHEARS_MAJOR_BREAKING_SPEED).addTag(BVTags.Blocks.WOOL_WALLS);

        tag(BlockTags.NEEDS_IRON_TOOL).add(
                BVOtherBlocks.GOLD_BARS.key(),
                BVOtherBlocks.GOLD_CHAIN.key(),
                BVOtherBlocks.GOLD_GRATE.key()
        );

        tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .addAll(BVBuildingBlocks.OBSIDIAN.set().variants().values().stream().map(DeferredBlock::key))
                .addAll(BVBuildingBlocks.CRYING_OBSIDIAN.set().variants().values().stream().map(DeferredBlock::key));

        tag(BlockTags.CRYSTAL_SOUND_BLOCKS)
                .addAll(BVBuildingBlocks.AMETHYST_BLOCK.set().variants().values().stream().map(DeferredBlock::key));

        tag(BlockTags.VIBRATION_RESONATORS)
                .addAll(BVBuildingBlocks.AMETHYST_BLOCK.set().variants().values().stream().map(DeferredBlock::key));

        tag(BlockTags.DRAGON_IMMUNE).addAll(BVBuildingBlocks.END_STONE.set().variants().values().stream().map(DeferredBlock::key));
    }
}