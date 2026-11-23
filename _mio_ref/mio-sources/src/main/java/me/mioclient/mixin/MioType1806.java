package me.mioclient.mixin;

import me.mioclient.ElytraFlyModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.sound.ElytraSoundInstance;
import net.minecraft.client.sound.MovingSoundInstance;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ElytraSoundInstance.class)
public abstract class MioType1806 extends MovingSoundInstance {
   private static ElytraFlyModule elytrafly;

   protected MioType1806(SoundEvent var1, SoundCategory var2, Random var3) {
      super(var1, var2, var3);
   }

   @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
   private void m$$SLQLp3tRM4o77zEKErDfuRZc0JPSGMkzuNe9vu3JYTogpgvzHn8d1hvGNrVgKf23vsNqZrRRSeLEpp8kXyXAI5N4vunyjaZiz(CallbackInfo var1) {
      if (((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).isToggled()
         && (Boolean)((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class))
            .m$$fmreeyBqd0qaiD0EyHuccVLcH4CUmwPvPkxTo599gHKEDNhO7xqGrld8kBxliWuVO8VkZBHfQA2RLrOeoBoGrX4tZ4q82IcPz
            .getValue()) {
         this.volume = 0.0F;
         var1.cancel();
      }
   }
}
