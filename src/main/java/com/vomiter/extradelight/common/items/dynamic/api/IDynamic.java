package com.vomiter.extradelight.common.items.dynamic.api;

import com.vomiter.extradelight.DataComponents;
import com.vomiter.extradelight.ExtraDelight;
import com.vomiter.extradelight.common.items.dynamic.DynamicJamDelegate;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public interface IDynamic {

    /** return the Resourcelocation of the model when this dynamic food in used as ingredient in another dynamic food.*/
    default List<ResourceLocation> getModelAsIngredient(ItemStack containerFood, ItemStack containedFood){
        return new ArrayList<>();
    }

    ResourceLocation getModelForIngredient(ItemStack containedFood);

    default List<ItemStack> getExampleIngredients(ItemStack ingredient) {
        return List.of(ingredient);
    }

	default List<ResourceLocation> getPieces(ItemStack itemStack){
        List<ResourceLocation> i = new ArrayList<>();
        if (!(itemStack.getItem() instanceof IDynamic)) return i;
        var items = DataComponents.getDynamicIngredients(itemStack);
        for (ItemStack ingredient : items) {
            if(ingredient.getItem() instanceof IDynamic dynamicIngredient){
                i.addAll(dynamicIngredient.getModelAsIngredient(itemStack, ingredient));
            }
            else {
                ResourceLocation ingRc = getModelForIngredient(ingredient);
                if(ingRc == null) continue;
                i.add(ingRc);
            }
        }
        if(i.size() <= 1){
            i.add(getMissingModel());
        }

        return i;
    }

    ResourceLocation getBaseModel();
    ResourceLocation getMissingModel();
    String getPrefix();

}
