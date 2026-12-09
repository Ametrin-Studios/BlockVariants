package com.ametrin.block_variants;

import com.ametrin.block_variants.registry.BVBuildingBlocks;
import com.ametrin.block_variants.registry.BVColoredBlocks;
import com.ametrin.block_variants.registry.BVItems;
import com.ametrin.block_variants.registry.BVOtherBlocks;
import com.mojang.logging.LogUtils;
import net.minecraft.data.BlockFamily;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.slf4j.Logger;

import java.util.stream.Stream;

@Mod(BlockVariants.MOD_ID)
public final class BlockVariants {
    public static final String MOD_ID = "block_variants";
    private static final Logger LOGGER = LogUtils.getLogger();

    public BlockVariants(IEventBus modBus) {
        BVBuildingBlocks.REGISTER.register(modBus);
        BVColoredBlocks.REGISTER.register(modBus);
        BVOtherBlocks.REGISTER.register(modBus);
        BVItems.REGISTER.register(modBus);
        modBus.addListener(BlockVariants::buildCreativeModeTabs);
    }

    public static Identifier locate(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    private static void buildCreativeModeTabs(BuildCreativeModeTabContentsEvent event) {
        BVBuildingBlocks.FAMILIES.addToCreativeModeTabs(event);

        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.insertAfter(Items.STONE_SLAB.getDefaultInstance(), BVBuildingBlocks.STONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.SMOOTH_STONE.getDefaultInstance(), BVBuildingBlocks.SMOOTH_STONE.pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.SMOOTH_STONE_SLAB.getDefaultInstance(), BVBuildingBlocks.SMOOTH_STONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.POLISHED_GRANITE_SLAB.getDefaultInstance(), BVBuildingBlocks.POLISHED_GRANITE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.POLISHED_DIORITE_SLAB.getDefaultInstance(), BVBuildingBlocks.POLISHED_DIORITE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.POLISHED_ANDESITE_SLAB.getDefaultInstance(), BVBuildingBlocks.POLISHED_ANDESITE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.PRISMARINE_BRICK_SLAB.getDefaultInstance(), BVBuildingBlocks.PRISMARINE_BRICKS.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.DARK_PRISMARINE_SLAB.getDefaultInstance(), BVBuildingBlocks.DARK_PRISMARINE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.CUT_SANDSTONE.getDefaultInstance(), BVBuildingBlocks.CUT_SANDSTONE.pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.CUT_STANDSTONE_SLAB.getDefaultInstance(), BVBuildingBlocks.CUT_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.CUT_RED_SANDSTONE.getDefaultInstance(), BVBuildingBlocks.CUT_RED_SANDSTONE.pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.CUT_RED_SANDSTONE_SLAB.getDefaultInstance(), BVBuildingBlocks.CUT_RED_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.SMOOTH_SANDSTONE_SLAB.getDefaultInstance(), BVBuildingBlocks.SMOOTH_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.SMOOTH_RED_SANDSTONE_SLAB.getDefaultInstance(), BVBuildingBlocks.SMOOTH_RED_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.QUARTZ_SLAB.getDefaultInstance(), BVBuildingBlocks.QUARTZ.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.SMOOTH_QUARTZ_SLAB.getDefaultInstance(), BVBuildingBlocks.SMOOTH_QUARTZ.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PURPUR_SLAB.getDefaultInstance(), BVBuildingBlocks.PURPUR.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.GOLD_BLOCK.getDefaultInstance(), BVOtherBlocks.GOLD_GRATE.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVOtherBlocks.GOLD_GRATE.toStack(), BVOtherBlocks.GOLD_BARS.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.LIGHT_WEIGHTED_PRESSURE_PLATE.getDefaultInstance(), BVOtherBlocks.GOLD_CHAIN.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) {
            var lastColor = BVColoredBlocks.GAMEPLAY_COLOR_ORDER.getLast();
            BVColoredBlocks.GAMEPLAY_COLOR_ORDER.reversed().forEach(color -> {
                event.insertAfter(Items.WOOL_SLAB.pick(lastColor).getDefaultInstance(), BVColoredBlocks.WOOL_WALL.pick(color).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(Items.CONCRETE_SLAB.pick(lastColor).getDefaultInstance(), BVColoredBlocks.CONCRETE_WALL.pick(color).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

                event.insertAfter(Items.DYED_TERRACOTTA.pick(lastColor).getDefaultInstance(), BVColoredBlocks.DYED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.STAIRS).toStack(), BVColoredBlocks.DYED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.SLAB).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.SLAB).toStack(), BVColoredBlocks.DYED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

                event.insertAfter(Items.GLAZED_TERRACOTTA.pick(lastColor).getDefaultInstance(), BVColoredBlocks.GLAZED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.GLAZED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.STAIRS).toStack(), BVColoredBlocks.GLAZED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.SLAB).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.GLAZED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.SLAB).toStack(), BVColoredBlocks.GLAZED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            });

            event.insertAfter(Items.DYED_TERRACOTTA.pick(lastColor).getDefaultInstance(), BVColoredBlocks.TERRACOTTA.pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.STAIRS).toStack(), BVColoredBlocks.TERRACOTTA.pick(BlockFamily.Variant.SLAB).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.SLAB).toStack(), BVColoredBlocks.TERRACOTTA.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.insertAfter(Items.IRON_CHAIN.getDefaultInstance(), BVOtherBlocks.GOLD_CHAIN.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

    public static Stream<DeferredHolder<Block, ? extends Block>> getAllBlocks() {
        return Stream.concat(Stream.concat(BVBuildingBlocks.REGISTER.getEntries().stream(), BVColoredBlocks.REGISTER.getEntries().stream()), BVOtherBlocks.REGISTER.getEntries().stream());
    }
}