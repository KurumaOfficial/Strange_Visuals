package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.awt.Color;
import me.mioclient.AmbienceModule;
import me.mioclient.MioType1757;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.LightmapTextureManager;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(LightmapTextureManager.class)
public class MioType1884 {
   private static AmbienceModule m$$GvbiLOYzSTmaDHRMcO7l1d9nRJGQrbWuFpyo3qwLyiCboOzJrqLsCzktPz8347kw1LRm3EdIqyyGaigrPnVuNhDVgvOgi6b92;
   @Unique
   private static final Vector3f m$$3II7d6s4KwmWwPjNEswodwnm4huDwv1m307XyL5GDHxWN6S37CSvsk0oBC2xphYS2f4ABe84IdCKc2coMPAYUjPKSyyKl76FF = new Vector3f();
   private static int protectionSeed;

   @ModifyExpressionValue(
      method = "update(F)V",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/gl/RenderPipelines;BILT_SCREEN_LIGHTMAP:Lcom/mojang/blaze3d/pipeline/RenderPipeline;")
   )
   private RenderPipeline m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(RenderPipeline var1) {
      if (((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
         && ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF
               .getValue()
            == AmbienceModule.MioEnum0581.SCREEN) {
         return MioType1757.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP;
      }

      if (((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
         && (Boolean)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$3rxqIZmjyBKL65lJ9kPe8t1n2XZl74ONyEzI5N3UfOOQHJBUft9PhovmZz17Fap55P68eG1EI6s5gi5QdQDlbHg0A7T7SiaCd
            .getValue()) {
         int var10001 = (20036 ^ protectionSeed >>> 16 & 65535) << 16;
         int var10002 = 27762 - (protectionSeed & 65535);
         if (((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$3rxqIZmjyBKL65lJ9kPe8t1n2XZl74ONyEzI5N3UfOOQHJBUft9PhovmZz17Fap55P68eG1EI6s5gi5QdQDlbHg0A7T7SiaCd
            .m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var10001 | var10002 & 65535)) {
            return MioType1757.m$$dsEpNudnCQWVJhhfmk8bcR1Sn5d9M51GKPH5lTpn2zEevs6VwKmRtZXsW0SvI6qRRad5ghUMmBDIvr9r1HvcUlD5GQaJ5T0zw;
         }
      }

      return var1;
   }

   @ModifyArgs(
      method = "update(F)V",
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putVec3(Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;",
         ordinal = 1
      )
   )
   private void m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1(Args var1) {
      boolean var10000;
      label33: {
         label26:
         if (((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF
               .getValue()
            != AmbienceModule.MioEnum0581.SCREEN) {
            if ((Boolean)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$3rxqIZmjyBKL65lJ9kPe8t1n2XZl74ONyEzI5N3UfOOQHJBUft9PhovmZz17Fap55P68eG1EI6s5gi5QdQDlbHg0A7T7SiaCd
               .getValue()) {
               int var10001 = ((int)(90925L - (protectionSeed & 65535)) & 65535) << 16;
               if (((AmbienceModule)NativeBridge.module(AmbienceModule.class))
                  .m$$3rxqIZmjyBKL65lJ9kPe8t1n2XZl74ONyEzI5N3UfOOQHJBUft9PhovmZz17Fap55P68eG1EI6s5gi5QdQDlbHg0A7T7SiaCd
                  .m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(
                     var10001 | (int)((protectionSeed >>> 16 & 65535) - -17161L) & 65535
                  )) {
                  break label26;
               }
            }

            var10000 = false;
            break label33;
         }

         var10000 = true;
      }

      boolean var2 = var10000;
      Color var3 = ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF
               .getValue()
            == AmbienceModule.MioEnum0581.SCREEN
         ? (Color)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$3GzNeWI8uY5cVuNyTHwIzmp0G30j7VoxrMgJU3ZZbCaxGN66i2iS3RnOC8JWydDoxevAXtkN5VvwEkKYiVbrJmk4GbQnZ78AZ
            .getValue()
         : (Color)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$qj2YWUxaXy7J9iDVVoywXmAoGnG4S7ibT2sWC6TzJ6US9fH4x6oMiuFXaoYeE2kwqRzAWJbD0PA1MtyM9Yx0xOZ0aLG9fe01B
            .getValue();
      if (((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled() && var2) {
         var1.set(
            0,
            m$$3II7d6s4KwmWwPjNEswodwnm4huDwv1m307XyL5GDHxWN6S37CSvsk0oBC2xphYS2f4ABe84IdCKc2coMPAYUjPKSyyKl76FF.set(
                  var3.getRed(), var3.getGreen(), var3.getBlue()
               )
               .div(255.0F)
         );
      }
   }

   @ModifyReturnValue(method = "pack(II)I", at = @At("RETURN"))
   private static int m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso(int var0) {
      if (((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
         && ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF
               .getValue()
            == AmbienceModule.MioEnum0581.SCREEN) {
         return 0;
      }

      if (((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()) {
         int var10001 = ((int)(48461L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16;
         int var10002 = (int)(85184L - (protectionSeed >>> 16 & 65535));
         int var10003 = protectionSeed & 65535;
         if (((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$3rxqIZmjyBKL65lJ9kPe8t1n2XZl74ONyEzI5N3UfOOQHJBUft9PhovmZz17Fap55P68eG1EI6s5gi5QdQDlbHg0A7T7SiaCd
               .m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var10001 | var10002 ^ var10003 & 65535)
            && (Boolean)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$3rxqIZmjyBKL65lJ9kPe8t1n2XZl74ONyEzI5N3UfOOQHJBUft9PhovmZz17Fap55P68eG1EI6s5gi5QdQDlbHg0A7T7SiaCd
               .getValue()
            && var0 == (~(-15746212 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) {
            return (
                  (-1243354224 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1243354224 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
               )
               ^ protectionSeed >>> 16;
         }
      }

      return var0;
   }
}
