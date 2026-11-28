package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.cM;
import pulse.kC;
import pulse.kh;
import pulse.lD;
import pulse.rY;
import ru.pulse.clips.k;

@Environment(EnvType.CLIENT)
@Mixin({PauseScreen.class})
public abstract class GameMenuScreenMixin extends Screen {
   @Shadow
   @Nullable
   private Button disconnectButton;

   protected GameMenuScreenMixin(Component var1) {
      super(var1);
   }

   @Inject(
      method = {"createPauseMenu"},
      at = {@At("TAIL")}
   )
   private void pulse$wrapExitButton(CallbackInfo var1) {
      if (this.disconnectButton != null) {
         Button var2 = this.disconnectButton;
         Component var3 = var2.getMessage();
         int var4 = var2.getX();
         int var5 = var2.getY();
         int var6 = var2.getWidth();
         int var7 = var2.getHeight();
         this.removeWidget(var2);
         Button var8 = Button.builder(var3, var1x -> {
            Minecraft var2x = Minecraft.getInstance();
            lD var3x = kC.Q;
            if (var3x != null && var3x.l() && rY.a().a()) {
               var2x.gui.setScreen(new ConfirmScreen(var2xx -> {
                  if (var2xx) {
                     var2x.disconnectFromWorld(ClientLevel.DEFAULT_QUIT_MESSAGE);
                  } else {
                     var2x.gui.setScreen(this);
                  }
               }, Component.literal(kh.a("Вы уверены что хотите выйти с сервера в режиме PvP?")), Component.empty()));
            } else {
               var2x.disconnectFromWorld(ClientLevel.DEFAULT_QUIT_MESSAGE);
            }
         }).bounds(var4, var5, var6, var7).build();
         this.disconnectButton = var8;
         this.addRenderableWidget(var8);
         int var9 = var7 + 4;
         int var10 = Integer.MIN_VALUE;

         for (GuiEventListener var12 : this.children()) {
            if (var12 instanceof Button var13 && var13 != this.disconnectButton) {
               int var14 = var13.getY();
               if (var14 < var5 && var14 > var10) {
                  var10 = var14;
               }
            }
         }

         int var15;
         if (var10 != Integer.MIN_VALUE) {
            for (GuiEventListener var18 : this.children()) {
               if (var18 instanceof Button var20 && var20.getY() >= var10) {
                  var20.setY(var20.getY() + var9);
               }
            }

            var15 = var10;
         } else {
            var15 = var5 + var9;
         }

         int var17 = (var6 - 4) / 2;
         Button var19 = Button.builder(Component.literal(kh.a("Кейбинд менеджер")), var0 -> Minecraft.getInstance().gui.setScreen(new cM()))
            .bounds(var4, var15, var17, var7)
            .build();
         this.addRenderableWidget(var19);
         Button var21 = Button.builder(Component.literal(kh.a("Откаты")), var1x -> Minecraft.getInstance().gui.setScreen(new k(this)))
            .bounds(var4 + var6 - var17, var15, var17, var7)
            .build();
         this.addRenderableWidget(var21);
      }
   }
}
