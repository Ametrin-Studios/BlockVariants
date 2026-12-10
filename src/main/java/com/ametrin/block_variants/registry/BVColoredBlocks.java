package com.ametrin.block_variants.registry;

import com.ametrinstudios.ametrin.data.family.DeferredBlockFamily;
import com.ametrinstudios.ametrin.world.block.helper.BlockRegisterHelper;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import static com.ametrinstudios.ametrin.data.family.FamilyPart.*;

public final class BVColoredBlocks {

    public static final List<DyeColor> GAMEPLAY_COLOR_ORDER = List.of(
            DyeColor.WHITE,
            DyeColor.LIGHT_GRAY,
            DyeColor.GRAY,
            DyeColor.BLACK,
            DyeColor.BROWN,
            DyeColor.RED,
            DyeColor.ORANGE,
            DyeColor.YELLOW,
            DyeColor.LIME,
            DyeColor.GREEN,
            DyeColor.CYAN,
            DyeColor.LIGHT_BLUE,
            DyeColor.BLUE,
            DyeColor.PURPLE,
            DyeColor.MAGENTA,
            DyeColor.PINK
    );

    public static final ColorCollection<DeferredBlock<WallBlock>> WOOL_WALL = ColorCollection.zipMap(
            Blocks.WOOL, BVBlockItemIds.WOOL_WALL, (base, id) -> register(id.block().identifier().getPath(), WallBlock::new, base, BlockRegisterHelper::wallProperties, p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOL))
    );

    public static final ColorCollection<DeferredBlockFamily> CONCRETE = Blocks.CONCRETE.map(base ->
            BVBlocks.FAMILIES.createForExisting(base, family -> family
                    .with(WALL)
                    .with(stoneButton(BlockSetType.STONE))
                    // manually placed in the creative mode tab
                    .generateStonecutterRecipe()
            )
    );

    public static final DeferredBlockFamily TERRACOTTA = BVBlocks.FAMILIES.createForExisting(Blocks.TERRACOTTA, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final ColorCollection<DeferredBlockFamily> DYED_TERRACOTTA = Blocks.DYED_TERRACOTTA.map(base ->
            BVBlocks.FAMILIES.createForExisting(base, family -> family
                    .with(STAIRS)
                    .with(SLAB)
                    .with(WALL)
                    .with(stoneButton(BlockSetType.STONE))
                    // manually placed in the creative mode tab
                    .generateStonecutterRecipe()
                    .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
            )
    );

    public static final ColorCollection<DeferredBlockFamily> GLAZED_TERRACOTTA = Blocks.GLAZED_TERRACOTTA.map(base ->
            BVBlocks.FAMILIES.createForExisting(base, family -> family
                    .with(STAIRS)
                    .with(HORIZONTAL_ROTATED_SLAB)
                    .with(WALL)
                    .with(stoneButton(BlockSetType.STONE))
                    // manually placed in the creative mode tab
                    .generateStonecutterRecipe()
                    .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
            )
    );

    private static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Block base, Function<Block, BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        return register(name, block, () -> properties.apply(base), itemProperties);
    }

    private static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        var registryObject = BVBlocks.REGISTER.registerBlock(name, block, properties);
        BVItems.REGISTER.registerSimpleBlockItem(registryObject, itemProperties);
        return registryObject;
    }

    static void init() {}
}
