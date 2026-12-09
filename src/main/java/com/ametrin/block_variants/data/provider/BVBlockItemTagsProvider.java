package com.ametrin.block_variants.data.provider;

import com.ametrin.block_variants.registry.BVBlockItemIds;
import com.ametrin.block_variants.registry.BVBlocks;
import com.ametrin.block_variants.registry.BVTags;
import com.ametrinstudios.ametrin.data.provider.ExtendedBlockItemTagsProvider;
import com.ametrinstudios.ametrin.registry.AmetrinTags;
import net.minecraft.references.BlockItemId;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.BlockItemTags;

import java.util.function.Function;

public class BVBlockItemTagsProvider extends ExtendedBlockItemTagsProvider {

    protected BVBlockItemTagsProvider(Function<BlockItemTagId, CombinedAppender> tagSupplier) {
        super(tagSupplier);
    }

    @Override
    protected void run() {
        runRules(BVBlocks.REGISTER.getEntries().stream());
        tagEnabledBlockFamilies(BVBlocks.FAMILIES.values());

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
                BlockItemId.create(BVBlocks.GOLD_BARS.getId(), BVBlocks.GOLD_BARS.getId())
        );

        // this includes mineable with pickaxe
        tag(BlockItemTags.CHAINS).add(
                BlockItemId.create(BVBlocks.GOLD_CHAIN.getId(), BVBlocks.GOLD_CHAIN.getId())
        );
    }
}
