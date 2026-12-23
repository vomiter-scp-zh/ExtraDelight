package com.vomiter.extradelight.common.complex.cabinet.sink;

import javax.annotation.Nonnull;

import com.vomiter.extradelight.registry.ExtraDelightBlockEntities;
import com.vomiter.extradelight.common.complex.fluid_handler.WaterSupplyBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.util.Lazy;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public class SinkCabinetBlockEntity extends WaterSupplyBlockEntity implements MenuProvider {

	public static final String TAG = "inv";

	private final ItemStackHandler items = createHandler();
	private final Lazy<IItemHandler> itemHandler = Lazy.of(() -> items);
	public final static int NUM_SLOTS = 19;

	public SinkCabinetBlockEntity(BlockPos pPos, BlockState pState) {
		super(ExtraDelightBlockEntities.SINK_BLOCK.get(), pPos, pState, Fluids.WATER);
	}

    @Override
    public Component getDisplayName() {
        return Component.translatable(getDisplayNameId());
    }

    @Override
    public AbstractContainerMenu createMenu(int windowId,
                                            Inventory playerInventory,
                                            Player playerEntity) {
        return new SinkCabinetMenu(windowId, playerInventory, this);
    }


	private ItemStackHandler createHandler() {
		return new ItemStackHandler(NUM_SLOTS);
	}

	public void updateInventory() {
		requestModelDataUpdate();
		this.getLevel().sendBlockUpdated(this.getBlockPos(), this.getBlockState(), this.getBlockState(), 3);
		this.setChanged();
	}

	public IItemHandler getItemHandler() {
		return itemHandler.get();
	}

	@Override
	public CompoundTag getUpdateTag() {
		CompoundTag nbt = super.getUpdateTag();

		writeNBT(nbt);

		return nbt;
	}

	@Override
	public void handleUpdateTag(CompoundTag tag) {
		super.handleUpdateTag(tag);
		readNBT(tag);
	}

	void readNBT(CompoundTag nbt) {
		if (nbt.contains(TAG)) {
			items.deserializeNBT(nbt.getCompound(TAG));
		}
	}

	CompoundTag writeNBT(CompoundTag tag) {
		tag.put(TAG, items.serializeNBT());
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

	public String getDisplayNameId() {
		return "screen.sink.name";
	}
}
