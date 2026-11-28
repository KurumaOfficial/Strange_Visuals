package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.jC;
import pulse.kC;
import pulse.kH;
import pulse.kQ;
import pulse.kT;
import pulse.lk;
import pulse.lo;
import pulse.lq;
import pulse.mR;
import pulse.mp;
import pulse.ne;
import pulse.ng;
import pulse.nj;
import pulse.rH;
import pulse.rT;

@Environment(EnvType.CLIENT)
@Mixin({Hud.class})
public abstract class InGameHudMixin {
   @Shadow
   @Final
   private static Identifier HOTBAR_SELECTION_SPRITE;
   @Shadow
   @Final
   private static Identifier FOOD_EMPTY_SPRITE;
   @Shadow
   @Final
   private static Identifier FOOD_HALF_SPRITE;
   @Shadow
   @Final
   private static Identifier FOOD_FULL_SPRITE;
   @Shadow
   @Final
   private static Identifier FOOD_EMPTY_HUNGER_SPRITE;
   @Shadow
   @Final
   private static Identifier FOOD_HALF_HUNGER_SPRITE;
   @Shadow
   @Final
   private static Identifier FOOD_FULL_HUNGER_SPRITE;
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   @Final
   private PlayerTabOverlay tabList;
   @Unique
   private boolean pulseScoreboardMatrixPushed = false;
   @Unique
   private boolean deferHighlight = false;
   @Unique
   private int deferredHighlightY;
   @Unique
   private static final Identifier TOTEM_BAR_FULL_TEXTURE = Identifier.fromNamespaceAndPath("pulse", "textures/totem.png");
   @Unique
   private static final Identifier TOTEM_BAR_EMPTY_TEXTURE = Identifier.fromNamespaceAndPath("pulse", "textures/totem_empty.png");
   @Unique
   private boolean prevTabShown = false;
   @Unique
   private static final int PULSE_HEART_STEP = 8;
   @Unique
   private static final int PULSE_HEARTS_PER_ROW = 10;
   @Unique
   private static final int PULSE_MIN_HEART_LINES = 5;
   @Unique
   private kH.a pulse$heartPreview;
   @Unique
   private int pulse$heartsX;
   @Unique
   private int pulse$heartsY;
   @Unique
   private int pulse$heartsLines;
   @Unique
   private int pulse$maxHearts;

   @Shadow
   protected abstract void extractSlot(GuiGraphicsExtractor var1, int var2, int var3, DeltaTracker var4, Player var5, ItemStack var6, int var7);

   @Inject(
      method = {"extractRenderState"},
      at = {@At("TAIL")}
   )
   private void pulse$renderFtHelperTimers(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      lo var4 = kC.K;
      if (var4 != null && var4.l()) {
         var4.a(var1);
      }
   }

   @Inject(
      method = {"extractCrosshair"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderCrosshair(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (kC.l != null && kC.l.l() || nj.b()) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderScoreboardSidebar(GuiGraphicsExtractor var1, Objective var2, CallbackInfo var3) {
      mR var4 = kC.h;
      if (var4 != null && var4.t()) {
         var3.cancel();
      } else {
         jC var5 = jC.C();
         if (var5 != null && var5.D()) {
            var1.pose().pushMatrix();
            var5.a(var1.pose());
            this.pulseScoreboardMatrixPushed = true;
         }
      }
   }

   @Inject(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At("RETURN")}
   )
   private void afterRenderScoreboardSidebar(GuiGraphicsExtractor var1, Objective var2, CallbackInfo var3) {
      if (this.pulseScoreboardMatrixPushed) {
         var1.pose().popMatrix();
         this.pulseScoreboardMatrixPushed = false;
      }
   }

   @Unique
   private boolean isHotbarAnimationEnabled() {
      return kC.z != null && kC.z.l() && kC.z.i.d();
   }

   @Inject(
      method = {"extractItemHotbar"},
      at = {@At("HEAD")}
   )
   private void onRenderHotbarHead(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (this.isHotbarAnimationEnabled() && this.minecraft.player != null) {
         ne var4 = mp.r();
         int var5 = this.minecraft.player.getInventory().getSelectedSlot();
         int var6 = var1.guiWidth() / 2;
         var4.a(var5, var6, (long)kC.z.j.c().floatValue());
         var4.a();
      }
   }

   @WrapWithCondition(
      method = {"extractItemHotbar"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V",
         ordinal = 1
      )}
   )
   private boolean redirectHotbarSelection(GuiGraphicsExtractor var1, RenderPipeline var2, Identifier var3, int var4, int var5, int var6, int var7) {
      if (this.isHotbarAnimationEnabled()) {
         this.deferredHighlightY = var5;
         this.deferHighlight = true;
         return false;
      } else {
         return true;
      }
   }

   @Inject(
      method = {"extractItemHotbar"},
      at = {@At("RETURN")}
   )
   private void renderDeferredHighlight(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (this.deferHighlight) {
         this.deferHighlight = false;
         int var4 = Math.round(mp.r().b());
         var1.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR_SELECTION_SPRITE, var4, this.deferredHighlightY, 24, 23);
      }
   }

   @Inject(
      method = {"extractItemHotbar"},
      at = {@At("RETURN")}
   )
   private void pulse$renderCooldownTimers(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      lk var4 = kC.S;
      if (var4 != null && var4.l() && var4.p()) {
         LocalPlayer var5 = this.minecraft.player;
         if (var5 != null) {
            Font var6 = this.minecraft.font;
            int var7 = var1.guiWidth();
            int var8 = var1.guiHeight();
            float var9 = var4.s().c();

            for (int var10 = 0; var10 < 9; var10++) {
               ItemStack var11 = var5.getInventory().getItem(var10);
               if (!var11.isEmpty()) {
                  Item var12 = var11.getItem();
                  rH.a var13 = rH.a(var5.getCooldowns(), var12);
                  boolean var14 = lk.a(var11) && var4.b(var12);
                  if (var13.a() || var14) {
                     int var15 = var7 / 2 - 91 + var10 * 20 + 2;
                     int var16 = var8 - 16 - 3;
                     int var17;
                     int var18;
                     if (var14) {
                        float var19 = var4.a(var12);
                        var17 = (int)Math.ceil(var19 * 18.5);
                        var18 = var19 <= 0.33F ? '\uff00' : (var19 <= 0.66F ? 16776960 : 16711680);
                     } else {
                        var17 = (int)Math.ceil(var13.b());
                        float var27 = var13.c();
                        var18 = var27 <= 0.33F ? '\uff00' : (var27 <= 0.66F ? 16776960 : 16711680);
                     }

                     String var28 = String.valueOf(var17);
                     float var20 = var6.width(var28);
                     float var21 = 14.0F;
                     float var22 = Math.min(1.0F, var21 / var20);
                     float var23 = var22 * var9;
                     int var24 = (int)((var15 + 2.0F) / var23);
                     int var25 = (int)((var16 + 1.0F) / var23);
                     Matrix3x2fStack var26 = var1.pose();
                     var26.pushMatrix();
                     var26.scale(var23, var23);
                     var1.text(var6, var28, var24, var25, var18 | 0xFF000000, true);
                     var26.popMatrix();
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"extractItemHotbar"},
      at = {@At("RETURN")}
   )
   private void pulse$renderFastSwapBinds(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      lq var4 = kC.P;
      if (var4 != null && var4.l() && var4.I().d()) {
         LocalPlayer var5 = this.minecraft.player;
         if (var5 != null) {
            lk var6 = kC.S;
            boolean var7 = var6 != null && var6.l() && var6.p();
            Font var8 = this.minecraft.font;
            int var9 = var1.guiWidth();
            int var10 = var1.guiHeight();
            float var11 = var4.J().c();

            for (int var12 = 0; var12 < 9; var12++) {
               ItemStack var13 = var5.getInventory().getItem(var12);
               if (!var13.isEmpty()) {
                  int var14 = -1;

                  for (lq.a var16 : var4.K()) {
                     int var17 = var16.a().d();
                     if (var17 > 0 && var16.b().test(var13)) {
                        var14 = var17;
                        break;
                     }
                  }

                  if (var14 > 0) {
                     if (var7) {
                        rH.a var23 = rH.a(var5.getCooldowns(), var13.getItem());
                        boolean var25 = lk.a(var13) && var6.b(var13.getItem());
                        if (var23.a() || var25) {
                           continue;
                        }
                     }

                     String var24 = rT.a(var14);
                     if (!var24.isEmpty()) {
                        int var26 = var9 / 2 - 91 + var12 * 20 + 2;
                        int var27 = var10 - 16 - 3;
                        float var18 = var8.width(var24);
                        float var19 = 14.0F;
                        float var20 = Math.min(1.0F, var19 / var18);
                        float var21 = var20 * var11;
                        Matrix3x2fStack var22 = var1.pose();
                        var22.pushMatrix();
                        var22.scale(var21, var21);
                        var1.text(var8, var24, (int)((var26 + 2.0F) / var21), (int)((var27 + 1.0F) / var21), -1, true);
                        var22.popMatrix();
                     }
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"extractItemHotbar"},
      at = {@At("RETURN")}
   )
   private void pulse$renderTotemBar(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      kT var4 = kC.aR;
      if (var4 != null && var4.l()) {
         LocalPlayer var5 = this.minecraft.player;
         if (var5 != null && !var5.isSpectator() && !var5.isCreative()) {
            int var6 = 0;

            for (ItemStack var8 : var5.getInventory().getNonEquipmentItems()) {
               if (var8.getItem() == Items.TOTEM_OF_UNDYING) {
                  var6 += var8.getCount();
               }
            }

            int var15 = 0;
            ItemStack var16 = var5.getOffhandItem();
            if (var16.getItem() == Items.TOTEM_OF_UNDYING) {
               var6 += var16.getCount();
               var15++;
            }

            if (var5.getMainHandItem().getItem() == Items.TOTEM_OF_UNDYING) {
               var15++;
            }

            int var9 = Math.min(var6, 10);
            if (var9 > 0) {
               int var10 = var1.guiWidth() / 2 + 91;
               int var11 = var10 - (9 + (var9 - 1) * 8);
               int var12 = var1.guiHeight() - 51 - pulse$totemBarVerticalOffset(var5);

               for (int var13 = 0; var13 < var9; var13++) {
                  Identifier var14 = var13 >= var9 - var15 ? TOTEM_BAR_FULL_TEXTURE : TOTEM_BAR_EMPTY_TEXTURE;
                  var1.blit(RenderPipelines.GUI_TEXTURED, var14, var11 + var13 * 8, var12, 0.0F, 0.0F, 9, 9, 9, 9);
               }
            }
         }
      }
   }

   @Unique
   private static int pulse$totemBarVerticalOffset(Player var0) {
      int var1 = 0;
      if (var0.isUnderWater() || var0.getAirSupply() < var0.getMaxAirSupply()) {
         var1 += 10;
      }

      Entity var2 = var0.getVehicle();
      if (var2 instanceof LivingEntity var3 && var3.getMaxHealth() > 20.0F) {
         var1 += Mth.ceil((var3.getMaxHealth() - 20.0F) / 20.0F) * 10;
      }

      if (!(var2 instanceof LivingEntity) && kC.aO != null && kC.aO.l() && Mth.floor(var0.getFoodData().getSaturationLevel()) > 0) {
         var1 += 10;
      }

      return var1;
   }

   @Inject(
      method = {"extractFood"},
      at = {@At("TAIL")}
   )
   private void pulse$renderSaturationHud(GuiGraphicsExtractor var1, Player var2, int var3, int var4, CallbackInfo var5) {
      kQ var6 = kC.aO;
      if (var6 != null && var6.l()) {
         if (var2 != null) {
            FoodData var7 = var2.getFoodData();
            int var8 = Mth.floor(var7.getSaturationLevel());
            if (var8 > 0) {
               int var9 = var3 - 10;
               if (var2.isEyeInFluid(FluidTags.WATER) || var2.getAirSupply() < var2.getMaxAirSupply()) {
                  var9 -= 10;
               }

               boolean var10 = var2.hasEffect(MobEffects.HUNGER);
               Identifier var11 = var10 ? FOOD_EMPTY_HUNGER_SPRITE : FOOD_EMPTY_SPRITE;
               Identifier var12 = var10 ? FOOD_FULL_HUNGER_SPRITE : FOOD_FULL_SPRITE;
               Identifier var13 = var10 ? FOOD_HALF_HUNGER_SPRITE : FOOD_HALF_SPRITE;
               int var14 = (var8 + 1) / 2;

               for (int var15 = 0; var15 < var14; var15++) {
                  int var16 = var4 - var15 * 8 - 9;
                  var1.blitSprite(RenderPipelines.GUI_TEXTURED, var11, var16, var9, 9, 9);
                  if (var15 * 2 + 1 < var8) {
                     var1.blitSprite(RenderPipelines.GUI_TEXTURED, var12, var16, var9, 9, 9);
                  } else if (var15 * 2 + 1 == var8) {
                     var1.blitSprite(RenderPipelines.GUI_TEXTURED, var13, var16, var9, 9, 9);
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"extractTabList"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderPlayerList(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (kC.z != null && kC.z.l() && kC.z.c.d()) {
         var3.cancel();
         if (this.minecraft.level != null && this.minecraft.player != null) {
            Scoreboard var4 = this.minecraft.level.getScoreboard();
            Objective var5 = var4.getDisplayObjective(DisplaySlot.LIST);
            boolean var6 = this.minecraft.options.keyPlayerList.isDown();
            boolean var7 = this.minecraft.isLocalServer() && this.minecraft.player.connection.getListedOnlinePlayers().size() <= 1 && var5 == null;
            boolean var8 = var6 && !var7;
            ng var9 = mp.p();
            long var10 = (long)kC.z.d.c().floatValue();
            if (var8 && !this.prevTabShown) {
               var9.a(var10);
            } else if (!var8 && this.prevTabShown) {
               var9.b(var10);
            }

            this.prevTabShown = var8;
            var9.a();
            boolean var12 = var8 || var9.d();
            if (!var12) {
               this.tabList.setVisible(false);
            } else {
               this.tabList.setVisible(true);
               float var13 = var9.b();
               if (var13 < 0.001F) {
                  this.tabList.setVisible(false);
               } else {
                  Matrix3x2fStack var14 = var1.pose();
                  var14.pushMatrix();
                  float var15 = var1.guiWidth() / 2.0F;
                  var14.translate(var15, 0.0F);
                  var14.scale(var13, var13);
                  var14.translate(-var15, 0.0F);
                  this.tabList.extractRenderState(var1, var1.guiWidth(), var4, var5);
                  var14.popMatrix();
               }
            }
         }
      } else {
         this.prevTabShown = false;
      }
   }

   @Inject(
      method = {"extractHearts"},
      at = {@At("HEAD")}
   )
   private void pulse$beginHeartPreview(
      GuiGraphicsExtractor var1,
      Player var2,
      int var3,
      int var4,
      int var5,
      int var6,
      float var7,
      int var8,
      int var9,
      int var10,
      boolean var11,
      CallbackInfo var12
   ) {
      kH var13 = kC.aU;
      kH.a var14 = var13 == null ? null : var13.q();
      if (var14 != null && (var5 < 5 || var14.a() >= var8 && var14.b() >= var10)) {
         var14 = null;
      }

      this.pulse$heartPreview = var14;
      this.pulse$heartsX = var3;
      this.pulse$heartsY = var4;
      this.pulse$heartsLines = var5;
      this.pulse$maxHearts = Mth.ceil(var7 / 2.0);
   }

   @Inject(
      method = {"extractHearts"},
      at = {@At("RETURN")}
   )
   private void pulse$endHeartPreview(
      GuiGraphicsExtractor var1,
      Player var2,
      int var3,
      int var4,
      int var5,
      int var6,
      float var7,
      int var8,
      int var9,
      int var10,
      boolean var11,
      CallbackInfo var12
   ) {
      this.pulse$heartPreview = null;
   }

   @WrapOperation(
      method = {"extractHeart"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"
      )}
   )
   private void pulse$previewHeart(
      GuiGraphicsExtractor var1, RenderPipeline var2, Identifier var3, int var4, int var5, int var6, int var7, Operation<Void> var8
   ) {
      kH.a var9 = this.pulse$heartPreview;
      String var10 = var3.getPath();
      int var11 = var4 - this.pulse$heartsX;
      if (var9 != null && !var10.contains("container") && !var10.contains("blinking") && var11 >= 0 && var11 % 8 == 0) {
         int var12 = Math.round((float)(this.pulse$heartsY - var5) / this.pulse$heartsLines);
         int var13 = var12 * 10 + var11 / 8;
         boolean var14 = var13 >= this.pulse$maxHearts;
         int var15 = var14 ? (var13 - this.pulse$maxHearts) * 2 : var13 * 2;
         int var16 = var14 ? var9.b() : var9.a();
         int var17 = Mth.clamp(var16 - var15, 0, 2);
         int var18 = var10.endsWith("half") ? 1 : 2;
         if (var17 >= var18) {
            var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
         } else {
            var1.blitSprite(var2, var3, var4, var5, var6, var7, pulse$ghostColor());
            if (var17 == 1 && var10.endsWith("full")) {
               Identifier var19 = Identifier.fromNamespaceAndPath(var3.getNamespace(), var10.substring(0, var10.length() - 4) + "half");
               var8.call(new Object[]{var1, var2, var19, var4, var5, var6, var7});
            }
         }
      } else {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      }
   }

   @Unique
   private static int pulse$ghostColor() {
      double var0 = System.currentTimeMillis() / 1000.0 * 2.5 * Math.PI * 2.0;
      float var2 = 0.2F + 0.4F * (float)(0.5 + 0.5 * Math.sin(var0));
      return Math.round(var2 * 255.0F) << 24 | 16777215;
   }

   @Inject(
      method = {"extractEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderStatusEffectOverlay(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      mR var4 = kC.h;
      if (var4 != null && var4.x()) {
         var3.cancel();
      } else {
         if (kC.aD != null && kC.aD.l()) {
            var3.cancel();
         }
      }
   }
}
