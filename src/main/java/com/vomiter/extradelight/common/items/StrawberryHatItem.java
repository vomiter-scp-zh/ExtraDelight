package com.vomiter.extradelight.common.items;

import com.vomiter.extradelight.ExtraDelight;
import com.vomiter.extradelight.client.models.StrawberryHatModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.function.Consumer;

public final class StrawberryHatItem extends ArmorItem {
    public StrawberryHatItem() {
        super(Material.STRAWBERRY, Type.HELMET, new Properties());
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity livingEntity, ItemStack itemStack,
                                                          EquipmentSlot equipmentSlot, HumanoidModel<?> original) {
                EntityModelSet models = Minecraft.getInstance().getEntityModels();
                ModelPart root = models.bakeLayer(StrawberryHatModel.LAYER_LOCATION);
                return new StrawberryHatModel(root);
            }
        });
    }

    private enum Material implements ArmorMaterial {
        STRAWBERRY;

        @Override public int getDurabilityForType(Type type) { return ArmorMaterials.LEATHER.getDurabilityForType(type); }
        @Override public int getDefenseForType(Type type) { return 1; }
        @Override public int getEnchantmentValue() { return 5; }
        @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_LEATHER; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(ItemTags.WOOL); }
        @Override public String getName() { return ExtraDelight.MOD_ID + ":strawberry"; }
        @Override public float getToughness() { return 0.0F; }
        @Override public float getKnockbackResistance() { return 0.0F; }
    }
}
