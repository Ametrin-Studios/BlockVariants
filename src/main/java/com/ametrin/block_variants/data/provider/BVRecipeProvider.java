package com.ametrin.block_variants.data.provider;

import com.ametrin.block_variants.BlockVariants;
import com.ametrin.block_variants.registry.BVBlocks;
import com.ametrin.block_variants.registry.BVColoredBlocks;
import com.ametrin.block_variants.registry.BVTags;
import com.ametrinstudios.ametrin.data.family.BlockVariantSet;
import com.ametrinstudios.ametrin.data.family.DeferredBlockFamily;
import com.ametrinstudios.ametrin.data.provider.ExtendedRecipeProvider;
import com.ametrinstudios.ametrin.util.WoodTypeCollection;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ColorCollection;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Set;

public final class BVRecipeProvider extends ExtendedRecipeProvider {
    public BVRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(BlockVariants.MOD_ID, recipeOutput, advancementOutput, BVBlocks.FAMILIES.values().map(DeferredBlockFamily::toVanilla));
    }

    @Override
    @ParametersAreNonnullByDefault
    protected void buildRecipes() {
        generateForEnabledFamilies(BVBlocks.FAMILIES.values());

        family(BVBlocks.STONE)
                .generateSmeltingConversions(BlockFamilies.COBBLESTONE)
        ;

        family(BVBlocks.SMOOTH_STONE)
                .generateSmeltingConversions(BlockFamilies.STONE)
                .generateSmeltingConversions(BVBlocks.STONE.toVanilla())
        ;

        smelting(RecipeCategory.BUILDING_BLOCKS, Blocks.STONE_STAIRS, Blocks.COBBLESTONE_STAIRS);
        smelting(RecipeCategory.BUILDING_BLOCKS, Blocks.STONE_SLAB, Blocks.COBBLESTONE_SLAB);
        smelting(RecipeCategory.BUILDING_BLOCKS, Blocks.SMOOTH_STONE_SLAB, Blocks.STONE_SLAB);

        family(BVBlocks.CUT_SANDSTONE.toVanilla())
                .generateStonecuttingConversions(BlockFamilies.SANDSTONE)
        ;

        family(BVBlocks.CUT_RED_SANDSTONE.toVanilla())
                .generateStonecuttingConversions(BlockFamilies.RED_SANDSTONE)
        ;


        family(BVBlocks.SMOOTH_SANDSTONE)
                .generateSmeltingConversions(BlockFamilies.SANDSTONE)
        ;
        family(BVBlocks.SMOOTH_RED_SANDSTONE)
                .generateSmeltingConversions(BlockFamilies.RED_SANDSTONE)
        ;

        stonecutting(RecipeCategory.BUILDING_BLOCKS, Blocks.POLISHED_GRANITE_STAIRS, Blocks.GRANITE_STAIRS, 1);
        stonecutting(RecipeCategory.BUILDING_BLOCKS, Blocks.POLISHED_GRANITE_SLAB, Blocks.GRANITE_SLAB, 1);
        family(BVBlocks.POLISHED_GRANITE)
                .generateStonecuttingConversions(BlockFamilies.GRANITE)
        ;
        stonecutting(RecipeCategory.BUILDING_BLOCKS, Blocks.POLISHED_DIORITE_STAIRS, Blocks.DIORITE_STAIRS, 1);
        stonecutting(RecipeCategory.BUILDING_BLOCKS, Blocks.POLISHED_DIORITE_SLAB, Blocks.DIORITE_SLAB, 1);
        family(BVBlocks.POLISHED_DIORITE)
                .generateStonecuttingConversions(BlockFamilies.DIORITE)
        ;
        stonecutting(RecipeCategory.BUILDING_BLOCKS, Blocks.POLISHED_ANDESITE_STAIRS, Blocks.ANDESITE_STAIRS, 1);
        stonecutting(RecipeCategory.BUILDING_BLOCKS, Blocks.POLISHED_ANDESITE_SLAB, Blocks.ANDESITE_SLAB, 1);
        family(BVBlocks.POLISHED_ANDESITE)
                .generateStonecuttingConversions(BlockFamilies.ANDESITE)
        ;

        stonecutting(RecipeCategory.REDSTONE, Blocks.STONE_BUTTON, Blocks.STONE, 1);
        button(Blocks.STONE_BUTTON, Blocks.CRACKED_STONE_BRICKS, true);
        button(BVBlocks.SMOOTH_SANDSTONE.pick(BlockFamily.Variant.BUTTON), Blocks.SANDSTONE, true);
        button(BVBlocks.SMOOTH_SANDSTONE.pick(BlockFamily.Variant.BUTTON), Blocks.CUT_SANDSTONE, true);
        button(BVBlocks.SMOOTH_RED_SANDSTONE.pick(BlockFamily.Variant.BUTTON), Blocks.RED_SANDSTONE, true);
        button(BVBlocks.SMOOTH_RED_SANDSTONE.pick(BlockFamily.Variant.BUTTON), Blocks.CUT_RED_SANDSTONE, true);
        button(BVBlocks.DEEPSLATE.pick(BlockFamily.Variant.BUTTON), Blocks.COBBLED_DEEPSLATE, true);
        button(BVBlocks.DEEPSLATE_BRICKS.pick(BlockFamily.Variant.BUTTON), Blocks.CRACKED_DEEPSLATE_BRICKS, true);
        button(BVBlocks.DEEPSLATE_TILES.pick(BlockFamily.Variant.BUTTON), Blocks.CRACKED_DEEPSLATE_TILES, true);
        button(BVBlocks.MUD_BRICKS.pick(BlockFamily.Variant.BUTTON), Blocks.PACKED_MUD, true);

        button(BVBlocks.SMOOTH_QUARTZ.pick(BlockFamily.Variant.BUTTON), Blocks.QUARTZ_BLOCK, true);
        family(BVBlocks.QUARTZ_BRICKS.toVanilla())
                .generateStonecuttingConversions(BlockFamilies.QUARTZ)
        ;
        stonecutting(RecipeCategory.DECORATIONS, BVBlocks.QUARTZ_BRICKS.set().pick(BlockFamily.Variant.WALL), BVBlocks.QUARTZ.pick(BlockFamily.Variant.WALL), 1);
        smelting(RecipeCategory.BUILDING_BLOCKS, Blocks.SMOOTH_QUARTZ_STAIRS, Blocks.QUARTZ_STAIRS);
        smelting(RecipeCategory.BUILDING_BLOCKS, Blocks.SMOOTH_QUARTZ_SLAB, Blocks.QUARTZ_SLAB);
        smelting(RecipeCategory.DECORATIONS, BVBlocks.SMOOTH_QUARTZ.pick(BlockFamily.Variant.WALL), BVBlocks.QUARTZ.pick(BlockFamily.Variant.WALL));
        family(BVBlocks.CHISELED_QUARTZ_BLOCK.toVanilla())
                .generateStonecuttingConversions(BlockFamilies.QUARTZ)
        ;
        stonecutting(RecipeCategory.DECORATIONS, BVBlocks.CHISELED_QUARTZ_BLOCK.pick(BlockFamily.Variant.WALL), BVBlocks.QUARTZ.pick(BlockFamily.Variant.WALL), 1);

        button(Blocks.POLISHED_BLACKSTONE_BUTTON, Blocks.BLACKSTONE, true);
        button(Blocks.POLISHED_BLACKSTONE_BUTTON, Blocks.POLISHED_BLACKSTONE_BRICKS, true);
        button(Blocks.POLISHED_BLACKSTONE_BUTTON, Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, true);
        family(BVBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS.toVanilla())
                .generateSmeltingConversions(BlockFamilies.POLISHED_BLACKSTONE_BRICKS)
        ;
        generateStonecuttingConversionRecipes(BlockFamilies.POLISHED_BLACKSTONE, BlockFamilies.BLACKSTONE, DEFAULT_FEATURE_FLAG_SET);
        generateStonecuttingConversionRecipes(BlockFamilies.POLISHED_BLACKSTONE_BRICKS, BlockFamilies.BLACKSTONE, DEFAULT_FEATURE_FLAG_SET);
        generateStonecuttingConversionRecipes(BlockFamilies.POLISHED_BLACKSTONE_BRICKS, BlockFamilies.POLISHED_BLACKSTONE, DEFAULT_FEATURE_FLAG_SET);

        family(BVBlocks.POLISHED_BASALT.toVanilla())
                .generateStonecuttingConversions(BVBlocks.BASALT.toVanilla())
        ;

        button(BVBlocks.SMOOTH_BASALT.pick(BlockFamily.Variant.BUTTON), Blocks.BASALT, true);
        button(BVBlocks.SMOOTH_BASALT.pick(BlockFamily.Variant.BUTTON), Blocks.POLISHED_BASALT, true);
        family(BVBlocks.SMOOTH_BASALT)
                .generateSmeltingConversions(BVBlocks.BASALT.toVanilla())
        ;

        WoodTypeCollection.zipCommonApply(BVBlocks.LOG, BVBlocks.WOOD, (_, log, wood) -> {
            wallFenceFenceGate(wood.pick(BlockFamily.Variant.WALL), wood.pick(BlockFamily.Variant.FENCE), wood.pick(BlockFamily.Variant.FENCE_GATE), log.baseBlock(), false);
            button(wood.pick(BlockFamily.Variant.BUTTON), log.baseBlock(), false);
        });

        WoodTypeCollection.zipCommonApply(BVBlocks.STRIPPED_LOG, BVBlocks.STRIPPED_WOOD, (_, log, wood) -> {
            wallFenceFenceGate(wood.pick(BlockFamily.Variant.WALL), wood.pick(BlockFamily.Variant.FENCE), wood.pick(BlockFamily.Variant.FENCE_GATE), log.baseBlock(), false);
            button(wood.pick(BlockFamily.Variant.BUTTON), log.baseBlock(), false);
        });

        WoodTypeCollection.zipCommonApply(BVBlocks.STEM, BVBlocks.HYPHAE, (_, log, wood) -> {
            wallFenceFenceGate(wood.pick(BlockFamily.Variant.WALL), wood.pick(BlockFamily.Variant.FENCE), wood.pick(BlockFamily.Variant.FENCE_GATE), log.baseBlock(), false);
            button(wood.pick(BlockFamily.Variant.BUTTON), log.baseBlock(), false);
        });

        WoodTypeCollection.zipCommonApply(BVBlocks.STRIPPED_STEM, BVBlocks.STRIPPED_HYPHAE, (_, log, wood) -> {
            wallFenceFenceGate(wood.pick(BlockFamily.Variant.WALL), wood.pick(BlockFamily.Variant.FENCE), wood.pick(BlockFamily.Variant.FENCE_GATE), log.baseBlock(), false);
            button(wood.pick(BlockFamily.Variant.BUTTON), log.baseBlock(), false);
        });

        netherFenceGate(BVBlocks.NETHER_BRICKS.pick(BlockFamily.Variant.FENCE_GATE), Blocks.NETHER_BRICKS);
        button(BVBlocks.NETHER_BRICKS.pick(BlockFamily.Variant.BUTTON), Blocks.NETHER_BRICKS);
        button(BVBlocks.NETHER_BRICKS.pick(BlockFamily.Variant.BUTTON), Blocks.CRACKED_NETHER_BRICKS);
        family(BVBlocks.CRACKED_NETHER_BRICKS)
                .generateIgnoring(Set.of(BlockFamily.Variant.FENCE, BlockFamily.Variant.FENCE_GATE))
        ;
        netherFence(BVBlocks.CRACKED_NETHER_BRICKS.pick(BlockFamily.Variant.FENCE), Blocks.CRACKED_NETHER_BRICKS);
        netherFenceGate(BVBlocks.CRACKED_NETHER_BRICKS.pick(BlockFamily.Variant.FENCE_GATE), Blocks.CRACKED_NETHER_BRICKS);
        netherFence(BVBlocks.RED_NETHER_BRICKS.pick(BlockFamily.Variant.FENCE), Blocks.RED_NETHER_BRICKS);
        netherFenceGate(BVBlocks.RED_NETHER_BRICKS.pick(BlockFamily.Variant.FENCE_GATE), Blocks.RED_NETHER_BRICKS);

        ColorCollection.VALUES.forEach(color -> {
            family(BVColoredBlocks.GLAZED_TERRACOTTA.pick(color))
                    .generateSmeltingConversions(BVColoredBlocks.DYED_TERRACOTTA.pick(color).toVanilla())
            ;
        });

        ColorCollection.zipApply(Items.DYE, BVColoredBlocks.DYED_TERRACOTTA, (dye, family) -> {
            BlockVariantSet.zipCommonVariantsApply(family.set(), BVColoredBlocks.TERRACOTTA.set(), (variant, dyed, base) -> {
                dyeing8(RecipeCategory.BUILDING_BLOCKS, dyed, base, dye, "stained_terracotta_" + variant.getRecipeGroup());
            });

        });

        ColorCollection.zipApply(Blocks.WOOL, BVColoredBlocks.WOOL_WALL, (base, wall) -> wall(wall, base, false));
        ColorCollection.zipApply(Items.DYE, BVColoredBlocks.WOOL_WALL, (dyeItem, result) -> {
            shapeless(RecipeCategory.DECORATIONS, result).requires(BVTags.Items.WOOL_WALLS).requires(dyeItem).group("dye_wool_walls").unlockedBy("has_needed_dye", has(dyeItem)).save(output, dyeingRecipeID(result, dyeItem));
        });

        ColorCollection.zipApply(Blocks.CONCRETE, BVColoredBlocks.CONCRETE_WALL, (base, wall) -> wall(wall, base, true));
        // concrete cannot be dyed, only powdered concrete

        shaped(RecipeCategory.DECORATIONS, BVBlocks.GOLD_BARS, 16)
                .define('#', Items.GOLD_INGOT)
                .pattern("###")
                .pattern("###")
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(output);

        shaped(RecipeCategory.DECORATIONS, BVBlocks.GOLD_CHAIN)
                .define('I', Items.GOLD_INGOT)
                .define('N', Items.GOLD_NUGGET)
                .pattern("N")
                .pattern("I")
                .pattern("N")
                .unlockedBy("has_gold_nugget", has(Items.GOLD_NUGGET))
                .unlockedBy("has_gold_ingot", has(Items.GOLD_INGOT))
                .save(output);

        grate(BVBlocks.GOLD_GRATE.get(), Blocks.GOLD_BLOCK);

        {
            shaped(RecipeCategory.REDSTONE, Blocks.DROPPER, 1)
                    .define('#', BVTags.Items.STONE_CRAFTING)
                    .define('+', Items.REDSTONE)
                    .pattern("###")
                    .pattern("# #")
                    .pattern("#+#")
                    .unlockedBy("has_redstone", has(Items.REDSTONE))
                    .save(output, recipeID(Blocks.DROPPER));

            shaped(RecipeCategory.REDSTONE, Blocks.DISPENSER, 1)
                    .define('#', BVTags.Items.STONE_CRAFTING)
                    .define('+', Items.REDSTONE)
                    .define('(', Items.BOW)
                    .pattern("###")
                    .pattern("#(#")
                    .pattern("#+#")
                    .unlockedBy("has_bow", has(Items.BOW))
                    .save(output, recipeID(Blocks.DISPENSER));

            shaped(RecipeCategory.DECORATIONS, Blocks.FURNACE, 1)
                    .define('#', BVTags.Items.STONE_CRAFTING)
                    .pattern("###")
                    .pattern("# #")
                    .pattern("###")
                    .unlockedBy("has_stone", has(BVTags.Items.STONE_CRAFTING))
                    .save(output, recipeID(Blocks.FURNACE));

            shaped(RecipeCategory.DECORATIONS, Blocks.STONECUTTER, 1)
                    .define('#', BVTags.Items.STONE_CRAFTING)
                    .define('+', Items.IRON_INGOT)
                    .pattern(" + ")
                    .pattern("###")
                    .unlockedBy("has_stone", has(BVTags.Items.STONE_CRAFTING))
                    .save(output, recipeID(Blocks.STONECUTTER));

            shaped(RecipeCategory.REDSTONE, Blocks.LEVER, 1)
                    .define('|', Items.STICK)
                    .define('#', BVTags.Items.STONE_CRAFTING)
                    .pattern("|")
                    .pattern("#")
                    .unlockedBy("has_stone", has(BVTags.Items.STONE_CRAFTING))
                    .save(output, recipeID(Blocks.LEVER));

            shaped(RecipeCategory.REDSTONE, Blocks.PISTON, 1)
                    .define('#', BVTags.Items.STONE_CRAFTING)
                    .define('W', ItemTags.PLANKS)
                    .define('N', Items.IRON_INGOT)
                    .define('I', Items.REDSTONE)
                    .pattern("WWW")
                    .pattern("#N#")
                    .pattern("#I#")
                    .unlockedBy("has_stone", has(BVTags.Items.STONE_CRAFTING))
                    .save(output, recipeID(Blocks.PISTON));
        } // Recipe overrides
    }

    public void wallFenceFenceGate(ItemLike wall, ItemLike fence, ItemLike fenceGate, ItemLike material, boolean hasStonecutting) {
        wall(wall, material, hasStonecutting);
        fence(fence, material);
        fenceGate(fenceGate, material);
    }

    private void smelting(RecipeCategory category, ItemLike result, ItemLike ingredient) {
        smelting(category, result, ingredient, 0.1f, 200);
    }

    private static ResourceKey<Recipe<?>> recipeID(ItemLike item) {
        return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(BlockVariants.MOD_ID, getItemName(item)));
    }
}