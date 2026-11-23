package me.mioclient.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.nio.ByteBuffer;
import me.mioclient.NoRenderModule;
import me.mioclient.SkyboxModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public abstract class MioType1975 {
   private static NoRenderModule m$$bUWHXOl5q9gtMqphOOFyoH7SPiBmOoF4zXpNxaoKx5BeBiK3vxkDfxkSbfpJaqsNI7bUOnfoGQh6zb6Mr5kRtzG8yWGbGybso;
   private static SkyboxModule m$$6Q5pXj0sesMuEiMFCZb7gH7mY0BfIhoLKPXhQ2sOYjhGeVzl7wV6FDOHKCwgxBC5CxJXmJdsemcZyfRw01sqb1c2G5Dd5mTDr;
   @Unique
   private SkyboxModule.MioType0970 m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019;
   private static int protectionSeed;

   @Inject(method = "applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ByteBuffer var1, int var2, Vector4f var3, float var4, float var5, float var6, float var7, float var8, float var9, CallbackInfo var10
   ) {
      this.m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019 = new SkyboxModule.MioType0970(
         var4, var5, var6, var7, var8, var9
      );
   }

   @Inject(
      method = "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;",
      at = @At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;getDevice()Lcom/mojang/blaze3d/systems/GpuDevice;",
         shift = Shift.BEFORE,
         remap = false
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Camera var1, int var2, RenderTickCounter var3, float var4, ClientWorld var5, CallbackInfoReturnable var6, @Local Vector4f var7, @Local FogData var8
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$D4GgYiay8693pGkafvtTD555s8QkakoCKNwxfUFRhD8yJOyNAe5wgsnZyKISpn9s42zdgdYrxTTojmeo8nQGJMlbj4h5jK5RS
            .getValue()) {
         ((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var2);
      }

      if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
         && ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X(
               (~((63107 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (34234 ^ protectionSeed >>> 16 & 65535) & 65535
            )) {
         Color var9 = (Color)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$xNtsEwSIBVxKmVZ8ZZrdSq3UK37uEDCj3pAc4lYH3uHaPkl7mWVP0dq4mdHJnsm7gTxaoW2GYuuPIv3LgKBnFm2yoEMYdtIQX
            .getValue();
         float var10 = var9.getRed() / 255.0F;
         float var11 = var9.getGreen() / 255.0F;
         float var12 = var9.getBlue() / 255.0F;
         float var13 = var9.getAlpha() / 255.0F;
         var7.set(var10, var11, var12, var13);
      }
   }

   @Inject(method = "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Camera var1, int var2, RenderTickCounter var3, float var4, ClientWorld var5, CallbackInfoReturnable var6
   ) {
      if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
         && (Boolean)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$FZuz1AnlO1u2yhlWTkeeREyXBcTopchbi54eFT8QuYHhrCNG5b7Rz694piiqv4DGyBW8b3vpYtwYP6RbTjxvHhbzR3WI1ORxU
            .getValue()
         && this.m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019 != null) {
         Color var7 = (Color)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$YI2sDHw4dE1fKbG2Q0PWaTNbsd4OAng3gxyCCBoUMexnBowSqJTByQeo5847VoWP5dPadazNLHI2RIZPAVX4CaartiCLc1as3
            .getValue();
         Vector4f var8 = new Vector4f(var7.getRed(), var7.getGreen(), var7.getBlue(), var7.getAlpha()).div(255.0F);
         MappedView var9 = RenderSystem.getDevice()
            .createCommandEncoder()
            .mapBuffer(
               ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
                  .m$$TWgM3DxJkN92x7Dx0wh1R7wauLscDnGh7P6IZd7mWWlJKygZ9ZmUrXUmsOAnu0tXwmZAQtOYyz0QUmixoOc5Z4TAcz7fqHMl8(
                     -510719204 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
                  )
                  .getBlocking(),
               false,
               true
            );

         try {
            this.applyFog(
               var9.data(),
               0,
               var8,
               this.m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019.a(),
               this.m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019.b(),
               this.m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019.c(),
               this.m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019.d(),
               this.m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019.e(),
               this.m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019.f()
            );
         } catch (Throwable var13) {
            if (var9 != null) {
               try {
                  var9.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var9 != null) {
            var9.close();
         }
      }
   }

   @Shadow
   protected abstract void applyFog(ByteBuffer var1, int var2, Vector4f var3, float var4, float var5, float var6, float var7, float var8, float var9);
}
