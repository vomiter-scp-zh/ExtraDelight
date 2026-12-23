package com.vomiter.extradelight.common.items.dynamic;

import java.util.ArrayList;
import java.util.List;

import com.mojang.datafixers.util.Pair;
import com.vomiter.extradelight.DataComponents;
import com.vomiter.extradelight.ExtraDelight;
import com.vomiter.extradelight.common.items.dynamic.api.IDynamic;
import com.vomiter.extradelight.common.items.dynamic.client.DynamicClientHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.Nullable;

public class DynamicSkewer extends Item implements IDynamic {
	static final ResourceLocation base_model = ResourceLocation.fromNamespaceAndPath(ExtraDelight.MOD_ID,
			"extra/dynamics/skewer/stick");
	static final ResourceLocation missing_model = ResourceLocation.fromNamespaceAndPath(ExtraDelight.MOD_ID,
			"extra/dynamics/skewer/default");

	public DynamicSkewer(Properties properties) {
		super(properties);
	}

	public ResourceLocation getMissingModel() {
		return missing_model;
	}

    @Override
    public String getPrefix() {
        return "extra/dynamics/skewer/";
    }

    @Override
    public ResourceLocation getModelForIngredient(ItemStack containedFood) {
        if (containedFood.is(Items.STICK)) return null;
        return ExtraDelight.modLoc(
                getPrefix() + ForgeRegistries.ITEMS.getKey(containedFood.getItem()).getPath());
    }


    @Override
    public List<ResourceLocation> getPieces(ItemStack itemStack) {
        var raw = IDynamic.super.getPieces(itemStack);
        var with_postfix = new ArrayList<ResourceLocation>();
        if (raw.size() != 3) return List.of(getMissingModel());
        for (int i = 0; i < 3; i++) {
            with_postfix.add(ResourceLocation.fromNamespaceAndPath(
                    raw.get(i).getNamespace(),
                    raw.get(i).getPath() + "_" + i
            ));
        }
        return with_postfix;
    }

    @Override
    public ResourceLocation getBaseModel() {
        return base_model;
    }

    protected String getResourceString() {
		return "extra/dynamics/skewer/";
	}

    @Override
    public void appendHoverText(ItemStack stack, Level context, List<Component> tooltip, TooltipFlag isAdvanced) {
        if(context != null && context.isClientSide()) DynamicClientHelper.appendTooltipForSkewer(stack, context, tooltip, isAdvanced);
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
            if (food != null) {
                nutrition += food.getNutrition();
                saturation += food.getNutrition() * food.getSaturationModifier() * 2;
                effects.addAll(food.getEffects());
                foodCount++;
            }
        }
        if (foodCount == 0) return super.getFoodProperties(stack, entity);

        int craftingSize = DataComponents.getDynamicCraftingSize(stack, foodCount);
        float saturationModifier = nutrition == 0 ? 0 : saturation / craftingSize / (nutrition * 2);
        var foodBuilder = new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationMod(saturationModifier);
        for (Pair<MobEffectInstance, Float> effect : effects) {
            foodBuilder.effect(effect::getFirst, effect.getSecond());
        }
        return foodBuilder.build();
    }

}
