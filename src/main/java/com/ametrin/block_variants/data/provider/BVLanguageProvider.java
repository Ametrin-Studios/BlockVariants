package com.ametrin.block_variants.data.provider;

import com.ametrin.block_variants.BlockVariants;
import com.ametrin.block_variants.registry.BVBlocks;
import com.ametrin.block_variants.registry.BVItems;
import com.ametrin.block_variants.registry.BVTags;
import com.ametrinstudios.ametrin.data.provider.ExtendedLanguageProvider;
import net.minecraft.data.PackOutput;

public final class BVLanguageProvider extends ExtendedLanguageProvider {
    public BVLanguageProvider(PackOutput output) {
        super(output, BlockVariants.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        BVItems.REGISTER.getEntries().forEach(item -> {
            if (item.getId().getPath().contains("gold")) return;
            addHumanized(item);
        });

        family("Golden")
                .bars(BVBlocks.GOLD_BARS)
                .chain(BVBlocks.GOLD_CHAIN)
                .grate(BVBlocks.GOLD_GRATE)
        ;

        add(BVTags.Items.STONE_CRAFTING, "Stone Crafting Materials");
        addHumanized(BVTags.BlockItems.CONCRETE_WALLS);
        addHumanized(BVTags.BlockItems.WOOL_WALLS);
    }
}
