package com.vomiter.extradelight.common.recipes;

import com.google.gson.JsonObject;
import com.vomiter.extradelight.DataComponents;
import com.vomiter.extradelight.registry.ExtraDelightItems;
import com.vomiter.extradelight.registry.ExtraDelightRecipes;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.items.wrapper.RecipeWrapper;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.crafting.CookingPotRecipe;

public class TanghuluRecipe extends CookingPotRecipe {

    public TanghuluRecipe(ResourceLocation id, String group, CookingPotRecipeBookTab tab,
                          NonNullList<Ingredient> ingredients, ItemStack result,
                          ItemStack container, float experience, int cookTime) {
        super(id, group, tab, ingredients, result, container, experience, cookTime);
    }

    @Override
    public ItemStack assemble(RecipeWrapper input, RegistryAccess registries) {
        ItemStack result = super.assemble(input, registries);
        for (int slot = 0; slot < INPUT_SLOTS; slot++) {
            ItemStack skewer = input.getItem(slot);
            if (skewer.is(ExtraDelightItems.DYNAMIC_SKEWER.get())) {
                var ingredients = DataComponents.getDynamicIngredients(skewer);
                DataComponents.setDynamicIngredient(result, ingredients);
                int craftingSize = DataComponents.getDynamicCraftingSize(skewer, 0);
                if (craftingSize > 0) DataComponents.setDynamicCraftingSize(result, craftingSize);
                break;
            }
        }
        return result;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ExtraDelightRecipes.TANGHULU_SERIALIZER.get();
    }

    public static class Serializer extends CookingPotRecipe.Serializer {
        @Override
        public TanghuluRecipe fromJson(ResourceLocation id, JsonObject json) {
            return fromRecipe(super.fromJson(id, json));
        }

        @Override
        public TanghuluRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
            return fromRecipe(super.fromNetwork(id, buffer));
        }

        private static TanghuluRecipe fromRecipe(CookingPotRecipe recipe) {
            return new TanghuluRecipe(recipe.getId(), recipe.getGroup(), recipe.getRecipeBookTab(),
                    recipe.getIngredients(), recipe.getResultItem(null), recipe.getOutputContainer(),
                    recipe.getExperience(), recipe.getCookTime());
        }
    }
}
