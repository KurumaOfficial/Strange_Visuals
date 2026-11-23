package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.ViewClipModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameOptions.class)
public abstract class MioType1827 {
   private static ViewClipModule m$$PVunxP6wqnkDC0waOukO7sTeCBFLODsQoDhgweGhGU7h62wHK7OLCh0coOJLNKB7QFlKDQczzoNarIURnEHX2c6jcN0RRYPxD;
   private static int protectionSeed;

   @Shadow
   public abstract void setPerspective(Perspective var1);

   @ModifyExpressionValue(method = "<init>", at = @At(value = "CONSTANT", args = "intValue=110"))
   private int m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(int var1) {
      return ((-128441015 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-128441015 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
         ^ protectionSeed << 8;
   }

   @Inject(method = "setPerspective(Lnet/minecraft/client/option/Perspective;)V", at = @At("HEAD"), cancellable = true)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Perspective var1, CallbackInfo var2) {
      if (((ViewClipModule)NativeBridge.module(ViewClipModule.class))
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)) {
         Perspective[] var3 = Perspective.values();
         this.setPerspective(var3[(var1.ordinal() + 1) % var3.length]);
         var2.cancel();
      }
   }
}
