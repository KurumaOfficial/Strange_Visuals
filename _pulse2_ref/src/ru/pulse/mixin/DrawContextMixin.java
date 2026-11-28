package ru.pulse.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.kD;
import pulse.kX;
import pulse.lB;
import pulse.lV;
import pulse.lk;
import pulse.lt;
import pulse.lv;
import pulse.lw;

@Environment(EnvType.CLIENT)
@Mixin({GuiGraphicsExtractor.class})
public abstract class DrawContextMixin {
   @Inject(
      method = {"item(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;III)V"},
      at = {@At("HEAD")}
   )
   private void pulse$drawMaceCharge(@Nullable LivingEntity var1, @Nullable Level var2, ItemStack var3, int var4, int var5, int var6, CallbackInfo var7) {
      if (!var3.isEmpty()) {
         lB var8 = kC.ag;
         if (var8 != null && var8.l() && var8.t()) {
            if (var8.q() && var8.a(var3)) {
               Color var9 = var8.a(var8.r());
               int var10 = new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), 110).getRGB();
               GuiGraphicsExtractor var11 = (GuiGraphicsExtractor)this;
               var11.fill(RenderPipelines.GUI, var4, var5, var4 + 16, var5 + 16, var10);
            }
         }
      }
   }

   @Inject(
      method = {"item(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;III)V"},
      at = {@At("HEAD")}
   )
   private void pulse$drawSpawnerHighlight(@Nullable LivingEntity var1, @Nullable Level var2, ItemStack var3, int var4, int var5, int var6, CallbackInfo var7) {
      if (!var3.isEmpty()) {
         lt var8 = kC.ae;
         if (var8 != null) {
            int var9 = var8.a(var3);
            if (var9 != 0) {
               GuiGraphicsExtractor var10 = (GuiGraphicsExtractor)this;
               var10.fill(RenderPipelines.GUI, var4, var5, var4 + 16, var5 + 16, var9);
            }
         }
      }
   }

   @Inject(
      method = {"item(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;III)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/item/ItemModelResolver;updateForTopItem(Lnet/minecraft/client/renderer/item/ItemStackRenderState;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/ItemOwner;I)V",
         shift = Shift.AFTER
      )}
   )
   private void pulse$tagSpawnerMob(
      @Nullable LivingEntity var1,
      @Nullable Level var2,
      ItemStack var3,
      int var4,
      int var5,
      int var6,
      CallbackInfo var7,
      @Local TrackingItemStackRenderState var8
   ) {
      if (var3.is(Items.SPAWNER)) {
         kX var9 = kC.af;
         if (var9 != null && var9.p()) {
            lV.a(var8, var3, var9.q());
         }
      }
   }

   @Inject(
      method = {"itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"},
      at = {@At("TAIL")}
   )
   private void pulse$drawHealingCooldown(Font var1, ItemStack var2, int var3, int var4, @Nullable String var5, CallbackInfo var6) {
      if (!var2.isEmpty()) {
         lk var7 = kC.S;
         if (var7 != null && var7.l()) {
            if (lk.a(var2)) {
               if (var7.b(var2.getItem())) {
                  float var8 = var7.a(var2.getItem());
                  if (!(var8 <= 0.0F)) {
                     GuiGraphicsExtractor var9 = (GuiGraphicsExtractor)this;
                     int var10 = var4 + Mth.floor(16.0F * (1.0F - var8));
                     int var11 = var10 + Mth.ceil(16.0F * var8);
                     var9.fill(RenderPipelines.GUI, var3, var10, var3 + 16, var11, Integer.MAX_VALUE);
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"},
      at = {@At("TAIL")}
   )
   private void pulse$drawReissueCooldown(Font var1, ItemStack var2, int var3, int var4, @Nullable String var5, CallbackInfo var6) {
      if (!var2.isEmpty()) {
         kX var7 = kC.af;
         if (var7 != null && var7.l() && var7.c) {
            boolean var8 = var2.getItem() == Items.CLOCK;
            boolean var9 = var2.getItem() == Items.PAPER && var2.getHoverName().getString().contains("Перевыставить");
            if (var8 || var9) {
               Minecraft var10 = Minecraft.getInstance();
               if (var10.gui.screen() != null && var10.player != null && var10.player.containerMenu != null) {
                  String var11;
                  try {
                     var11 = var10.gui.screen().getTitle().getString();
                  } catch (Exception var23) {
                     return;
                  }

                  if (var11.contains("Хранилище")) {
                     long var12 = var7.d.a(0L) ? var7.g : 0L;

                     for (int var14 = 1; var14 <= var7.g / 1000 + 1; var14++) {
                        if (!var7.d.a(var14 * 1000)) {
                           var12 = (var14 - 1) * 1000;
                           break;
                        }
                     }

                     int var24 = Math.max(0, (var7.g - (int)var12) / 1000);
                     if (var24 > 0) {
                        float var15 = Math.max(0.0F, 1.0F - (float)var12 / var7.g);
                        GuiGraphicsExtractor var16 = (GuiGraphicsExtractor)this;
                        byte var17 = 16;
                        int var18 = Mth.ceil(var17 * var15);
                        int var19 = var4 + (var17 - var18);
                        var16.fill(RenderPipelines.GUI, var3, var19, var3 + 16, var19 + var18, Integer.MAX_VALUE);
                        String var20 = String.valueOf(var24);
                        int var21 = var3 + 8 - var1.width(var20) / 2;
                        int var22 = var4 + 8 - 9 / 2;
                        var16.text(var1, var20, var21, var22, -1, true);
                     }
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"item(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;III)V"},
      at = {@At("HEAD")}
   )
   private void pulse$drawItemHighlight(@Nullable LivingEntity var1, @Nullable Level var2, ItemStack var3, int var4, int var5, int var6, CallbackInfo var7) {
      if (!var3.isEmpty()) {
         lw var8 = kC.ao;
         if (var8 != null && var8.l() && var8.a(var3)) {
            Color var9 = var8.a(var3.getItem());
            int var10 = var8.p();
            int var11 = new Color(var9.getRed(), var9.getGreen(), var9.getBlue(), var10).getRGB();
            GuiGraphicsExtractor var12 = (GuiGraphicsExtractor)this;
            var12.fill(RenderPipelines.GUI, var4, var5, var4 + 16, var5 + 16, var11);
         }
      }
   }

   @Inject(
      method = {"itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"},
      at = {@At("TAIL")}
   )
   private void pulse$drawHealingHighlight(Font var1, ItemStack var2, int var3, int var4, @Nullable String var5, CallbackInfo var6) {
      if (!var2.isEmpty()) {
         lv var7 = kC.M;
         if (var7 != null && var7.l() && var7.a(var2)) {
            int var8 = var7.p();
            int var9 = var7.a(var2.getItem());
            float var10 = Mth.clamp((float)var9 / var8, 0.0F, 1.0F);
            int var11 = (int)(255.0F * (1.0F - var10));
            int var12 = (int)(255.0F * var10);
            int var13 = (int)((Math.sin(System.currentTimeMillis() / 100.0) * 0.5 + 0.5) * 100.0) + 50;
            int var14 = (var13 & 0xFF) << 24 | (var11 & 0xFF) << 16 | (var12 & 0xFF) << 8;
            GuiGraphicsExtractor var15 = (GuiGraphicsExtractor)this;
            var15.fill(RenderPipelines.GUI, var3, var4, var3 + 16, var4 + 16, var14);
         }
      }
   }

   @Inject(
      method = {"itemBar"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$suppressArmorBar(ItemStack var1, int var2, int var3, CallbackInfo var4) {
      if (kD.n) {
         var4.cancel();
      }
   }
}
