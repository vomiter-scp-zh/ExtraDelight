package com.vomiter.extradelight.common.items.dynamic.client;

import com.vomiter.extradelight.DataComponents;
import com.vomiter.extradelight.common.items.dynamic.DynamicJamDelegate;
import com.vomiter.extradelight.data.tags.ExtraDelightTags;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.List;
import java.util.function.Function;

@OnlyIn(Dist.CLIENT)
public class DynamicClientHelper {

    public static Component getDynamicHoverNameForJam(ItemStack stack) {
        for (ItemStack item : DataComponents.getDynamicIngredients(stack)) {
            var id = DynamicJamDelegate.getDelegateString(item.getItem());
            if (id == null) continue;

            String key = "extradelight.jam." + id;
            if (I18n.exists(key)) {
                return Component.translatable(key);
            }
        }
        return null;
    }

    public static Component getDynamicHoverNameForToast(ItemStack stack) {
        for (ItemStack item : DataComponents.getDynamicIngredients(stack)) {
            if (!item.is(ExtraDelightTags.TOAST)) {
                return Component.translatable(
                        "item.extradelight.dynamic_toast",
                        item.getHoverName()
                );
            }
        }
        return Component.translatable("dynamic.toast");
    }

    public static Component getDynamicHoverNameForSkewer(ItemStack stack) {
        for (ItemStack item : DataComponents.getDynamicIngredients(stack)) {
            if (item.is(Items.STICK)) continue;

            return Component.translatable(
                    stack.getDescriptionId(),
                    item.getHoverName()
            );
        }
        return null;
    }

    public static void appendTooltipForJam(
            ItemStack stack, Level context,
            List<Component> tooltip, TooltipFlag isAdvanced) {
        appendIngredientsTooltip(stack, context, tooltip,
                item -> Component.translatable(item.getDescriptionId()));
    }

    public static void appendTooltipForToast(
            ItemStack stack, Level context,
            List<Component> tooltip, TooltipFlag isAdvanced) {
        appendIngredientsTooltip(stack, context, tooltip,
                ItemStack::getHoverName);
    }

    public static void appendTooltipForSkewer(
            ItemStack stack, Level context,
            List<Component> tooltip, TooltipFlag isAdvanced) {
        appendIngredientsTooltip(stack, context, tooltip,
                ItemStack::getHoverName);
    }

    private static void appendIngredientsTooltip(
            ItemStack stack, Level context, List<Component> tooltip,
            Function<ItemStack, Component> nameGetter) {

        if (context == null || !context.isClientSide()) return;

        if (!Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.see_more")
                    .withStyle(style -> style.withColor(0xFFAAAAAA)));
            return;
        }

        var items = DataComponents.getDynamicIngredients(stack);
        if (items.isEmpty()) return;

        tooltip.add(Component.translatable("tooltip.dynamic.ingredients"));
        for (ItemStack item : items) {
            tooltip.add(Component.literal(" - ")
                    .append(nameGetter.apply(item)));
        }
    }
}