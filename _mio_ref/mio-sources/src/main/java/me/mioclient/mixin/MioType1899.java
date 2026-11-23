package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.AnimationsModule;
import me.mioclient.AutoCrystalModule;
import me.mioclient.ChamsModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract0756;
import me.mioclient.MioContract1508;
import me.mioclient.MioEnum1049;
import me.mioclient.MioType0368;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EndCrystalEntityRenderer;
import net.minecraft.client.render.entity.state.EndCrystalEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(EndCrystalEntityRenderer.class)
public class MioType1899 {
   private static AutoCrystalModule m$$BmUhYfXRmw83CxNtVe8sjYKTWIvxOS8RYtHc7oVXv4IPSopgNQaay2QY4t9VUyTN8L3cuOUblbdTsXeYix9s2cLQLQvIEwsou;
   private static ChamsModule m$$xy4jQvozqu9yXKOx4fJmPjJAsbe982h3MKWj7nisHbsBPUljtmGf5V9hplAoqZOEYaFT9qYmn0lfCbLoZbQ4gCbAG03sjB2FD;
   private static AnimationsModule m$$RaJDNnDG5CyUYQZetIT8JUNq7tJDjqMCiedyNpXKLKVK76ilxIUuTPCJIZwaqHRB87U09bEXkN2gdI40mkb2FZeDClSit0TdQ;
   @Shadow
   @Final
   private static Identifier TEXTURE;
   @Unique
   private static EndCrystalEntity m$$Dlw5ZdA4xGpX3MwFgMdD30joXfCl9lOLCjTiMKEqrzaRQEYbgf9BrwL69Iwn4L25IEBSdkzUCuWI00AYOBLw75bKU4yOe2CR4;
   private static int protectionSeed;

   @ModifyArgs(method = "method_3908*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;scale(FFF)V", ordinal = 0))
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(Args var1) {
      if (((AnimationsModule)NativeBridge.module(AnimationsModule.class)).isToggled()
         && (Boolean)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
            .m$$UOBNyaPfLw8PgquqwDHiNZeXD2BUawqY9fHcPlWURQE1D3FO8R5ZI0mKa9FIwvKqa00JU4E0RXZmZTSfz2iHdadlr2tnjr0zn
            .getValue()) {
         var1.set(
            0,
            var1.<Float>get(0)
               * (Float)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
                  .m$$ZsIBwgld5r5jrhDTwssTzgHKKYXfkzTGJGeQPmPjHXzqSV991YgHZMuy9vPJIu6fhEUMOFBHbmgTvCGSWTNZ18YJlHCGCNNsl
                  .getValue()
         );
         var1.set(
            1,
            var1.<Float>get(1)
               * (Float)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
                  .m$$ZsIBwgld5r5jrhDTwssTzgHKKYXfkzTGJGeQPmPjHXzqSV991YgHZMuy9vPJIu6fhEUMOFBHbmgTvCGSWTNZ18YJlHCGCNNsl
                  .getValue()
         );
         var1.set(
            (25333 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535),
            var1.<Float>get(
                  ((385658583 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (385658583 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                     ^ protectionSeed >>> 8
               )
               * (Float)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
                  .m$$ZsIBwgld5r5jrhDTwssTzgHKKYXfkzTGJGeQPmPjHXzqSV991YgHZMuy9vPJIu6fhEUMOFBHbmgTvCGSWTNZ18YJlHCGCNNsl
                  .getValue()
         );
      }
   }

   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/render/entity/state/EndCrystalEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/entity/EndCrystalEntityRenderer;END_CRYSTAL:Lnet/minecraft/client/render/RenderLayer;")
   )
   private RenderLayer m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(RenderLayer var1) {
      return ((ChamsModule)NativeBridge.module(ChamsModule.class)).isToggled()
            && ((ChamsModule)NativeBridge.module(ChamsModule.class))
               .m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(
                  m$$Dlw5ZdA4xGpX3MwFgMdD30joXfCl9lOLCjTiMKEqrzaRQEYbgf9BrwL69Iwn4L25IEBSdkzUCuWI00AYOBLw75bKU4yOe2CR4,
                  ((int)(54963L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                     | (int)(26664L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
               )
            && ((java.lang.Boolean)(((ChamsModule)NativeBridge.module(ChamsModule.class))
               .m$$zI8gbhibyUxDx4UGZnEIoeLMegKjcfqzVNyWWYBp38xRNpeiKQNtLeFFvnr6irbVa7jB7RkqrDKMRcVwVNXMwiFldWknZvWDk
               .getValue()))
            && !MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ
         ? MioType0368.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(TEXTURE)
         : var1;
   }

   @Inject(method = "render(Lnet/minecraft/client/render/entity/state/EndCrystalEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      EndCrystalEntityRenderState var1, MatrixStack var2, OrderedRenderCommandQueue var3, CameraRenderState var4, CallbackInfo var5
   ) {
      m$$Dlw5ZdA4xGpX3MwFgMdD30joXfCl9lOLCjTiMKEqrzaRQEYbgf9BrwL69Iwn4L25IEBSdkzUCuWI00AYOBLw75bKU4yOe2CR4 = (EndCrystalEntity)MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1
      );
      if (m$$Dlw5ZdA4xGpX3MwFgMdD30joXfCl9lOLCjTiMKEqrzaRQEYbgf9BrwL69Iwn4L25IEBSdkzUCuWI00AYOBLw75bKU4yOe2CR4 != null) {
         if (System.currentTimeMillis()
                  - ((MioContract0756)m$$Dlw5ZdA4xGpX3MwFgMdD30joXfCl9lOLCjTiMKEqrzaRQEYbgf9BrwL69Iwn4L25IEBSdkzUCuWI00AYOBLw75bKU4yOe2CR4).getSpawnTime()
               > Math.max(
                  MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz
                     .m$$E9TUCQq6PRMURnhIbGGMqnDJ12F31MvFKyNNnsh7LNSQJpNvr7NgIPVN4eX3hPIXESqmhpunXkdTlVmObTLGt3EVlDkbvZyZC(
                        (
                              (1331555252 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13
                                 | (1331555252 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19
                           )
                           ^ protectionSeed >>> 8
                     ),
                  (~(9752 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
               )
            && m$$Dlw5ZdA4xGpX3MwFgMdD30joXfCl9lOLCjTiMKEqrzaRQEYbgf9BrwL69Iwn4L25IEBSdkzUCuWI00AYOBLw75bKU4yOe2CR4.age
               < (~(9792 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            && ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).isToggled()
            && ((MioEnum1049)((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class))
                  .m$$JxkfcPxbVj9kibw2ZAgxjE2DgQ3LUTrs8mxJYDzDEtAwsD8VTlhiE6AoxwjikI1qj4iovWEN4hCGhDFhPdfYiop9KDxqZSUsa
                  .getValue())
               .m$$KXTKnUaSKvCTCQQzzovEL4knq153SSxpu8M9jJNWdnuoK5T6cHz3RAvxX9ckcv1KUOb0f9PnvEgkxTYIjjpef36oIy6HROX0Z()
            && ((MioContract0756)m$$Dlw5ZdA4xGpX3MwFgMdD30joXfCl9lOLCjTiMKEqrzaRQEYbgf9BrwL69Iwn4L25IEBSdkzUCuWI00AYOBLw75bKU4yOe2CR4).isMioAttacked()) {
            var5.cancel();
         }
      }
   }

   @Inject(method = "getYOffset(F)F", at = @At("HEAD"), cancellable = true)
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var0, CallbackInfoReturnable var1
   ) {
      if (((AnimationsModule)NativeBridge.module(AnimationsModule.class)).isToggled()
         && (Boolean)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
            .m$$UOBNyaPfLw8PgquqwDHiNZeXD2BUawqY9fHcPlWURQE1D3FO8R5ZI0mKa9FIwvKqa00JU4E0RXZmZTSfz2iHdadlr2tnjr0zn
            .getValue()) {
         float var2 = MathHelper.sin(var0 * 0.2F) / 2.0F + 0.5F;
         float var3 = 1.0F;
         if (((AnimationsModule)NativeBridge.module(AnimationsModule.class)).isToggled()
            && (Boolean)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
               .m$$UOBNyaPfLw8PgquqwDHiNZeXD2BUawqY9fHcPlWURQE1D3FO8R5ZI0mKa9FIwvKqa00JU4E0RXZmZTSfz2iHdadlr2tnjr0zn
               .getValue()) {
            var3 = (Float)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
               .m$$2OK084fCRbzgqexSV3y1ssyKdHrBuWKLYiWgnOz9r5zQQCQSEjnEkaQs0z1PcXVTHCLoPsH6wXCym4mtqkm23Yon3khgtIXa9
               .getValue();
         }

         if (var0 < 10.0F
            && ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).isToggled()
            && (Float)((AnimationsModule)NativeBridge.module(AnimationsModule.class))
                  .m$$2OK084fCRbzgqexSV3y1ssyKdHrBuWKLYiWgnOz9r5zQQCQSEjnEkaQs0z1PcXVTHCLoPsH6wXCym4mtqkm23Yon3khgtIXa9
                  .getValue()
               != 0.0F
            && ((MioEnum1049)((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class))
                  .m$$JxkfcPxbVj9kibw2ZAgxjE2DgQ3LUTrs8mxJYDzDEtAwsD8VTlhiE6AoxwjikI1qj4iovWEN4hCGhDFhPdfYiop9KDxqZSUsa
                  .getValue())
               .m$$KXTKnUaSKvCTCQQzzovEL4knq153SSxpu8M9jJNWdnuoK5T6cHz3RAvxX9ckcv1KUOb0f9PnvEgkxTYIjjpef36oIy6HROX0Z()
            && ((MioContract0756)m$$Dlw5ZdA4xGpX3MwFgMdD30joXfCl9lOLCjTiMKEqrzaRQEYbgf9BrwL69Iwn4L25IEBSdkzUCuWI00AYOBLw75bKU4yOe2CR4).isMioAttacked()) {
            var3 *= ((MioContract0756)m$$Dlw5ZdA4xGpX3MwFgMdD30joXfCl9lOLCjTiMKEqrzaRQEYbgf9BrwL69Iwn4L25IEBSdkzUCuWI00AYOBLw75bKU4yOe2CR4).getSpawnTime() % 2L
                  == 0L
               ? 0.0F
               : 1.0F;
         }

         var2 = (var2 * var2 + var2) * var3;
         var1.cancel();
         var1.setReturnValue(var2 - 1.4F);
      }
   }
}
