package com.vomiter.extradelight.common.recipes;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.vomiter.extradelight.DataComponents;
import com.vomiter.extradelight.ExtraDelight;
import com.vomiter.extradelight.common.items.dynamic.DynamicSkewer;
import com.vomiter.extradelight.registry.ExtraDelightRecipes;
import com.vomiter.extradelight.util.JsonStackTransformer;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;

public class DynamicSkewerRecipe extends ShapelessRecipe {
    public DynamicSkewerRecipe(ResourceLocation p_251840_, String p_249640_, CraftingBookCategory p_249390_, ItemStack p_252071_, NonNullList<Ingredient> p_250689_) {
        super(p_251840_, p_249640_, p_249390_, p_252071_, p_250689_);
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
		ItemStack stack = super.getResultItem(registryAccess).copy();
		if (stack.getItem() instanceof DynamicSkewer) {
            DataComponents.setDynamicIngredient(stack, container.getItems());

            /*
			int nutrition = 0;
			float saturation = 0;
			List<FoodProperties.PossibleEffect> effects = new ArrayList<FoodProperties.PossibleEffect>();
			List<String> graphics = new ArrayList<String>();

			NonNullList<ItemStack> l = NonNullList.create();
			for (ItemStack s : input.items())
				if (s != null && !s.isEmpty()) {
					l.add(s);
					if (s.has(DataComponents.FOOD)) {
						FoodProperties f = s.get(DataComponents.FOOD);
						nutrition += f.nutrition();
						saturation += f.saturation();

						effects.addAll(f.effects());
						graphics.add(s.getItem().getDescriptionId());
					}
				}

			stack.set(ExtraDelightComponents.DYNAMIC_FOOD.get(), new DynamicItemComponent(graphics));
			stack.set(ExtraDelightComponents.ITEMSTACK_HANDLER.get(), ItemContainerContents.fromItems(l));

			FoodProperties food = new FoodProperties(nutrition, saturation / input.items().size(), false, 1.6F,
					java.util.Optional.empty(), effects);

			stack.set(DataComponents.FOOD, food);

             */
		} else {
			ExtraDelight.LOGGER.error("DynamicSkewerRecipe result not DynamicSkewer!");
		}
		return stack;
	}

	@Override
	public RecipeSerializer<?> getSerializer() {
		return ExtraDelightRecipes.DYNAMIC_SKEWER_SERIALIZER.get();
	}

//	@Override
//	public RecipeType<?> getType() {
//		return ExtraDelightRecipes.DYNAMIC_SANDWICH.get();
//	}

    public static class Serializer implements RecipeSerializer<DynamicSkewerRecipe> {
        @Override
        public DynamicSkewerRecipe fromJson(ResourceLocation id, JsonObject json) {
            String group = GsonHelper.getAsString(json, "group", "");
            CraftingBookCategory category = CraftingBookCategory.CODEC.byName(
                    GsonHelper.getAsString(json, "category", "misc"),
                    CraftingBookCategory.MISC
            );

            NonNullList<Ingredient> ingredients = NonNullList.create();
            for (var element : GsonHelper.getAsJsonArray(json, "ingredients")) {
                ingredients.add(Ingredient.fromJson(element, false));
            }

            if (ingredients.isEmpty()) {
                throw new JsonParseException("No ingredients for shapeless recipe");
            }
            if (ingredients.size() > 9) {
                throw new JsonParseException("Too many ingredients for shapeless recipe");
            }

            ItemStack result = ShapedRecipe.itemStackFromJson(
                    JsonStackTransformer.addItemForIdFormat(
                            GsonHelper.getAsJsonObject(json, "result")
                    )
            );

            return new DynamicSkewerRecipe(id, group, category, result, ingredients);
        }

        @Override
        public DynamicSkewerRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
            String group = buffer.readUtf();
            CraftingBookCategory category = buffer.readEnum(CraftingBookCategory.class);
            int size = buffer.readVarInt();

            NonNullList<Ingredient> ingredients = NonNullList.withSize(size, Ingredient.EMPTY);
            ingredients.replaceAll(ignored -> Ingredient.fromNetwork(buffer));

            ItemStack result = buffer.readItem();
            return new DynamicSkewerRecipe(id, group, category, result, ingredients);
        }

        @Override
        public void toNetwork(FriendlyByteBuf buffer, DynamicSkewerRecipe recipe) {
            buffer.writeUtf(recipe.getGroup());
            buffer.writeEnum(recipe.category());
            buffer.writeVarInt(recipe.getIngredients().size());

            for (Ingredient ingredient : recipe.getIngredients()) {
                ingredient.toNetwork(buffer);
            }

            buffer.writeItem(recipe.getResultItem(null));
        }
    }
}