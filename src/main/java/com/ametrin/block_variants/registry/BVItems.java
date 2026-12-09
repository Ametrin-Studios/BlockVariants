package com.ametrin.block_variants.registry;

import com.ametrin.block_variants.BlockVariants;
import com.ametrinstudios.ametrin.data.DataProviderExtensions;
import net.minecraft.data.BlockFamilies;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class BVItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(BlockVariants.MOD_ID);

    static {
        REGISTER.addAlias(BlockVariants.locate("calcite_stairs"), DataProviderExtensions.getItemKey(Items.CALCITE_STAIRS));
        REGISTER.addAlias(BlockVariants.locate("calcite_slab"), DataProviderExtensions.getItemKey(Items.CALCITE_SLAB));
        REGISTER.addAlias(BlockVariants.locate("calcite_wall"), DataProviderExtensions.getItemKey(Items.CALCITE_WALL));

        // TODO: remove in 27.3
        for (var woolFamily : BlockFamilies.WOOL.asList()) {
            for (var variant : woolFamily.getVariants().entrySet()) {
                var key = DataProviderExtensions.getBlockKey(variant.getValue());
                REGISTER.addAlias(BlockVariants.locate(key.getPath()), key);
            }
        }
        for (var woolFamily : BlockFamilies.CONCRETE.asList()) {
            for (var variant : woolFamily.getVariants().entrySet()) {
                var key = DataProviderExtensions.getItemKey(variant.getValue().asItem());
                REGISTER.addAlias(BlockVariants.locate(key.getPath()), key);
            }
        }

        // TODO: remove in 27.1
        REGISTER.addAlias(BlockVariants.locate("tuff_stairs"), DataProviderExtensions.getItemKey(Items.TUFF_STAIRS));
        REGISTER.addAlias(BlockVariants.locate("tuff_slab"), DataProviderExtensions.getItemKey(Items.TUFF_SLAB));
        REGISTER.addAlias(BlockVariants.locate("tuff_wall"), DataProviderExtensions.getItemKey(Items.TUFF_WALL));

        // TODO: remove in 27.4
        REGISTER.addAlias(BlockVariants.locate("amethyst_block_stairs"), BlockVariants.locate("amethyst_stairs"));
        REGISTER.addAlias(BlockVariants.locate("amethyst_block_slab"), BlockVariants.locate("amethyst_slab"));
        REGISTER.addAlias(BlockVariants.locate("amethyst_block_wall"), BlockVariants.locate("amethyst_wall"));
    }
}
