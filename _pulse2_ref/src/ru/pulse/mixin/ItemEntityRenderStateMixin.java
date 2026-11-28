package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pulse.jV;

@Environment(EnvType.CLIENT)
@Mixin({ItemEntityRenderState.class})
public abstract class ItemEntityRenderStateMixin implements jV {
   @Unique
   private boolean pulse$onGround;
   @Unique
   private boolean pulse$shouldScale;
   @Unique
   private float pulse$physicAngle;
   @Unique
   private float pulse$physicYaw;

   @Override
   public boolean pulse$isOnGround() {
      return this.pulse$onGround;
   }

   @Override
   public void pulse$setOnGround(boolean var1) {
      this.pulse$onGround = var1;
   }

   @Override
   public boolean pulse$isShouldScale() {
      return this.pulse$shouldScale;
   }

   @Override
   public void pulse$setShouldScale(boolean var1) {
      this.pulse$shouldScale = var1;
   }

   @Override
   public float pulse$getPhysicAngle() {
      return this.pulse$physicAngle;
   }

   @Override
   public float pulse$getPhysicYaw() {
      return this.pulse$physicYaw;
   }

   @Override
   public void pulse$setPhysic(float var1, float var2) {
      this.pulse$physicAngle = var1;
      this.pulse$physicYaw = var2;
   }
}
