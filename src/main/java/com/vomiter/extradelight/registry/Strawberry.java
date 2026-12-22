package com.vomiter.extradelight.registry;

import com.vomiter.extradelight.common.blocks.RecipeFeastBlock;
import com.vomiter.extradelight.common.blocks.SimpleDirectionalBlock;
import com.vomiter.extradelight.common.blocks.crops.strawberry.StrawberryCrop;
import com.vomiter.extradelight.common.fluids.VinegarFluidBlock;
import com.vomiter.extradelight.common.items.EDFoods;
import com.vomiter.extradelight.common.items.MilkshakeDrinkItem;
import com.vomiter.extradelight.common.items.ToolTipConsumableItem;
import com.vomiter.extradelight.common.items.XAdeDrink;
import com.vomiter.extradelight.util.EDItemGenerator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.FoodValues;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.block.PieBlock;
import vectorwing.farmersdelight.common.item.HotCocoaItem;
import vectorwing.farmersdelight.common.item.MelonJuiceItem;
import vectorwing.farmersdelight.common.registry.ModBlocks;

import static com.vomiter.extradelight.registry.ExtraDelightBlocks.plate;
import static com.vomiter.extradelight.registry.ExtraDelightItems.drinkItem;
import static com.vomiter.extradelight.registry.ExtraDelightItems.stack1Item;
import static vectorwing.farmersdelight.common.registry.ModItems.bowlFoodItem;
import static vectorwing.farmersdelight.common.registry.ModItems.foodItem;

public class Strawberry {
	// Strawberry
	public static final RegistryObject<StrawberryCrop> STRAWBERRY_CROP = ExtraDelightBlocks.BLOCKS
			.register("strawberry_crop", () -> new StrawberryCrop(Block.Properties.copy(Blocks.WHEAT)));

	public static final RegistryObject<Item> STRAWBERRY_SEED = ExtraDelightItems.ITEMS.register("strawberry_seed",
			() -> new ItemNameBlockItem(STRAWBERRY_CROP.get(), new Item.Properties()));

	public static final RegistryObject<Item> STRAWBERRY = EDItemGenerator
			.register("strawberry", () -> new ToolTipConsumableItem(foodItem(EDFoods.STRAWBERRY), true))
			.advancementIngredients().finish();

	public static final RegistryObject<Block> WILD_STRAWBERRY = ExtraDelightBlocks.BLOCKS.register("wild_strawberry",
			() -> new CarpetBlock(Block.Properties.copy(Blocks.TALL_GRASS)) {

				protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
					return state.is(BlockTags.DIRT)
							|| state.getBlock() instanceof net.minecraft.world.level.block.FarmBlock;
				}

				@Override
                public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
					BlockPos blockpos = pos.below();
					BlockState belowBlockState = level.getBlockState(blockpos);
					boolean soilDecision = belowBlockState.canSustainPlant(level,
							blockpos, Direction.UP, STRAWBERRY_CROP.get());
					if (soilDecision) return true;
					return this.mayPlaceOn(belowBlockState, level, blockpos);
				}
			});
	public static final RegistryObject<Item> WILD_STRAWBERRY_ITEM = ExtraDelightItems.ITEMS
			.register("wild_strawberry_item", () -> new BlockItem(WILD_STRAWBERRY.get(), new Item.Properties()));

	public static final RegistryObject<Block> STRAWBERRY_CRATE = ExtraDelightBlocks.BLOCKS.register("strawberry_crate",
			() -> new Block(Block.Properties.copy(ModBlocks.BEETROOT_CRATE.get()).mapColor(MapColor.PLANT)));
	public static final RegistryObject<Item> STRAWBERRY_CRATE_ITEM = ExtraDelightItems.ITEMS
			.register("strawberry_crate_item", () -> new BlockItem(STRAWBERRY_CRATE.get(), new Item.Properties()));

	public static final RegistryObject<Item> SLICED_STRAWBERRY = EDItemGenerator
			.register("sliced_strawberry", () -> new Item(new Item.Properties().food(EDFoods.STRAWBERRY)))
			.advancementIngredients().finish();

	public static final RegistryObject<Block> STRAWBIGGY = ExtraDelightBlocks.BLOCKS.register("strawbiggy",
			() -> new SimpleDirectionalBlock(Block.Properties.copy(Blocks.MOSS_BLOCK).mapColor(MapColor.COLOR_RED)
					.sound(SoundType.HONEY_BLOCK)));
	public static final RegistryObject<Item> STRAWBIGGY_ITEM = ExtraDelightItems.ITEMS.register("strawbiggy_item",
			() -> new BlockItem(STRAWBIGGY.get(), new Item.Properties()));

	// Juice
	public static final RegistryObject<Item> STRAWBERRY_JUICE = EDItemGenerator
			.register("strawberry_juice", () -> new MelonJuiceItem(drinkItem())).advancementIngredients().finish();
	public static final RegistryObject<Item> STRAWBERRY_JUICE_FLUID_BUCKET = ExtraDelightItems.ITEMS.register(
			"strawberry_juice_fluid_bucket",
			() -> ExtraDelightItems.stack1bucketItem(ExtraDelightFluids.STRAWBERRY_JUICE));
	public static final RegistryObject<VinegarFluidBlock> STRAWBERRY_JUICE_FLUID_BLOCK = ExtraDelightBlocks.BLOCKS
			.register("strawberry_juice_fluid_block", () -> new VinegarFluidBlock(
					ExtraDelightFluids.STRAWBERRY_JUICE.FLUID.get(),
					BlockBehaviour.Properties.copy(Blocks.WATER).noCollission().strength(100.0F).noLootTable()));

	// Pink Lemonade
	public static final RegistryObject<Item> PINK_LEMONADE = EDItemGenerator
			.register("pink_lemonade", () -> new XAdeDrink(drinkItem(), 2)).drink().setHydration(20).setThirst(8)
			.setPoison(0).isCold(true).finish();
	public static final RegistryObject<RecipeFeastBlock> PINK_LEMONADE_TRAY = ExtraDelightBlocks.BLOCKS.register(
			"pink_lemonade_tray",
			() -> new RecipeFeastBlock(Block.Properties.copy(Blocks.GLASS).mapColor(MapColor.COLOR_PINK), true,
					plate));
	public static final RegistryObject<Item> PINK_LEMONADE_TRAY_ITEM = EDItemGenerator
			.register("pink_lemonade_tray_item", () -> new BlockItem(PINK_LEMONADE_TRAY.get(), new Item.Properties()))
			.advancementFeast().finish();

	// Cheesecake
	public static final RegistryObject<Item> STRAWBERRY_CHEESECAKE_SLICE = EDItemGenerator
			.register("strawberry_cheesecake_slice", () -> new Item(foodItem(FoodValues.PIE_SLICE)))
			.advancementDessert().servingToolTip().finish();
	public static final RegistryObject<Block> STRAWBERRY_CHEESECAKE = ExtraDelightBlocks.BLOCKS.register(
			"strawberry_cheesecake",
			() -> new PieBlock(Block.Properties.copy(Blocks.CAKE), STRAWBERRY_CHEESECAKE_SLICE));
	public static final RegistryObject<Item> STRAWBERRY_CHEESECAKE_ITEM = EDItemGenerator
			.register("strawberry_cheesecake", () -> new BlockItem(STRAWBERRY_CHEESECAKE.get(), new Item.Properties()))
			.advancementFeast().feastToolTip().finish();

	// Shortcake
	public static final RegistryObject<Item> STRAWBERRY_SHORTCAKE_SLICE = EDItemGenerator
			.register("strawberry_shortcake_slice", () -> new Item(foodItem(FoodValues.CAKE_SLICE)))
			.advancementDessert().servingToolTip().finish();
	public static final RegistryObject<PieBlock> STRAWBERRY_SHORTCAKE = ExtraDelightBlocks.BLOCKS.register(
			"strawberry_shortcake",
			() -> new PieBlock(Block.Properties.copy(Blocks.CAKE), STRAWBERRY_SHORTCAKE_SLICE) {
				@Override
				public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos,
						CollisionContext context) {
					return Block.box(2.0D, 0.0D, 2.0D, 14.0D, 3.0D, 14.0D);
				}
			});
	public static final RegistryObject<Item> STRAWBERRY_SHORTCAKE_ITEM = EDItemGenerator
			.register("strawberry_shortcake_item",
					() -> new BlockItem(STRAWBERRY_SHORTCAKE.get(), new Item.Properties()))
			.advancementFeast().feastToolTip().finish();

	// Cloud Cake
	public static final RegistryObject<RecipeFeastBlock> STRAWBERRY_CLOUD_CAKE = ExtraDelightBlocks.BLOCKS.register(
			"strawberry_cloud_cake",
			() -> new RecipeFeastBlock(Block.Properties.copy(Blocks.BROWN_WOOL).mapColor(MapColor.COLOR_PINK),
					true, ExtraDelightBlocks.pan));
	public static final RegistryObject<Item> STRAWBERRY_CLOUD_CAKE_ITEM = EDItemGenerator
			.register("strawberry_cloud_cake_item", () -> new BlockItem(STRAWBERRY_CLOUD_CAKE.get(), stack1Item()))
			.advancementFeast().finish();
	public static final RegistryObject<Item> STRAWBERRY_CLOUD_CAKE_SLICE = EDItemGenerator
			.register("strawberry_cloud_cake_slice",
					() -> new ToolTipConsumableItem(foodItem(EDFoods.STRAWBERRY_CLOUD_CAKE), true))
			.advancementDessert().servingToolTip().finish();

	// Pie
	public static final RegistryObject<Item> STRAWBERRY_PIE_SLICE = EDItemGenerator
			.register("strawberry_pie_slice", () -> new ToolTipConsumableItem(foodItem(FoodValues.PIE_SLICE), true))
			.advancementDessert().servingToolTip().finish();
	public static final RegistryObject<Block> STRAWBERRY_PIE = ExtraDelightBlocks.BLOCKS.register("strawberry_pie",
			() -> new PieBlock(Block.Properties.copy(Blocks.CAKE), STRAWBERRY_PIE_SLICE));
	public static final RegistryObject<Item> STRAWBERRY_PIE_ITEM = EDItemGenerator
			.register("strawberry_pie_item", () -> new BlockItem(STRAWBERRY_PIE.get(), new Item.Properties()))
			.advancementFeast().feastToolTip().finish();

	// Non-block stuff
	public static final RegistryObject<Item> ROASTED_BEETROOT = EDItemGenerator
			.register("roasted_beetroot", () -> new Item(foodItem(EDFoods.ROASTED_BEET))).advancementMeal().finish();

	public static final RegistryObject<Item> STRAWBERRY_CUSTARD = EDItemGenerator
			.register("strawberry_custard", () -> new Item(ExtraDelightItems.bottleFoodItem(EDFoods.CUSTARD)))
			.advancementDessert().finish();

	public static final RegistryObject<Item> STRAWBERRY_ICE_CREAM = EDItemGenerator
			.register("strawberry_ice_cream", () -> new Item(ExtraDelightItems.bottleFoodItem(EDFoods.ICE_CREAM)))
			.advancementDessert().finish();

	public static final RegistryObject<Item> STRAWBERRY_POPSICLE = EDItemGenerator
			.register("strawberry_popsicle", () -> new Item(foodItem(FoodValues.POPSICLE))).advancementDessert()
			.isColdFood().finish();

	public static final RegistryObject<Item> STRAWBERRY_MILK = EDItemGenerator
			.register("strawberry_milk", () -> new HotCocoaItem(drinkItem())).drink().setHydration(30).setThirst(2)
			.setPoison(0).isHot(false).finish();

	public static final RegistryObject<Item> STRAWBERRY_MILKSHAKE = EDItemGenerator
			.register("strawberry_milkshake", () -> new MilkshakeDrinkItem(drinkItem(), 4f)).drink().setHydration(20)
			.setThirst(2).setPoison(0).isHot(false).finish();

	public static final RegistryObject<Item> STRAWBERRY_MOUSSE = EDItemGenerator
			.register("strawberry_mousse",
					() -> new ToolTipConsumableItem(bowlFoodItem(EDFoods.STRAWBERRY_MOUSSE), true))
			.advancementDessert().finish();

	public static final RegistryObject<Item> STRAWBERRY_SYRUP_BOTTLE = EDItemGenerator
			.register("strawberry_syrup_bottle",
					() -> new Item(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE).food(Foods.HONEY_BOTTLE)))
			.advancementIngredients().finish();

	public static final RegistryObject<Item> STRAWBERRY_PASTA = EDItemGenerator
			.register("strawberry_pasta", () -> new ToolTipConsumableItem(bowlFoodItem(EDFoods.STRAWBERRY_PASTA), true))
			.advancementMeal().advancementDessert().finish();

	public static final RegistryObject<Item> STRAWBERRY_BEETROOT_SALAD = EDItemGenerator
			.register("strawberry_beetroot_salad", () -> new Item(foodItem(EDFoods.STRAWBERRY_BEETROOT_SALAD)))
			.advancementMeal().finish();

	public static final RegistryObject<Item> STRAWBERRY_FIELDS_SALAD = EDItemGenerator
			.register("strawberrry_fields_salad", () -> new Item(bowlFoodItem(EDFoods.STRAWBERRY_FIELDS_SALAD)))
			.advancementMeal().finish();

	public static final RegistryObject<Item> BLOOD_CHOCOLATE_DIPPED_STRAWBERRY = EDItemGenerator
			.register("blood_chocolate_dipped_strawberry",
					() -> new ToolTipConsumableItem(foodItem(EDFoods.DIPPED_STRAWBERRY), true))
			.advancementButchercraft().butchercraftToolTip().finish();
	public static final RegistryObject<Item> DARK_CHOCOLATE_DIPPED_STRAWBERRY = EDItemGenerator
			.register("dark_chocolate_dipped_strawberry",
					() -> new ToolTipConsumableItem(foodItem(EDFoods.DIPPED_STRAWBERRY), true))
			.advancementCandy().finish();
	public static final RegistryObject<Item> MILK_CHOCOLATE_DIPPED_STRAWBERRY = EDItemGenerator
			.register("milk_chocolate_dipped_strawberry",
					() -> new ToolTipConsumableItem(foodItem(EDFoods.DIPPED_STRAWBERRY), true))
			.advancementCandy().finish();
	public static final RegistryObject<Item> WHITE_CHOCOLATE_DIPPED_STRAWBERRY = EDItemGenerator
			.register("white_chocolate_dipped_strawberry",
					() -> new ToolTipConsumableItem(foodItem(EDFoods.DIPPED_STRAWBERRY), true))
			.advancementCandy().finish();

    
    /*
    TODO:
	public static final RegistryObject<Item> STRAWBERRY_HAT = ExtraDelightItems.ITEMS.register("strawberry_hat",
			() -> new ArmorItem(EDArmorMaterial.STRAWBERRY, ArmorItem.Type.HELMET,
					new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(5))));
     */
    
	public static final RegistryObject<Item> STRAWBERRY_PATTERN_ITEM = ExtraDelightItems.ITEMS.register(
			"strawberry_banner_item",
			() -> new BannerPatternItem(ExtraDelightBanners.STRAWBERRY_PATTERN_TAG, stack1Item()));

}