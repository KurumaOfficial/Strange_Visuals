package me.mioclient.mixin;

import java.util.function.Function;
import me.mioclient.MioType0910;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SpriteIdentifier.class)
public class MioType1923 {
   @Shadow
   @Final
   private Identifier atlas;
   private static NoRenderModule m$$TwEAKOk683GhcTIDGuATT0Qp1q3wdAIaUvnexwUHY8nPTyXJcmBD7krAS8pZfB2mwcCDtS8fdx3dRT0rtYKTZD9AuSQ0wutSY;
   private static int protectionSeed;

   @Inject(method = "getRenderLayer(Ljava/util/function/Function;)Lnet/minecraft/client/render/RenderLayer;", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Function var1, CallbackInfoReturnable var2) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$jLAbJHbUsJJWUCngEiEn1N1teuhzkall4lnmN8xaylWFQlHSrP4tKQzA58KXzy9vReiaBDeO1elz8DsVafsQhPzrE1aH13RdB(
                  ((-1960023914 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-1960023914 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                     ^ protectionSeed >>> 8
               )
            != 1.0F
         && MioType0910.m$$Wq6B3JdS2XOJQHdh2rmAluw80IYjK3lQFPyTarRInytdSAuvtJHZBqnCt9iL7gpaVKODhlCxEN7SrD4T3LyHaF1Z0SotkZHw9()[(
                     (int)(82250L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535
                  )
                  << 16
               | (int)(-43721L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535]
            != (
               ((int)(82250L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                  | (int)(82483L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
            )) {
         var2.setReturnValue(RenderLayers.entityTranslucent(this.atlas));
         var2.cancel();
      }
   }
}
