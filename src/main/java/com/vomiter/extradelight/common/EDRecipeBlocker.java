package com.vomiter.extradelight.common;

import com.vomiter.extradelight.ExtraDelightConfig;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;

import java.util.List;
import java.util.stream.Stream;

public class EDRecipeBlocker {
    static final List<ResourceLocation> REPLACED_RECIPES = Stream.of(
            "farmersdelight:apple_pie",
            "farmersdelight:chocolate_pie",
            "farmersdelight:fruit_salad",
            "farmersdelight:honey_cookie",
            "farmersdelight:honey_glazed_ham_block",
            "farmersdelight:melon_popsicle",
            "farmersdelight:mixed_salad",
            "farmersdelight:pie_crust",
            "farmersdelight:roast_chicken_block",
            "farmersdelight:shepherds_pie_block",
            "farmersdelight:sweet_berry_cheesecake",
            "farmersdelight:sweet_berry_cookie",
            "farmersdelight:wheat_dough_from_egg",
            "farmersdelight:wheat_dough_from_water",
            "farmersdelight:cooking/beef_stew",
            "farmersdelight:cooking/fish_stew",
            "corn_delight:cutting/corn"
    ).map(ResourceLocation::parse)
            .toList();
    public static boolean shouldBlock(ResourceLocation id, Recipe recipe, RegistryAccess registryAccess){
        if(ExtraDelightConfig.DISABLE_REPLACED_DELIGHT_RECIPES.get()){
            return REPLACED_RECIPES.contains(id);
        }
        return false;
    }
}
