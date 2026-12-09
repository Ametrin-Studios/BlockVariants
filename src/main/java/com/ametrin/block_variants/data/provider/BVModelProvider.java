package com.ametrin.block_variants.data.provider;

import com.ametrin.block_variants.BlockVariants;
import com.ametrin.block_variants.registry.BVBuildingBlocks;
import com.ametrin.block_variants.registry.BVColoredBlocks;
import com.ametrin.block_variants.registry.BVOtherBlocks;
import com.ametrinstudios.ametrin.data.DataProviderExtensions;
import com.ametrinstudios.ametrin.data.family.DeferredBlockFamily;
import com.ametrinstudios.ametrin.data.provider.ExtendedModelProvider;
import com.ametrinstudios.ametrin.util.WoodTypeCollection;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ColorCollection;

public final class BVModelProvider extends ExtendedModelProvider {
    public static final ModelTemplate LOG_STAIRS_STRAIGHT = ModelTemplates.create("block_variants:log_stairs", TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate LOG_STAIRS_INNER = ModelTemplates.create("block_variants:inner_log_stairs", "_inner", TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate LOG_STAIRS_OUTER = ModelTemplates.create("block_variants:outer_log_stairs", "_outer", TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);

    static {
        BlockModelGenerators.SHAPE_CONSUMERS.put(BlockFamily.Variant.STAIRS, BVModelProvider::stairsOverwrite);
    }

    public BVModelProvider(PackOutput output) {
        super(output, BlockVariants.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        createForEnabledFamilies(blockModels, BVBuildingBlocks.FAMILIES.values());

        createForFamily(blockModels, BVBuildingBlocks.SMOOTH_STONE, TextureMapping.cube(Blocks.SMOOTH_STONE).put(TextureSlot.SIDE, new Material(Identifier.withDefaultNamespace("block/smooth_stone_slab_side"))));

        createForFamily(blockModels, BVBuildingBlocks.CUT_SANDSTONE, sandstoneTextureMapping(Blocks.CUT_SANDSTONE, Blocks.SANDSTONE));
        createForFamily(blockModels, BVBuildingBlocks.CUT_RED_SANDSTONE, sandstoneTextureMapping(Blocks.CUT_RED_SANDSTONE, Blocks.RED_SANDSTONE));

        customWall(blockModels, BVBuildingBlocks.QUARTZ.pick(BlockFamily.Variant.WALL).get(), new TextureMapping().put(TextureSlot.WALL, new Material(Identifier.withDefaultNamespace("block/quartz_block_top"))));
        customWall(blockModels, BVBuildingBlocks.SMOOTH_QUARTZ.pick(BlockFamily.Variant.WALL).get(), new TextureMapping().put(TextureSlot.WALL, new Material(Identifier.withDefaultNamespace("block/quartz_block_bottom"))));
        createForFamily(blockModels, BVBuildingBlocks.CHISELED_QUARTZ_BLOCK, b -> new TextureMapping().put(TextureSlot.ALL, TextureMapping.getBlockTexture(b)));

        createForFamily(blockModels, BVBuildingBlocks.BASALT, BVModelProvider::columnTopSideTextureMapping);
        createForFamily(blockModels, BVBuildingBlocks.POLISHED_BASALT, BVModelProvider::columnTopSideTextureMapping);

        createWoodenExisting(blockModels, BVBuildingBlocks.LOG, BVBuildingBlocks.WOOD);
        createWoodenExisting(blockModels, BVBuildingBlocks.STRIPPED_LOG, BVBuildingBlocks.STRIPPED_WOOD);
        createWoodenExisting(blockModels, BVBuildingBlocks.STEM, BVBuildingBlocks.HYPHAE);
        createWoodenExisting(blockModels, BVBuildingBlocks.STRIPPED_STEM, BVBuildingBlocks.STRIPPED_HYPHAE);

        createForFamily(blockModels, BVBuildingBlocks.BAMBOO_BLOCK, ExtendedModelProvider::logTextureMapping);
        createForFamily(blockModels, BVBuildingBlocks.STRIPPED_BAMBOO_BLOCK, ExtendedModelProvider::logTextureMapping);


        ColorCollection.zipApply(Blocks.WOOL, BVColoredBlocks.WOOL_WALL, (base, wall) -> blockModels.familyWithExistingFullBlock(base).wall(wall.get()));

        ColorCollection.zipApply(Blocks.CONCRETE, BVColoredBlocks.CONCRETE_WALL, (base, wall) -> blockModels.familyWithExistingFullBlock(base).wall(wall.get()));

        createBarsAndItem(blockModels, BVOtherBlocks.GOLD_BARS.get());
        createChain(blockModels, BVOtherBlocks.GOLD_CHAIN.get());
        blockModels.createTrivialBlock(BVOtherBlocks.GOLD_GRATE.get(), TexturedModel.CUBE);
    }

    public static void createBarsAndItem(BlockModelGenerators blockModels, Block block) {
        var texturemapping = TextureMapping.bars(block);
        blockModels.createBars(
                block,
                ModelTemplates.BARS_POST_ENDS.create(block, texturemapping, blockModels.modelOutput),
                ModelTemplates.BARS_POST.create(block, texturemapping, blockModels.modelOutput),
                ModelTemplates.BARS_CAP.create(block, texturemapping, blockModels.modelOutput),
                ModelTemplates.BARS_CAP_ALT.create(block, texturemapping, blockModels.modelOutput),
                ModelTemplates.BARS_POST_SIDE.create(block, texturemapping, blockModels.modelOutput),
                ModelTemplates.BARS_POST_SIDE_ALT.create(block, texturemapping, blockModels.modelOutput)
        );
        blockModels.registerSimpleFlatItemModel(block);
    }

    public static void createChain(BlockModelGenerators blockModels, Block block) {
        blockModels.createAxisAlignedPillarBlockCustomModel(block, BlockModelGenerators.plainVariant(TexturedModel.CHAIN.create(block, blockModels.modelOutput)));
        blockModels.registerSimpleFlatItemModel(block.asItem());
    }

    public void createWoodenExisting(BlockModelGenerators blockModels, WoodTypeCollection<DeferredBlockFamily> logs, WoodTypeCollection<DeferredBlockFamily> woods) {
        WoodTypeCollection.zipCommonApply(logs, woods, (_, log, wood) -> createWoodenExisting(blockModels, log, wood));
    }

    public void createWoodenExisting(BlockModelGenerators blockModels, DeferredBlockFamily log, DeferredBlockFamily wood) {
        createForFamily(blockModels, log, logTextureMapping(log.baseBlock().get()));
        var mapping = TextureMapping.cube(log.baseBlock().get());
        createForFamily(blockModels, wood, mapping);
    }

    private static TextureMapping sandstoneTextureMapping(Block side, Block top) {
        return new TextureMapping()
                .put(TextureSlot.WALL, TextureMapping.getBlockTexture(side))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(side))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(top, "_top"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(top, "_top"));
    }

    public static TextureMapping columnTopSideTextureMapping(Block log) {
        return new TextureMapping()
                .put(TextureSlot.WALL, TextureMapping.getBlockTexture(log, "_side"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(log, "_side"))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(log, "_top"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(log, "_top"));
    }

    public static void customStairs(BlockModelGenerators blockModels, Block stairsBlock, TextureMapping mapping) {
        var innerModel = ModelTemplates.STAIRS_INNER.create(stairsBlock, mapping, blockModels.modelOutput);
        var straightModel = ModelTemplates.STAIRS_STRAIGHT.create(stairsBlock, mapping, blockModels.modelOutput);
        var outerModel = ModelTemplates.STAIRS_OUTER.create(stairsBlock, mapping, blockModels.modelOutput);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createStairs(stairsBlock, BlockModelGenerators.plainVariant(innerModel), BlockModelGenerators.plainVariant(straightModel), BlockModelGenerators.plainVariant(outerModel)));
        blockModels.registerSimpleItemModel(stairsBlock, straightModel);
    }

    public static void stairsOverwrite(BlockModelGenerators.BlockFamilyProvider provider, Block stairs) {
        var name = DataProviderExtensions.getBlockName(stairs);
        if (name.contains("_log_") || name.contains("_stem_")) {
            logStairs(provider.blockModels(), provider, stairs);
        } else {
            provider.stairs(stairs);
        }
    }

    public static void logStairs(BlockModelGenerators blockModels, BlockModelGenerators.BlockFamilyProvider provider, Block stairs) {
        var inner = BlockModelGenerators.plainVariant(provider.getOrCreateModel(LOG_STAIRS_INNER, stairs));
        var straight = provider.getOrCreateModel(LOG_STAIRS_STRAIGHT, stairs);
        var outer = BlockModelGenerators.plainVariant(provider.getOrCreateModel(LOG_STAIRS_OUTER, stairs));
        blockModels.blockStateOutput
                .accept(BlockModelGenerators.createStairs(stairs, inner, BlockModelGenerators.plainVariant(straight), outer));
        blockModels.registerSimpleItemModel(stairs, straight);
    }

    public static void customWall(BlockModelGenerators blockModels, Block wallBlock, TextureMapping mapping) {
        var postModel = ModelTemplates.WALL_POST.create(wallBlock, mapping, blockModels.modelOutput);
        var lowModel = ModelTemplates.WALL_LOW_SIDE.create(wallBlock, mapping, blockModels.modelOutput);
        var tallModel = ModelTemplates.WALL_TALL_SIDE.create(wallBlock, mapping, blockModels.modelOutput);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createWall(wallBlock, BlockModelGenerators.plainVariant(postModel), BlockModelGenerators.plainVariant(lowModel), BlockModelGenerators.plainVariant(tallModel)));
        Identifier inventoryModel = ModelTemplates.WALL_INVENTORY.create(wallBlock, mapping, blockModels.modelOutput);
        blockModels.registerSimpleItemModel(wallBlock, inventoryModel);
    }
}
