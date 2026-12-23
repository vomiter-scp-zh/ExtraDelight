package com.vomiter.extradelight.common.items.dynamic;

import com.mojang.datafixers.util.Pair;
import com.vomiter.extradelight.DataComponents;
import com.vomiter.extradelight.ExtraDelight;
import com.vomiter.extradelight.common.items.dynamic.api.IDynamic;
import com.vomiter.extradelight.common.items.dynamic.client.DynamicClientHelper;
import com.vomiter.extradelight.data.tags.ExtraDelightTags;
import com.vomiter.extradelight.registry.ExtraDelightItems;
import com.vomiter.extradelight.registry.Fermentation;
import com.vomiter.extradelight.registry.SummerCitrus;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DynamicToast extends Item implements IDynamic {
	static final ResourceLocation base_model = ResourceLocation.fromNamespaceAndPath(ExtraDelight.MOD_ID,
			"extra/dynamics/toast/toast");
	static final ResourceLocation missing_model = ResourceLocation.fromNamespaceAndPath(ExtraDelight.MOD_ID,
			"extra/dynamics/toast/empty_toast");

	public DynamicToast(Properties properties) {
		super(properties);
	}

    @Override
    public ResourceLocation getBaseModel() {
        return base_model;
    }

    @Override
    public ResourceLocation getMissingModel() {
        return missing_model;
    }

    @Override
    public String getPrefix() {
        return "extra/dynamics/toast/";
    }

    @Override
    public ResourceLocation getModelForIngredient(ItemStack containedFood) {
        String topping;
        if (containedFood.is(ExtraDelightTags.BUTTER)) {
            topping = "butter";
        } else if (containedFood.is(SummerCitrus.LEMON_CURD.get())) {
            topping = "lemon_curd";
        } else if (containedFood.is(ExtraDelightItems.PEANUT_BUTTER_BOTTLE.get())) {
            topping = "nut_butter";
        } else if (containedFood.is(Fermentation.YEAST_SPREAD.get())) {
            topping = "yeast_spread";
        } else if (containedFood.is(ExtraDelightItems.HAZELNUT_SPREAD_BOTTLE.get())) {
            topping = "hazelnut_spread";
        } else if (containedFood.is(ExtraDelightItems.MARSHMALLOW_FLUFF_BOTTLE.get())) {
            topping = "marshmallow_fluff";
        } else {
            return null;
        }
        return ExtraDelight.modLoc(getPrefix() + topping);
    }

    @Override
	public void appendHoverText(@NotNull ItemStack stack,
                                Level context,
                                @NotNull List<Component> tooltip,
                                @NotNull TooltipFlag isAdvanced) {
        if(context != null && context.isClientSide()) DynamicClientHelper.appendTooltipForToast(stack, context, tooltip, isAdvanced);
	}

    @Override
    public FoodProperties getFoodProperties(ItemStack stack, @Nullable LivingEntity entity) {
        var items = DataComponents.getDynamicIngredients(stack);
        int nutrition = 0;
        float saturation = 0;
        int foodCount = 0;
        List<Pair<MobEffectInstance, Float>> effects = new ArrayList<>();
        for (ItemStack item : items) {
            var food = item.getFoodProperties(entity);
            if(food != null){
                nutrition += food.getNutrition();
                saturation += food.getNutrition() * food.getSaturationModifier() * 2;
                effects.addAll(food.getEffects());
                foodCount ++;
            }
        }
        if (foodCount == 0) return super.getFoodProperties(stack, entity);

        int craftingSize = DataComponents.getDynamicCraftingSize(stack, foodCount);
        float saturationModifier = nutrition == 0 ? 0 : saturation / craftingSize / (nutrition * 2);
        var foodBuilder = new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationMod(saturationModifier);
        for (Pair<MobEffectInstance, Float> effect : effects) {
            foodBuilder.effect(
                    effect::getFirst,
                    effect.getSecond()
            );
        }
        return foodBuilder.build();
    }
}
