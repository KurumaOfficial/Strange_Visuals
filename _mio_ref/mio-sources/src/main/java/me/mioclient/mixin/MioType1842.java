package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.ConcurrentModificationException;
import java.util.List;
import me.mioclient.BetterChatModule;
import me.mioclient.ChatModule;
import me.mioclient.FontsModule;
import me.mioclient.MioContract0492;
import me.mioclient.MioContract1416;
import me.mioclient.MioContract1568;
import me.mioclient.MioType0202;
import me.mioclient.MioType0771;
import me.mioclient.MioType0941;
import me.mioclient.MioType1681;
import me.mioclient.PanicComponent;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.gui.hud.ChatHud.Backend;
import net.minecraft.client.gui.hud.ChatHud.Hud;
import net.minecraft.client.gui.hud.ChatHud.Interactable;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public abstract class MioType1842 implements MioContract1416, MioContract1568 {
   private static BetterChatModule m$$VPMGA0cnS8VSk8kWHvkPqMLUcRQMtoglr5g6cXyocR8B8a5tHCKuajlV0hHKau1Rg6PsWoymJcfsvFBH8uTxYvpARAnGcBi4u;
   private static ChatModule m$$5RVpCEcbenKPPLgFpBpiylX159xKGdiq0D2AR2nYRyzRsIdzNQgEvavTvK0CHXfqYddHpQ6ZfJnt10hCFFnIUz49J9NgluVj6;
   private static FontsModule m$$sCkoMzSdmnaYuznZfGBdwzql3KKwq2C30kxTl38ChzCfUjRWhc1f4Jtblykgcb3jsNBS7tRdZcHvOiEZiO9sN7tQLIg3FDZDD;
   @Shadow
   @Final
   public List visibleMessages;
   @Unique
   private MessageSignatureData m$$oiDSbRCYCaXjmk8Vu7GeTPcUsO1ETPsdj8YHt3i2SbJFKSGHQcPOPL4fYODPqbd52uGtQZvkwI0z4XenoBD9PXH2rjIe1B6y2;
   @Unique
   private static boolean skip;
   private static int protectionSeed;

   @Shadow
   protected abstract void logChatMessage(ChatHudLine var1);

   @Shadow
   protected abstract void addVisibleMessage(ChatHudLine var1);

   @Shadow
   protected abstract void addMessage(ChatHudLine var1);

   @Shadow
   public abstract void addMessage(Text var1, @Nullable MessageSignatureData var2, @Nullable MessageIndicator var3);

   @Inject(method = "logChatMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(ChatHudLine var1, CallbackInfo var2) {
      if (var1.indicator() == MioType0941.m$$mNYHjJfAbif8fI3LWbuoLy97jbNbuUJDp7Ynryo2psxBiqne5dDUqCGZ0Fywsxs1Y9O6rIdtaeDuWYhPDSWEJpOs6Bs9xuVtS) {
         var2.cancel();
      }
   }

   @Inject(method = "addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", at = @At("HEAD"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(ChatHudLine var1, CallbackInfo var2) {
      if (var1.indicator() == MioType0941.m$$mNYHjJfAbif8fI3LWbuoLy97jbNbuUJDp7Ynryo2psxBiqne5dDUqCGZ0Fywsxs1Y9O6rIdtaeDuWYhPDSWEJpOs6Bs9xuVtS
         && PanicComponent.m$$OyX2E5PYYoSaRHDncmi6mVgv0l9ulBum2YkJ5DjJ8aGvVpoSJP3hnmktlQjahWJ52VlOuyeLaGrhk7qaNiyM12S8uOS8KteAx) {
         var2.cancel();
      } else {
         BetterChatModule.m$$abfu7Cke87oISFVWUK58VhIORXfRbwDXShOnzlcxt3GgXwnEDOlDAE0hxuUhVpTQzDhscD9G7k2UC8Pm3ooLZkqezhYPQRuzX = true;
         MessageSignatureData var3 = var1.signature();
         this.m$$oiDSbRCYCaXjmk8Vu7GeTPcUsO1ETPsdj8YHt3i2SbJFKSGHQcPOPL4fYODPqbd52uGtQZvkwI0z4XenoBD9PXH2rjIe1B6y2 = var3;
         if (var3 != null && var3.toByteBuffer().getInt() < 0) {
            try {
               m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.inGameHud
                  .getChatHud()
                  .visibleMessages
                  .removeIf(var1x -> var1x != null && ((MioContract0492)(Object)var1x).getSignature() != null && ((MioContract0492)(Object)var1x).getSignature().equals(var3));
            } catch (ConcurrentModificationException var5) {
            }
         }
      }
   }

   @Inject(method = "addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", at = @At("RETURN"))
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(ChatHudLine var1, CallbackInfo var2) {
      BetterChatModule.m$$abfu7Cke87oISFVWUK58VhIORXfRbwDXShOnzlcxt3GgXwnEDOlDAE0hxuUhVpTQzDhscD9G7k2UC8Pm3ooLZkqezhYPQRuzX = false;
   }

   @WrapWithCondition(method = "addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", at = @At(value = "INVOKE", target = "Ljava/util/List;addFirst(Ljava/lang/Object;)V", ordinal = 0))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(List var1, Object var2) {
      ((MioContract0492)var2).setSignature(this.m$$oiDSbRCYCaXjmk8Vu7GeTPcUsO1ETPsdj8YHt3i2SbJFKSGHQcPOPL4fYODPqbd52uGtQZvkwI0z4XenoBD9PXH2rjIe1B6y2);
      Visible var3 = (Visible)var2;
      MioType0202 var4 = new MioType0202(var3);
      MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4);
      return true;
   }

   @WrapWithCondition(method = "method_75802(IILnet/minecraft/client/gui/hud/ChatHud$Backend;IFLnet/minecraft/client/gui/hud/ChatHudLine$Visible;IF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHud$Backend;fill(IIIII)V", ordinal = 0))
   private static boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Backend var0, int var1, int var2, int var3, int var4, int var5
   ) {
      if (((FontsModule)NativeBridge.module(FontsModule.class)).isToggled()
         && (Boolean)((FontsModule)NativeBridge.module(FontsModule.class))
            .m$$CQoDutVF8L7y5IwdPddrKeRezP3tBFu6H0NOEp0SlHZcBzS7fC78SgWQRAhkMYzPlI1Jkm4yxrg5Vp3SGJ1qr8sjnnh2ZpG1r
            .getValue()) {
         Matrix3x2fStack var6 = switch (var0) {
            case Interactable var9 -> var9.context.getMatrices();
            case Hud var10 -> var10.context.getMatrices();
            default -> null;
         };
         if (var6 == null) {
            return true;
         }

         ((FontsModule)NativeBridge.module(FontsModule.class))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var1, var2, var3, var4, var5);
         return false;
      } else {
         return true;
      }
   }

   @Inject(method = "method_75801(FLorg/joml/Matrix3x2f;)V", at = @At(value = "INVOKE", target = "Lorg/joml/Matrix3x2f;translate(FF)Lorg/joml/Matrix3x2f;", remap = false, ordinal = 0))
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var0, Matrix3x2f var1, CallbackInfo var2
   ) {
      float var3 = 0.0F;
      float var4 = 0.0F;
      if (((ChatModule)NativeBridge.module(ChatModule.class)).isToggled()) {
         var3 += ((ChatModule)NativeBridge.module(ChatModule.class))
            .m$$5Yo6qvfWNQe5By63Ak5y31gNqlZZwlXnTQYDUHDfkz3bUrpIHSnVrPNFBM1wlbHSvBt5SNJMX7DvOClCSlLYy97Ep6Pwv7Lig(
               (36 ^ protectionSeed & 0xFF) << 24
                  | (103 ^ protectionSeed >>> 8 & 0xFF) << 16
                  | (187 ^ protectionSeed >>> 16 & 0xFF) << 8
                  | 196 ^ protectionSeed >>> 24 & 0xFF
            );
         var4 += ((ChatModule)NativeBridge.module(ChatModule.class))
            .m$$AnPeJN5MdODsFLsnLqPf3m0rEtq7H8VPr1nnrSVFnUbDvVmIIzGosbUZbvfolDqgS6kWn6EPeOzf2hEGrC2uc9Ya3y9w2H5Te(
               ((int)(115386L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                  | (int)(83161L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
            );
      }

      if (((BetterChatModule)NativeBridge.module(BetterChatModule.class))
            .m$$PBRbSptTefBn1baiuBa9gD86kQ2fWonvDLtY3BQtwIRLn4lCjinECFsWdCYYxWGFNLRoj0it8xRQ7gkV9ux4D3aJJaawsS6UO(
               1258095479 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )
         && ((BetterChatModule)NativeBridge.module(BetterChatModule.class))
               .m$$0HBqcm8x5yfMtLrOfOtpyNZYIzsVfPGtfvWTEWv52IsHqYXqfQcV7kfIa8ZSIAKN3JfD6XJuoK3hj6XfWxvmqk7SUAOiuOnnV
               .getValue()
            == BetterChatModule.MioEnum1055.BOUNCE) {
         var4 += ((BetterChatModule)NativeBridge.module(BetterChatModule.class))
               .m$$ur2YDpiprNGmGZpJ5B0i1hmOl7KUWBHFCT3hm9cO9QyIqvmbIS7LrBBQK1OWFoASiFiQaTTquvtezTG8woB4wNQVsLrX5c1BC
               .m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD()
            * 8.0F;
      }

      if (var3 != 0.0F || var4 != 0.0F) {
         var1.translate(var3, var4);
      }
   }

   @Inject(
      method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/hud/ChatHud;logChatMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V",
         shift = Shift.BEFORE
      ),
      cancellable = true
   )
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      Text var1, MessageSignatureData var2, MessageIndicator var3, CallbackInfo var4, @Local ChatHudLine var5
   ) {
      if (!skip) {
         Text var6 = var1;
         MioType0202 var7 = new MioType0202(var3, var2, var1);
         MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var7);
         var1 = var7.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP();
         var2 = var7.getSignature();
         var4.cancel();
         if (!var7.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            if (!var6.equals(var1)) {
               skip = true;
               this.addMessage(var1, var2, var3);
               skip = false;
               return;
            }

            this.logChatMessage(var5);
            this.addVisibleMessage(var5);
            this.addMessage(var5);
         }
      }
   }

   @ModifyExpressionValue(method = "addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", at = @At(value = "INVOKE", target = "Ljava/util/List;size()I", ordinal = 2))
   public int m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(int var1) {
      return ((BetterChatModule)NativeBridge.module(BetterChatModule.class)).isToggled()
            && ((java.lang.Boolean)(((BetterChatModule)NativeBridge.module(BetterChatModule.class))
               .m$$xbpwjv1m1NwbhEFzVS6etpV1ApG3i6cWxEn9d8bjk4bGX1PB7kfXxJM9ilA2AZh6wUj7zuIgIPdF7ZzYyFxVnQ9180xjNlqNa
               .getValue()))
         ? 1
         : var1;
   }

   @ModifyExpressionValue(method = "addMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", at = @At(value = "INVOKE", target = "Ljava/util/List;size()I", ordinal = 0))
   public int m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(int var1) {
      return ((BetterChatModule)NativeBridge.module(BetterChatModule.class)).isToggled()
            && ((java.lang.Boolean)(((BetterChatModule)NativeBridge.module(BetterChatModule.class))
               .m$$xbpwjv1m1NwbhEFzVS6etpV1ApG3i6cWxEn9d8bjk4bGX1PB7kfXxJM9ilA2AZh6wUj7zuIgIPdF7ZzYyFxVnQ9180xjNlqNa
               .getValue()))
         ? 1
         : var1;
   }

   @Inject(method = "clear(Z)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(boolean var1, CallbackInfo var2) {
      if (((BetterChatModule)NativeBridge.module(BetterChatModule.class)).isToggled()
         && (Boolean)((BetterChatModule)NativeBridge.module(BetterChatModule.class))
            .m$$MYu4b7tl3LdkafHmySLzFIMi8RDi4I73rhpMQZmWMw2Ib5qdUUAjYDxFqY9LAVvvHCR4YfRH5ieQ8KdlDjC6abtpgXFDzXfpt
            .getValue()
         && !BetterChatModule.m$$ft12wvXGFKjCFwdDSLbfFpYB5aX5lcrXe5l51ANN6BkAJBPP1DAbMn4PBvJjuwLnxRjz90Wf2ENTS1MEZjepwfwpgbu6KDe1t) {
         var2.cancel();
      }
   }

   @ModifyExpressionValue(method = "addToMessageHistory(Ljava/lang/String;)V", at = @At(value = "INVOKE", target = "Ljava/lang/String;startsWith(Ljava/lang/String;)Z"))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      boolean var1, @Local(argsOnly = true) String var2
   ) {
      return var1
         || var2.startsWith(
            MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(
               ((int)(119229L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                  | (int)(77741L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
            )
         );
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/font/TextRenderer;IIIZZ)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, TextRenderer var2, int var3, int var4, int var5, boolean var6, boolean var7, CallbackInfo var8
   ) {
      MioType0771.m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh = ((FontsModule)NativeBridge.module(
               FontsModule.class
            ))
            .isToggled()
         && (Boolean)((FontsModule)NativeBridge.module(FontsModule.class))
            .m$$CQoDutVF8L7y5IwdPddrKeRezP3tBFu6H0NOEp0SlHZcBzS7fC78SgWQRAhkMYzPlI1Jkm4yxrg5Vp3SGJ1qr8sjnnh2ZpG1r
            .getValue();
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/font/TextRenderer;IIIZZ)V", at = @At("RETURN"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      DrawContext var1, TextRenderer var2, int var3, int var4, int var5, boolean var6, boolean var7, CallbackInfo var8
   ) {
      MioType0771.m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh = false;
   }

   @Override
   public List getVisible() {
      return this.visibleMessages;
   }
}
