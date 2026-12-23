package com.vomiter.extradelight.common;

import com.vomiter.extradelight.registry.ExtraDelightItems;
import com.vomiter.extradelight.registry.Fermentation;
import com.vomiter.extradelight.registry.Strawberry;
import com.vomiter.extradelight.registry.SummerCitrus;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.ComposterBlock;

public final class ExtraCompostable {

    private ExtraCompostable() {
    }

    public static void setup() {
        add(0.2F,
                ExtraDelightItems.CINNAMON_BARK.get(),
                ExtraDelightItems.CORN_COB.get(),
                ExtraDelightItems.CORN_HUSK.get(),
                ExtraDelightItems.CORN_ON_COB.get(),
                ExtraDelightItems.CORN_SILK.get(),
                ExtraDelightItems.DRIED_CORN_HUSK.get(),
                ExtraDelightItems.GINGER_CUTTING.get(),
                ExtraDelightItems.MARSHMALLOW.get(),
                ExtraDelightItems.MINT.get(),
                ExtraDelightItems.PEANUTS.get(),
                Strawberry.SLICED_STRAWBERRY.get(),
                SummerCitrus.MELON_CHUNKS.get(),
                SummerCitrus.MELON_RIND.get()
        );

        add(0.3F,
                ExtraDelightItems.APPLE_LEAVES.get(),
                ExtraDelightItems.CACTUS.get(),
                ExtraDelightItems.CHILI_SEEDS.get(),
                ExtraDelightItems.CINNAMON_LEAVES.get(),
                ExtraDelightItems.CINNAMON_SAPLING.get(),
                ExtraDelightItems.COFFEE_CHERRIES.get(),
                ExtraDelightItems.HAZELNUTS.get(),
                ExtraDelightItems.HAZELNUT_LEAVES.get(),
                ExtraDelightItems.HAZELNUT_SAPLING.get(),
                Fermentation.CUCUMBER_SEED.get(),
                Strawberry.STRAWBERRY.get(),
                Strawberry.STRAWBERRY_SEED.get(),
                SummerCitrus.GRAPEFRUIT_LEAVES_ITEM.get(),
                SummerCitrus.GRAPEFRUIT_SAPLING_ITEM.get(),
                SummerCitrus.LEMON_LEAVES_ITEM.get(),
                SummerCitrus.LEMON_SAPLING_ITEM.get(),
                SummerCitrus.LIME_LEAVES_ITEM.get(),
                SummerCitrus.LIME_SAPLING_ITEM.get(),
                SummerCitrus.ORANGE_LEAVES_ITEM.get(),
                SummerCitrus.ORANGE_SAPLING_ITEM.get()
        );

        add(0.4F,
                ExtraDelightItems.HAZELNUTS_IN_SHELL.get(),
                ExtraDelightItems.PEANUTS_IN_SHELL.get()
        );

        add(0.5F,
                ExtraDelightItems.BREAD_SLICE.get(),
                ExtraDelightItems.CORN_SEEDS.get(),
                ExtraDelightItems.GARLIC_CLOVE.get(),
                ExtraDelightItems.SLICED_APPLE.get(),
                ExtraDelightItems.SLICED_CHILI.get(),
                ExtraDelightItems.SLICED_GINGER.get(),
                ExtraDelightItems.SLICED_ONION.get(),
                ExtraDelightItems.SLICED_POTATO.get(),
                ExtraDelightItems.SLICED_TOMATO.get(),
                Fermentation.SLICED_CUCUMBER_ITEM.get(),
                Fermentation.SOYBEANS.get(),
                SummerCitrus.SLICED_GRAPEFRUIT.get(),
                SummerCitrus.SLICED_LEMON.get(),
                SummerCitrus.SLICED_LIME.get(),
                SummerCitrus.SLICED_ORANGE.get()
        );

        add(0.65F,
                ExtraDelightItems.APPLE_COOKIE_DOUGH.get(),
                ExtraDelightItems.CHILI.get(),
                ExtraDelightItems.CHOCOLATE_COOKIE_DOUGH.get(),
                ExtraDelightItems.GARLIC.get(),
                ExtraDelightItems.GINGER.get(),
                ExtraDelightItems.GINGERBREAD_COOKIE_DOUGH.get(),
                ExtraDelightItems.GLOW_BERRY_COOKIE_DOUGH.get(),
                ExtraDelightItems.MALLOW_ROOT.get(),
                ExtraDelightItems.NUT_BUTTER_COOKIE_DOUGH.get(),
                ExtraDelightItems.PUMPKIN_COOKIE_DOUGH.get(),
                ExtraDelightItems.SUGAR_COOKIE_DOUGH.get(),
                ExtraDelightItems.UNSHUCKED_CORN.get(),
                ExtraDelightItems.WILD_CHILI_BLOCK.get(),
                ExtraDelightItems.WILD_GARLIC_BLOCK.get(),
                ExtraDelightItems.WILD_GINGER.get(),
                ExtraDelightItems.WILD_MALLOW_ROOT_BLOCK.get(),
                ExtraDelightItems.WILD_PEANUT_BLOCK.get(),
                Fermentation.CUCUMBER.get(),
                Fermentation.SOYBEAN_POD.get(),
                Fermentation.WILD_CUCUMBER_ITEM.get(),
                Fermentation.WILD_SOYBEAN_ITEM.get(),
                Strawberry.WILD_STRAWBERRY_ITEM.get(),
                SummerCitrus.GRAPEFRUIT.get(),
                SummerCitrus.LEMON.get(),
                SummerCitrus.LIME.get(),
                SummerCitrus.ORANGE.get()
        );

        add(0.85F,
                ExtraDelightItems.APPLE_CHEESECAKE_SLICE.get(),
                ExtraDelightItems.APPLE_COOKIE.get(),
                ExtraDelightItems.BACON_EGG_PIE_SLICE.get(),
                ExtraDelightItems.CARAMEL_CHEESECAKE_SLICE.get(),
                ExtraDelightItems.CHEESECAKE_SLICE.get(),
                ExtraDelightItems.CHOCOLATE_CAKE.get(),
                ExtraDelightItems.CHOCOLATE_CHEESECAKE_SLICE.get(),
                ExtraDelightItems.CHOCOLATE_COOKIE.get(),
                ExtraDelightItems.COFFEE_CAKE_SLICE.get(),
                ExtraDelightItems.CORN_COB_BUNDLE.get(),
                ExtraDelightItems.CORN_HUSK_BUNDLE.get(),
                ExtraDelightItems.DRIED_CORN_HUSK_BUNDLE.get(),
                ExtraDelightItems.GINGERBREAD_COOKIE.get(),
                ExtraDelightItems.GLOW_BERRY_CHEESECAKE_SLICE.get(),
                ExtraDelightItems.GLOW_BERRY_COOKIE.get(),
                ExtraDelightItems.GLOW_BERRY_PIE_SLICE.get(),
                ExtraDelightItems.GRASSHOPPER_PIE_SLICE.get(),
                ExtraDelightItems.HONEY_CHEESECAKE_SLICE.get(),
                ExtraDelightItems.MEAT_PIE_SLICE.get(),
                ExtraDelightItems.MILK_TART_SLICE.get(),
                ExtraDelightItems.MISSISSIPPI_MUD_PIE_SLICE.get(),
                ExtraDelightItems.NUT_BUTTER_COOKIE.get(),
                ExtraDelightItems.PANFORTE_SLICE.get(),
                ExtraDelightItems.PUMPKIN_CHEESECAKE_SLICE.get(),
                ExtraDelightItems.PUMPKIN_COOKIE.get(),
                ExtraDelightItems.PUMPKIN_PIE_SLICE.get(),
                ExtraDelightItems.PUMPKIN_ROLL.get(),
                ExtraDelightItems.QUICHE_SLICE.get(),
                ExtraDelightItems.SUGAR_COOKIE.get(),
                ExtraDelightItems.SWEET_BERRY_PIE_SLICE.get(),
                ExtraDelightItems.TARTE_TATIN_SLICE.get(),
                Fermentation.STEAK_PICKLED_ONION_PIE_SLICE.get(),
                Strawberry.STRAWBERRY_CHEESECAKE_SLICE.get(),
                Strawberry.STRAWBERRY_PIE_SLICE.get(),
                Strawberry.STRAWBERRY_SHORTCAKE_SLICE.get(),
                SummerCitrus.KEY_LIME_PIE_SLICE.get(),
                SummerCitrus.KYIV_CAKE_SLICE.get(),
                SummerCitrus.LEMON_CUCUMBER_CAKE_SLICE.get(),
                SummerCitrus.LEMON_MERINGUE_PIE_SLICE.get(),
                SummerCitrus.MELON_LAYER_CAKE_SLICE.get(),
                SummerCitrus.PAVLOVA_SLICE.get()
        );

        add(1.0F,
                ExtraDelightItems.APPLE_CHEESECAKE_ITEM.get(),
                ExtraDelightItems.APPLE_COOKIE_BLOCK.get(),
                ExtraDelightItems.BACON_EGG_PIE.get(),
                ExtraDelightItems.BAD_FOOD.get(),
                ExtraDelightItems.CARAMEL_CHEESECAKE_ITEM.get(),
                ExtraDelightItems.CHEESECAKE_ITEM.get(),
                ExtraDelightItems.CHOCOLATE_CAKE_BLOCK.get(),
                ExtraDelightItems.CHOCOLATE_CHEESECAKE_ITEM.get(),
                ExtraDelightItems.CHOCOLATE_COOKIE_BLOCK.get(),
                ExtraDelightItems.COFFEE_CAKE_FEAST.get(),
                ExtraDelightItems.GINGERBREAD_COOKIE_BLOCK.get(),
                ExtraDelightItems.GLOW_BERRY_CHEESECAKE_ITEM.get(),
                ExtraDelightItems.GLOW_BERRY_COOKIE_BLOCK.get(),
                ExtraDelightItems.GLOW_BERRY_PIE_ITEM.get(),
                ExtraDelightItems.GRASSHOPPER_PIE.get(),
                ExtraDelightItems.HONEY_CHEESECAKE_ITEM.get(),
                ExtraDelightItems.MEAT_PIE_BLOCK_ITEM.get(),
                ExtraDelightItems.MILK_TART_FEAST.get(),
                ExtraDelightItems.MISSISSIPPI_MUD_PIE.get(),
                ExtraDelightItems.NUT_BUTTER_COOKIE_BLOCK.get(),
                ExtraDelightItems.PANFORTE.get(),
                ExtraDelightItems.PUMPKIN_CHEESECAKE_ITEM.get(),
                ExtraDelightItems.PUMPKIN_COOKIE_BLOCK.get(),
                ExtraDelightItems.PUMPKIN_PIE_ITEM.get(),
                ExtraDelightItems.PUMPKIN_ROLL_FEAST.get(),
                ExtraDelightItems.QUICHE.get(),
                ExtraDelightItems.SUGAR_COOKIE_BLOCK.get(),
                ExtraDelightItems.SWEET_BERRY_PIE_ITEM.get(),
                ExtraDelightItems.TARTE_TATIN.get(),
                Fermentation.STEAK_PICKLED_ONION_PIE_ITEM.get(),
                Strawberry.STRAWBERRY_CHEESECAKE_ITEM.get(),
                Strawberry.STRAWBERRY_PIE_ITEM.get(),
                Strawberry.STRAWBERRY_SHORTCAKE_ITEM.get(),
                SummerCitrus.KEY_LIME_PIE_ITEM.get(),
                SummerCitrus.KYIV_CAKE_ITEM.get(),
                SummerCitrus.LEMON_CUCUMBER_CAKE_ITEM.get(),
                SummerCitrus.LEMON_MERINGUE_PIE_ITEM.get(),
                SummerCitrus.MELON_LAYER_CAKE_ITEM.get(),
                SummerCitrus.PAVLOVA_ITEM.get()
        );
    }

    private static void add(float chance, ItemLike... items) {
        for (ItemLike item : items) {
            ComposterBlock.COMPOSTABLES.put(item.asItem(), chance);
        }
    }
}