package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.BetterChatModule;
import me.mioclient.MioContract0492;
import me.mioclient.MioContract1086;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.gui.hud.ChatHud.Backend;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.text.OrderedText;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net/minecraft/client/gui/hud/ChatHud$1")
public class MioType1838 {
   private static NoRenderModule m$$LH34E2sxSh6InavZGkgfnDQ6HbHrwAsARryp8eFVBxgDz1wHx3xigZez52jbgrks91arYP18zGGHfocpFPZTyutlLXVajACKh;
   private static BetterChatModule m$$2EXjjY3bVr78JFAp5tBAas7BOOHp9DIQGs7WoJlqEGP9S2IrYiib9Dxj9SD5ncd8vSIWpzG5oB0w3sbStKzXXFKTEdrFRbM53;
   private static int protectionSeed;

   @ModifyExpressionValue(
      method = "accept",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHudLine$Visible;indicator()Lnet/minecraft/client/gui/hud/MessageIndicator;")
   )
   private MessageIndicator m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(MessageIndicator var1) {
      return ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
            && ((java.lang.Boolean)(((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$jLyFlU04xkPFJsKCBpUltLJgwxTBkjd6kuGBtrp28XTsSXK9mhadAjwL9wld2q62CQO92K4r8mZwxIHePKxQI2DgM1yTT5EEE
               .getValue()))
         ? null
         : var1;
   }

   @WrapOperation(
      method = "accept",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHud$Backend;text(IFLnet/minecraft/text/OrderedText;)Z")
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Backend var1, int var2, float var3, OrderedText var4, Operation var5, @Local(argsOnly = true) Visible var6
   ) {
      MioContract0492 var7 = (MioContract0492)(java.lang.Object)(var6);
      MinecraftClient var8 = MinecraftClient.getInstance();
      int var9 = 0;
      var9 -= ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
            && ((java.lang.Boolean)(((NoRenderModule)NativeBridge.module(NoRenderModule.class))
               .m$$jLyFlU04xkPFJsKCBpUltLJgwxTBkjd6kuGBtrp28XTsSXK9mhadAjwL9wld2q62CQO92K4r8mZwxIHePKxQI2DgM1yTT5EEE
               .getValue()))
         ? 1389051248 ^ protectionSeed
         : 0;
      if (((BetterChatModule)NativeBridge.module(BetterChatModule.class))
         .m$$PBRbSptTefBn1baiuBa9gD86kQ2fWonvDLtY3BQtwIRLn4lCjinECFsWdCYYxWGFNLRoj0it8xRQ7gkV9ux4D3aJJaawsS6UO(
            ((-697201811 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-697201811 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8
         )) {
         var7.getProgress()
            .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(
               true, (~((58888 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (52739 ^ protectionSeed >>> 16 & 65535) & 65535
            );
         float var10 = var7.getProgress().m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
         long var11 = var7.mio$getAddTime();
         boolean var13 = ((BetterChatModule)NativeBridge.module(BetterChatModule.class))
               .m$$0HBqcm8x5yfMtLrOfOtpyNZYIzsVfPGtfvWTEWv52IsHqYXqfQcV7kfIa8ZSIAKN3JfD6XJuoK3hj6XfWxvmqk7SUAOiuOnnV
               .getValue()
            == BetterChatModule.MioEnum1055.BOTH;
         if (((BetterChatModule)NativeBridge.module(BetterChatModule.class))
                  .m$$0HBqcm8x5yfMtLrOfOtpyNZYIzsVfPGtfvWTEWv52IsHqYXqfQcV7kfIa8ZSIAKN3JfD6XJuoK3hj6XfWxvmqk7SUAOiuOnnV
                  .getValue()
               == BetterChatModule.MioEnum1055.VERTICAL
            || var13) {
            var2 = (int)(var2 + 9.0F * (1.0F - var10));
         }

         if (((BetterChatModule)NativeBridge.module(BetterChatModule.class))
                  .m$$0HBqcm8x5yfMtLrOfOtpyNZYIzsVfPGtfvWTEWv52IsHqYXqfQcV7kfIa8ZSIAKN3JfD6XJuoK3hj6XfWxvmqk7SUAOiuOnnV
                  .getValue()
               == BetterChatModule.MioEnum1055.HORIZONTAL
            || var13) {
            var9 = (int)(var9 - var8.textRenderer.getWidth(var4) * (1.0F - var10));
         }

         if ((Integer)((BetterChatModule)NativeBridge.module(BetterChatModule.class))
               .m$$QJg5HPxB7WZAOUEboaIH9c7gTt95f3rCK72USxAhlLtNc1EUEtblvDVxAhN1uv7H1NNzWrklPVbNIBH8pZkP6nJQbQ9pduOCq
               .getValue()
            != 0) {
            float var14 = MathHelper.clamp(
               (float)(System.currentTimeMillis() - var11)
                  / ((Integer)((BetterChatModule)NativeBridge.module(BetterChatModule.class))
                        .m$$QJg5HPxB7WZAOUEboaIH9c7gTt95f3rCK72USxAhlLtNc1EUEtblvDVxAhN1uv7H1NNzWrklPVbNIBH8pZkP6nJQbQ9pduOCq
                        .getValue())
                     .intValue(),
               0.0F,
               1.0F
            );
            var3 *= var14;
            if (var3 < 0.05) {
               var3 = 0.0F;
            }
         }
      }

      if (var1 instanceof MioContract1086 var16) {
         var16.mio$updateX(var9);
      }

      Object[] var10001 = new Object[1389051255 ^ protectionSeed];
      var10001[0] = var1;
      var10001[1] = var2;
      var10001[(115 ^ protectionSeed & 0xFF) << 24
         | (61 ^ protectionSeed >>> 8 & 0xFF) << 16
         | (203 ^ protectionSeed >>> 16 & 0xFF) << 8
         | 80 ^ protectionSeed >>> 24 & 0xFF] = var3;
      var10001[((707287518 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (707287518 ^ protectionSeed ^ protectionSeed << 1) << 29)
         ^ protectionSeed
         ^ protectionSeed >>> 1] = var4;
      return (Boolean)var5.call(var10001);
   }
}
