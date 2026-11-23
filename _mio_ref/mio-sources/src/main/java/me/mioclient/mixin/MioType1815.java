package me.mioclient.mixin;

import java.io.File;
import java.util.function.Consumer;
import me.mioclient.ExtraScreenshotModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenshotRecorder.class)
public class MioType1815 {
   private static ExtraScreenshotModule m$$j8MKxtInYFCcvrJRyNQBOZ8X5bq3FbhWXQ2luKTsrHd9HkZMebu4NCQtjih8pr4DaWJR2rZC4fZ8BHdsV1REz6JVmalktB63D;
   private static int protectionSeed;

   @Inject(method = "method_22691(Lnet/minecraft/client/texture/NativeImage;Ljava/io/File;Ljava/util/function/Consumer;)V", at = @At("HEAD"), cancellable = true)
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      NativeImage var0, File var1, Consumer var2, CallbackInfo var3
   ) {
      if (((ExtraScreenshotModule)NativeBridge.module(ExtraScreenshotModule.class)).isToggled()) {
         Util.getIoWorkerExecutor()
            .execute(
               () -> ((ExtraScreenshotModule)NativeBridge.module(ExtraScreenshotModule.class))
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0)
            );
         if (((ExtraScreenshotModule)NativeBridge.module(ExtraScreenshotModule.class))
            .m$$6aoni3bedo2NNvK1MQzhYeKbtUawzricVFLAKCoIx2AmO3lkysNcznE9cvuQ0lkPF7lFzXSLBpbP5oNMvSqmzKJWgsVApEvQq(
               (1808308803 ^ protectionSeed) >>> (protectionSeed & 31) | (1808308803 ^ protectionSeed) << 32 - (protectionSeed & 31)
            )) {
            var3.cancel();
         }
      }
   }

   @ModifyVariable(method = "saveScreenshot(Ljava/io/File;Ljava/lang/String;Lnet/minecraft/client/gl/Framebuffer;ILjava/util/function/Consumer;)V", at = @At("HEAD"), ordinal = 0, argsOnly = true)
   private static Consumer m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Consumer var0) {
      return ((ExtraScreenshotModule)NativeBridge.module(ExtraScreenshotModule.class)).isToggled()
            && !((ExtraScreenshotModule)NativeBridge.module(ExtraScreenshotModule.class))
               .m$$EDQZrd5izSN2jzXEZYvln8siV2CefEtCKhMBqOFaIu8NR52NDRbAM439ljN5lWFhdIb4cIIEbyj4jGYJMbBx3YVpJcL397Z27(
                  -1083081280 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
               )
         ? var0x -> {}
         : var0;
   }
}
