package ru.pulse.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.kC;
import pulse.mR;
import pulse.mY;
import pulse.mv;

@Mixin({Level.class})
public class WorldMixin {
   @Unique
   private mv pulse$weatherOverride() {
      mv var1 = kC.u;
      if (var1 == null || !var1.q()) {
         return null;
      } else {
         return this != Minecraft.getInstance().level ? null : var1;
      }
   }

   @Unique
   private mY pulse$weatherForced() {
      mY var1 = kC.x;
      return var1 != null && var1.a((Level)this) ? var1 : null;
   }

   @Inject(
      method = {"isRaining"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onIsRaining(CallbackInfoReturnable<Boolean> var1) {
      if (!mY.c) {
         mY var2 = this.pulse$weatherForced();
         if (var2 != null) {
            var1.setReturnValue(var2.q() > 0.2F);
         } else {
            mR var3 = kC.h;
            if (var3 != null && var3.p()) {
               var1.setReturnValue(false);
            } else {
               mv var4 = this.pulse$weatherOverride();
               if (var4 != null) {
                  var1.setReturnValue(var4.t() > 0.2F);
               }
            }
         }
      }
   }

   @Inject(
      method = {"isThundering"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onIsThundering(CallbackInfoReturnable<Boolean> var1) {
      if (!mY.c) {
         mY var2 = this.pulse$weatherForced();
         if (var2 != null) {
            var1.setReturnValue(var2.r() > 0.9F);
         } else {
            mR var3 = kC.h;
            if (var3 != null && var3.p()) {
               var1.setReturnValue(false);
            } else {
               mv var4 = this.pulse$weatherOverride();
               if (var4 != null) {
                  var1.setReturnValue(var4.v() > 0.9F);
               }
            }
         }
      }
   }

   @Inject(
      method = {"isRainingAt"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onHasRain(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      if (!mY.c) {
         if (this.pulse$weatherForced() == null) {
            mR var3 = kC.h;
            if (var3 != null && var3.p()) {
               var2.setReturnValue(false);
            }
         }
      }
   }

   @Inject(
      method = {"getRainLevel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onGetRainGradient(float var1, CallbackInfoReturnable<Float> var2) {
      if (!mY.c) {
         mY var3 = this.pulse$weatherForced();
         if (var3 != null) {
            var2.setReturnValue(var3.q());
         } else {
            mR var4 = kC.h;
            if (var4 != null && var4.p()) {
               var2.setReturnValue(0.0F);
            } else {
               mv var5 = this.pulse$weatherOverride();
               if (var5 != null) {
                  var2.setReturnValue(var5.t());
               }
            }
         }
      }
   }

   @Inject(
      method = {"getThunderLevel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onGetThunderGradient(float var1, CallbackInfoReturnable<Float> var2) {
      if (!mY.c) {
         mY var3 = this.pulse$weatherForced();
         if (var3 != null) {
            var2.setReturnValue(var3.r());
         } else {
            mR var4 = kC.h;
            if (var4 != null && var4.p()) {
               var2.setReturnValue(0.0F);
            } else {
               mv var5 = this.pulse$weatherOverride();
               if (var5 != null) {
                  var2.setReturnValue(var5.v());
               }
            }
         }
      }
   }
}
