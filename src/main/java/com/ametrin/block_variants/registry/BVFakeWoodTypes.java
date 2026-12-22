package com.ametrin.block_variants.registry;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;

public final class BVFakeWoodTypes {
    public static final WoodType NETHER_BRICKS = WoodType.register(new WoodType("nether_brick", BVBlockSetTypes.NETHER_BRICKS, SoundType.NETHER_BRICKS, SoundType.NETHER_BRICKS, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN));
}