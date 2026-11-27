package com.ametrin.block_variants.data.provider;

import com.ametrin.block_variants.registry.BVBlockFamilies;
import com.ametrin.block_variants.registry.BVBuildingBlocks;
import com.ametrin.block_variants.registry.BVColoredBlocks;
import com.ametrinstudios.ametrin.data.DataProviderExtensions;
import com.ametrinstudios.ametrin.data.family.BlockVariantSet;
import com.ametrinstudios.ametrin.data.family.DeferredBlockFamily;
import com.ametrinstudios.ametrin.util.WoodTypeCollection;
import com.google.common.collect.ImmutableSet;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.CopyPropertiesProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.BlockTransformAppender;
import net.neoforged.neoforge.registries.datamaps.builtin.Flammable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public final class BVDataMapProvider extends DataMapProvider {
    public BVDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        var strippables = RuleBasedStateProvider.builder()
                .ifTrueThenProvide(BlockPredicate.matchesBlocks(BVBuildingBlocks.BAMBOO_BLOCK_STAIRS.get()), new CopyPropertiesProvider(BVBuildingBlocks.STRIPPED_BAMBOO_BLOCK_STAIRS.get()))
                .ifTrueThenProvide(BlockPredicate.matchesBlocks(BVBuildingBlocks.BAMBOO_BLOCK_STAIRS.get()), new CopyPropertiesProvider(BVBuildingBlocks.STRIPPED_BAMBOO_BLOCK_STAIRS.get()))
                .ifTrueThenProvide(BlockPredicate.matchesBlocks(BVBuildingBlocks.BAMBOO_BLOCK_SLAB.get()), new CopyPropertiesProvider(BVBuildingBlocks.STRIPPED_BAMBOO_BLOCK_SLAB.get()))
                .ifTrueThenProvide(BlockPredicate.matchesBlocks(BVBuildingBlocks.BAMBOO_BLOCK_WALL.get()), new CopyPropertiesProvider(BVBuildingBlocks.STRIPPED_BAMBOO_BLOCK_WALL.get()))
                .ifTrueThenProvide(BlockPredicate.matchesBlocks(BVBuildingBlocks.BAMBOO_BLOCK_FENCE.get()), new CopyPropertiesProvider(BVBuildingBlocks.STRIPPED_BAMBOO_BLOCK_FENCE.get()))
                .ifTrueThenProvide(BlockPredicate.matchesBlocks(BVBuildingBlocks.BAMBOO_BLOCK_FENCE_GATE.get()), new CopyPropertiesProvider(BVBuildingBlocks.STRIPPED_BAMBOO_BLOCK_FENCE_GATE.get()));

        addFamily(strippables, BVBuildingBlocks.LOG, BVBuildingBlocks.STRIPPED_LOG);
        addFamily(strippables, BVBuildingBlocks.WOOD, BVBuildingBlocks.STRIPPED_WOOD);

        addFamily(strippables, BVBuildingBlocks.STEM, BVBuildingBlocks.STRIPPED_STEM);
        addFamily(strippables, BVBuildingBlocks.HYPHAE, BVBuildingBlocks.STRIPPED_HYPHAE);

        builder(NeoForgeDataMaps.BLOCK_TRANSFORM_APPENDERS)
                .add(BlockTransformers.AXE, new BlockTransformAppender(List.of(BlockTransformer.BlockTransformData.builder(strippables.build()).sound(SoundEvents.AXE_STRIP).build())), false);

        var flammables = builder(NeoForgeDataMaps.FLAMMABLE);

        BVColoredBlocks.WOOL_WALL.forEach(b -> flammables.add(b, new Flammable(FireBlock.IGNITE_EASY, FireBlock.BURN_EASY), false));

        BVBuildingBlocks.queryWooden(ImmutableSet.copyOf(WoodTypeCollection.VANILLA_OVERWORLD_TYPES)).forEach(b -> flammables.add(b, new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), false));
        BVBlockFamilies.BAMBOO_BLOCK.getVariants().values().forEach(b -> flammables.add(DataProviderExtensions.getBlockResourceKey(b), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), false));
        BVBlockFamilies.STRIPPED_BAMBOO_BLOCK.getVariants().values().forEach(b -> flammables.add(DataProviderExtensions.getBlockResourceKey(b), new Flammable(FireBlock.IGNITE_HARD, FireBlock.BURN_HARD), false));
    }

    public static void addFamily(RuleBasedStateProvider.Builder builder, WoodTypeCollection<DeferredBlockFamily> baseCollection, WoodTypeCollection<DeferredBlockFamily> strippedCollection) {
        WoodTypeCollection.zipCommonApply(baseCollection, strippedCollection, (_, baseFamily, strippedFamily) ->
                BlockVariantSet.zipCommonVariantsApply(baseFamily.set(), strippedFamily.set(), (_, base, stripped) ->
                        builder.ifTrueThenProvide(BlockPredicate.matchesBlocks(base.get()), new CopyPropertiesProvider(stripped.get()))
                ));
    }
}
