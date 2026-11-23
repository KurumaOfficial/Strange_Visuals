package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReceiver;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import me.mioclient.ExtraTabModule;
import me.mioclient.MioClient;
import me.mioclient.MioType1030;
import me.mioclient.NameProtectModule;
import me.mioclient.NoRenderModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(PlayerListHud.class)
public class MioType1828 {
   @Shadow
   @Final
   private MinecraftClient client;
   private static NoRenderModule m$$4NJXT9gKUhvNtcmFCNcOZizc3WnzUCsd6Y14EHG8yupqV06yXOmaH14FdDhcEQh1pEUBSOD1S0WsDc2n7Hdw3uCxAdMm2KrT2;
   private static ExtraTabModule m$$uQveHLm3CnrvylrZKj2p0MOUXzPWX0D5wXpSJq3ClRdHA15vxPhUuOdsMhooTXqtZHeo0q1rNJbkSEA1OVIkwnIv6Nwjp2ZJf;
   private static NameProtectModule m$$afcLMn1vHIGwHS9zYGhkSFyp4JDEQBWgEcACoqHbDe1AaxeYFpx1zIF7QBnn1cP6n84w6YNIyjN5zvN0NoRGD7eeYfi7vuX4z;
   private static int protectionSeed;

   @ModifyReceiver(
      method = "collectPlayerEntries()Ljava/util/List;",
      at = @At(value = "INVOKE", target = "Ljava/util/stream/Stream;sorted(Ljava/util/Comparator;)Ljava/util/stream/Stream;")
   )
   private Stream m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Stream var1, Comparator var2) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()
         && ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
               .m$$BBsV3hdl6GCBCnYdDFTuhAgsgNBSblWEXJQKHxsnNTZRJ8IYKpXOdJcdSC0jZQKOEs5ICP7M3p2lUzYAREyQuxZuLlWsZN43N
               .getValue()
            != ExtraTabModule.MioEnum1710.ALL) {
         String var3 = MinecraftClient.getInstance().getSession().getUsername();
         return var1.filter(
            ((java.util.function.Predicate<net.minecraft.client.network.PlayerListEntry>) (var1x -> MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX
                     .m$$H4KqNj9LTV1iEyfqzQrw1MmG6MA2vjZH5F5bUn1xTY8g1pgxIHDh25WOvSOXPcpQTkRE0xONO9T4Tzo8v2vXMcCnoQJHIP0oY(
                        var1x.getProfile().name(), 2060441469 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
                     )
                  != null
               || var1x.getProfile().name().equals(var3)))
         );
      } else {
         return var1;
      }
   }

   @ModifyExpressionValue(
      method = "collectPlayerEntries()Ljava/util/List;",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/hud/PlayerListHud;ENTRY_ORDERING:Ljava/util/Comparator;")
   )
   private Comparator m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Comparator var1) {
      return ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()
            && ((java.lang.Boolean)(((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
               .m$$hvLMHTZNYPDWQPudNAkyumLQP5AIAmowDUs2NiJi0v1DNJiWWuH4oVKlN2QniaALIZgH03kdJV57tcnowc1rjjH2ESvETPWdd
               .getValue()))
         ? ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
            .m$$E3FJPmntuPH4HAbmtV3N98zrR7PpaE5WTaT8nNuSNUve7TccQ2ASeNfpBSy2DXakSnE441eV45VtHQxqJ4zBJE4IzxWaUcPxS(
               -2045215989 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )
         : var1;
   }

   @ModifyArg(method = "collectPlayerEntries()Ljava/util/List;", at = @At(value = "INVOKE", target = "Ljava/util/stream/Stream;limit(J)Ljava/util/stream/Stream;"))
   private long m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(long var1) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()) {
         int var10001 = (183 ^ protectionSeed & 0xFF) << 24 | (252 ^ protectionSeed >>> 8 & 0xFF) << 16 | (216 ^ protectionSeed >>> 16 & 0xFF) << 8;
         int var10003 = protectionSeed >>> 24;
         return ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
               .m$$3veUIGmx3hZI0QBrMxMLvpkqxsQX1tHleM5dGqdlJmjIcKxFcireqRCAvNUhWWGaICLgo39rzivPQkK2eaByBDfkxpA8N0eQX
               .m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var10001 | 51 ^ var10003 & 0xFF)
            ? Long.MAX_VALUE
            : ((Integer)((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
                  .m$$3veUIGmx3hZI0QBrMxMLvpkqxsQX1tHleM5dGqdlJmjIcKxFcireqRCAvNUhWWGaICLgo39rzivPQkK2eaByBDfkxpA8N0eQX
                  .getValue())
               .intValue();
      } else {
         return var1;
      }
   }

   @ModifyExpressionValue(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/PlayerListEntry;shouldShowHat()Z"))
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(boolean var1) {
      return ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()
            && ((java.lang.Boolean)(((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
               .m$$7HGAeKDTwRkxnsvBtmcceJr1J2Ov8JG98Bvk4CgsnQXJUwthJGh843k47qc5QcTe15Ld2AecdUUhTAxIiQDT4q36vpPubtqqZ
               .getValue()))
         ? true
         : var1;
   }

   @Inject(method = "getPlayerName(Lnet/minecraft/client/network/PlayerListEntry;)Lnet/minecraft/text/Text;", at = @At("RETURN"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PlayerListEntry var1, CallbackInfoReturnable var2
   ) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()
         && (Boolean)((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
            .m$$B4WmFd0bv3T2cTM9odkq857NyQxaN1dSEkt2mE4mWVN5omTUZ9QxAKikKOy3uuo6H3lOEMvdKmX2fa3kQC3KBwoCee3OoE1K0
            .getValue()) {
         String var3 = Formatting.strip(((Text)var2.getReturnValue()).getString());
         if (var3 == null) {
            return;
         }

         String var4 = var1.getProfile().name();
         if ((Boolean)((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
            .m$$LMJyL6Zl6INzNQtpcgQS5w3fezBQdHFXRC89gCwlMabxRrE4ytll2VhXa5VqtHgiozz2H3F2e1r2XrCkP20VdFkMLHZeKuuc8
            .getValue()) {
            Color var5 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, null);
            if (var5 != null) {
               var2.setReturnValue(Text.literal(var3).styled(var1x -> var1x.withColor(var5.hashCode())));
            }
         }

         if (MinecraftClient.getInstance().getSession().getUsername().equals(var4)) {
            var2.setReturnValue(
               Text.literal(var3)
                  .styled(
                     var0 -> var0.withColor(
                        ((Color)((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
                              .m$$XR75de2z3rBq4VyxrswOMhaTqCT8LbJTZ36yjk55h03OxhpYIfyjIjGgLnO5FfaE2sthso6fMxWmUrYZ3K0Q9xhEUywfdUeFb
                              .getValue())
                           .hashCode()
                     )
                  )
            );
         }
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;isInSingleplayer()Z"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1,
      int var2,
      Scoreboard var3,
      ScoreboardObjective var4,
      CallbackInfo var5,
      @Local(ordinal = 4) LocalIntRef var6,
      @Local(ordinal = 5) LocalIntRef var7,
      @Local(ordinal = 6) LocalIntRef var8,
      @Local(ordinal = 0) List var9
   ) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()) {
         int var10 = var9.size();
         int var11 = var10;

         int var12;
         for (var12 = 1;
            var11 > (~(-49910 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535);
            var11 = (var10 + var12 - 1) / var12
         ) {
            var12++;
         }

         var8.set(var12);
         var7.set(var11);
         var6.set(var10);
      }
   }

   @Inject(method = "renderLatencyIcon(Lnet/minecraft/client/gui/DrawContext;IIILnet/minecraft/client/network/PlayerListEntry;)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, int var2, int var3, int var4, PlayerListEntry var5, CallbackInfo var6
   ) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()
         && ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
               .m$$CWfd6FIYQZthwBtk3aiJCOO1UIHwVAkJL5T8HrFCJuDEc9VbFWf8Cq0FyPKNe6neHqReGhQvhpHZwkfzG29nHsmQISucaSLea
               .getValue()
            != ExtraTabModule.MioEnum1711.VANILLA) {
         if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
               .m$$CWfd6FIYQZthwBtk3aiJCOO1UIHwVAkJL5T8HrFCJuDEc9VbFWf8Cq0FyPKNe6neHqReGhQvhpHZwkfzG29nHsmQISucaSLea
               .getValue()
            == ExtraTabModule.MioEnum1711.NONE) {
            var6.cancel();
         } else {
            int var7 = ((java.lang.Boolean)(((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
                  .m$$qq3R2WSuXJYziWjU0SzpzV8gByavDAJQJhyQz7mHqiyed8aZDCCgtoiQ59u4fC4N4zH3rOpM8XkhW4Whpec3ZC6EHcUFrPdIv
                  .getValue()))
               ? MioType1030.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var5.getLatency()).hashCode()
               : Formatting.YELLOW.getColorValue();
            MutableText var8 = Text.literal(String.valueOf(var5.getLatency())).withColor(var7);
            var1.drawTextWithShadow(this.client.textRenderer, var8, var3 + var2 - this.client.textRenderer.getWidth(var8), var4, -1);
            var6.cancel();
         }
      }
   }

   @ModifyExpressionValue(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At(value = "CONSTANT", args = "intValue=13"))
   private int m$$Crm1RCRWbUzubPLpyTZ6DREgs7NMNiOwSroiZknDErFOyLqNAoIzDmu5at0iQRUnOW1lUpdIf8b9JNnZgui7Ry2TsZxiAq019(int var1) {
      return ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()
            && ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
                  .m$$CWfd6FIYQZthwBtk3aiJCOO1UIHwVAkJL5T8HrFCJuDEc9VbFWf8Cq0FyPKNe6neHqReGhQvhpHZwkfzG29nHsmQISucaSLea
                  .getValue()
               != ExtraTabModule.MioEnum1711.VANILLA
         ? 0
         : var1;
   }

   @ModifyArgs(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(II)I", ordinal = 0))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Args var1, @Local PlayerListEntry var2) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()
         && ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
               .m$$CWfd6FIYQZthwBtk3aiJCOO1UIHwVAkJL5T8HrFCJuDEc9VbFWf8Cq0FyPKNe6neHqReGhQvhpHZwkfzG29nHsmQISucaSLea
               .getValue()
            == ExtraTabModule.MioEnum1711.TEXT) {
         var1.set(1, var1.<Integer>get(1) + this.client.textRenderer.getWidth(" " + var2.getLatency()));
      }
   }

   @ModifyArgs(
      method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/hud/PlayerListHud;renderScoreboardObjective(Lnet/minecraft/scoreboard/ScoreboardObjective;ILnet/minecraft/client/gui/hud/PlayerListHud$ScoreDisplayEntry;IILjava/util/UUID;Lnet/minecraft/client/gui/DrawContext;)V"
      )
   )
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(Args var1, @Local PlayerListEntry var2) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class)).isToggled()
         && ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
               .m$$CWfd6FIYQZthwBtk3aiJCOO1UIHwVAkJL5T8HrFCJuDEc9VbFWf8Cq0FyPKNe6neHqReGhQvhpHZwkfzG29nHsmQISucaSLea
               .getValue()
            == ExtraTabModule.MioEnum1711.TEXT) {
         int var3 = this.client.textRenderer.getWidth(var2.getLatency() + "")
            + ((583201159 ^ protectionSeed) >>> (protectionSeed & 31) | (583201159 ^ protectionSeed) << 32 - (protectionSeed & 31));
         int var4 = var1.<Integer>get(
            ((-94677072 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-94677072 ^ protectionSeed ^ protectionSeed << 1) << 29)
               ^ protectionSeed
               ^ protectionSeed >>> 1
         );
         int var5 = var1.<Integer>get(
            ((725885202 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (725885202 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8
         );
         var1.set(
            ((625221906 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (625221906 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8,
            var4 - var3
         );
         var1.set(
            ((725885202 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (725885202 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8,
            var5 - var3
         );
      }
   }

   @ModifyExpressionValue(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/ClientConnection;isEncrypted()Z"))
   private boolean m$$UdQuurUxU1BuYwNuTNgkPAY2U8RXsgRkxx4We3R8ILVjfxvICITJDxWtaCM20lbCf0Bbq4ooLs86DrSYdMUf2mUpZf86rza1e(boolean var1) {
      return var1
         && !((NoRenderModule)NativeBridge.module(NoRenderModule.class))
            .m$$nWHaD4CZkIP9e39VxbRFgKgRxaYJ5NiDOeXjAvcYipjWya1y3r5LO4J8dle2FaBzaKubqB8H0IpND38URsWcM6Lyyr7f4JuAf(
               (77 ^ protectionSeed & 0xFF) << 24
                  | (172 ^ protectionSeed >>> 8 & 0xFF) << 16
                  | (132 ^ protectionSeed >>> 16 & 0xFF) << 8
                  | 248 ^ protectionSeed >>> 24 & 0xFF
            );
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("HEAD"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, int var2, Scoreboard var3, ScoreboardObjective var4, CallbackInfo var5
   ) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
            .m$$N41LtYwFGcv8lSdP1OOIgpbRjN2EXD08sCceSEOunUMsKVDXxNl9AbksZW4weJB4ttvz406eU3YTNuHejkyhySDyH2d4ss4vt(
               ((int)(107018L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                  | (int)(67593L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
            )
         != 1.0F) {
         var1.getMatrices().pushMatrix();
         var1.getMatrices()
            .scale(
               ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
                  .m$$N41LtYwFGcv8lSdP1OOIgpbRjN2EXD08sCceSEOunUMsKVDXxNl9AbksZW4weJB4ttvz406eU3YTNuHejkyhySDyH2d4ss4vt(
                     (45443 ^ protectionSeed >>> 16 & 65535) << 16 | 1607 - (protectionSeed & 65535) & 65535
                  ),
               ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
                  .m$$N41LtYwFGcv8lSdP1OOIgpbRjN2EXD08sCceSEOunUMsKVDXxNl9AbksZW4weJB4ttvz406eU3YTNuHejkyhySDyH2d4ss4vt(
                     -1316703476 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
                  )
            );
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("TAIL"))
   private void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      DrawContext var1, int var2, Scoreboard var3, ScoreboardObjective var4, CallbackInfo var5
   ) {
      if (((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
            .m$$N41LtYwFGcv8lSdP1OOIgpbRjN2EXD08sCceSEOunUMsKVDXxNl9AbksZW4weJB4ttvz406eU3YTNuHejkyhySDyH2d4ss4vt(
               (-2109206322 ^ protectionSeed) >>> (protectionSeed & 31) | (-2109206322 ^ protectionSeed) << 32 - (protectionSeed & 31)
            )
         != 1.0F) {
         var1.getMatrices().popMatrix();
      }
   }

   @ModifyVariable(method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("HEAD"), argsOnly = true)
   private int m$$JsieKAYOHN38ZOy2bZ9BLebB9LExq4KKFe7lpitUf303cK4MHI1piUQmHR4Czm5c1pAx4DjwHnIKeOj2kljRe7VDsECNwBKA1(int var1) {
      return ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
               .m$$N41LtYwFGcv8lSdP1OOIgpbRjN2EXD08sCceSEOunUMsKVDXxNl9AbksZW4weJB4ttvz406eU3YTNuHejkyhySDyH2d4ss4vt(
                  ((1827702475 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (1827702475 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                     ^ protectionSeed >>> 8
               )
            == 1.0F
         ? var1
         : (int)(
            var1
               / ((ExtraTabModule)NativeBridge.module(ExtraTabModule.class))
                  .m$$N41LtYwFGcv8lSdP1OOIgpbRjN2EXD08sCceSEOunUMsKVDXxNl9AbksZW4weJB4ttvz406eU3YTNuHejkyhySDyH2d4ss4vt(
                     (-1824405499 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
                  )
         );
   }

   @Inject(method = "method_46511(Lnet/minecraft/client/network/PlayerListEntry;)Ljava/lang/String;", at = @At("HEAD"), cancellable = true)
   private static void m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      PlayerListEntry var0, CallbackInfoReturnable var1
   ) {
      GameProfile var2 = MinecraftClient.getInstance().player.getGameProfile();
      if (((NameProtectModule)NativeBridge.module(NameProtectModule.class)).isToggled()) {
         if (var0.getProfile().equals(var2)) {
            var1.setReturnValue(
               ((NameProtectModule)NativeBridge.module(NameProtectModule.class))
                  .m$$K2oK5d47rQm2vEIFu6aaYgDKoz0WqtKiMexwBYXInf8Kk88FkyibM6XuTYO2UDdFIvNyUv6xoS7McGSMrSR3m1fXyDBzHVcgU(
                     ((int)(89408L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                        | (int)(-40150L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
                  )
            );
         } else if ((Boolean)((NameProtectModule)NativeBridge.module(NameProtectModule.class))
            .m$$YJ9TzzRFb4t0MTbgymRwSNmd3zZMQP1TwyilF5yyftLgArSU7JYYf6JVdiWryjCXMXP8BiVRMLuLn1TTfD7xa83n0CTMFgNC2
            .getValue()) {
            var1.setReturnValue("redacted");
         }
      }
   }
}
