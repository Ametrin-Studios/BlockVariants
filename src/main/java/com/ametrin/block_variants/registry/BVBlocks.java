package com.ametrin.block_variants.registry;

import com.ametrin.block_variants.BlockVariants;
import com.ametrin.block_variants.data.ButtonData;
import com.ametrinstudios.ametrin.data.DataProviderExtensions;
import com.ametrinstudios.ametrin.data.family.BlockFamilyContainer;
import com.ametrinstudios.ametrin.data.family.DeferredBlockFamily;
import com.ametrinstudios.ametrin.data.family.FamilyPart;
import com.ametrinstudios.ametrin.data.family.TagMaterial;
import com.ametrinstudios.ametrin.util.WoodTypeCollection;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static com.ametrinstudios.ametrin.data.family.FamilyPart.*;
import static com.ametrinstudios.ametrin.world.block.helper.BlockRegisterHelper.fenceGateProperties;
import static net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy;

public final class BVBlocks {

    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(BlockVariants.MOD_ID);
    public static final BlockFamilyContainer FAMILIES = new BlockFamilyContainer(REGISTER, BVItems.REGISTER);

    static {
        // update with the aliases in BVItems together!!
        // TODO: remove in 27.1
        REGISTER.addAlias(BlockVariants.locate("tuff_stairs"), DataProviderExtensions.getBlockKey(Blocks.TUFF_STAIRS));
        REGISTER.addAlias(BlockVariants.locate("tuff_slab"), DataProviderExtensions.getBlockKey(Blocks.TUFF_SLAB));
        REGISTER.addAlias(BlockVariants.locate("tuff_wall"), DataProviderExtensions.getBlockKey(Blocks.TUFF_WALL));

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

        // TODO: remove in 27.4
        REGISTER.addAlias(BlockVariants.locate("amethyst_block_stairs"), BlockVariants.locate("amethyst_stairs"));
        REGISTER.addAlias(BlockVariants.locate("amethyst_block_slab"), BlockVariants.locate("amethyst_slab"));
        REGISTER.addAlias(BlockVariants.locate("amethyst_block_wall"), BlockVariants.locate("amethyst_wall"));
        REGISTER.addAlias(BlockVariants.locate("calcite_stairs"), DataProviderExtensions.getBlockKey(Blocks.CALCITE_STAIRS));
        REGISTER.addAlias(BlockVariants.locate("calcite_slab"), DataProviderExtensions.getBlockKey(Blocks.CALCITE_SLAB));
        REGISTER.addAlias(BlockVariants.locate("calcite_wall"), DataProviderExtensions.getBlockKey(Blocks.CALCITE_WALL));
    }


    public static final DeferredBlockFamily STONE = BVBlocks.FAMILIES.createForExisting(Blocks.STONE, family -> family
            .with(WALL)
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );
    public static final DeferredBlockFamily SMOOTH_STONE = BVBlocks.FAMILIES.createForExisting(Blocks.SMOOTH_STONE, family -> family
            .with(STAIRS)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .dontGenerateModel()
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily POLISHED_GRANITE = BVBlocks.FAMILIES.createForExisting(Blocks.POLISHED_GRANITE, family -> family
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );
    public static final DeferredBlockFamily POLISHED_DIORITE = BVBlocks.FAMILIES.createForExisting(Blocks.POLISHED_DIORITE, family -> family
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );
    public static final DeferredBlockFamily POLISHED_ANDESITE = BVBlocks.FAMILIES.createForExisting(Blocks.POLISHED_ANDESITE, family -> family
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily PRISMARINE_BRICKS = BVBlocks.FAMILIES.createForExisting(Blocks.PRISMARINE_BRICKS, family -> family
            .nameStem("prismarine_brick")
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );
    public static final DeferredBlockFamily DARK_PRISMARINE = BVBlocks.FAMILIES.createForExisting(Blocks.DARK_PRISMARINE, family -> family
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily CUT_SANDSTONE = BVBlocks.FAMILIES.createForExisting(Blocks.CUT_SANDSTONE, family -> family
            .with(STAIRS)
            .with(WALL)
            // manually placed in the creative mode tab
            .dontGenerateModel() // needs custom texture mapping
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily CUT_RED_SANDSTONE = BVBlocks.FAMILIES.createForExisting(Blocks.CUT_RED_SANDSTONE, family -> family
            .with(STAIRS)
            .with(WALL)
            // manually placed in the creative mode tab
            .dontGenerateModel() // needs custom texture mapping
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily SMOOTH_SANDSTONE = BVBlocks.FAMILIES.createForExisting(Blocks.SMOOTH_SANDSTONE, family -> family
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );
    public static final DeferredBlockFamily SMOOTH_RED_SANDSTONE = BVBlocks.FAMILIES.createForExisting(Blocks.SMOOTH_RED_SANDSTONE, family -> family
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily DRIPSTONE_BLOCK = FAMILIES.createForExisting(Blocks.DRIPSTONE_BLOCK, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily AMETHYST_BLOCK = FAMILIES.createForExisting(Blocks.AMETHYST_BLOCK, family -> family
            .nameStem("amethyst")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BVBlockSetTypes.AMETHYST))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
            .tagBlocks(BlockTags.CRYSTAL_SOUND_BLOCKS)
            .tagBlocks(BlockTags.VIBRATION_RESONATORS)
    );

    public static final DeferredBlockFamily CRACKED_STONE_BRICKS = FAMILIES.createForExisting(Blocks.CRACKED_STONE_BRICKS, family -> family
            .nameStem("cracked_stone_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    // log sets its map color based of the AXIS, so I have to ask it for its default map color
    public static final WoodTypeCollection<DeferredBlockFamily> LOG = WoodTypeCollection.VANILLA_OVERWORLD_LOGS.map((type, log) ->
            FAMILIES.createForExisting(log, f -> f
                    .with(STAIRS.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(FamilyPart.SLAB.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
                    .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
                    .dontGenerateModel()
                    .preferredTagMaterial(TagMaterial.WOODEN)
                    .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> STRIPPED_LOG = WoodTypeCollection.VANILLA_OVERWORLD_STRIPPED_LOGS.map((type, log) ->
            FAMILIES.createForExisting(log, f -> f
                    .with(STAIRS.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(FamilyPart.SLAB.modifyProperties((base, properties) -> properties.mapColor(base.defaultMapColor())).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
                    .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
                    .dontGenerateModel()
                    .preferredTagMaterial(TagMaterial.WOODEN)
                    .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> STEM = WoodTypeCollection.VANILLA_NETHER_STEMS.map((type, log) ->
            FAMILIES.createForExisting(log, f -> f
                    .with(STAIRS)
                    .with(FamilyPart.SLAB)
                    .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
                    .dontGenerateModel()
                    .preferredTagMaterial(TagMaterial.WOODEN)
                    .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
                    .tagItems(ItemTags.NON_FLAMMABLE_WOOD)
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> STRIPPED_STEM = WoodTypeCollection.VANILLA_NETHER_STRIPPED_STEMS.map((type, log) ->
            FAMILIES.createForExisting(log, f -> f
                    .with(STAIRS)
                    .with(FamilyPart.SLAB)
                    .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
                    .dontGenerateModel()
                    .preferredTagMaterial(TagMaterial.WOODEN)
                    .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
                    .tagItems(ItemTags.NON_FLAMMABLE_WOOD)
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> WOOD = WoodTypeCollection.VANILLA_OVERWORLD_WOODS.map((type, wood) ->
            FAMILIES.createForExisting(wood, f -> f
                    .with(STAIRS.item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(HORIZONTAL_AXIS_ALIGNED_SLAB.item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
                    .with(WALL.item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(FENCE.item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(fenceGate(type).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
                    .with(woodenButton(WoodTypeCollection.VANILLA_BLOCK_SET_TYPES.pick(type).orElseThrow()).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL)))
                    .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
                    .dontGenerateModel()
                    .preferredTagMaterial(TagMaterial.WOODEN)
                    .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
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
                    .with(woodenButton(WoodTypeCollection.VANILLA_BLOCK_SET_TYPES.pick(type).orElseThrow()).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL)))
                    .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
                    .dontGenerateModel()
                    .preferredTagMaterial(TagMaterial.WOODEN)
                    .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> HYPHAE = WoodTypeCollection.VANILLA_NETHER_HYPHAES.map((type, wood) ->
            FAMILIES.createForExisting(wood, f -> f
                    .with(STAIRS)
                    .with(HORIZONTAL_AXIS_ALIGNED_SLAB)
                    .with(WALL)
                    .with(FENCE)
                    .with(fenceGate(type))
                    .with(woodenButton(WoodTypeCollection.VANILLA_BLOCK_SET_TYPES.pick(type).orElseThrow()))
                    .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
                    .dontGenerateModel()
                    .preferredTagMaterial(TagMaterial.WOODEN)
                    .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
                    .tagItems(ItemTags.NON_FLAMMABLE_WOOD)
            )
    );

    public static final WoodTypeCollection<DeferredBlockFamily> STRIPPED_HYPHAE = WoodTypeCollection.VANILLA_NETHER_STRIPPED_HYPHAES.map((type, wood) ->
            FAMILIES.createForExisting(wood, f -> f
                    .with(STAIRS)
                    .with(HORIZONTAL_AXIS_ALIGNED_SLAB)
                    .with(WALL)
                    .with(FENCE)
                    .with(fenceGate(type))
                    .with(woodenButton(WoodTypeCollection.VANILLA_BLOCK_SET_TYPES.pick(type).orElseThrow()))
                    .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
                    .dontGenerateModel()
                    .preferredTagMaterial(TagMaterial.WOODEN)
                    .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
                    .tagItems(ItemTags.NON_FLAMMABLE_WOOD)
            )
    );

    public static final DeferredBlockFamily BAMBOO_BLOCK = FAMILIES.createForExisting(Blocks.BAMBOO_BLOCK, family -> family
            .with(STAIRS.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(SLAB.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
            .with(WALL.modifyProperties((base, properties) -> properties.mapColor(MapColor.PLANT)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(FENCE.modifyProperties((base, properties) -> fenceGateProperties(base).mapColor(MapColor.PLANT)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(fenceGate(WoodType.BAMBOO).modifyProperties((base, properties) -> fenceGateProperties(base).mapColor(MapColor.PLANT)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(woodenButton(BlockSetType.BAMBOO).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL)))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .dontGenerateModel() // generated manually using the log texture mapping
            .preferredTagMaterial(TagMaterial.WOODEN)
            .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
    );
    public static final DeferredBlockFamily STRIPPED_BAMBOO_BLOCK = FAMILIES.createForExisting(Blocks.STRIPPED_BAMBOO_BLOCK, family -> family
            .with(STAIRS.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(SLAB.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_SLABS)))
            .with(WALL.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(FENCE.modifyProperties((base, properties) -> properties.mapColor(MapColor.COLOR_YELLOW)).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(fenceGate(WoodType.BAMBOO).modifyProperties((base, properties) -> fenceGateProperties(base).mapColor(MapColor.COLOR_YELLOW).forceSolidOn()).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS)))
            .with(woodenButton(BlockSetType.BAMBOO).item(p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL)))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .dontGenerateModel() // generated manually using the log texture mapping
            .preferredTagMaterial(TagMaterial.WOODEN)
            .tagBlocks(BlockTags.MINEABLE_WITH_AXE)
    );

    public static final DeferredBlockFamily DEEPSLATE = FAMILIES.createForExisting(Blocks.DEEPSLATE, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );
    public static final DeferredBlockFamily DEEPSLATE_BRICKS = FAMILIES.createForExisting(Blocks.DEEPSLATE_BRICKS, family -> family
            .nameStem("deepslate_brick")
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
    );
    public static final DeferredBlockFamily CRACKED_DEEPSLATE_BRICKS = FAMILIES.createForExisting(Blocks.CRACKED_DEEPSLATE_BRICKS, family -> family
            .nameStem("cracked_deepslate_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );
    public static final DeferredBlockFamily DEEPSLATE_TILES = FAMILIES.createForExisting(Blocks.DEEPSLATE_TILES, family -> family
            .nameStem("deepslate_tile")
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
    );
    public static final DeferredBlockFamily CRACKED_DEEPSLATE_TILES = FAMILIES.createForExisting(Blocks.CRACKED_DEEPSLATE_TILES, family -> family
            .nameStem("cracked_deepslate_tile")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily NETHER_BRICKS = FAMILIES.createForExisting(Blocks.NETHER_BRICKS, family -> family
            .nameStem("nether_brick")
            .with(fenceGate(BVFakeWoodTypes.NETHER_BRICKS))
            .with(stoneButton(BVBlockSetTypes.NETHER_BRICKS))
            // manually placed in the creative mode tab
            .dontGenerateCraftingRecipe() // dont use stick as material
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.NETHER_BRICKS)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily CRACKED_NETHER_BRICKS = FAMILIES.createForExisting(Blocks.CRACKED_NETHER_BRICKS, family -> family
            .nameStem("cracked_nether_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(FENCE)
            .with(fenceGate(BVFakeWoodTypes.NETHER_BRICKS))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .dontGenerateCraftingRecipe() // dont use stick as material
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.NETHER_BRICKS)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily RED_NETHER_BRICKS = FAMILIES.createForExisting(Blocks.RED_NETHER_BRICKS, family -> family
            .nameStem("red_nether_brick")
            .with(FENCE)
            .with(fenceGate(BVFakeWoodTypes.NETHER_BRICKS))
            .with(stoneButton(BVBlockSetTypes.NETHER_BRICKS))
            // manually placed in the creative mode tab
            .dontGenerateCraftingRecipe() // dont use stick as material
            .preferredTagMaterial(TagMaterial.NETHER_BRICKS)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily OBSIDIAN = FAMILIES.createForExisting(Blocks.OBSIDIAN, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
            .tagBlocks(BlockTags.NEEDS_DIAMOND_TOOL)
            .tagBlocks(BlockTags.DRAGON_IMMUNE)
    );

    public static final DeferredBlockFamily CRYING_OBSIDIAN = FAMILIES.createForExisting(Blocks.CRYING_OBSIDIAN, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
            .tagBlocks(BlockTags.NEEDS_DIAMOND_TOOL)
            .tagBlocks(BlockTags.DRAGON_IMMUNE)
    );

    public static final DeferredBlockFamily MUD_BRICKS = FAMILIES.createForExisting(Blocks.MUD_BRICKS, family -> family
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .preferredTagMaterial(TagMaterial.STONE)
            .generateStonecutterRecipe()
    );

    public static final DeferredBlockFamily PACKED_MUD = FAMILIES.createForExisting(Blocks.PACKED_MUD, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlock<IronBarsBlock> GOLD_BARS = register("gold_bars", IronBarsBlock::new, () -> ofFullCopy(Blocks.IRON_BARS));
    public static final DeferredBlock<ChainBlock> GOLD_CHAIN = register("gold_chain", ChainBlock::new, () -> ofFullCopy(Blocks.IRON_CHAIN));
    public static final DeferredBlock<WaterloggedTransparentBlock> GOLD_GRATE = register("gold_grate", WaterloggedTransparentBlock::new, () -> ofFullCopy(Blocks.COPPER_GRATE.weathering().unaffected()).mapColor(MapColor.GOLD));

    public static final DeferredBlockFamily QUARTZ = FAMILIES.createForExisting(Blocks.QUARTZ_BLOCK, family -> family
            .nameStem("quartz")
            .with(WALL)
            // manually placed in the creative mode tab
            .dontGenerateModel()
            .generateStonecutterRecipe()
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily QUARTZ_BRICKS = FAMILIES.createForExisting(Blocks.QUARTZ_BRICKS, family -> family
            .nameStem("quartz_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily SMOOTH_QUARTZ = FAMILIES.createForExisting(Blocks.SMOOTH_QUARTZ, family -> family
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .dontGenerateModel()
            .generateStonecutterRecipe()
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily CHISELED_QUARTZ_BLOCK = FAMILIES.createForExisting(Blocks.CHISELED_QUARTZ_BLOCK, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .dontGenerateModel()
            .generateStonecutterRecipe()
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily NETHERRACK = FAMILIES.createForExisting(Blocks.NETHERRACK, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily CRACKED_POLISHED_BLACKSTONE_BRICKS = FAMILIES.createForExisting(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, family -> family
            .nameStem("cracked_polished_blackstone_brick")
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily BASALT = FAMILIES.createForExisting(Blocks.BASALT, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .dontGenerateModel()
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily POLISHED_BASALT = FAMILIES.createForExisting(Blocks.POLISHED_BASALT, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .dontGenerateModel()
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily SMOOTH_BASALT = FAMILIES.createForExisting(Blocks.SMOOTH_BASALT, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final DeferredBlockFamily END_STONE = FAMILIES.createForExisting(Blocks.END_STONE, family -> family
            .with(STAIRS)
            .with(SLAB)
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            .creativeModeTab(CreativeModeTabs.BUILDING_BLOCKS)
            .generateStonecutterRecipe()
            .preferredTagMaterial(TagMaterial.STONE)
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
            .tagBlocks(BlockTags.DRAGON_IMMUNE)
    );

    public static final DeferredBlockFamily PURPUR = BVBlocks.FAMILIES.createForExisting(Blocks.PURPUR_BLOCK, family -> family
            .nameStem("purpur")
            .with(WALL)
            .with(stoneButton(BlockSetType.STONE))
            // manually placed in the creative mode tab
            .generateStonecutterRecipe()
            .tagBlocks(BlockTags.MINEABLE_WITH_PICKAXE)
    );

    public static final Map<Block, ButtonData.Registered> BUTTONS = Stream.of(
            ButtonData.stone(Blocks.STONE_BRICKS, Items.STONE_BRICK_WALL).withName("stone_brick"),
            ButtonData.stone(Blocks.GRANITE, Items.GRANITE_WALL),
            ButtonData.stone(Blocks.DIORITE, Items.DIORITE_WALL),
            ButtonData.stone(Blocks.ANDESITE, Items.ANDESITE_WALL),
            ButtonData.stone(Blocks.TUFF, Items.TUFF_WALL),
            ButtonData.stone(Blocks.POLISHED_TUFF, Items.POLISHED_TUFF_WALL),
            ButtonData.stone(Blocks.TUFF_BRICKS, Items.TUFF_BRICK_WALL).withName("tuff_brick"),
            ButtonData.stone(Blocks.BRICKS, Items.BRICK_WALL).withName("brick"),
            ButtonData.stone(Blocks.RESIN_BRICKS, Items.RESIN_BRICK_WALL).withName("resin_brick"),
            ButtonData.stone(Blocks.CINNABAR, Items.CINNABAR_WALL),
            ButtonData.stone(Blocks.POLISHED_CINNABAR, Items.POLISHED_CINNABAR_WALL),
            ButtonData.stone(Blocks.CINNABAR_BRICKS, Items.CINNABAR_BRICK_WALL).withName("cinnabar_brick"),
            ButtonData.stone(Blocks.SULFUR, Items.SULFUR_WALL),
            ButtonData.stone(Blocks.POLISHED_SULFUR, Items.POLISHED_SULFUR_WALL),
            ButtonData.stone(Blocks.SULFUR_BRICKS, Items.SULFUR_BRICK_WALL).withName("sulfur_brick"),
            ButtonData.stone(Blocks.CALCITE, Items.CALCITE_WALL),
            ButtonData.stone(Blocks.POLISHED_CALCITE, Items.POLISHED_CALCITE_WALL),
            ButtonData.stone(Blocks.POLISHED_CALCITE_BRICKS, Items.POLISHED_CALCITE_BRICK_WALL).withName("polished_calcite_brick"),
            ButtonData.stone(Blocks.PRISMARINE, Items.PRISMARINE_WALL),
            ButtonData.stone(Blocks.END_STONE_BRICKS, Items.END_STONE_BRICK_WALL).withName("end_stone_brick")
    ).collect(Collectors.toUnmodifiableMap(ButtonData::base,
            data -> new ButtonData.Registered(FAMILIES.createForExisting(data.base(), family -> family.nameStem(data.name()).with(button(data.type(), data.ticksToStayPressed())).preferredTagMaterial(data.material())).pick(BlockFamily.Variant.BUTTON), data.creativeTabInsertAfter())
    ));

    public static final List<WoodTypeCollection<DeferredBlockFamily>> ALL_WOODEN = List.of(
            LOG, WOOD, STEM, HYPHAE,
            STRIPPED_LOG, STRIPPED_WOOD, STRIPPED_STEM, STRIPPED_HYPHAE
    );

    public static Stream<DeferredBlock<? extends Block>> queryWoodenBlocks(Set<WoodType> types) {
        return ALL_WOODEN.stream().mapMulti((node, yield)
                -> node.forEach((type, family) -> {
            if (types.contains(type)) {
                family.set().variants().values().forEach(yield);
            }
        }));
    }

    private static <T extends Block> DeferredBlock<T> register(String name, Function<BlockBehaviour.Properties, T> block, Supplier<BlockBehaviour.Properties> properties) {
        var registryObject = REGISTER.registerBlock(name, block, properties);
        BVItems.REGISTER.registerSimpleBlockItem(registryObject);
        return registryObject;
    }

    public static void init() {
        BVColoredBlocks.init();
    }
}