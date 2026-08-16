package com.vomiter.extradelight.mixin.debug;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.vomiter.extradelight.ExtraDelight;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundUpdateRecipesPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientboundUpdateRecipesPacket.class)
public class ClientboundUpdateRecipesPacketMixin {

    @WrapOperation(
            method = "fromNetwork",
            at = @At(
                    value = "INVOKE",
                    target =
                            "Lnet/minecraft/world/item/crafting/RecipeSerializer;" +
                            "fromNetwork(Lnet/minecraft/resources/ResourceLocation;" +
                            "Lnet/minecraft/network/FriendlyByteBuf;)" +
                            "Lnet/minecraft/world/item/crafting/Recipe;"
            )
    )
    private static Recipe<?> ed$logRecipeDecode(
            RecipeSerializer<?> serializer,
            ResourceLocation recipeId,
            FriendlyByteBuf buffer,
            Operation<Recipe<?>> original
    ) {
        ResourceLocation serializerId =
                BuiltInRegistries.RECIPE_SERIALIZER.getKey(serializer);

        ExtraDelight.LOGGER.info(
                "Decoding synced recipe {} with serializer {}",
                recipeId,
                serializerId
        );

        try {
            return original.call(serializer, recipeId, buffer);
        } catch (Throwable throwable) {
            ExtraDelight.LOGGER.error(
                    "Failed to decode synced recipe {} with serializer {}",
                    recipeId,
                    serializerId,
                    throwable
            );
            throw throwable;
        }
    }
}