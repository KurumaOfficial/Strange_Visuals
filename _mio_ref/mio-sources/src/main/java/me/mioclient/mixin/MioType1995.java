package me.mioclient.mixin;

import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.TutorialToast;
import net.minecraft.client.toast.SystemToast.Type;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/client/toast/ToastManager$Entry")
public class MioType1995 {
   private static NoRenderModule norender;
   @Final
   @Shadow
   private Toast instance;

   @Inject(method = "draw", at = @At("HEAD"), cancellable = true)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, int var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (
            this.instance.getType() == Type.UNSECURE_SERVER_WARNING
                  && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                     .m$$rT3fivZE9cJwlzb6qUptfzPNCUij3HSRDLC3S5z1U4dEDP0HamBl1wHkr5eRQA3rTPUQxIS4n1rtyOD9eMjkR2WDx1JO1Y4gr
                     .getValue()
               || this.instance instanceof TutorialToast
                  && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
                     .m$$UjBimDvEcovOPCphhKRZiQKPgzG3q7ewd1MHP9zuA18D6FcK1PkbyRIeW9yNuCs2zA1HzPd0VkB1wJlp9Yr7E64y3ljD2aWsk
                     .getValue()
         )) {
         var3.cancel();
      }
   }
}
