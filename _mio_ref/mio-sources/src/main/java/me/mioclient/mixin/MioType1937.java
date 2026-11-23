package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.textures.GpuTextureView;
import me.mioclient.MioContract1416;
import me.mioclient.MioEnum0880;
import me.mioclient.MioType0514;
import me.mioclient.MioType1757;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderLayer.class)
public class MioType1937 {
   @Unique
   private GpuTextureView m$$RycUqeqyuBs4E94yYjX7zx0WELXVTQYLTDSFhx1Uw4txbx2az17QvDdZD3zp0dHe0KHfSrXk4hy4MIxzVRzJuAfMB3Pqmc0tg;
   @Unique
   private boolean m$$UFBAu1q5hxWw2aT91IMMLSgNkQtnaSDpSA9DaB36NxdxYHliDdZOBKxx8fJwAoBHW5XjaOguBMGQeID0fMFDGlV4O6UFeb274;
   private static int protectionSeed;

   @Inject(method = "<init>", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      String var1, RenderSetup var2, CallbackInfo var3
   ) {
      this.m$$UFBAu1q5hxWw2aT91IMMLSgNkQtnaSDpSA9DaB36NxdxYHliDdZOBKxx8fJwAoBHW5XjaOguBMGQeID0fMFDGlV4O6UFeb274 = MioType1757.isGlint(var2.pipeline);
   }

   @Inject(method = "draw(Lnet/minecraft/client/render/BuiltBuffer;)V", at = @At("TAIL"))
   private void m$$LvJiA5cH14Il6ql2knEW4c9jLY1oK6MKY0TBcC3C9yafGnu45MfEWSQQeC6DcyCdu1HKDXO3WoFwZpRWrVrjKisJsXRdvidzp(CallbackInfo var1) {
      if (this.m$$UFBAu1q5hxWw2aT91IMMLSgNkQtnaSDpSA9DaB36NxdxYHliDdZOBKxx8fJwAoBHW5XjaOguBMGQeID0fMFDGlV4O6UFeb274) {
         MioType0514 var2 = new MioType0514(MioEnum0880.Pre);
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var2);
         this.m$$RycUqeqyuBs4E94yYjX7zx0WELXVTQYLTDSFhx1Uw4txbx2az17QvDdZD3zp0dHe0KHfSrXk4hy4MIxzVRzJuAfMB3Pqmc0tg = var2.getOverride();
      }
   }

   @ModifyExpressionValue(
      method = "draw(Lnet/minecraft/client/render/BuiltBuffer;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/RenderSetup$Texture;textureView()Lcom/mojang/blaze3d/textures/GpuTextureView;")
   )
   private GpuTextureView m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(GpuTextureView var1) {
      return this.m$$UFBAu1q5hxWw2aT91IMMLSgNkQtnaSDpSA9DaB36NxdxYHliDdZOBKxx8fJwAoBHW5XjaOguBMGQeID0fMFDGlV4O6UFeb274
            && this.m$$RycUqeqyuBs4E94yYjX7zx0WELXVTQYLTDSFhx1Uw4txbx2az17QvDdZD3zp0dHe0KHfSrXk4hy4MIxzVRzJuAfMB3Pqmc0tg != null
         ? this.m$$RycUqeqyuBs4E94yYjX7zx0WELXVTQYLTDSFhx1Uw4txbx2az17QvDdZD3zp0dHe0KHfSrXk4hy4MIxzVRzJuAfMB3Pqmc0tg
         : var1;
   }

   @Inject(method = "draw(Lnet/minecraft/client/render/BuiltBuffer;)V", at = @At("TAIL"))
   private void m$$OVOprl7oGrLhcI1pSL5iK9T09NDl6eLKjwikhWevLuKyuTJhQOlaAa7LQqxdi2RkEQlk3X7ruV9xtPamgaZfJtEYlYt6W85du(CallbackInfo var1) {
      if (this.m$$UFBAu1q5hxWw2aT91IMMLSgNkQtnaSDpSA9DaB36NxdxYHliDdZOBKxx8fJwAoBHW5XjaOguBMGQeID0fMFDGlV4O6UFeb274) {
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(new MioType0514(MioEnum0880.Post));
      }
   }
}
