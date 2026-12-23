package com.vomiter.extradelight.common.complex.fluid_handler;

import com.vomiter.extradelight.ExtraDelightConfig;
import com.vomiter.extradelight.common.complex.cabinet.sink.SinkCabinetBlockEntity;
import com.vomiter.extradelight.common.complex.cap.ExtraDelightCapabilityBlockEntity;
import com.vomiter.extradelight.util.BlockEntityUtils;
import com.vomiter.extradelight.util.BottleFluidRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;
import net.minecraftforge.fluids.capability.templates.FluidTank;
import org.jetbrains.annotations.Nullable;

public abstract class WaterSupplyBlockEntity extends ExtraDelightCapabilityBlockEntity {
    private static final int CAPACITY = 16 * FluidType.BUCKET_VOLUME;
    private static final int BOTTLE_VOLUME = FluidType.BUCKET_VOLUME / 4;
    private final IFluidHandler fluidHandler;
    private final Fluid fluid;

    protected WaterSupplyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, Fluid fluid) {
        super(type, pos, state);
        this.fluid = fluid;
        fluidHandler = ExtraDelightConfig.INFINITE_SINK.get()
                ? new WellFluidCapability(Fluids.WATER)
                : new FluidTank(CAPACITY, stack -> stack.getFluid().isSame(Fluids.WATER)) {
                    @Override
                    protected void onContentsChanged() {
                        setChanged();
                        if (level != null && !level.isClientSide) {
                            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
                        }
                    }
                };
    }

    public static @Nullable InteractionResult handleFluidCapItem(Player pPlayer, InteractionHand hand, WaterSupplyBlockEntity be, ItemStack stack) {
        FluidStack f = FluidUtil.getFluidContained(stack).orElse(FluidStack.EMPTY);
        FluidActionResult far;
        if (f.isEmpty()) {
            far = FluidUtil.tryFillContainer(stack, be.getFluidHandler(),
                    Integer.MAX_VALUE, pPlayer, true);
        } else {
            far = FluidUtil.tryEmptyContainer(stack, be.getFluidHandler(),
                    Integer.MAX_VALUE, pPlayer, true);
        }
        if (far.isSuccess()) {
            stack.shrink(1);
            pPlayer.setItemInHand(hand, stack);
            pPlayer.getInventory().placeItemBackInInventory(far.getResult());
            return InteractionResult.SUCCESS;
        }
        return null;
    }


    public IFluidHandler getFluidHandler() {
        return fluidHandler;
    }

    public ItemStack fill(ItemStack stack, Player player) {
        if (stack.getCapability(ForgeCapabilities.FLUID_HANDLER_ITEM).isPresent()) {
            FluidActionResult result = FluidUtil.tryFillContainer(stack, fluidHandler, Integer.MAX_VALUE, player, true);
            return result.getResult();
        }
        return stack;
    }

    public ItemStack drain(ItemStack stack, Player player) {
        return FluidUtil.tryEmptyContainer(stack, fluidHandler, Integer.MAX_VALUE, player, true).getResult();
    }

    public boolean handleBottle(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        FluidStack bottle = new FluidStack(Fluids.WATER, BOTTLE_VOLUME);
        ItemStack result;
        if (stack.is(Items.GLASS_BOTTLE)) {
            if (fluidHandler.drain(bottle, FluidAction.SIMULATE).getAmount() != BOTTLE_VOLUME) return true;
            result = BottleFluidRegistry.getBottleFromFluid(fluidHandler.drain(bottle, FluidAction.EXECUTE));
        } else if (BottleFluidRegistry.getFluidFromBottle(stack).isFluidEqual(new FluidStack(fluid, BOTTLE_VOLUME))) {
            fluidHandler.fill(bottle, FluidAction.EXECUTE);
            result = new ItemStack(Items.GLASS_BOTTLE);
        } else if (stack.is(Items.POTION)){
            result = new ItemStack(Items.GLASS_BOTTLE);
        } else {
            return false;
        }
        stack.shrink(1);
        BlockEntityUtils.Inventory.givePlayerItemStack(result, player, level, getBlockPos());
        return true;
    }

    private void readWater(CompoundTag tag) {
        if (fluidHandler instanceof FluidTank tank) tank.readFromNBT(tag);
    }

    private CompoundTag writeWater(CompoundTag tag) {
        if (fluidHandler instanceof FluidTank tank) tank.writeToNBT(tag);
        return tag;
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        readWater(tag);
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        writeWater(tag);
    }

    @Override
    public CompoundTag getUpdateTag() {
        return writeWater(super.getUpdateTag());
    }

    @Override
    public void handleUpdateTag(CompoundTag tag) {
        readWater(tag);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket packet) {
        handleUpdateTag(packet.getTag());
    }
}
