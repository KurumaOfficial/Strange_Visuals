package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pulse.jX;

@Environment(EnvType.CLIENT)
@Mixin({LivingEntityRenderState.class})
public abstract class LivingEntityRenderStateMixin implements jX {
   @Unique
   private LivingEntity pulse$entity;

   @Override
   public LivingEntity pulse$getEntity() {
      return this.pulse$entity;
   }

   @Override
   public void pulse$setEntity(LivingEntity var1) {
      this.pulse$entity = var1;
   }
}
