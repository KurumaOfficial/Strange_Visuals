package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.CrosshairModule;
import me.mioclient.ExtraTabModule;
import me.mioclient.HUDModule;
import me.mioclient.MioType0910;
import me.mioclient.NoHitDelayModule;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.option.AttackIndicator;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(InGameHud.class)
public class MioType1845 {
   private static ExtraTabModule m$$FdBQaird9W4Lz5yNxomYzVVLkKFN7HwYK6GNQUtnhrEytmdo4m4Fs5zz82HWU9qw4HuuFSNqFPgbVM0nYMtablwv4wF6GuZlj;
   private static HUDModule m$$dZ8D5isC4MUYwE3pPZg4RQX7kDrlLeqmrGPooQfTzjqqFQRrqJ2E4FKat5IEKpvHS7CVUx1sCIXlG6cdYGV6RxWQANqJuNvVI;
   private static NoRenderModule m$$Nbo1MciiOhaRpA1AzFPE6mVH0Vn6U2mN8pD2PGVviGs5KTDtni5KbigAst7BcjSw4V4bwf2wTZI9NznScmAL7mLu1J7J6f4Yc;
   private static CrosshairModule m$$CWqXjbQERpyD3iK7X9VYyU1ggxeCAxMgmGmlHf7BovX02aU4kVv9z1h7GSFofg1FJIRpkZzcfEP1S0cKAfBrxe07mSMGtHBca;
   private static NoHitDelayModule m$$6rrXayIpMGdOMf8SPk7zbfyLhna9Pt6PV28LuNsZfZ6A6YeBW6bHqyzgQvgAdw3bu85fOQHE5iXGSL7nCrP1xrRimjhaGEdTK;
   @Shadow
   @Final
   private PlayerListHud playerListHud;
   @Shadow
   @Final
   private MinecraftClient client;
   private static int protectionSeed;

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, RenderTickCounter var2, CallbackInfo var3
   ) {
      MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(1.0F, 1.0F, 1.0F, 1.0F);
   }

   @Inject(method = "renderHeldItemTooltip(Lnet/minecraft/client/gui/DrawContext;)V", at = @At("HEAD"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(DrawContext var1, CallbackInfo var2) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$jL5GHJR56UKHgWLBikPhT8ByIcNfGJ3VeSG73lLu24Af5G8VyMnKYLcs72ECNucmZUvDRvRejEKgSb94nS1h7JjUcFEoAej9I
            .getValue()) {
         var2.cancel();
      }
   }

   @Inject(method = "renderStatusEffectOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      DrawContext var1, RenderTickCounter var2, CallbackInfo var3
   ) {
      if (((HUDModule)NativeBridge.module(HUDModule.class)).isToggled()
         && ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$UU4h9BF4aIseAQwmPF7BTd25tZ1WRoQ6mAjSGUwZtF5Q0JBgzdOaBbLrvzLRLMgUunrTiPjNbpCMswbYOm7yr7b125u0X9XtC
               .getValue()
            == HUDModule.MioEnum0412.HIDE) {
         var3.cancel();
      }
   }

   @Inject(method = "renderCrosshair(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(
      DrawContext var1, RenderTickCounter var2, CallbackInfo var3
   ) {
      if (((CrosshairModule)NativeBridge.module(CrosshairModule.class)).isToggled()) {
         if (((CrosshairModule)NativeBridge.module(CrosshairModule.class))
            .m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(
               1072301445 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )) {
            var3.cancel();
         } else {
            int var4 = this.client.getWindow().getScaleFactor();
            int var5 = Math.max(
               1,
               Math.round(
                  var4
                        * (Integer)((CrosshairModule)NativeBridge.module(CrosshairModule.class))
                           .m$$1sUeD98UnMebjUCqwryDXP7Wub3gHYmHP7Ud52wHcWqS39csqcagh30IGv62M0V8xwRIMN9jzZDkrNzoZuSVrZ09d3Wbolf9f
                           .getValue()
                     / 2.0F
               )
            );
            float var6 = (float)var5 / var4;
            int var7 = (var1.getScaledWindowWidth() - ((56081 ^ protectionSeed >>> 16 & 65535) << 16 | 64951 - (protectionSeed & 65535) & 65535))
               / ((56081 ^ protectionSeed >>> 16 & 65535) << 16 | 64938 - (protectionSeed & 65535) & 65535);
            int var8 = (
                  var1.getScaledWindowHeight()
                     - ((~((64936 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (56094 ^ protectionSeed >>> 16 & 65535) & 65535)
               )
               / ((9915 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535));
            float var9 = (float)Math.round((var7 + 7.5F) * var4 - 7.5F * var5) / var4;
            float var10 = (float)Math.round((var8 + 7.5F) * var4 - 7.5F * var5) / var4;
            Matrix3x2fStack var11 = var1.getMatrices();
            var11.pushMatrix();
            var11.translate(var9, var10);
            var11.scale(var6, var6);
            var11.translate(-var7, -var8);
         }
      }
   }

   @Inject(method = "renderCrosshair(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("RETURN"))
   private void m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(
      DrawContext var1, RenderTickCounter var2, CallbackInfo var3
   ) {
      if (((CrosshairModule)NativeBridge.module(CrosshairModule.class)).isToggled()
         && !((CrosshairModule)NativeBridge.module(CrosshairModule.class))
            .m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(
               (~((35410 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (11696 ^ protectionSeed >>> 16 & 65535) & 65535
            )) {
         var1.getMatrices().popMatrix();
      }
   }

   @ModifyExpressionValue(method = "renderCrosshair(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/Perspective;isFirstPerson()Z"))
   private boolean m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1(boolean var1) {
      return ((CrosshairModule)NativeBridge.module(CrosshairModule.class)).isToggled()
            && !((CrosshairModule)NativeBridge.module(CrosshairModule.class))
               .m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(
                  1072301445 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
               )
            && ((java.lang.Boolean)(((CrosshairModule)NativeBridge.module(CrosshairModule.class))
               .m$$FRkVBUj8gzqirBihqQS47yupg2xlU9Iuu2gyr408RiLvoarNTa5v6zkzJa0iONOL4GVuYcctAOuDitNEX447urf5N18dTxkxK
               .getValue()))
         ? true
         : var1;
   }

   @ModifyExpressionValue(
      method = "renderCrosshair(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/SimpleOption;getValue()Ljava/lang/Object;")
   )
   public Object m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(Object var1) {
      return ((NoHitDelayModule)NativeBridge.module(NoHitDelayModule.class)).isToggled() ? AttackIndicator.OFF : var1;
   }

   @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, ScoreboardObjective var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$yGYZd7emh47uOLayAQ867DsuLO7T8zLwo9mQWgcHysOUao0l2hGY7RW2QyNNK5WLQjEw0Z7TlvLSCqpuxBylye4pRswhC8beI
            .getValue()) {
         var3.cancel();
      } else {
         var1.getMatrices().pushMatrix();
         var1.getMatrices()
            .translate(
               -Math.max(
                  ((HUDModule)NativeBridge.module(HUDModule.class))
                        .m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(
                           (~(-1175190860 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
                        )
                     - 1,
                  0
               ),
               0.0F
            );
      }
   }

   @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("TAIL"), cancellable = true)
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      DrawContext var1, ScoreboardObjective var2, CallbackInfo var3
   ) {
      var1.getMatrices().popMatrix();
   }

   @Inject(method = "renderOverlayMessage(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(
      DrawContext var1, RenderTickCounter var2, CallbackInfo var3
   ) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$vRKSVgNR4OzMHKUXSZswrBnqhxOztHaLVvYPd1aBANRLJRsCV9hRdtb2NThPZgfShV9iufo2XJD2SK9fJrwLOHY39vPpeQhg2
            .getValue()) {
         var3.cancel();
      }
   }

   @Inject(method = "renderPlayerList(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("HEAD"), cancellable = true)
   private void m$$VzuGEw6f0oKo5OLqk5sACQr9LQHPg3Qc8HhwotLIQj5JXB2qtiq3xzjlEgyJHGrlnNgWdwwfNlpx6ttdWyXwxa3j0loZzd98l(
      DrawContext var1, RenderTickCounter var2, CallbackInfo var3
   ) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()
         && (Boolean)((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
            .m$$dsilpoQbEO9q25cUFGninOt6iiGSYEAhbhEAGcgNxpFf2wns1gvI4plIOAzleSNbqD723HaTXVHBCn9MLvASZmNu2rXbY8Q8z
            .getValue()) {
         var3.cancel();
         Scoreboard var4 = this.client.world.getScoreboard();
         ScoreboardObjective var5 = var4.getObjectiveForSlot(ScoreboardDisplaySlot.LIST);
         Matrix3x2fStack var6 = var1.getMatrices();
         float var7 = ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
            .m$$gJ7Wtvw1v1tpiT1gqEP7fjCgodEE6Wlolh5gdSuFp7R8nsD45bgqau1gLRtTInlrMKGHizmR5JdY1jUH5IaQFV2a9tKoqGeb5(
               ((int)(123141L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - -5139L) & 65535
            );
         if (var7 != 0.0F) {
            var6.pushMatrix();
            var6.translate(0.0F, (1.0F - var7) * -var1.getScaledWindowHeight());
            this.playerListHud.render(var1, var1.getScaledWindowWidth(), var4, var5);
            var6.popMatrix();
         }
      }
   }

   @ModifyArgs(
      method = "renderMiscOverlays(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/hud/InGameHud;renderOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/util/Identifier;F)V",
         ordinal = 0
      )
   )
   private void m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019(Args var1) {
      if (((NoRenderModule)NativeBridge.module(NoRenderModule.class)).isToggled()
         && (Boolean)((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$tGvVJpGfGVcFx4maAlrHylCgLqslgg7VZYcnGZDWDRr3iM4ykmiaopI99uLO5WykTWxju8Ul86PwKCnostqSDbDFRUBdNYcrc
            .getValue()) {
         var1.set((-619577432 ^ protectionSeed) >>> (protectionSeed & 31) | (-619577432 ^ protectionSeed) << 32 - (protectionSeed & 31), 0.0F);
      }
   }
}
