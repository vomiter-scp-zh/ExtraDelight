package com.vomiter.extradelight.registry;

import com.vomiter.extradelight.ExtraDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ExtraDelightBanners {
	public static final DeferredRegister<BannerPattern> BANNER_PATTERNS = DeferredRegister
			.create(Registries.BANNER_PATTERN, ExtraDelight.MOD_ID);

	public static final TagKey<BannerPattern> CITRUS_PATTERN_TAG = TagKey.create(Registries.BANNER_PATTERN,
			ExtraDelight.modLoc("citrus"));

	public static final RegistryObject<BannerPattern> CITRUS_PITH = BANNER_PATTERNS.register("banner_pattern_citrus_pith",
			() -> new BannerPattern("citrus_p"));
	
	public static final RegistryObject<BannerPattern> CITRUS_FRUIT = BANNER_PATTERNS.register("banner_pattern_citrus_fruit",
			() -> new BannerPattern("citrus_f"));

    public static final TagKey<BannerPattern> STRAWBERRY_PATTERN_TAG =
            TagKey.create(Registries.BANNER_PATTERN,
                    ExtraDelight.modLoc("strawberry"));

    public static final RegistryObject<BannerPattern> STRAWBERRY_OUTLINE =
            BANNER_PATTERNS.register("banner_pattern_strawberry",
                    () -> new BannerPattern("strawberry_o"));

    public static final RegistryObject<BannerPattern> STRAWBERRY_FILL =
            BANNER_PATTERNS.register("banner_pattern_strawberry_fill",
                    () -> new BannerPattern("strawberry_f"));

    public static final RegistryObject<BannerPattern> STRAWBERRY_LEAVES_OUTLINE =
            BANNER_PATTERNS.register("banner_pattern_strawberry_leaves",
                    () -> new BannerPattern("strawberry_l_o"));

    public static final RegistryObject<BannerPattern> STRAWBERRY_LEAVES_FILL =
            BANNER_PATTERNS.register("banner_pattern_strawberry_leaves_fill",
                    () -> new BannerPattern("strawberry_l_f"));

}