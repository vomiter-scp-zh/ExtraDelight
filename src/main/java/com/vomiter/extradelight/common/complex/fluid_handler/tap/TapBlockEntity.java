package com.vomiter.extradelight.common.complex.fluid_handler.tap;

import com.vomiter.extradelight.common.complex.fluid_handler.WaterSupplyBlockEntity;
import com.vomiter.extradelight.registry.ExtraDelightBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class TapBlockEntity extends WaterSupplyBlockEntity {
    public TapBlockEntity(BlockPos pos, BlockState state) {
        super(ExtraDelightBlockEntities.TAP.get(), pos, state, Fluids.WATER);
    }
}
