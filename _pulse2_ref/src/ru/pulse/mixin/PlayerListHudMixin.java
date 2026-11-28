package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.kC;
import pulse.lL;
import pulse.mU;
import pulse.rf;
import pulse.sk;
import ru.pulse.mixin.accessor.PlayerListHudAccessor;

@Environment(EnvType.CLIENT)
@Mixin({PlayerTabOverlay.class})
public class PlayerListHudMixin {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   private Component header;
   @Shadow
   private Component footer;
   @Unique
   private static final int PULSE$ICON_SIZE = 8;
   @Unique
   private static final int PULSE$ICON_PADDING = 2;
   @Unique
   private static final Pattern PULSE$ANARCHY = Pattern.compile("Анархия-\\d+");
   @Unique
   private Component pulse$lastHeader;
   @Unique
   private Component pulse$lastResult;
   @Unique
   private int pulse$rowIndex;
   @Unique
   private List<PlayerInfo> pulse$rowEntries;
   @Unique
   private static final ArrayList<String> pulse$modNames = new ArrayList<>();

   @ModifyExpressionValue(
      method = {"extractRenderState"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;header:Lnet/minecraft/network/chat/Component;",
         opcode = 180
      )}
   )
   private Component pulse$maskAnarchyNumber(Component var1) {
      mU var2 = kC.G;
      if (var2 != null && var2.l() && var2.s()) {
         return null;
      } else {
         lL var3 = kC.ad;
         if (var3 == null || !var3.l() || !var3.d.c() || var1 == null) {
            return var1;
         } else if (var1 == this.pulse$lastHeader) {
            return this.pulse$lastResult;
         } else {
            String var6 = var1.getString();
            Object var5;
            if (!var6.contains("Анархия-")) {
               var5 = var1;
            } else {
               var5 = Component.literal(PULSE$ANARCHY.matcher(var6).replaceAll("Анархия-***"));
            }

            this.pulse$lastHeader = var1;
            this.pulse$lastResult = (Component)var5;
            return (Component)var5;
         }
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")}
   )
   private void pulse$captureRowEntries(GuiGraphicsExtractor var1, int var2, Scoreboard var3, Objective var4, CallbackInfo var5) {
      this.pulse$rowIndex = 0;
      pulse$modNames.clear();
      if (this.minecraft.player != null && this.minecraft.player.connection != null) {
         rf var6 = rf.d();

         for (PlayerInfo var8 : this.minecraft.player.connection.getListedOnlinePlayers()) {
            String var9 = var8.getProfile() != null ? var8.getProfile().name() : null;
            if (var9 != null && var6.a(var9)) {
               pulse$modNames.add(var9);
            }
         }
      }

      mU var10 = kC.G;
      this.pulse$rowEntries = var10 != null && var10.l() && var10.p() ? ((PlayerListHudAccessor)this).invokeCollectPlayerEntries() : null;
   }

   @ModifyArg(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fill(IIIII)V",
         ordinal = 2
      )},
      index = 4
   )
   private int pulse$highlightRow(int var1) {
      List var2 = this.pulse$rowEntries;
      if (var2 == null) {
         return var1;
      } else {
         int var3 = this.pulse$rowIndex++;
         if (var3 >= var2.size()) {
            return var1;
         } else {
            Integer var4 = kC.G.a((PlayerInfo)var2.get(var3));
            return var4 != null ? var4 : var1;
         }
      }
   }

   @ModifyVariable(
      method = {"extractRenderState"},
      at = {@At("STORE")},
      ordinal = 0
   )
   private boolean pulse$headsToggle(boolean var1) {
      mU var2 = kC.G;
      return var2.l() ? var2.r() : var1;
   }

   @Inject(
      method = {"extractPingIcon"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$pingRender(GuiGraphicsExtractor var1, int var2, int var3, int var4, PlayerInfo var5, CallbackInfo var6) {
      mU var7 = kC.G;
      if (var7 != null && var7.l()) {
         if (var7.u()) {
            var6.cancel();
         } else if (var7.v()) {
            int var8 = var5.getLatency();
            String var9 = var8 < 0 ? "?" : String.valueOf(var8);
            int var10 = this.minecraft.font.width(var9);
            var1.text(this.minecraft.font, var9, var3 + var2 - var10, var4, var7.b(var8));
            var6.cancel();
         }
      }
   }

   @Inject(
      method = {"getPlayerInfos"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void pulse$friendsFirst(CallbackInfoReturnable<List<PlayerInfo>> var1) {
      mU var2 = kC.G;
      if (var2 != null && var2.l() && var2.q()) {
         List var3 = (List)var1.getReturnValue();
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();
         ArrayList var6 = new ArrayList();
         ArrayList var7 = new ArrayList(var3.size());

         for (PlayerInfo var9 : var3) {
            switch (var2.b(var9)) {
               case 0:
                  var4.add(var9);
                  break;
               case 1:
                  var5.add(var9);
                  break;
               case 2:
                  var6.add(var9);
                  break;
               default:
                  var7.add(var9);
            }
         }

         ArrayList var10 = new ArrayList(var3.size());
         var10.addAll(var4);
         var10.addAll(var5);
         var10.addAll(var6);
         var10.addAll(var7);
         var1.setReturnValue(var10);
      }
   }

   @ModifyExpressionValue(
      method = {"extractRenderState"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;footer:Lnet/minecraft/network/chat/Component;",
         opcode = 180
      )}
   )
   private Component pulse$hideFooter(Component var1) {
      mU var2 = kC.G;
      return var2 != null && var2.l() && var2.t() ? null : var1;
   }

   @WrapOperation(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"
      )}
   )
   private void pulse$drawTrackedPlayerName(GuiGraphicsExtractor var1, Font var2, Component var3, int var4, int var5, int var6, Operation<Void> var7) {
      if (!rf.d().c()) {
         var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      } else {
         String var8 = var3.getString();
         boolean var9 = false;
         int var10 = 0;

         for (int var11 = pulse$modNames.size(); var10 < var11; var10++) {
            if (var8.contains(pulse$modNames.get(var10))) {
               var9 = true;
               break;
            }
         }

         if (!var9) {
            var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
         } else {
            String var12 = this.pulse$extractPlayerName(var8);
            if (var12 != null && rf.d().a(var12)) {
               this.pulse$renderTrackerIcon(var1, var4, var5, rf.d().c(var12));
               var7.call(new Object[]{var1, var2, var3, var4 + 8 + 2, var5, var6});
            } else {
               var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
            }
         }
      }
   }

   @Unique
   private String pulse$extractPlayerName(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         if (this.minecraft.player != null && this.minecraft.player.connection != null) {
            for (PlayerInfo var4 : this.minecraft.player.connection.getListedOnlinePlayers()) {
               if (var4.getProfile() != null && var4.getProfile().name() != null) {
                  String var5 = var4.getProfile().name();
                  if (var1.contains(var5)) {
                     return var5;
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   @Unique
   private void pulse$renderTrackerIcon(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      Identifier var5 = sk.a(var4 == 1 ? "logo_free" : "logo");
      var1.blit(RenderPipelines.GUI_TEXTURED, var5, var2, var3, 0.0F, 0.0F, 8, 8, 8, 8);
   }
}
