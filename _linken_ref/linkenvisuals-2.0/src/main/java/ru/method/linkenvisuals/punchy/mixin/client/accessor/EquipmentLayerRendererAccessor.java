package ru.method.linkenvisuals.punchy.mixin.client.accessor;

import net.minecraft.client.render.entity.equipment.EquipmentModelLoader;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EquipmentRenderer.class)
public interface EquipmentLayerRendererAccessor {
  @Accessor("equipmentModelLoader")
  EquipmentModelLoader punchy$getEquipmentAssets();
}
