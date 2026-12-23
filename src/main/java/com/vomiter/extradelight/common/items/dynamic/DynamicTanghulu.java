package com.vomiter.extradelight.common.items.dynamic;

import com.vomiter.extradelight.ExtraDelight;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class DynamicTanghulu extends DynamicSkewer {
    static final ResourceLocation missing_model = ExtraDelight.modLoc("extra/dynamics/skewer/default_tanghulu");

    public DynamicTanghulu(Properties properties) {
        super(properties);
    }

    @Override
    public String getPrefix() {
        return "extra/dynamics/skewer/glazed_";
    }

    @Override
    public ResourceLocation getMissingModel() {
        return missing_model;
    }

    @Override
    public FoodProperties getFoodProperties(ItemStack stack, @Nullable LivingEntity entity) {
        var food = super.getFoodProperties(stack, entity);
        int nutrition = food.getNutrition() + 1;
        // 1.20.1 stores a saturation modifier, rather than the saturation points of 1.21.1.
        float saturation = food.getNutrition() * food.getSaturationModifier() * 2 + 0.1F;
        var builder = new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationMod(saturation / (nutrition * 2));
        if (food.isMeat()) builder.meat();
        if (food.canAlwaysEat()) builder.alwaysEat();
        if (food.isFastFood()) builder.fast();
        for (var effect : food.getEffects()) {
            builder.effect(effect::getFirst, effect.getSecond());
        }
        return builder.build();
    }
}
