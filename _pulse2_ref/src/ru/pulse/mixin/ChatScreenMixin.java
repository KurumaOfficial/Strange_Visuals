package ru.pulse.mixin;

import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button.OnPress;
import net.minecraft.client.gui.components.Button.Plain;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.aU;
import pulse.bO;
import pulse.bS;
import pulse.ip;
import pulse.jf;
import pulse.kC;
import pulse.mp;
import pulse.nc;
import pulse.rF;
import pulse.rX;
import pulse.rd;
import pulse.rm;

@Mixin({ChatScreen.class})
public abstract class ChatScreenMixin extends Screen {
   @Shadow
   protected EditBox input;
   @Shadow
   CommandSuggestions commandSuggestions;
   @Unique
   private boolean matrixPushed = false;
   @Unique
   private int originalChatFieldY = 0;
   @Unique
   private static boolean pulse$groupChatMode = false;
   @Unique
   private Button pulse$normalBtn;
   @Unique
   private Button pulse$groupBtn;
   @Unique
   private boolean pulse$refocusChat = false;

   protected ChatScreenMixin(Component var1) {
      super(var1);
   }

   @Unique
   private boolean isChatAnimationEnabled() {
      return kC.z != null && kC.z.l() && kC.z.g.d();
   }

   @Inject(
      method = {"handleChatInput"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onSendMessage(String var1, boolean var2, CallbackInfo var3) {
      if (var1 != null) {
         String var4 = var1.trim();
         String var5 = var4.toLowerCase();
         if (var5.equals(".fakemarkers") || var5.startsWith(".fakemarkers ")) {
            int var6 = 20;
            String[] var7 = var4.split("\\s+");
            if (var7.length > 1) {
               try {
                  var6 = Math.max(1, Math.min(500, Integer.parseInt(var7[1])));
               } catch (NumberFormatException var9) {
               }
            }

            ip.c.a(var6);
            var3.cancel();
            return;
         }

         if (var5.equals(".clearmarkers")) {
            ip.c.d();
            rF.a("&aФейковые метки очищены.");
            var3.cancel();
            return;
         }
      }

      if (pulse$groupChatMode && var1 != null && !var1.trim().isEmpty() && !var1.startsWith("/") && rd.a().c() && rm.Q().c()) {
         rm.Q().c(var1.trim());
         var3.cancel();
      } else {
         bS var10 = new bS(var1);
         bO.a.post(var10);
         if (var10.c()) {
            var3.cancel();
         }
      }
   }

   @Unique
   private void pulse$updateChatModeButtons() {
      if (this.pulse$normalBtn != null && this.pulse$groupBtn != null) {
         this.pulse$normalBtn.active = pulse$groupChatMode;
         this.pulse$groupBtn.active = !pulse$groupChatMode;
      }
   }

   @Unique
   private void pulse$focusChatField() {
      this.pulse$refocusChat = true;
   }

   @Unique
   private Button pulse$makeModeButton(int var1, int var2, int var3, int var4, String var5, OnPress var6) {
      return new Plain(var1, var2, var3, var4, Component.literal(var5), var6, var0 -> (MutableComponent)var0.get()) {
         {
            Objects.requireNonNull(ChatScreenMixin.this);
         }

         public ComponentPath nextFocusPath(FocusNavigationEvent var1) {
            return null;
         }
      };
   }

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void onInit(CallbackInfo var1) {
      jf.a().a(true);
      if (rd.a().c()) {
         byte var2 = 70;
         byte var3 = 16;
         byte var4 = 4;
         int var5 = this.input.getY() - var3 - 4;
         this.pulse$normalBtn = this.pulse$makeModeButton(2, var5, var2, var3, "Обычный", var1x -> {
            pulse$groupChatMode = false;
            this.pulse$updateChatModeButtons();
            this.pulse$focusChatField();
         });
         this.pulse$groupBtn = this.pulse$makeModeButton(2 + var2 + var4, var5, var2, var3, "Групповой", var1x -> {
            pulse$groupChatMode = true;
            this.pulse$updateChatModeButtons();
            this.pulse$focusChatField();
         });
         this.addRenderableWidget(this.pulse$normalBtn);
         this.addRenderableWidget(this.pulse$groupBtn);
         this.pulse$updateChatModeButtons();
      } else {
         pulse$groupChatMode = false;
      }

      if (this.isChatAnimationEnabled()) {
         nc var6 = mp.q();
         var6.d();
         var6.a((long)kC.z.h.c().floatValue());
         this.originalChatFieldY = this.input.getY();
      }
   }

   @Inject(
      method = {"removed"},
      at = {@At("HEAD")}
   )
   private void onRemoved(CallbackInfo var1) {
      jf.a().a(false);
      if (jf.a().l() != null) {
         jf.a().l().o().c();
         jf.a().l().m();
      }

      rX.r();
      mp.q().d();
   }

   @Inject(
      method = {"mouseClicked"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onMouseClicked(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      if (this.commandSuggestions != null && this.commandSuggestions.mouseClicked(var1)) {
         var3.setReturnValue(true);
      } else {
         if (jf.a().a(var1.x(), var1.y(), aU.a(var1))) {
            var3.setReturnValue(true);
         }
      }
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      return jf.a().b(var1.x(), var1.y(), aU.a(var1)) ? true : super.mouseReleased(var1);
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      jf.a().a(var1.x(), var1.y(), var2, var4);
      return jf.a().b(var1.x(), var1.y()) ? true : super.mouseDragged(var1, var2, var4);
   }

   @Inject(
      method = {"mouseScrolled"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onMouseScrolled(double var1, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      if (this.commandSuggestions != null && this.commandSuggestions.mouseScrolled(Mth.clamp(var7, -1.0, 1.0))) {
         var9.setReturnValue(true);
      } else if (jf.a().a(var1, var3, var7)) {
         var9.setReturnValue(true);
      } else {
         if (this.isChatAnimationEnabled() && mp.q().c()) {
            var9.setReturnValue(false);
         }
      }
   }

   @Inject(
      method = {"keyPressed"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onKeyPressed(KeyEvent var1, CallbackInfoReturnable<Boolean> var2) {
      int var3 = var1.key();
      int var4 = var1.modifiers();
      if (jf.a().a(var3, var4)) {
         var2.setReturnValue(true);
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")}
   )
   private void onRenderHead(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      rX.m();
      if (this.isChatAnimationEnabled()) {
         nc var6 = mp.q();
         var6.a();
         float var7 = var6.b();
         if (var7 > 0.0F) {
            this.input.setY(this.originalChatFieldY + (int)var7);
            var1.pose().pushMatrix();
            var1.pose().translate(0.0F, var7);
            this.matrixPushed = true;
         } else {
            this.matrixPushed = false;
         }
      } else {
         this.matrixPushed = false;
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("TAIL")}
   )
   private void onRender(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.pulse$refocusChat) {
         this.pulse$refocusChat = false;
         this.setFocused(this.input);
         this.input.setFocused(true);
      }

      if (this.matrixPushed) {
         var1.pose().popMatrix();
         this.matrixPushed = false;
      }

      Minecraft var6 = Minecraft.getInstance();
      if (var6.isWindowActive()) {
         jf.a().a((double)var2, (double)var3);
         if (jf.a().l() != null) {
            double var7 = var2 * var6.getWindow().getGuiScale() / 2.0;
            double var9 = var3 * var6.getWindow().getGuiScale() / 2.0;
            jf.a().l().a(var7, var9);
         }
      } else {
         jf.a().a((double)var2, (double)var3);
         if (jf.a().l() != null) {
            jf.a().l().m();
         }
      }

      rX.o();
   }
}
