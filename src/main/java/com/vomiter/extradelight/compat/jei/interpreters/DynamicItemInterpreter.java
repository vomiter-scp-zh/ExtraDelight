package com.vomiter.extradelight.compat.jei.interpreters;

import com.vomiter.extradelight.DataComponents;
import com.vomiter.extradelight.common.items.dynamic.DynamicJamDelegate;
import mezz.jei.api.ingredients.subtypes.IIngredientSubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class DynamicItemInterpreter implements IIngredientSubtypeInterpreter<ItemStack> {
    public static final DynamicItemInterpreter INSTANCE = new DynamicItemInterpreter();

    @Override
    public @NotNull String apply(ItemStack stack, UidContext context) {
        return stack.getHoverName().getString();
    }
}
