package com.vomiter.extradelight.common.complex.fluid_handler.keg;

import javax.annotation.Nonnull;

import com.vomiter.extradelight.common.complex.jar.JarBlock;
import com.vomiter.extradelight.registry.ExtraDelightBlockEntities;
import com.vomiter.extradelight.common.complex.cap.ExtraDelightCapabilityBlockEntity;
import com.vomiter.extradelight.util.BlockEntityUtils;
import com.vomiter.extradelight.util.BottleFluidRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.templates.FluidTank;


public class KegBlockEntity extends ExtraDelightCapabilityBlockEntity {
	public static final String FLUID_TAG = "fluid";
	private final FluidTank tank = createFluidHandler();

	public FluidTank getTank() {
		return tank;
	}

	public KegBlockEntity(BlockPos p_155229_, BlockState p_155230_) {
		super(ExtraDelightBlockEntities.KEG.get(), p_155229_, p_155230_);
	}

	private FluidTank createFluidHandler() {
        int bucketCount;
        if(getBlockState().getBlock() instanceof KegBlock kegBlock){
            bucketCount = kegBlock.sizeInBuckets;
        } else {
            bucketCount = 1;
        }

        FluidTank tank = new FluidTank(FluidType.BUCKET_VOLUME * bucketCount) {
			@Override
			protected void onContentsChanged() {
				KegBlockEntity.this.requestModelDataUpdate();
				KegBlockEntity.this.getLevel().sendBlockUpdated(KegBlockEntity.this.getBlockPos(),
						KegBlockEntity.this.getBlockState(), KegBlockEntity.this.getBlockState(), 3);
				KegBlockEntity.this.setChanged();
			}
		};

		return tank;
	}

	public float getFullness() {
		return (float) tank.getFluidAmount() / (float) tank.getCapacity();
	}

	public boolean use(Player player, InteractionHand hand) {
		ItemStack i = BottleFluidRegistry.getBottleFromFluid(this.getTank().getFluid()).getCraftingRemainingItem()
				.copy();
		if(this.getTank().getFluid().getFluid().isSame(Fluids.WATER))
			i = Items.GLASS_BOTTLE.getDefaultInstance();
		ItemStack i2 = player.getItemInHand(hand);
		if (ItemStack.isSameItem(i2, i)) {

			if (!i.isEmpty()) {
				if (this.getTank().drain(250, IFluidHandler.FluidAction.SIMULATE).getAmount() == 250) {
					ItemStack bottledFluid = BottleFluidRegistry.getBottleFromFluid(this.getTank().getFluid()).copy();
					this.getTank().drain(250, IFluidHandler.FluidAction.EXECUTE);
					BlockEntityUtils.Inventory.givePlayerItemStack(
								bottledFluid, player, level,
							worldPosition);
					player.getItemInHand(hand).shrink(1);
					return true;
				}
			}
		} else if (!player.getItemInHand(hand).isEmpty()) {
			FluidStack stack = BottleFluidRegistry.getFluidFromBottle(player.getItemInHand(hand));
			if (!stack.isEmpty()) {
				if (this.getTank().fill(stack, IFluidHandler.FluidAction.SIMULATE) == 250) {
					this.getTank().fill(stack, IFluidHandler.FluidAction.EXECUTE);
					
					BlockEntityUtils.Inventory.givePlayerItemStack(
							player.getItemInHand(hand).getCraftingRemainingItem().copy(), player, level, worldPosition);
					if(player.getItemInHand(hand).is(Items.POTION))
						BlockEntityUtils.Inventory.givePlayerItemStack(
								Items.GLASS_BOTTLE.getDefaultInstance(), player, level, worldPosition);
					player.getItemInHand(hand).shrink(1);
					return true;
				} else
					return false;
			} else
				return FluidUtil.interactWithFluidHandler(player, hand, tank);
		}
		return FluidUtil.interactWithFluidHandler(player, hand, tank);
	}

	@Override
	public CompoundTag getUpdateTag() {
		CompoundTag nbt = super.getUpdateTag();

		writeNBT(nbt);

		return nbt;
	}

	@Override
	public void handleUpdateTag(CompoundTag tag) {
		readNBT(tag);
	}

	@Override
	public ClientboundBlockEntityDataPacket getUpdatePacket() {
//		CompoundTag tag = new CompoundTag();
//
//		writeNBT(tag, null);

		return ClientboundBlockEntityDataPacket.create(this);
	}

	@Override
	public void onDataPacket(Connection net, ClientboundBlockEntityDataPacket pkt) {
		CompoundTag tag = pkt.getTag();
		// InteractionHandle your Data
		readNBT(tag);
	}

	void readNBT(CompoundTag nbt) {
		tank.readFromNBT(nbt);
	}

	CompoundTag writeNBT(CompoundTag tag) {

		tank.writeToNBT(tag);

		return tag;
	}

	@Override
	public void load(@Nonnull CompoundTag nbt) {
		super.load(nbt);
		readNBT(nbt);
	}

	@Override
	public void saveAdditional(@Nonnull CompoundTag nbt) {
		super.saveAdditional(nbt);
		writeNBT(nbt);
	}
}
