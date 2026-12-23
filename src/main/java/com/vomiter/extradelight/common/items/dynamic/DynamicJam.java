package com.vomiter.extradelight.common.items.dynamic;

import com.mojang.datafixers.util.Pair;
import com.vomiter.extradelight.DataComponents;
import com.vomiter.extradelight.ExtraDelight;
import com.vomiter.extradelight.common.items.dynamic.api.IDynamic;
import com.vomiter.extradelight.common.items.dynamic.client.DynamicClientHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DynamicJam extends Item implements IDynamic {
	public static final ResourceLocation base_model = ResourceLocation.fromNamespaceAndPath(ExtraDelight.MOD_ID,
			"extra/dynamics/jam/jam_jar");
	public static final ResourceLocation missing_model = ResourceLocation.fromNamespaceAndPath(ExtraDelight.MOD_ID,
			"extra/dynamics/jam/jam_missing");

	public DynamicJam(Properties properties) {
		super(properties);
	}



    @Override
    public List<ResourceLocation> getModelAsIngredient(
            ItemStack containerFood, ItemStack containedFood) {
        var pieces = new ArrayList<ResourceLocation>();
        var prefix = ((IDynamic) containerFood.getItem()).getPrefix();

        for (ItemStack ingredient : DataComponents.getDynamicIngredients(containedFood)) {
            var delegate = DynamicJamDelegate.getDelegateString(ingredient.getItem());
            if (delegate == null) continue;
            pieces.add(ExtraDelight.modLoc(prefix + "dynamic_jam/" + delegate));
        }
        return pieces;
    }

    @Override
    public List<ItemStack> getExampleIngredients(ItemStack ingredient) {
        ItemStack sugar = new ItemStack(Items.SUGAR);
        return List.of(ingredient, ingredient, ingredient, sugar, sugar, sugar);
    }

    @Override
    public ResourceLocation getModelForIngredient(ItemStack containedFood) {
        var delegate = DynamicJamDelegate.getDelegateString(containedFood.getItem());
        if (delegate == null) return null;
        return ExtraDelight.modLoc(getPrefix() + delegate);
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
        return "extra/dynamics/jam/";
    }

    @Override
	public void appendHoverText(ItemStack stack, Level context, List<Component> tooltip, TooltipFlag isAdvanced) {
        if(context != null && context.isClientSide()) DynamicClientHelper.appendTooltipForJam(stack, context, tooltip, isAdvanced);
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
