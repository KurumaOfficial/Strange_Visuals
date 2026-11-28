package ru.pulse.mixin;

import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.jW;
import pulse.kC;
import pulse.mK;
import pulse.nw;

@Mixin({ItemEntity.class})
public class ItemEntityMixin implements jW {
   @Unique
   private mK.a pulse$physic;
   @Shadow
   private int age;

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$restItem(CallbackInfo var1) {
      ItemEntity var2 = (ItemEntity)this;
      if ((var2.tickCount + var2.getId()) % 20 != 0
         && nw.a
         && var2.onGround()
         && !var2.isInWater()
         && var2.getDeltaMovement().horizontalDistanceSqr() <= 1.0E-5F
         && var2.level().isClientSide()
         && !kC.C.l()) {
         if (this.age != -32768) {
            this.age++;
         }

         var1.cancel();
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$skipExcessItemTick(CallbackInfo var1) {
      ItemEntity var2 = (ItemEntity)this;
      if (var2.level().isClientSide() && kC.aC.a(var2)) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   private void pulse$tickPhysic(CallbackInfo var1) {
      ItemEntity var2 = (ItemEntity)this;
      if (var2.level().isClientSide() && kC.C.l()) {
         kC.C.a(var2, this.pulse$getPhysic());
      }
   }

   @Override
   public mK.a pulse$getPhysic() {
      if (this.pulse$physic == null) {
         this.pulse$physic = new mK.a((ItemEntity)this);
      }

      return this.pulse$physic;
   }
}
