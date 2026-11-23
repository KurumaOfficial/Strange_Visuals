package me.mioclient.mixin;

import me.mioclient.NoRenderModule;
import me.mioclient.SkyboxModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BossBarHud.class)
public class MioType1915 {
   private static NoRenderModule m$$XPRivK6H7VQNMxhounV0mwfi2YrdAODJPvpMYryphBGqQlcSVL5cwpjdpBrk7uB8flB1ao4RcNeTdn6frXdKXLUDqTks3ms0s;
   private static SkyboxModule m$$xs1j7N9mxKhUXHB6G5Gp9KAYMB73dF6JkG4rwVybDpjJpw2rKJ7qA62AZxVSWIz3LT4GaYKM4hev8eb4S24GKzHT7LpTeL2Vk;
   private static int protectionSeed;

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(DrawContext var1, CallbackInfo var2) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$nAwiAtSwEhgXhtNsSZ58SYBQLq2cTltYZRuP3iKE0x5CJPsQ7qTQHhvTnTImFhsXgqtnSnB53n7G2BXOUf1YGrB3axVkVyonC
            .getValue()) {
         var2.cancel();
      }
   }

   @Inject(method = "shouldDarkenSky()Z", at = @At("HEAD"), cancellable = true)
   private void m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(CallbackInfoReturnable var1) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
            && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$nAwiAtSwEhgXhtNsSZ58SYBQLq2cTltYZRuP3iKE0x5CJPsQ7qTQHhvTnTImFhsXgqtnSnB53n7G2BXOUf1YGrB3axVkVyonC
               .getValue()
         || ((SkyboxModule)NativeBridge.module(SkyboxModule.class)).isToggled()
            && ((SkyboxModule)NativeBridge.module(SkyboxModule.class))
               .m$$jEFbYJ8RCr5TONzP9D56wIPxVEp11C22OIGs2NBP0I8WJdg9aKaBid0EIygmkmWmiKWfjKGi0mjEGCTiEdbbq0oey3bKEpF9X(
                  (9780 ^ protectionSeed >>> 16 & 65535) << 16 | 8355 - (protectionSeed & 65535) & 65535
               )) {
         var1.setReturnValue(false);
         var1.cancel();
      }
   }
}
