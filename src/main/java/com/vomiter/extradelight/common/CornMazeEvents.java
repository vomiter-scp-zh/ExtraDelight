package com.vomiter.extradelight.common;

import com.vomiter.extradelight.ExtraDelight;
import com.vomiter.extradelight.data.tags.ExtraDelightTags;
import com.vomiter.extradelight.worldgen.ExtraDelightWorldGen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ExtraDelight.MOD_ID)
public class CornMazeEvents {
	@SubscribeEvent
	public static void onDeath(LivingDamageEvent event) {
		if (event.getEntity().level().dimension() == ExtraDelightWorldGen.CORNFIELD)
			if (event.getEntity() instanceof ServerPlayer p) {
				if (p.getHealth() <= event.getAmount()) {
					p.playSound(SoundEvents.WITCH_CELEBRATE, 1, 1);
					event.setCanceled(true);

					p.getInventory().items.stream().filter(i -> i.is(ExtraDelightTags.CORN_CONFISCATE))
							.forEach(i -> p.getInventory().removeItem(i));

					BlockPos pos = p.getRespawnPosition();
					if (pos == null)
						pos = p.server.getLevel(Level.OVERWORLD).getSharedSpawnPos();

					p.teleportTo(p.server.getLevel(p.getRespawnDimension()), pos.getX(), pos.getY(), pos.getZ(), 0, 0);
					p.heal(p.getMaxHealth());

					p.sendSystemMessage(Component.translatable("extradelight.corn_dimension.death"));

				}
			}
	}

	@SubscribeEvent
	public static void stopDimensionDestruction(BlockEvent.BreakEvent event) {
		if (!event.getPlayer().isCreative())
			if (event.getPlayer().level().dimension() == ExtraDelightWorldGen.CORNFIELD) {
				event.getPlayer().hurt(event.getPlayer().damageSources().magic(), 1);
				event.getPlayer().playSound(SoundEvents.WITCH_CELEBRATE);
//				.level().playLocalSound(event.getPlayer(), SoundEvents.WITCH_AMBIENT,
//						SoundSource.NEUTRAL, 1, 1);
				event.setCanceled(true);

			}
	}
}