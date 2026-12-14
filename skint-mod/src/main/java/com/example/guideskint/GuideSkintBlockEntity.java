package com.example.guideskint;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class GuideSkintBlockEntity extends BlockEntity {
    public GuideSkintBlockEntity(BlockPos pos, BlockState state) {
        super(GuideSkintMod.GUIDE_SKINT_BE.get(), pos, state);
    }
}
