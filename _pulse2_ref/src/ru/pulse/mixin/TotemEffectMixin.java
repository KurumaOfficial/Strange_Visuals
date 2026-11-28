package ru.pulse.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.mR;

@Mixin({Hud.class})
public abstract class TotemEffectMixin {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Final
   private static Identifier TOTEM_OF_UNDYING_TEXTURE;
   @Shadow
   private int toolHighlightTimer;
   @Shadow
   private ItemStack lastToolHighlight;

   @Inject(
      method = {"extractSelectedItemName"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderHeldItemTooltip(GuiGraphicsExtractor var1, CallbackInfo var2) {
      mR var3 = kC.h;
      if (var3.s() && this.toolHighlightTimer > 0 && !this.lastToolHighlight.isEmpty()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"tick()V"},
      at = {@At("HEAD")}
   )
   private void onTick(CallbackInfo var1) {
      mR var2 = kC.h;
      if (var2.s() && this.toolHighlightTimer > 0) {
         this.toolHighlightTimer = 0;
      }
   }
}
