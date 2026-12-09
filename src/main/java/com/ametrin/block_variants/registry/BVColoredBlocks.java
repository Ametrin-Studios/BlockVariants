package com.ametrin.block_variants.registry;

import com.ametrin.block_variants.BlockVariants;
import com.ametrinstudios.ametrin.data.DataProviderExtensions;
import com.ametrinstudios.ametrin.data.family.DeferredBlockFamily;
import com.ametrinstudios.ametrin.world.block.helper.BlockRegisterHelper;
import net.minecraft.data.BlockFamilies;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ColorCollection;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import static com.ametrinstudios.ametrin.data.family.FamilyPart.*;

public final class BVColoredBlocks {

    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(BlockVariants.MOD_ID);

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

    static {
        // update with the aliases in BVItems together!!
        // TODO: remove in 27.3
        for (var woolFamily : BlockFamilies.WOOL.asList()) {
            for (var variant : woolFamily.getVariants().entrySet()) {
                var key = DataProviderExtensions.getBlockKey(variant.getValue());
                REGISTER.addAlias(BlockVariants.locate(key.getPath()), key);
            }
        }
        for (var woolFamily : BlockFamilies.CONCRETE.asList()) {
            for (var variant : woolFamily.getVariants().entrySet()) {
                var key = DataProviderExtensions.getBlockKey(variant.getValue());
                REGISTER.addAlias(BlockVariants.locate(key.getPath()), key);
            }
        }
    }

    public static final ColorCollection<DeferredBlock<WallBlock>> WOOL_WALL = ColorCollection.zipMap(
            Blocks.WOOL, BVBlockItemIds.WOOL_WALL, (base, id) -> register(id.block().identifier().getPath(), WallBlock::new, base, BlockRegisterHelper::wallProperties, p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOL))
    );

    public static final ColorCollection<DeferredBlock<WallBlock>> CONCRETE_WALL = ColorCollection.zipMap(
            Blocks.CONCRETE, BVBlockItemIds.CONCRETE_WALL, (base, id) -> register(id.block().identifier().getPath(), WallBlock::new, base, BlockRegisterHelper::wallProperties, UnaryOperator.identity())
    );

    public static final DeferredBlockFamily TERRACOTTA = BVBuildingBlocks.FAMILIES.createForExisting(Blocks.TERRACOTTA, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .tag(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final ColorCollection<DeferredBlockFamily> DYED_TERRACOTTA = Blocks.DYED_TERRACOTTA.map(base ->
            BVBuildingBlocks.FAMILIES.createForExisting(base, family -> family
                    .with(STAIRS)
                    .with(SLAB)
                    .with(WALL)
                    // manually placed in the creative mode tab
                    .generateStonecutterRecipe()
                    .tag(BlockTags.MINEABLE_WITH_PICKAXE)
            )
    );

    public static final ColorCollection<DeferredBlockFamily> GLAZED_TERRACOTTA = Blocks.GLAZED_TERRACOTTA.map(base ->
            BVBuildingBlocks.FAMILIES.createForExisting(base, family -> family
                    .with(STAIRS)
                    .with(HORIZONTAL_ROTATED_SLAB)
                    .with(WALL)
                    // manually placed in the creative mode tab
                    .generateStonecutterRecipe()
                    .tag(BlockTags.MINEABLE_WITH_PICKAXE)
            )
    );

    private static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Block base, Function<Block, BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        return register(name, block, () -> properties.apply(base), itemProperties);
    }

    private static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        var registryObject = REGISTER.registerBlock(name, block, properties);
        BVItems.REGISTER.registerSimpleBlockItem(registryObject, itemProperties);
        return registryObject;
    }
}
