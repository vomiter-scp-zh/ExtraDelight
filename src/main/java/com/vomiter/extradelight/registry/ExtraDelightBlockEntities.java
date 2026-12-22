package com.vomiter.extradelight.registry;

import com.vomiter.extradelight.ExtraDelight;
import com.vomiter.extradelight.common.complex.cornhuskdoll.CornHuskDollBlockEntity;
import com.vomiter.extradelight.common.complex.cabinet.countercabinet.CounterCabinetBlockEntity;
import com.vomiter.extradelight.common.complex.displays.candybowl.CandyBowlEntity;
import com.vomiter.extradelight.common.complex.displays.food.FoodDisplayEntity;
import com.vomiter.extradelight.common.complex.displays.fruitbowl.FruitBowlBlockEntity;
import com.vomiter.extradelight.common.complex.displays.knife.KnifeBlockEntity;
import com.vomiter.extradelight.common.complex.displays.spice.SpiceRackBlock;
import com.vomiter.extradelight.common.complex.displays.spice.SpiceRackEntity;
import com.vomiter.extradelight.common.complex.displays.spice.SpiceRackFullBlock;
import com.vomiter.extradelight.common.complex.displays.wreath.WreathEntity;
import com.vomiter.extradelight.common.complex.cabinet.sink.SinkCabinetBlockEntity;
import com.vomiter.extradelight.common.complex.dynamic_feast.DynamicContainerFeastBlock;
import com.vomiter.extradelight.common.complex.dynamic_feast.DynamicContainerFeastBlockEntity;
import com.vomiter.extradelight.common.complex.fluid_handler.keg.KegBlock;
import com.vomiter.extradelight.common.complex.jar.JarBlock;
import com.vomiter.extradelight.common.complex.jar.JarBlockEntity;
import com.vomiter.extradelight.common.complex.portable.chocolatebox.ChocolateBoxBlockEntity;
import com.vomiter.extradelight.common.complex.fluid_handler.funnel.FunnelBlockEntity;
import com.vomiter.extradelight.common.complex.fluid_handler.keg.KegBlockEntity;
import com.vomiter.extradelight.common.complex.fluid_handler.tap.TapBlockEntity;
import com.vomiter.extradelight.common.complex.portable.picnicbasket.PicnicBasketBlockEntity;
import com.vomiter.extradelight.common.complex.jardisplay.JarDisplayBlockEntity;
import com.vomiter.extradelight.common.complex.workstations.chiller.ChillerBlockEntity;
import com.vomiter.extradelight.common.complex.workstations.dryingrack.DryingRackBlockEntity;
import com.vomiter.extradelight.common.complex.workstations.evaporator.EvaporatorBlockEntity;
import com.vomiter.extradelight.common.complex.workstations.juicer.JuicerBlockEntity;
import com.vomiter.extradelight.common.complex.workstations.meltingpot.MeltingPotBlockEntity;
import com.vomiter.extradelight.common.complex.workstations.mixingbowl.MixingBowlBlockEntity;
import com.vomiter.extradelight.common.complex.workstations.mortar.MortarBlockEntity;
import com.vomiter.extradelight.common.complex.workstations.oven.OvenBlockEntity;
import com.vomiter.extradelight.common.complex.workstations.vat.VatBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

public class ExtraDelightBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> TILES = DeferredRegister
            .create(ForgeRegistries.BLOCK_ENTITY_TYPES, ExtraDelight.MOD_ID);

    public static final RegistryObject<BlockEntityType<DynamicContainerFeastBlockEntity>> DYNAMIC_CONTAINER_FEAST
            = TILES.register("dynamic_container_feast", () -> BlockEntityType.Builder.of(
                    DynamicContainerFeastBlockEntity::new,
                    ForgeRegistries.BLOCKS.getValues().stream()
                    .filter(block -> block instanceof DynamicContainerFeastBlock)
                    .toArray(Block[]::new)
    ).build(null));

    public static final RegistryObject<BlockEntityType<OvenBlockEntity>> OVEN = TILES.register(
            "oven", () -> BlockEntityType.Builder.of(OvenBlockEntity::new, ExtraDelightBlocks.OVEN.get()).build(null));

    public static final RegistryObject<BlockEntityType<MixingBowlBlockEntity>> MIXING_BOWL = TILES
            .register("mixing_bowl", () -> BlockEntityType.Builder
                    .of(MixingBowlBlockEntity::new, ExtraDelightBlocks.MIXING_BOWL.get()).build(null));

    public static final RegistryObject<BlockEntityType<MortarBlockEntity>> MORTAR = TILES
            .register("mortar", () -> BlockEntityType.Builder
                    .of(MortarBlockEntity::new, ExtraDelightBlocks.MORTAR_STONE.get()).build(null));

    public static final RegistryObject<BlockEntityType<DryingRackBlockEntity>> DRYING_RACK = TILES
            .register("drying_rack", () -> BlockEntityType.Builder
                    .of(DryingRackBlockEntity::new, ExtraDelightBlocks.DRYING_RACK.get()).build(null));

    public static final RegistryObject<BlockEntityType<MeltingPotBlockEntity>> MELTING_POT = TILES
            .register("melting_pot", () -> BlockEntityType.Builder
                    .of(MeltingPotBlockEntity::new, ExtraDelightBlocks.MELTING_POT.get()).build(null));

    public static final RegistryObject<BlockEntityType<ChillerBlockEntity>> CHILLER = TILES
            .register("chiller", () -> BlockEntityType.Builder
                    .of(ChillerBlockEntity::new, ExtraDelightBlocks.CHILLER.get()).build(null));

    public static final RegistryObject<BlockEntityType<VatBlockEntity>> VAT = TILES.register("vat",
            () -> BlockEntityType.Builder.of(VatBlockEntity::new, ExtraDelightBlocks.VAT.get()).build(null));

    public static final RegistryObject<BlockEntityType<EvaporatorBlockEntity>> EVAPORATOR = TILES
            .register("evaporator", () -> BlockEntityType.Builder
                    .of(EvaporatorBlockEntity::new, ExtraDelightBlocks.EVAPORATOR.get()).build(null));

    public static final RegistryObject<BlockEntityType<JuicerBlockEntity>> JUICER = TILES.register(
            "juicer",
            () -> BlockEntityType.Builder.of(JuicerBlockEntity::new, ExtraDelightBlocks.JUICER.get()).build(null));

    public static final RegistryObject<BlockEntityType<FunnelBlockEntity>> FUNNEL = TILES.register(
            "funnel",
            () -> BlockEntityType.Builder.of(FunnelBlockEntity::new, ExtraDelightBlocks.FUNNEL.get()).build(null));

    public static final RegistryObject<BlockEntityType<ChocolateBoxBlockEntity>> CHOCOLATE_BOX = TILES
            .register("chocolate_box", () -> BlockEntityType.Builder.of(ChocolateBoxBlockEntity::new,
                            ExtraDelightBlocks.WHITE_CHOCOLATE_BOX.get(), ExtraDelightBlocks.ORANGE_CHOCOLATE_BOX.get(),
                            ExtraDelightBlocks.MAGENTA_CHOCOLATE_BOX.get(), ExtraDelightBlocks.LIGHT_BLUE_CHOCOLATE_BOX.get(),
                            ExtraDelightBlocks.YELLOW_CHOCOLATE_BOX.get(), ExtraDelightBlocks.LIME_CHOCOLATE_BOX.get(),
                            ExtraDelightBlocks.PINK_CHOCOLATE_BOX.get(), ExtraDelightBlocks.GRAY_CHOCOLATE_BOX.get(),
                            ExtraDelightBlocks.LIGHT_GRAY_CHOCOLATE_BOX.get(), ExtraDelightBlocks.CYAN_CHOCOLATE_BOX.get(),
                            ExtraDelightBlocks.BLUE_CHOCOLATE_BOX.get(), ExtraDelightBlocks.BROWN_CHOCOLATE_BOX.get(),
                            ExtraDelightBlocks.GREEN_CHOCOLATE_BOX.get(), ExtraDelightBlocks.RED_CHOCOLATE_BOX.get(),
                            ExtraDelightBlocks.BLACK_CHOCOLATE_BOX.get(), ExtraDelightBlocks.PURPLE_CHOCOLATE_BOX.get())
                    .build(null));

    public static final RegistryObject<BlockEntityType<TapBlockEntity>> TAP = TILES.register("tap",
            () -> BlockEntityType.Builder.of(TapBlockEntity::new, ExtraDelightBlocks.TAP.get()).build(null));

    public static final RegistryObject<BlockEntityType<KegBlockEntity>> KEG = TILES.register("keg",
            () -> BlockEntityType.Builder.of(KegBlockEntity::new,
                    ForgeRegistries.BLOCKS.getValues().stream().filter(block -> block instanceof KegBlock).toArray(Block[]::new)
            ).build(null));

    public static final RegistryObject<BlockEntityType<FoodDisplayEntity>> FOOD_DISPLAY = TILES
            .register("food_display", () -> BlockEntityType.Builder
                    .of(FoodDisplayEntity::new, AestheticBlocks.getRegistryListAsBlocks(AestheticBlocks.FOOD_DISPLAY))
                    .build(null));

    public static final RegistryObject<BlockEntityType<FruitBowlBlockEntity>> FRUIT_BOWL = TILES.register(
            "fruit_bowl",
            () -> BlockEntityType.Builder.of(FruitBowlBlockEntity::new, ExtraDelightBlocks.FRUIT_BOWL.get()).build(null));

    public static final RegistryObject<BlockEntityType<KnifeBlockEntity>> KNIFE_BLOCK = TILES
            .register("knife_block", () -> BlockEntityType.Builder
                    .of(KnifeBlockEntity::new, AestheticBlocks.getRegistryListAsBlocks(AestheticBlocks.KNIFE_BLOCKS))
                    .build(null));


    private static Block[]spiceRack(){
        return ForgeRegistries
                .BLOCKS
                .getValues()
                .stream()
                .filter(b -> b instanceof SpiceRackBlock || b instanceof SpiceRackFullBlock)
                .toArray(Block[]::new);
    }
    public static final RegistryObject<BlockEntityType<SpiceRackEntity>> SPICE_RACK = TILES
            .register("spice_rack", () -> BlockEntityType.Builder
                    .of(
                            SpiceRackEntity::new,
                            spiceRack()
                            )
                    .build(null));

    public static final RegistryObject<BlockEntityType<WreathEntity>> WREATH = TILES.register(
            "wreath",
            () -> BlockEntityType.Builder
                    .of(WreathEntity::new, AestheticBlocks.getRegistryListAsBlocks(AestheticBlocks.WREATHS))
                    .build(null));

    public static final RegistryObject<BlockEntityType<SinkCabinetBlockEntity>> SINK_BLOCK = TILES
			.register("sink_block", () -> BlockEntityType.Builder
					.of(SinkCabinetBlockEntity::new, AestheticBlocks.getRegistryListAsBlocks(AestheticBlocks.SINKS))
					.build(null));

	public static final RegistryObject<BlockEntityType<CounterCabinetBlockEntity>> COUNTER_CABINET_BLOCK = TILES
			.register("counter_cabinet_block",
					() -> BlockEntityType.Builder
							.of(CounterCabinetBlockEntity::new,
									AestheticBlocks.getRegistryListAsBlocks(AestheticBlocks.COUNTER_CABINETS))
							.build(null));

    public static final RegistryObject<BlockEntityType<PicnicBasketBlockEntity>> PICNIC_BASKET = TILES
            .register("picnic_basket",
                    () -> BlockEntityType.Builder
                            .of(PicnicBasketBlockEntity::new, SummerCitrus.WHITE_PICNIC_BASKET.get(),
                                    SummerCitrus.ORANGE_PICNIC_BASKET.get(), SummerCitrus.MAGENTA_PICNIC_BASKET.get(),
                                    SummerCitrus.LIGHT_BLUE_PICNIC_BASKET.get(),
                                    SummerCitrus.YELLOW_PICNIC_BASKET.get(), SummerCitrus.LIME_PICNIC_BASKET.get(),
                                    SummerCitrus.PINK_PICNIC_BASKET.get(), SummerCitrus.GRAY_PICNIC_BASKET.get(),
                                    SummerCitrus.LIGHT_GRAY_PICNIC_BASKET.get(), SummerCitrus.CYAN_PICNIC_BASKET.get(),
                                    SummerCitrus.BLUE_PICNIC_BASKET.get(), SummerCitrus.BROWN_PICNIC_BASKET.get(),
                                    SummerCitrus.GREEN_PICNIC_BASKET.get(), SummerCitrus.RED_PICNIC_BASKET.get(),
                                    SummerCitrus.BLACK_PICNIC_BASKET.get(), SummerCitrus.PURPLE_PICNIC_BASKET.get())
                            .build(null));

    public static final RegistryObject<BlockEntityType<CornHuskDollBlockEntity>> CORN_HUSK_DOLL = TILES
			.register("corn_husk_doll", () -> BlockEntityType.Builder
					.of(CornHuskDollBlockEntity::new, AestheticBlocks.CORN_HUSK_DOLL.get()).build(null));

    public static final RegistryObject<BlockEntityType<CandyBowlEntity>> CANDY_BOWL = TILES
            .register("candy_bowl", () -> BlockEntityType.Builder
                    .of(CandyBowlEntity::new, ExtraDelightBlocks.CANDY_BOWL.get()).build(null));

    public static final RegistryObject<BlockEntityType<JarDisplayBlockEntity>> JAR_DISPLAY = TILES
            .register("jar_display", () -> BlockEntityType.Builder
                    .of(JarDisplayBlockEntity::new, Fermentation.JAR_DISPLAY_BLOCK.get()).build(null));

    public static final RegistryObject<BlockEntityType<JarBlockEntity>> JAR = TILES.register("jar",
            () -> BlockEntityType.Builder.of(JarBlockEntity::new,
                    ForgeRegistries.BLOCKS.getValues().stream().filter(block -> block instanceof JarBlock).toArray(Block[]::new)
            ).build(null));



    /*
    public static void addCabinets( event) {
        event.modify(ModBlockEntityTypes.CABINET.get(), ExtraDelightBlocks.CINNAMON_CABINET.get(),
                ExtraDelightBlocks.FRUIT_CABINET.get());
        event.modify(ModBlockEntityTypes.CABINET.get(),
                AestheticBlocks.getRegistryListAsBlocks(AestheticBlocks.CABINETS));
    };





     */
}