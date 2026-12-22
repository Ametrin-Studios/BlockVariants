package com.ametrin.block_variants;

import com.ametrin.block_variants.registry.BVBlocks;
import com.ametrin.block_variants.registry.BVColoredBlocks;
import com.ametrin.block_variants.registry.BVItems;
import com.mojang.logging.LogUtils;
import net.minecraft.data.BlockFamily;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

@Mod(BlockVariants.MOD_ID)
public final class BlockVariants {
    public static final String MOD_ID = "block_variants";
    private static final Logger LOGGER = LogUtils.getLogger();

    public BlockVariants(IEventBus modBus) {
        BVBlocks.init();
        BVBlocks.REGISTER.register(modBus);
        BVItems.REGISTER.register(modBus);
        modBus.addListener(BlockVariants::buildCreativeModeTabs);
    }

    public static Identifier locate(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    private static void buildCreativeModeTabs(BuildCreativeModeTabContentsEvent event) {
        BVBlocks.FAMILIES.addToCreativeModeTabs(event);

        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.insertAfter(Items.STONE_SLAB.getDefaultInstance(), BVBlocks.STONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.SMOOTH_STONE.getDefaultInstance(), BVBlocks.SMOOTH_STONE.pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.SMOOTH_STONE_SLAB.getDefaultInstance(), BVBlocks.SMOOTH_STONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.SMOOTH_STONE.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.SMOOTH_STONE.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.POLISHED_GRANITE_SLAB.getDefaultInstance(), BVBlocks.POLISHED_GRANITE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.POLISHED_GRANITE.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.POLISHED_GRANITE.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.POLISHED_DIORITE_SLAB.getDefaultInstance(), BVBlocks.POLISHED_DIORITE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.POLISHED_DIORITE.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.POLISHED_DIORITE.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.POLISHED_ANDESITE_SLAB.getDefaultInstance(), BVBlocks.POLISHED_ANDESITE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.POLISHED_ANDESITE.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.POLISHED_ANDESITE.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.PRISMARINE_BRICK_SLAB.getDefaultInstance(), BVBlocks.PRISMARINE_BRICKS.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.PRISMARINE_BRICKS.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.PRISMARINE_BRICKS.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.DARK_PRISMARINE_SLAB.getDefaultInstance(), BVBlocks.DARK_PRISMARINE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.DARK_PRISMARINE.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.DARK_PRISMARINE.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.CUT_SANDSTONE.getDefaultInstance(), BVBlocks.CUT_SANDSTONE.pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.CUT_STANDSTONE_SLAB.getDefaultInstance(), BVBlocks.CUT_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.CUT_RED_SANDSTONE.getDefaultInstance(), BVBlocks.CUT_RED_SANDSTONE.pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.CUT_RED_SANDSTONE_SLAB.getDefaultInstance(), BVBlocks.CUT_RED_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.SMOOTH_SANDSTONE_SLAB.getDefaultInstance(), BVBlocks.SMOOTH_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.SMOOTH_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.SMOOTH_SANDSTONE.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.SMOOTH_RED_SANDSTONE_SLAB.getDefaultInstance(), BVBlocks.SMOOTH_RED_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.SMOOTH_RED_SANDSTONE.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.SMOOTH_RED_SANDSTONE.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.DEEPSLATE_BRICK_WALL.getDefaultInstance(), BVBlocks.DEEPSLATE_BRICKS.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.DEEPSLATE_TILE_WALL.getDefaultInstance(), BVBlocks.DEEPSLATE_TILES.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.MUD_BRICK_WALL.getDefaultInstance(), BVBlocks.MUD_BRICKS.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.NETHER_BRICK_FENCE.getDefaultInstance(), BVBlocks.NETHER_BRICKS.pick(BlockFamily.Variant.FENCE_GATE).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.NETHER_BRICKS.pick(BlockFamily.Variant.FENCE_GATE).toStack(), BVBlocks.NETHER_BRICKS.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.RED_NETHER_BRICK_WALL.getDefaultInstance(), BVBlocks.RED_NETHER_BRICKS.pick(BlockFamily.Variant.FENCE).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.RED_NETHER_BRICKS.pick(BlockFamily.Variant.FENCE).toStack(), BVBlocks.RED_NETHER_BRICKS.pick(BlockFamily.Variant.FENCE_GATE).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.RED_NETHER_BRICKS.pick(BlockFamily.Variant.FENCE_GATE).toStack(), BVBlocks.RED_NETHER_BRICKS.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.QUARTZ_SLAB.getDefaultInstance(), BVBlocks.QUARTZ.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.SMOOTH_QUARTZ_SLAB.getDefaultInstance(), BVBlocks.SMOOTH_QUARTZ.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.SMOOTH_QUARTZ.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.SMOOTH_QUARTZ.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.PURPUR_SLAB.getDefaultInstance(), BVBlocks.PURPUR.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.PURPUR.pick(BlockFamily.Variant.WALL).toStack(), BVBlocks.PURPUR.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.insertAfter(Items.GOLD_BLOCK.getDefaultInstance(), BVBlocks.GOLD_GRATE.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVBlocks.GOLD_GRATE.toStack(), BVBlocks.GOLD_BARS.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(Items.LIGHT_WEIGHTED_PRESSURE_PLATE.getDefaultInstance(), BVBlocks.GOLD_CHAIN.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            BVBlocks.BUTTONS.forEach((_, data) -> event.insertAfter(data.creativeTabInsertAfter().getDefaultInstance(), data.button().toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS));
        }

        if (event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) {
            var lastColor = BVColoredBlocks.GAMEPLAY_COLOR_ORDER.getLast();
            BVColoredBlocks.GAMEPLAY_COLOR_ORDER.reversed().forEach(color -> {
                event.insertAfter(Items.WOOL_SLAB.pick(lastColor).getDefaultInstance(), BVColoredBlocks.WOOL_WALL.pick(color).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(Items.CONCRETE_SLAB.pick(lastColor).getDefaultInstance(), BVColoredBlocks.CONCRETE.pick(color).pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.CONCRETE.pick(lastColor).pick(BlockFamily.Variant.WALL).toStack(), BVColoredBlocks.CONCRETE.pick(color).pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

                event.insertAfter(Items.DYED_TERRACOTTA.pick(lastColor).getDefaultInstance(), BVColoredBlocks.DYED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.STAIRS).toStack(), BVColoredBlocks.DYED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.SLAB).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.SLAB).toStack(), BVColoredBlocks.DYED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.WALL).toStack(), BVColoredBlocks.DYED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

                event.insertAfter(Items.GLAZED_TERRACOTTA.pick(lastColor).getDefaultInstance(), BVColoredBlocks.GLAZED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.GLAZED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.STAIRS).toStack(), BVColoredBlocks.GLAZED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.SLAB).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.GLAZED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.SLAB).toStack(), BVColoredBlocks.GLAZED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                event.insertAfter(BVColoredBlocks.GLAZED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.WALL).toStack(), BVColoredBlocks.GLAZED_TERRACOTTA.pick(color).pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            });

            event.insertAfter(Items.DYED_TERRACOTTA.pick(lastColor).getDefaultInstance(), BVColoredBlocks.TERRACOTTA.pick(BlockFamily.Variant.STAIRS).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.STAIRS).toStack(), BVColoredBlocks.TERRACOTTA.pick(BlockFamily.Variant.SLAB).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.SLAB).toStack(), BVColoredBlocks.TERRACOTTA.pick(BlockFamily.Variant.WALL).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(BVColoredBlocks.DYED_TERRACOTTA.pick(lastColor).pick(BlockFamily.Variant.WALL).toStack(), BVColoredBlocks.TERRACOTTA.pick(BlockFamily.Variant.BUTTON).toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.insertAfter(Items.IRON_CHAIN.getDefaultInstance(), BVBlocks.GOLD_CHAIN.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }
}