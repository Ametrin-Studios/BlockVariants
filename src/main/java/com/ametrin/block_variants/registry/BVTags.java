package com.ametrin.block_variants.registry;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockItemTagId;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class BVTags {
    public static final class Blocks {
        private static TagKey<Block> common(String path) {
            return BlockTags.create(Identifier.fromNamespaceAndPath("c", path));
        }

        private static TagKey<Block> mod(String path) {
            return BVBlocks.REGISTER.createTagKey(path);
        }
    }

    public static final class Items {
        public static final TagKey<Item> STONE_CRAFTING = mod("stone_crafting");

        private static TagKey<Item> common(String path) {
            return ItemTags.create(Identifier.fromNamespaceAndPath("c", path));
        }

        private static TagKey<Item> mod(String path) {
            return BVItems.REGISTER.createTagKey(path);
        }
    }

    public static final class BlockItems {
        public static final BlockItemTagId WOOL_WALLS = mod("wool/walls");
        public static final BlockItemTagId CONCRETE_WALLS = mod("concrete/walls");

        private static BlockItemTagId mod(String path) {
            return new BlockItemTagId(Blocks.mod(path), Items.mod(path));
        }

        private static BlockItemTagId common(String path) {
            return BlockItemTagId.create(Identifier.fromNamespaceAndPath("c", path), Identifier.fromNamespaceAndPath("c", path));
        }
    }
}