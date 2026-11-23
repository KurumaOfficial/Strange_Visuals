package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.Stack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.awt.Color;
import java.util.concurrent.atomic.AtomicBoolean;
import me.mioclient.AmbienceModule;
import me.mioclient.ChamsModule;
import me.mioclient.FreecamModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract0620;
import me.mioclient.MioContract1416;
import me.mioclient.MioContract1508;
import me.mioclient.MioType0106;
import me.mioclient.MioType0626;
import me.mioclient.MioType0674;
import me.mioclient.MioType0751;
import me.mioclient.MioType0910;
import me.mioclient.MioType1208;
import me.mioclient.MioType1612;
import me.mioclient.NoRenderModule;
import me.mioclient.SkyboxModule;
import me.mioclient.ViewClipModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.render.FramePass;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.fog.FogRenderer.FogType;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.render.state.WeatherRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.Handle;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.memory.ObjectAllocator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profiler;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(WorldRenderer.class)
public abstract class MioType1910 implements MioContract0620, MioContract1416 {
   private static ViewClipModule m$$Py23Z6dmxBwsmLXP7XwCoOUoZDRaE7ezj4AwihjXLWQBPkPiWgkuNudva4sq29Lh0eqoEXyQxdyrAe9Ba0dfxLFjW50rFF77d;
   private static AmbienceModule m$$a1uCKRngRjuNRPSxuhroRNd29zTethWXTGg7gI4f9TzmiEzivdVuyAacNwqPXVnSEe0DsVGdmdjpDguFa1mvjUB4N0tacyVRu;
   private static NoRenderModule m$$BiGa7hRGgQDEiQki0UsZewGN4pWZL6jgt74QGI08ba0UNfRBoPbmKZzXHOyUqpIlQ8iKxZHEE4gOVulR7YE1W22vqFpMR2zqK;
   private static FreecamModule m$$HW6FflDE5wXjHO8qLZ9HAT8Tcf1hJRtJS0dsp1u7oiGzfC5NukIkTQbAdD4wDLAhcywbxWMwtGNCcr1Ym7ooNJNCkuoNNgVDL;
   private static SkyboxModule m$$ONfB0lQVR0hUTSuyZEaGkW0ZIAeAKjfPmW5l5KhCd175vbj9M0wZo58dGFRCxjS6Yw3C5ezPlxbp6u1lZxXX0rLZHXAcJg0YL;
   private static ChamsModule m$$LVwlVbkGc2mBKTX3m68af5t1LcYSRMuZZmL23YqGLd0DdzWGl0DzHOvJv6Vh49uPwTRRsHyYSvVPwyOEp34yUyrr3RlegGe0W;
   @Unique
   private MatrixStack m$$6MW5MWERoGiUftDu9rSVNVqOgIyYeOdTJmyOpXVA6yOcROChXgHKdOrS28W70eN81sVwxBZ0WHbVaS5QNcnt5THb3zZwRkV3t;
   @Unique
   private AtomicBoolean m$$0hoXuYPVh1c7sRpNNO3f7UXNAHYi3Vxlt54dFYPMnmlWJQ7sgng3gbJErsOXlR1tAmR0Ke8zAHqQa1v8KHimg494b9EFazHkQ;
   @Shadow
   @Nullable
   private ClientWorld world;
   @Shadow
   @Nullable
   private Framebuffer entityOutlineFramebuffer;
   @Shadow
   @Final
   private DefaultFramebufferSet framebufferSet;
   @Unique
   private Stack m$$gxzf8SbRZyogzPxmnbEYjXBNwHOoiJzRA6oyLXGPDkxeKrbggABcyxFvlhVKnmH9IXp5MqUHwmODVokhYqiRQS9Rdm7CJGUfr;
   @Unique
   private Stack m$$SmNqKOTfAgP0hcMSdl96G8NAVpLtaBwstuPJPVvC1dOvz08IyhIWUb9XdB6XkmuTqfPKDW7WeKEmwzNwbnQeaCRA5V5F2O7fn;
   private static int protectionSeed;

   @WrapWithCondition(
      method = "method_62216(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;IF)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WeatherRendering;renderPrecipitation(Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/client/render/state/WeatherRenderState;)V"
      )
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      WeatherRendering var1, VertexConsumerProvider var2, Vec3d var3, WeatherRenderState var4
   ) {
      return !((AmbienceModule)NativeBridge.module(AmbienceModule.class)).isToggled()
         || !(Boolean)((AmbienceModule)NativeBridge.module(AmbienceModule.class))
            .m$$Z30nvvqaU7hf2MFVlzAKWAwTuwtFxwzsRuRCD0uHecLdsWhFLXR3BdUsz38bye4CCn9akwiLRkTfZX8tt8ra8hKYbPj2NM1WN
            .getValue()
         || ((AmbienceModule)NativeBridge.module(AmbienceModule.class))
               .m$$OUV3PNXTQcHHPD1Vcq6SrC3V9kgneTi49coaLGOMNuAG8RWPWrPYtiMDnAqYGqtuEuJrCKO3KOHAokmaX7zt6YfdkBr7ciiz5
               .getValue()
            != AmbienceModule.MioEnum0583.CLEAR;
   }

   @Inject(method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V", at = @At("RETURN"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ObjectAllocator var1,
      RenderTickCounter var2,
      boolean var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11
   ) {
      MatrixStack var12 = new MatrixStack();
      float var13 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      MioType0674.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(true);
      GpuBufferSlice var14 = RenderSystem.getShaderFog();
      RenderSystem.setShaderFog(
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer
            .fogRenderer
            .getFogBuffer(FogType.NONE)
      );
      var12.push();
      MioType1612.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var13);
      MioType1612.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12);
      MioType1612.m$$g0LsaTTzOboPDSIvoFoPZp8GBaPWhZ0dd1b2YNVZIQczSimGuMlT6wXrTHeetDUXwUIDplaPdggjAWNxGW9ShtCpzUKf206nq(
         ((int)(54971L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 19506L) & 65535
      );
      MioType0910.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var12);
      MioType1208.MioType1209 var15 = MioType1208.MioType1209.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         var12, var13
      );
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var15
      );
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getFramebuffer()
      );
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(1.0F, 1.0F, 1.0F, 1.0F);
      MioType1208.MioType1212 var16 = MioType1208.MioType1212.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         var12, var13
      );
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var16
      );
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getFramebuffer()
      );
      MioType1208.MioType1211 var17 = MioType1208.MioType1211.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
         var12, var13
      );
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var17
      );
      var12.pop();
      RenderSystem.setShaderFog(var14);
      MioType0674.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(false);
   }

   @Inject(
      method = "method_62214(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lnet/minecraft/client/render/state/WorldRenderState;Lnet/minecraft/util/profiler/Profiler;Lorg/joml/Matrix4f;Lnet/minecraft/client/util/Handle;Lnet/minecraft/client/util/Handle;ZLnet/minecraft/client/util/Handle;Lnet/minecraft/client/util/Handle;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/BufferBuilderStorage;getEntityVertexConsumers()Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;",
         shift = Shift.BEFORE
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      GpuBufferSlice var1,
      WorldRenderState var2,
      Profiler var3,
      Matrix4f var4,
      Handle var5,
      Handle var6,
      boolean var7,
      Handle var8,
      Handle var9,
      CallbackInfo var10,
      @Local MatrixStack var11
   ) {
      MioType1208.MioType1210 var12 = MioType1208.MioType1210.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
         var11, MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3()
      );
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var12
      );
   }

   @Inject(
      method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WorldRenderer;renderMain(Lnet/minecraft/client/render/FrameGraphBuilder;Lnet/minecraft/client/render/Frustum;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;ZLnet/minecraft/client/render/state/WorldRenderState;Lnet/minecraft/client/render/RenderTickCounter;Lnet/minecraft/util/profiler/Profiler;)V",
         shift = Shift.BEFORE
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ObjectAllocator var1,
      RenderTickCounter var2,
      boolean var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11,
      @Local FrameGraphBuilder var12
   ) {
      if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
         && (Boolean)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$hNjhj8hEIaXZgyDqoRap5MsYyAPtjmHBW9H2pea7iSeK4mcAsuOlBG7IgZPiXZ1tCvz4Lu5wFcLwAhYN5Er60ZuUw79e2T1NN
            .getValue()) {
         FramePass var13 = var12.createPass("sky_mio");
         this.framebufferSet.mainFramebuffer = var13.transfer(this.framebufferSet.mainFramebuffer);
         var13.setRenderer(
            () -> {
               MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM("sky", () -> {});
               MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     this.m$$6MW5MWERoGiUftDu9rSVNVqOgIyYeOdTJmyOpXVA6yOcROChXgHKdOrS28W70eN81sVwxBZ0WHbVaS5QNcnt5THb3zZwRkV3t, 0.0F, 0.0F, 1.0F, 1.0F, 0
                  );
            }
         );
      }
   }

   @WrapWithCondition(
      method = "method_62214(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lnet/minecraft/client/render/state/WorldRenderState;Lnet/minecraft/util/profiler/Profiler;Lorg/joml/Matrix4f;Lnet/minecraft/client/util/Handle;Lnet/minecraft/client/util/Handle;ZLnet/minecraft/client/util/Handle;Lnet/minecraft/client/util/Handle;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WorldRenderer;renderTargetBlockOutline(Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/util/math/MatrixStack;ZLnet/minecraft/client/render/state/WorldRenderState;)V"
      )
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      WorldRenderer var1, Immediate var2, MatrixStack var3, boolean var4, WorldRenderState var5
   ) {
      if (!(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof BlockHitResult)) {
         return true;
      }

      BlockPos var6 = ((BlockHitResult)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget)
         .getBlockPos();
      MioType0106 var7 = new MioType0106(
         var3, null, var6, m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world.getBlockState(var6)
      );
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
         var7
      );
      return !var7.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q();
   }

   @Inject(method = "hasBlindnessOrDarkness(Lnet/minecraft/client/render/Camera;)Z", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Camera var1, CallbackInfoReturnable var2) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$tGvVJpGfGVcFx4maAlrHylCgLqslgg7VZYcnGZDWDRr3iM4ykmiaopI99uLO5WykTWxju8Ul86PwKCnostqSDbDFRUBdNYcrc
            .getValue()) {
         var2.setReturnValue(null);
      }
   }

   @ModifyExpressionValue(method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isSpectator()Z"))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(boolean var1) {
      return !((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled()
            && (
               !((ViewClipModule)NativeBridge.module(ViewClipModule.class)).isToggled()
                  || !m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer
                     .getCamera()
                     .isThirdPerson()
            )
         ? var1
         : true;
   }

   @Inject(method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V", at = @At("HEAD"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      ObjectAllocator var1,
      RenderTickCounter var2,
      boolean var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11
   ) {
      MioType0910.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var2.getTickProgress(false));
      this.m$$6MW5MWERoGiUftDu9rSVNVqOgIyYeOdTJmyOpXVA6yOcROChXgHKdOrS28W70eN81sVwxBZ0WHbVaS5QNcnt5THb3zZwRkV3t = new MatrixStack();
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         this.m$$6MW5MWERoGiUftDu9rSVNVqOgIyYeOdTJmyOpXVA6yOcROChXgHKdOrS28W70eN81sVwxBZ0WHbVaS5QNcnt5THb3zZwRkV3t
      );
   }

   @ModifyExpressionValue(method = "method_62218(Lorg/joml/Vector4f;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/ColorHelper;fromFloats(FFFF)I"))
   private int m$$SLQLp3tRM4o77zEKErDfuRZc0JPSGMkzuNe9vu3JYTogpgvzHn8d1hvGNrVgKf23vsNqZrRRSeLEpp8kXyXAI5N4vunyjaZiz(int var1) {
      return ((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
            && ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
               .m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X(
                  -285894531 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
               )
         ? ColorHelper.withAlpha(
            0,
            ((Color)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
                  .m$$YI2sDHw4dE1fKbG2Q0PWaTNbsd4OAng3gxyCCBoUMexnBowSqJTByQeo5847VoWP5dPadazNLHI2RIZPAVX4CaartiCLc1as3
                  .getValue())
               .hashCode()
         )
         : var1;
   }

   @ModifyArgs(
      method = "method_62215(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lnet/minecraft/client/render/state/SkyRenderState;Lnet/minecraft/client/render/SkyRendering;)V",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderFog(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V")
   )
   private static void m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e(Args var0) {
      if (((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
         && (Boolean)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$FZuz1AnlO1u2yhlWTkeeREyXBcTopchbi54eFT8QuYHhrCNG5b7Rz694piiqv4DGyBW8b3vpYtwYP6RbTjxvHhbzR3WI1ORxU
            .getValue()
         && ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
            .m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X(
               (~((222 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (47215 ^ protectionSeed >>> 16 & 65535) & 65535
            )) {
         var0.set(
            0,
            ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
               .getSkySlice(((int)(111010L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 16812L) & 65535)
         );
      }
   }

   @WrapWithCondition(
      method = "pushEntityRenders(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/state/WorldRenderState;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/entity/EntityRenderManager;render(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/client/render/state/CameraRenderState;DDDLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V"
      )
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      EntityRenderManager var1,
      EntityRenderState var2,
      CameraRenderState var3,
      double var4,
      double var6,
      double var8,
      MatrixStack var10,
      OrderedRenderCommandQueue var11
   ) {
      Entity var12 = MioContract1508.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2);
      return (
            !(Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                  .m$$DUG8ClPGR5T2vnxPWFNBCpJZ5ctPMq9mBdcuRjfdqBfBGtqy6nEMSNS9RjIbHsnu1u39iI50smZE3nXMXbnoM8EpoXBbah2tN
                  .getValue()
               || var12 == null
               || !((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                  .m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(
                     var12,
                     ((1309624374 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (1309624374 ^ protectionSeed ^ protectionSeed << 1) << 29)
                        ^ protectionSeed
                        ^ protectionSeed >>> 1
                  )
         )
         && !((ChamsModule)NativeBridge.module(ChamsModule.class))
            .m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(
               var12, (1242916917 ^ protectionSeed) >>> (protectionSeed & 31) | (1242916917 ^ protectionSeed) << 32 - (protectionSeed & 31)
            );
   }

   @Inject(method = "onResized(II)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(int var1, int var2, CallbackInfo var3) {
      MioType0751.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var1, var2);
   }

   @ModifyExpressionValue(method = "fillEntityRenderStates(Lnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/Frustum;Lnet/minecraft/client/render/RenderTickCounter;Lnet/minecraft/client/render/state/WorldRenderState;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;isThirdPerson()Z"))
   private boolean m$$CjpX3wihHbSw1rzTVnB9eeR3PpSMMbB6pl0fGzXy47Svut4APv2ew2cgC8e6LRxty4or137Z6wuOP3iTvK6pzieKW73WKjOFV(boolean var1) {
      return ((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled() ? true : var1;
   }

   @Inject(method = "renderWeather(Lnet/minecraft/client/render/FrameGraphBuilder;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      FrameGraphBuilder var1, GpuBufferSlice var2, CallbackInfo var3
   ) {
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(1.0F, 1.0F, 1.0F, 0.25F);
   }

   @Inject(method = "renderWeather(Lnet/minecraft/client/render/FrameGraphBuilder;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", at = @At("TAIL"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      FrameGraphBuilder var1, GpuBufferSlice var2, CallbackInfo var3
   ) {
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(1.0F, 1.0F, 1.0F, 1.0F);
   }

   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/attribute/EnvironmentAttributeInterpolator;get(Lnet/minecraft/world/attribute/EnvironmentAttribute;F)Ljava/lang/Object;",
         ordinal = 1
      )
   )
   private Object m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(Object var1) {
      return ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
         .m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
            (Float)var1,
            ((-246602597 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-246602597 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
               ^ protectionSeed >>> 8
         );
   }

   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/attribute/EnvironmentAttributeInterpolator;get(Lnet/minecraft/world/attribute/EnvironmentAttribute;F)Ljava/lang/Object;",
         ordinal = 0
      )
   )
   private Object m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(Object var1) {
      return ((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
            && ((java.lang.Boolean)(((SkyboxModule)NativeBridge.module(SkyboxModule.class))
               .m$$OgTBaoskjIlwNPnuAaCsF7OFEl0FcNjBdP3rFowIFUTzqT3Ff5zUMsdppm9rsKKYfE3Yclw1B5bHUn9q43lQFeJALjr7G9OG3
               .getValue()))
         ? ((Color)((SkyboxModule)NativeBridge.module(SkyboxModule.class))
               .m$$hUwZlUbNaxxpf6RF81VQ3FuWlJAC7PUX49rd9VVyKMdIjZjphlI1syEE88OlTOEsFM7MORHiVXZQACxYrQ3ZvGxIfJWCjxg0V
               .getValue())
            .hashCode()
         : var1;
   }

   @Inject(method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V", at = @At("HEAD"))
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(
      ObjectAllocator var1,
      RenderTickCounter var2,
      boolean var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11
   ) {
      if (((FreecamModule)NativeBridge.module(FreecamModule.class))
            .m$$pY58YTwIKYGo2KtkkpCnb1PHNNomBYPcVgraPkKaiS6PV4W7366NJSGNMGIHAw10RIZ6MVPfeE82AzX7o3NZVnIOYNQC9mgCs(
               (-115841027 ^ protectionSeed) >>> (protectionSeed & 31) | (-115841027 ^ protectionSeed) << 32 - (protectionSeed & 31)
            )
         && MioType1612.m$$KbHhGGYsum8IWtejPk4T0epVn9sR4AX7O8uEXFAT8KZG6EFzi3Rzesvrn0tfDGHbxOAnjeOVfDGt3FxnNiM1forBEYpZyiN7C(
            ((-514476937 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-514476937 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8
         )) {
         this.m$$0hoXuYPVh1c7sRpNNO3f7UXNAHYi3Vxlt54dFYPMnmlWJQ7sgng3gbJErsOXlR1tAmR0Ke8zAHqQa1v8KHimg494b9EFazHkQ = new AtomicBoolean();
         this.m$$0hoXuYPVh1c7sRpNNO3f7UXNAHYi3Vxlt54dFYPMnmlWJQ7sgng3gbJErsOXlR1tAmR0Ke8zAHqQa1v8KHimg494b9EFazHkQ
            .setPlain(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.hudHidden);
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.hudHidden = true;
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V", at = @At("RETURN"))
   private void m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(
      ObjectAllocator var1,
      RenderTickCounter var2,
      boolean var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11
   ) {
      if (((FreecamModule)NativeBridge.module(FreecamModule.class))
            .m$$pY58YTwIKYGo2KtkkpCnb1PHNNomBYPcVgraPkKaiS6PV4W7366NJSGNMGIHAw10RIZ6MVPfeE82AzX7o3NZVnIOYNQC9mgCs(
               (1451704849 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
            )
         && this.m$$0hoXuYPVh1c7sRpNNO3f7UXNAHYi3Vxlt54dFYPMnmlWJQ7sgng3gbJErsOXlR1tAmR0Ke8zAHqQa1v8KHimg494b9EFazHkQ != null) {
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.hudHidden = this.m$$0hoXuYPVh1c7sRpNNO3f7UXNAHYi3Vxlt54dFYPMnmlWJQ7sgng3gbJErsOXlR1tAmR0Ke8zAHqQa1v8KHimg494b9EFazHkQ
            .getPlain();
         this.m$$0hoXuYPVh1c7sRpNNO3f7UXNAHYi3Vxlt54dFYPMnmlWJQ7sgng3gbJErsOXlR1tAmR0Ke8zAHqQa1v8KHimg494b9EFazHkQ = null;
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At(
         value = "INVOKE_ASSIGN",
         target = "Lnet/minecraft/client/render/WorldRenderer;setupFrustum(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/client/render/Frustum;"
      )
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      ObjectAllocator var1,
      RenderTickCounter var2,
      boolean var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10,
      CallbackInfo var11,
      @Local Frustum var12
   ) {
      MioType0626.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12);
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   private void m$$Gw48TQHnL9wE1pKVnO3peeqCuULQTijTRwfxTRZGAtpJUN2IegLwNLeIxNwjJpzw7yqL1Q0NGT5br83wUb0Z7b6g6Ui7ory5D(CallbackInfo var1) {
      this.m$$gxzf8SbRZyogzPxmnbEYjXBNwHOoiJzRA6oyLXGPDkxeKrbggABcyxFvlhVKnmH9IXp5MqUHwmODVokhYqiRQS9Rdm7CJGUfr = new ObjectArrayList();
      this.m$$SmNqKOTfAgP0hcMSdl96G8NAVpLtaBwstuPJPVvC1dOvz08IyhIWUb9XdB6XkmuTqfPKDW7WeKEmwzNwbnQeaCRA5V5F2O7fn = new ObjectArrayList();
   }

   @Override
   public void mio$pushFramebuffer(Framebuffer var1) {
      this.m$$gxzf8SbRZyogzPxmnbEYjXBNwHOoiJzRA6oyLXGPDkxeKrbggABcyxFvlhVKnmH9IXp5MqUHwmODVokhYqiRQS9Rdm7CJGUfr.push(this.entityOutlineFramebuffer);
      this.entityOutlineFramebuffer = var1;
      this.m$$SmNqKOTfAgP0hcMSdl96G8NAVpLtaBwstuPJPVvC1dOvz08IyhIWUb9XdB6XkmuTqfPKDW7WeKEmwzNwbnQeaCRA5V5F2O7fn
         .push(this.framebufferSet.entityOutlineFramebuffer);
      this.framebufferSet.entityOutlineFramebuffer = () -> var1;
   }

   @Override
   public void mio$popFramebuffer() {
      this.entityOutlineFramebuffer = (Framebuffer)this.m$$gxzf8SbRZyogzPxmnbEYjXBNwHOoiJzRA6oyLXGPDkxeKrbggABcyxFvlhVKnmH9IXp5MqUHwmODVokhYqiRQS9Rdm7CJGUfr
         .pop();
      this.framebufferSet.entityOutlineFramebuffer = (Handle)this.m$$SmNqKOTfAgP0hcMSdl96G8NAVpLtaBwstuPJPVvC1dOvz08IyhIWUb9XdB6XkmuTqfPKDW7WeKEmwzNwbnQeaCRA5V5F2O7fn
         .pop();
   }
}
