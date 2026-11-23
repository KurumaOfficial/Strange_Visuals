package me.mioclient.mixin;

import me.mioclient.EntityControlModule;
import me.mioclient.MioContract1416;
import me.mioclient.MioType0527;
import me.mioclient.MioType1330;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractBoatEntity.class)
public abstract class MioType1862 extends Entity implements MioContract1416 {
   private static EntityControlModule m$$XYlEuGJwbFA8qMPnqlOrUb9v43LuwBYbwPuM0f0t5XVmvBMxnqzwAYiwCcE3pgVfd2B2GiHt5sUgBhZ9pa3nWx4jJA7W20NUg;
   @Unique
   private MioType1330 m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e;

   public MioType1862(EntityType var1, World var2) {
      super(var1, var2);
   }

   @Inject(
      method = "tick",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/vehicle/AbstractBoatEntity;move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V",
         shift = Shift.BEFORE
      )
   )
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(CallbackInfo var1) {
      if (MioType1330.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(this)) {
         this.m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e = new MioType1330(this.getVelocity());
         m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
            this.m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e
         );
         MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.getVelocity(),
            this.m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e
               .m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms(),
            this.m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e
               .m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb(),
            this.m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e
               .m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj()
         );
      }
   }
}
