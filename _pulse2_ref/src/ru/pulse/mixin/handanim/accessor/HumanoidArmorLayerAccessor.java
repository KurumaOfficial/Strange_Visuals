package ru.pulse.mixin.handanim.accessor;

import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({HumanoidArmorLayer.class})
public interface HumanoidArmorLayerAccessor {
   @Accessor("modelSet")
   ArmorModelSet<?> handanim$getModelSet();

   @Accessor("babyModelSet")
   ArmorModelSet<?> handanim$getBabyModelSet();

   @Accessor("equipmentRenderer")
   EquipmentLayerRenderer handanim$getEquipmentRenderer();
}
