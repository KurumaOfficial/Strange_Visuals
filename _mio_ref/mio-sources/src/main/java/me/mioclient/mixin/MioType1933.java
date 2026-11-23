package me.mioclient.mixin;

import me.mioclient.MioClient;
import net.minecraft.client.render.RenderTickCounter.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Dynamic.class)
public class MioType1933 {
   @Shadow
   private float dynamicDeltaTicks;
   private static int protectionSeed;

   @Inject(method = "beginRenderTick(J)I", at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/RenderTickCounter$Dynamic;lastTimeMillis:J"))
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(long var1, CallbackInfoReturnable var3) {
      if (MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B != null) {
         this.dynamicDeltaTicks = this.dynamicDeltaTicks
            * MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B
               .m$$7AyUO77k0shnHcW55kXtckSA8tANrauaicW8XIn7TpOMefMF7yQY1k6Y5rDoPKCH9pe4Pik9Rci1yifPfNOJfuYK3zHdRGLWv();
      }
   }
}
