package com.ametrin.block_variants.registry;

import com.ametrin.block_variants.BlockVariants;
import com.ametrinstudios.ametrin.data.family.BlockVariantSet;
import com.ametrinstudios.ametrin.util.WoodTypeCollection;
import net.minecraft.references.BlockItemId;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public final class BVBlockItemIds {

    public static WoodTypeCollection<BlockVariantSet<BlockItemId>> LOG = BVBuildingBlocks.LOG.map((_, family) -> family.set().map(BVBlockItemIds::create));
    public static WoodTypeCollection<BlockVariantSet<BlockItemId>> WOOD = BVBuildingBlocks.WOOD.map((_, family) -> family.set().map(BVBlockItemIds::create));
    public static WoodTypeCollection<BlockVariantSet<BlockItemId>> STEM = BVBuildingBlocks.STEM.map((_, family) -> family.set().map(BVBlockItemIds::create));
    public static WoodTypeCollection<BlockVariantSet<BlockItemId>> HYPHAE = BVBuildingBlocks.HYPHAE.map((_, family) -> family.set().map(BVBlockItemIds::create));
    public static WoodTypeCollection<BlockVariantSet<BlockItemId>> STRIPPED_LOG = BVBuildingBlocks.STRIPPED_LOG.map((_, family) -> family.set().map(BVBlockItemIds::create));
    public static WoodTypeCollection<BlockVariantSet<BlockItemId>> STRIPPED_WOOD = BVBuildingBlocks.STRIPPED_WOOD.map((_, family) -> family.set().map(BVBlockItemIds::create));
    public static WoodTypeCollection<BlockVariantSet<BlockItemId>> STRIPPED_STEM = BVBuildingBlocks.STRIPPED_STEM.map((_, family) -> family.set().map(BVBlockItemIds::create));
    public static WoodTypeCollection<BlockVariantSet<BlockItemId>> STRIPPED_HYPHAE = BVBuildingBlocks.STRIPPED_HYPHAE.map((_, family) -> family.set().map(BVBlockItemIds::create));

    public static final ColorCollection<BlockItemId> WOOL_WALL = ColorCollection.prefixWithColor(ColorCollection.create("wool_wall")).map(BVBlockItemIds::create);
    public static final ColorCollection<BlockItemId> CONCRETE_WALL = ColorCollection.prefixWithColor(ColorCollection.create("concrete_wall")).map(BVBlockItemIds::create);

    public static final ColorCollection<BlockItemId> DYED_TERRACOTTA_STAIRS = ColorCollection.prefixWithColor(ColorCollection.create("terracotta_stairs")).map(BVBlockItemIds::create);
    public static final ColorCollection<BlockItemId> DYED_TERRACOTTA_SLAB = ColorCollection.prefixWithColor(ColorCollection.create("terracotta_slab")).map(BVBlockItemIds::create);
    public static final ColorCollection<BlockItemId> DYED_TERRACOTTA_WALL = ColorCollection.prefixWithColor(ColorCollection.create("terracotta_wall")).map(BVBlockItemIds::create);
    public static final ColorCollection<BlockItemId> GLAZED_TERRACOTTA_STAIRS = ColorCollection.prefixWithColor(ColorCollection.create("glazed_terracotta_stairs")).map(BVBlockItemIds::create);
    public static final ColorCollection<BlockItemId> GLAZED_TERRACOTTA_SLAB = ColorCollection.prefixWithColor(ColorCollection.create("glazed_terracotta_slab")).map(BVBlockItemIds::create);
    public static final ColorCollection<BlockItemId> GLAZED_TERRACOTTA_WALL = ColorCollection.prefixWithColor(ColorCollection.create("glazed_terracotta_wall")).map(BVBlockItemIds::create);

    public static final List<WoodTypeCollection<BlockVariantSet<BlockItemId>>> ALL_WOODEN_SETS = List.of(
            LOG, WOOD, STRIPPED_LOG, STRIPPED_WOOD,
            STEM, HYPHAE, STRIPPED_STEM, STRIPPED_HYPHAE
    );

    public static Stream<BlockItemId> allWooden(){
        return ALL_WOODEN_SETS.stream().flatMap(WoodTypeCollection::stream).flatMap(family -> family.variants().values().stream());
    }

    public static Stream<BlockItemId> queryWooden(Set<WoodType> types) {
        return ALL_WOODEN_SETS.stream().mapMulti((node, yield)
                -> node.forEach((type, family) -> {
            if (types.contains(type)) {
                family.variants().values().forEach(yield);
            }
        }));
    }

    static BlockItemId create(String name) {
        var id = BlockVariants.locate(name);
        return BlockItemId.create(id, id);
    }

    static BlockItemId create(DeferredBlock<? extends Block> block) {
        return BlockItemId.create(block.getId(), block.getId());
    }
}
