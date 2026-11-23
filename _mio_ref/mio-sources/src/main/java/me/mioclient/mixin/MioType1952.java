package me.mioclient.mixin;

import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.entity.Entity;
import net.minecraft.entity.PositionInterpolator;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PositionInterpolator.class)
public abstract class MioType1952 {
   private static NoRenderModule m$$HsqGgExxPlCc4mA1pyB6gThjrcwHGCxkU5KXB8YXCNNe5s4UkQ0s4WbVmpDrbFd7NEhIN0Y9NAp48deHXkQLPc5BudsehG4Ft;
   @Shadow
   @Final
   private Entity entity;

   @Shadow
   public abstract void clear();

   @Inject(method = "refreshPositionAndAngles(Lnet/minecraft/util/math/Vec3d;FF)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Vec3d var1, float var2, float var3, CallbackInfo var4
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$XfDGBwJ0MyovHn8Dz5lnrRkEpCZdKE2aFiS4CI59mS4wwI492a7NxNJk6Od7wmfXILLetHIZQUnMxfkL0mRDvegZw1wlYU0LZ
            .getValue()) {
         this.entity.refreshPositionAndAngles(var1, var2, var3);
         this.clear();
         var4.cancel();
      }
   }
}
