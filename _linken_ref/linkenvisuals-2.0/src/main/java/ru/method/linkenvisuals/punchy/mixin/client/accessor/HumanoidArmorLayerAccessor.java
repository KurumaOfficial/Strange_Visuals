package ru.method.linkenvisuals.punchy.mixin.client.accessor;

import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ArmorFeatureRenderer.class)
public interface HumanoidArmorLayerAccessor {
  @Accessor("innerModel")
  BipedEntityModel<?> punchy$getInnerModel();

  @Accessor("outerModel")
  BipedEntityModel<?> punchy$getOuterModel();

  @Accessor("babyInnerModel")
  BipedEntityModel<?> punchy$getInnerModelBaby();

  @Accessor("babyOuterModel")
  BipedEntityModel<?> punchy$getOuterModelBaby();

  @Accessor("equipmentRenderer")
  EquipmentRenderer punchy$getEquipmentRenderer();
}
