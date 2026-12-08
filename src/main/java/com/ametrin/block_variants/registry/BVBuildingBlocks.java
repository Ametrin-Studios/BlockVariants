package com.ametrin.block_variants.registry;

import com.ametrin.block_variants.BlockVariants;
import com.ametrinstudios.ametrin.data.DataProviderExtensions;
import com.ametrinstudios.ametrin.data.family.BlockFamilyContainer;
import com.ametrinstudios.ametrin.data.family.DeferredBlockFamily;
import com.ametrinstudios.ametrin.data.family.FamilyPart;
import com.ametrinstudios.ametrin.util.WoodTypeCollection;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

import static com.ametrinstudios.ametrin.data.family.FamilyPart.*;
import static com.ametrinstudios.ametrin.world.block.helper.BlockRegisterHelper.fenceGateProperties;
import static com.ametrinstudios.ametrin.world.block.helper.BlockRegisterHelper.fenceProperties;

public final class BVBuildingBlocks {

    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(BlockVariants.MOD_ID);
    public static final BlockFamilyContainer FAMILIES = new BlockFamilyContainer(REGISTER, BVItems.REGISTER);

    static {
        REGISTER.addAlias(BlockVariants.locate("tuff_stairs"), DataProviderExtensions.getBlockKey(Blocks.TUFF_STAIRS));
        REGISTER.addAlias(BlockVariants.locate("tuff_slab"), DataProviderExtensions.getBlockKey(Blocks.TUFF_SLAB));
        REGISTER.addAlias(BlockVariants.locate("tuff_wall"), DataProviderExtensions.getBlockKey(Blocks.TUFF_WALL));
    }

    public static final DeferredBlock<? extends Block> QUARTZ_WALL = FAMILIES.createForExisting(Blocks.QUARTZ_BLOCK, family -> family.nameStem("quartz").with(WALL).dontGenerateModel().generateStonecutterRecipe()).pick(BlockFamily.Variant.WALL);
    public static final DeferredBlockFamily QUARTZ_BRICKS = FAMILIES.createForExisting(Blocks.QUARTZ_BRICKS, family -> family
            .nameStem("quartz_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );
    public static final DeferredBlock<? extends Block> SMOOTH_QUARTZ_WALL = FAMILIES.createForExisting(Blocks.SMOOTH_QUARTZ, family -> family.with(WALL).dontGenerateModel().generateStonecutterRecipe()).pick(BlockFamily.Variant.WALL);
    public static final DeferredBlockFamily CHISELED_QUARTZ_BLOCK = FAMILIES.createForExisting(Blocks.CHISELED_QUARTZ_BLOCK, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .dontGenerateModel()
            .generateStonecutterRecipe()
    );

    public static final DeferredBlockFamily NETHERRACK = FAMILIES.createForExisting(Blocks.NETHERRACK, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );

    public static final DeferredBlockFamily CRACKED_POLISHED_BLACKSTONE_BRICKS = FAMILIES.createForExisting(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, family -> family
            .nameStem("cracked_polished_blackstone_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );

    public static final DeferredBlockFamily BASALT = FAMILIES.createForExisting(Blocks.BASALT, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .dontGenerateModel()
            .generateStonecutterRecipe()
    );

    public static final DeferredBlockFamily POLISHED_BASALT = FAMILIES.createForExisting(Blocks.POLISHED_BASALT, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .dontGenerateModel()
            .generateStonecutterRecipe()
    );

    public static final DeferredBlockFamily SMOOTH_BASALT = FAMILIES.createForExisting(Blocks.SMOOTH_BASALT, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );

    public static final DeferredBlockFamily END_STONE = FAMILIES.createForExisting(Blocks.END_STONE, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );

    public static final DeferredBlockFamily DRIPSTONE_BLOCK = FAMILIES.createForExisting(Blocks.DRIPSTONE_BLOCK, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );
    public static final DeferredBlockFamily AMETHYST_BLOCK = FAMILIES.createForExisting(Blocks.AMETHYST_BLOCK, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
    );
    public static final DeferredBlockFamily CRACKED_STONE_BRICKS = FAMILIES.createForExisting(Blocks.CRACKED_STONE_BRICKS, family -> family
            .nameStem("cracked_stone_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );

    // log sets its map color based of the AXIS, so I have to ask it for its default map color
    public static final WoodTypeCollection<DeferredBlockFamily> LOG = WoodTypeCollection.VANILLA_OVERWORLD_LOGS.map((type, log) ->
            FAMILIES.createForExisting(log, f -> f
                    .with(STAIRS.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(FamilyPart.SLAB.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
                    .dontGenerateModel()
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> STRIPPED_LOG = WoodTypeCollection.VANILLA_OVERWORLD_STRIPPED_LOGS.map((type, log) ->
            FAMILIES.createForExisting(log, f -> f
                    .with(STAIRS.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(FamilyPart.SLAB.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
                    .dontGenerateModel()
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> STEM = WoodTypeCollection.VANILLA_NETHER_STEMS.map((type, log) ->
            FAMILIES.createForExisting(log, f -> f
                    .with(STAIRS)
                    .with(FamilyPart.SLAB)
                    .dontGenerateModel()
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> STRIPPED_STEM = WoodTypeCollection.VANILLA_NETHER_STRIPPED_STEMS.map((type, log) ->
            FAMILIES.createForExisting(log, f -> f
                    .with(STAIRS)
                    .with(FamilyPart.SLAB)
                    .dontGenerateModel()
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> WOOD = WoodTypeCollection.VANILLA_OVERWORLD_WOODS.map((type, wood) ->
            FAMILIES.createForExisting(wood, f -> f
                    .with(STAIRS.item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(HORIZONTAL_AXIS_ALIGNED_SLAB.item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
                    .with(WALL.item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(FENCE.item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(fenceGate(type).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .dontGenerateModel()
            )
    );

    // for some reason STRIPPED_MANGROVE_WOOD bases its mapColor choice on AXIS (but with the same result either way) so we do the same here
    public static final WoodTypeCollection<DeferredBlockFamily> STRIPPED_WOOD = WoodTypeCollection.VANILLA_OVERWORLD_STRIPPED_WOODS.map((type, wood) ->
            FAMILIES.createForExisting(wood, f -> f
                    .with(STAIRS.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(HORIZONTAL_AXIS_ALIGNED_SLAB.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
                    .with(WALL.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(FENCE.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(fenceGate(type).modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .dontGenerateModel()
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> HYPHAE = WoodTypeCollection.VANILLA_NETHER_HYPHAES.map((type, wood) ->
            FAMILIES.createForExisting(wood, f -> f
                    .with(STAIRS)
                    .with(HORIZONTAL_AXIS_ALIGNED_SLAB)
                    .with(WALL)
                    .with(FENCE)
                    .with(fenceGate(type))
                    .dontGenerateModel()
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> STRIPPED_HYPHAE = WoodTypeCollection.VANILLA_NETHER_STRIPPED_HYPHAES.map((type, wood) ->
            FAMILIES.createForExisting(wood, f -> f
                    .with(STAIRS)
                    .with(HORIZONTAL_AXIS_ALIGNED_SLAB)
                    .with(WALL)
                    .with(FENCE)
                    .with(fenceGate(type))
                    .dontGenerateModel()
            )
    );

    public static final DeferredBlockFamily BAMBOO_BLOCK = FAMILIES.createForExisting(Blocks.BAMBOO_BLOCK, family -> family
            .with(STAIRS.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(SLAB.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
            .with(WALL.modifyProperties((base, properties) -> properties.mapColor(MapColor.PLANT)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(FENCE.modifyProperties((base, properties) -> fenceGateProperties(base).mapColor(MapColor.PLANT)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(fenceGate(WoodType.BAMBOO).modifyProperties((base, properties) -> fenceGateProperties(base).mapColor(MapColor.PLANT)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .dontGenerateModel() // models are generated manually using the log texture mapping
    );
    public static final DeferredBlockFamily STRIPPED_BAMBOO_BLOCK = FAMILIES.createForExisting(Blocks.STRIPPED_BAMBOO_BLOCK, family -> family
            .with(STAIRS.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(SLAB.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
            .with(WALL.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(FENCE.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(fenceGate(WoodType.BAMBOO).modifyProperties((base, properties) -> fenceGateProperties(base).mapColor(MapColor.COLOR_YELLOW).forceSolidOn()).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .dontGenerateModel() // models are generated manually using the log texture mapping
    );

    public static final DeferredBlockFamily CALCITE = FAMILIES.createForExisting(Blocks.CALCITE, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );

    public static final DeferredBlockFamily DEEPSLATE = FAMILIES.createForExisting(Blocks.DEEPSLATE, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );
    public static final DeferredBlockFamily CRACKED_DEEPSLATE_BRICKS = FAMILIES.createForExisting(Blocks.CRACKED_DEEPSLATE_BRICKS, family -> family
            .nameStem("cracked_deepslate_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );
    public static final DeferredBlockFamily CRACKED_DEEPSLATE_TILES = FAMILIES.createForExisting(Blocks.CRACKED_DEEPSLATE_TILES, family -> family
            .nameStem("cracked_deepslate_tile")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );

    public static final DeferredBlock<FenceGateBlock> NETHER_BRICK_FENCE_GATE = register("nether_brick_fence_gate", prop -> new FenceGateBlock(WoodType.CRIMSON, prop), () -> fenceGateProperties(Blocks.NETHER_BRICK_FENCE).forceSolidOn()); // TODO: fix wood type

    public static final DeferredBlockFamily CRACKED_NETHER_BRICKS = FAMILIES.createForExisting(Blocks.CRACKED_NETHER_BRICKS, family -> family
            .nameStem("cracked_nether_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
            .dontGenerateModel() // models are generated manually in BVModelProvider to also add the fence and fence gate
    );
    public static final DeferredBlock<FenceBlock> CRACKED_NETHER_BRICK_FENCE = register("cracked_nether_brick_fence", FenceBlock::new, () -> fenceProperties(Blocks.CRACKED_NETHER_BRICKS));
    public static final DeferredBlock<FenceGateBlock> CRACKED_NETHER_BRICK_FENCE_GATE = register("cracked_nether_brick_fence_gate", prop -> new FenceGateBlock(WoodType.OAK, prop), () -> fenceGateProperties(Blocks.CRACKED_NETHER_BRICKS));

    public static final DeferredBlock<FenceBlock> RED_NETHER_BRICK_FENCE = register("red_nether_brick_fence", FenceBlock::new, () -> fenceProperties(Blocks.RED_NETHER_BRICKS));
    public static final DeferredBlock<FenceGateBlock> RED_NETHER_BRICK_FENCE_GATE = register("red_nether_brick_fence_gate", prop -> new FenceGateBlock(WoodType.OAK, prop), () -> fenceGateProperties(Blocks.RED_NETHER_BRICKS));
    public static final DeferredBlockFamily RED_NETHER_BRICKS = FAMILIES.createForExisting(Blocks.RED_NETHER_BRICKS, family -> family
            .with(FamilyPart.existing(BlockFamily.Variant.FENCE, RED_NETHER_BRICK_FENCE))
            .with(FamilyPart.existing(BlockFamily.Variant.FENCE_GATE, RED_NETHER_BRICK_FENCE_GATE))
            .dontGenerateCraftingRecipe() // fence recipes are generated manually in BVRecipeProvider
    );

    public static final DeferredBlockFamily OBSIDIAN = FAMILIES.createForExisting(Blocks.OBSIDIAN, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
    );

    public static final DeferredBlockFamily CRYING_OBSIDIAN = FAMILIES.createForExisting(Blocks.CRYING_OBSIDIAN, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
    );

    public static final DeferredBlockFamily PACKED_MUD = FAMILIES.createForExisting(Blocks.PACKED_MUD, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .generateStonecutterRecipe()
    );

    public static final List<WoodTypeCollection<DeferredBlockFamily>> ALL_WOODEN = List.of(
            LOG, WOOD, STEM, HYPHAE,
            STRIPPED_LOG, STRIPPED_WOOD, STRIPPED_STEM, STRIPPED_HYPHAE
    );

    public static Stream<DeferredBlock<? extends Block>> queryWooden(Set<WoodType> types) {
        return ALL_WOODEN.stream().mapMulti((node, yield)
                -> node.forEach((type, family) -> {
            if (types.contains(type)) {
                family.set().variants().values().forEach(yield);
            }
        }));
    }

    private static <T extends Block> DeferredBlock<T> register(String name, BiFunction<BlockState, BlockBehaviour.Properties, T> block, Block base, Function<Block, BlockBehaviour.Properties> properties) {
        return register(name, block, base, properties, UnaryOperator.identity());
    }

    private static <T extends Block> DeferredBlock<T> register(String name, BiFunction<BlockState, BlockBehaviour.Properties, T> block, Block base, Function<Block, BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        return register(name, prop -> block.apply(base.defaultBlockState(), prop), () -> properties.apply(base), itemProperties);
    }

    private static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Block base, Function<Block, BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        return register(name, block, () -> properties.apply(base), itemProperties);
    }

    private static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties) {
        return register(name, block, properties, UnaryOperator.identity());
    }

    private static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties, UnaryOperator<Item.Properties> itemProperties) {
        var registryObject = REGISTER.registerBlock(name, block, properties);
        BVItems.REGISTER.registerSimpleBlockItem(registryObject, itemProperties);
        return registryObject;
    }
}