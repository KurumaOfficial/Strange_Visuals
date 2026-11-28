package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.iE;
import pulse.iH;
import pulse.iu;
import pulse.kC;
import pulse.lr;
import pulse.mR;
import pulse.mY;

@Mixin({Entity.class})
public abstract class EntityMixin {
   @Shadow
   private boolean hasGlowingTag;

   @Inject(
      method = {"turn"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void changeLookDirection(double var1, double var3, CallbackInfo var5) {
      if (iE.a && this instanceof LocalPlayer) {
         iE.b += var1;
         iE.c += var3;
         var5.cancel();
      } else if (iH.b && this instanceof LocalPlayer) {
         iH.c += var1;
         iH.d += var3;
         var5.cancel();
      } else if (iu.a && this instanceof LocalPlayer) {
         iu.b += var1;
         iu.c += var3;
         var5.cancel();
      } else {
         if (lr.g && this instanceof LocalPlayer) {
            float var6 = (float)(var1 * 0.15);
            float var7 = (float)(var3 * 0.15);
            lr.h += var6;
            lr.i = Mth.clamp(lr.i + var7, -90.0F, 90.0F);
            var5.cancel();
         }
      }
   }

   @WrapMethod(
      method = {"isInRain"}
   )
   private boolean pulse$realRain(Operation<Boolean> var1) {
      if (!((Entity)this).level().isClientSide()) {
         return (Boolean)var1.call(new Object[0]);
      } else {
         boolean var2 = mY.c;
         mY.c = true;

         boolean var3;
         try {
            var3 = (Boolean)var1.call(new Object[0]);
         } finally {
            mY.c = var2;
         }

         return var3;
      }
   }

   @Shadow
   public abstract boolean isCurrentlyGlowing();

   @Inject(
      method = {"isCurrentlyGlowing"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onIsGlowing(CallbackInfoReturnable<Boolean> var1) {
      if (kC.i != null && kC.i.a((Entity)this)) {
         var1.setReturnValue(true);
      } else {
         mR var2 = kC.h;
         if (var2 != null && var2.y()) {
            var1.setReturnValue(false);
         }
      }
   }
}
