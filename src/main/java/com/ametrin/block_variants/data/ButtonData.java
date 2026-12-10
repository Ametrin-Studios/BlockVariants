package com.ametrin.block_variants.data;

import com.ametrinstudios.ametrin.data.DataProviderExtensions;
import com.ametrinstudios.ametrin.data.family.TagMaterial;
import com.ametrinstudios.ametrin.world.block.helper.BlockRegisterHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.neoforged.neoforge.registries.DeferredBlock;

public record ButtonData(Block base, String name, BlockSetType type, int ticksToStayPressed, TagMaterial material, Item creativeTabInsertAfter) {
    public static ButtonData stone(Block base, BlockSetType type, Item creativeTabInsertAfter) {
        return new ButtonData(base, DataProviderExtensions.getBlockName(base), type, BlockRegisterHelper.STONE_BUTTON_TICKS_PRESSED, TagMaterial.STONE, creativeTabInsertAfter);
    }

    public static ButtonData wood(Block base, BlockSetType type, Item creativeTabInsertAfter) {
        return new ButtonData(base, DataProviderExtensions.getBlockName(base), type, BlockRegisterHelper.WOOD_BUTTON_TICKS_PRESSED, TagMaterial.WOODEN, creativeTabInsertAfter);
    }

    public static ButtonData wood(Block base, Item creativeTabInsertAfter) {
        return wood(base, BlockSetType.DEFAULT_WOOD, creativeTabInsertAfter);
    }

    public static ButtonData stone(Block base, Item creativeTabInsertAfter) {
        return stone(base, BlockSetType.STONE, creativeTabInsertAfter);
    }

    public ButtonData withName(String name) {
        return new ButtonData(base, name, type, ticksToStayPressed, material, creativeTabInsertAfter);
    }

    public record Registered(DeferredBlock<? extends Block> button, Item creativeTabInsertAfter) {}
}
