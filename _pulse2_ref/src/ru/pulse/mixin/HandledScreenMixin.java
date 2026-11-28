package ru.pulse.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.Z;
import pulse.a;
import pulse.aU;
import pulse.ac;
import pulse.cB;
import pulse.cD;
import pulse.cG;
import pulse.cL;
import pulse.eH;
import pulse.iA;
import pulse.ip;
import pulse.is;
import pulse.iz;
import pulse.jT;
import pulse.jU;
import pulse.kC;
import pulse.kh;
import pulse.lA;
import pulse.lI;
import pulse.lk;
import pulse.lx;
import pulse.ly;
import pulse.nP;
import pulse.ob;
import pulse.ou;
import pulse.rH;
import pulse.rX;
import pulse.sm;

@Mixin({AbstractContainerScreen.class})
public class HandledScreenMixin implements jT, jU {
   @Shadow
   protected int leftPos;
   @Shadow
   protected int topPos;
   @Shadow
   @Final
   protected int imageWidth;
   @Shadow
   @Final
   protected int imageHeight;
   @Shadow
   @Nullable
   protected Slot hoveredSlot;
   @Unique
   private static final Identifier PULSE$ANARCHY_BTN = Identifier.fromNamespaceAndPath("pulse", "textures/ui/inv/clear_button.png");
   @Unique
   private static final Identifier PULSE$ANARCHY_BTN_HOVER = Identifier.fromNamespaceAndPath("pulse", "textures/ui/inv/h_clear_button.png");
   @Unique
   private static final Identifier PULSE$ANARCHY_BTN_LOCKED = Identifier.fromNamespaceAndPath("pulse", "textures/ui/inv/l_clear_button.png");
   @Unique
   private int pulse$anarchyBtnX;
   @Unique
   private int pulse$anarchyBtnY;
   @Unique
   private boolean pulse$showAnarchyButton;
   @Unique
   private sm pulse$scrollTime;
   @Unique
   private static final int INV_MISSING_RGB = 15946306;
   @Unique
   private static final int INV_MISPLACED_RGB = 16757051;
   @Unique
   private static final int INV_DONE_COLOR = -9709208;
   @Unique
   private static final int INV_PANEL_BG = -804253672;
   @Unique
   private static final float PULSE$MANAGER_RADIUS = 5.0F;
   @Unique
   private static final int PULSE$MANAGER_ICON_BOX = 16;
   @Unique
   private static final int PULSE$MANAGER_FONT = 13;
   @Unique
   private static final float PULSE$MANAGER_LABEL_PADDING = 6.0F;
   @Unique
   private static final float PULSE$MANAGER_LABEL_HEIGHT = 16.0F;
   @Unique
   private static final double PULSE$TAB_HOVER_DURATION = 0.15;
   @Unique
   private static final float PULSE$TAB_LABEL_SLIDE = 4.0F;
   @Unique
   private static final float PULSE$LOCK_SLOT_RADIUS = 2.0F;
   @Unique
   private static final float PULSE$LOCK_BADGE = 8.0F;
   @Unique
   private static final float PULSE$PICKED_GLOW = 5.0F;
   @Unique
   private static final float PULSE$PICKED_ALPHA = 0.28F;
   @Unique
   private Z[] pulse$tabHover;
   @Unique
   private boolean[] pulse$tabHovered;
   @Unique
   private boolean pulse$lockBtnVisible;
   @Unique
   private int pulse$lockBtnX;
   @Unique
   private int pulse$lockBtnY;
   @Unique
   private boolean pulse$lockEdit;
   @Unique
   private boolean pulse$lockEditShown;
   @Unique
   private Z pulse$lockEditAnim;
   @Unique
   private Z[] pulse$lockAnim;
   @Unique
   private boolean[] pulse$lockShown;
   @Unique
   private boolean pulse$managerBtnVisible;
   @Unique
   private int pulse$managerBtnX;
   @Unique
   private int pulse$managerBtnY;
   @Unique
   private int pulse$managerBtnW;
   @Unique
   private int pulse$managerBtnH;
   @Unique
   private List<ItemStack> pulse$panelRowsList;
   @Unique
   private int pulse$panelRowsX;
   @Unique
   private int pulse$panelRowsY;
   @Unique
   private int pulse$panelRowsW;
   @Unique
   private static final int PULSE$PANEL_VISIBLE_ROWS = 8;
   @Unique
   private int pulse$panelScroll;
   @Unique
   private int pulse$panelVisibleRows;
   @Unique
   private boolean pulse$sortBtnVisible;
   @Unique
   private int pulse$sortBtnX;
   @Unique
   private int pulse$sortBtnY;
   @Unique
   private int pulse$sortBtnW;
   @Unique
   private int pulse$sortBtnH;
   @Unique
   private boolean pulse$chestSortVisible;
   @Unique
   private boolean pulse$chestSortLocked;
   @Unique
   private int pulse$chestSortX;
   @Unique
   private int pulse$chestSortY;
   @Unique
   private int pulse$chestSortW;
   @Unique
   private int pulse$chestSortH;
   @Unique
   private final boolean[] pulse$tabQueued = new boolean[2];
   @Unique
   private final int[][] pulse$tabRect = new int[2][4];
   @Unique
   private final boolean[] pulse$tabActive = new boolean[2];
   @Unique
   private final boolean[] pulse$tabLocked = new boolean[2];
   @Unique
   private final String[] pulse$tabGlyph = new String[2];
   @Unique
   private final String[] pulse$tabLabel = new String[2];

   @Override
   public Slot pulse$getFocusedSlot() {
      return this.hoveredSlot;
   }

   @Unique
   private sm pulse$getScrollTime() {
      if (this.pulse$scrollTime == null) {
         this.pulse$scrollTime = new sm();
      }

      return this.pulse$scrollTime;
   }

   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void pulse$initAnarchyFinderButton(CallbackInfo var1) {
      iz.a(this);
      AbstractContainerScreen var2 = (AbstractContainerScreen)this;
      String var3 = var2.getTitle().getString();
      this.pulse$showAnarchyButton = var3.startsWith("☬ Выберите");
      if (this.pulse$showAnarchyButton) {
         this.pulse$anarchyBtnX = this.leftPos + this.imageWidth - 17;
         this.pulse$anarchyBtnY = this.topPos + 5;
      }
   }

   @Inject(
      method = {"mouseClicked"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$clickInventoryBuilder(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      int var4 = aU.a(var1);
      double var5 = var1.x();
      double var7 = var1.y();
      if (var4 == 0
         && this.pulse$managerBtnVisible
         && var5 >= this.pulse$managerBtnX
         && var5 < this.pulse$managerBtnX + this.pulse$managerBtnW
         && var7 >= this.pulse$managerBtnY
         && var7 < this.pulse$managerBtnY + this.pulse$managerBtnH) {
         Minecraft var11 = Minecraft.getInstance();
         var11.gui.setScreen(new cL(new InventoryScreen(var11.player)));
         var3.setReturnValue(true);
      } else {
         lA var9 = kC.al;
         if (var4 == 0 && var9 != null && var9.l()) {
            if (this.pulse$lockBtnVisible
               && var5 >= this.pulse$lockBtnX
               && var5 < this.pulse$lockBtnX + this.pulse$managerBtnW
               && var7 >= this.pulse$lockBtnY
               && var7 < this.pulse$lockBtnY + this.pulse$managerBtnH) {
               this.pulse$lockEdit = !this.pulse$lockEdit;
               var3.setReturnValue(true);
               return;
            }

            if (this.pulse$lockEdit || pulse$altDown()) {
               int var10 = this.pulse$hotbarAt(var5, var7);
               if (var10 >= 0) {
                  var9.c(var10);
                  var3.setReturnValue(true);
                  return;
               }
            }
         }

         if (var4 == 0
            && this.pulse$sortBtnVisible
            && var5 >= this.pulse$sortBtnX
            && var5 < this.pulse$sortBtnX + this.pulse$sortBtnW
            && var7 >= this.pulse$sortBtnY
            && var7 < this.pulse$sortBtnY + this.pulse$sortBtnH) {
            iz var14 = ip.k;
            if (var14.i()) {
               var14.k();
            } else {
               var14.j();
            }

            var3.setReturnValue(true);
         } else if (var4 == 0
            && this.pulse$chestSortVisible
            && var5 >= this.pulse$chestSortX
            && var5 < this.pulse$chestSortX + this.pulse$chestSortW
            && var7 >= this.pulse$chestSortY
            && var7 < this.pulse$chestSortY + this.pulse$chestSortH) {
            is var13 = ip.o;
            if (!this.pulse$chestSortLocked) {
               if (var13.d()) {
                  var13.f();
               } else {
                  var13.e();
               }
            }

            var3.setReturnValue(true);
         } else {
            if (var4 == 0) {
               int var12 = this.pulse$panelRowIndexAt(var5, var7);
               if (var12 >= 0) {
                  iz.a(iz.a.b);
                  kC.af.a(this.pulse$panelRows().get(var12));
                  var3.setReturnValue(true);
               }
            }
         }
      }
   }

   @Inject(
      method = {"mouseClicked"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$clickAnarchyFinderButton(MouseButtonEvent var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      if (aU.a(var1) == 0 && this.pulse$showAnarchyButton && this.pulse$hasAnarchyModeSelected()) {
         double var4 = var1.x();
         double var6 = var1.y();
         if (var4 >= this.pulse$anarchyBtnX && var4 < this.pulse$anarchyBtnX + 10 && var6 >= this.pulse$anarchyBtnY && var6 < this.pulse$anarchyBtnY + 10) {
            ip.h.d();
            var3.setReturnValue(true);
         }
      }
   }

   @Inject(
      method = {"extractContents"},
      at = {@At("TAIL")}
   )
   private void pulse$renderCooldownTimers(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.pulse$showAnarchyButton) {
         this.pulse$renderAnarchyFinderButton(var1, var2, var3);
      }

      lk var6 = kC.S;
      if (var6 != null && var6.l() && var6.p()) {
         Minecraft var7 = Minecraft.getInstance();
         if (var7.player != null) {
            AbstractContainerScreen var8 = (AbstractContainerScreen)this;
            Font var9 = var7.font;
            float var10 = var6.s().c();

            for (Slot var12 : var8.getMenu().slots) {
               ItemStack var13 = var12.getItem();
               if (!var13.isEmpty()) {
                  rH.a var14 = rH.a(var7.player.getCooldowns(), var13);
                  boolean var15 = lk.a(var13) && var6.b(var13.getItem());
                  if (var14.a() || var15) {
                     int var16 = var12.x + this.leftPos;
                     int var17 = var12.y + this.topPos;
                     int var18;
                     int var19;
                     if (var15) {
                        float var20 = var6.a(var13.getItem());
                        var18 = (int)Math.ceil(var20 * 18.5);
                        var19 = var20 <= 0.33F ? '\uff00' : (var20 <= 0.66F ? 16776960 : 16711680);
                     } else {
                        var18 = (int)Math.ceil(var14.b());
                        float var26 = var14.c();
                        var19 = var26 <= 0.33F ? '\uff00' : (var26 <= 0.66F ? 16776960 : 16711680);
                     }

                     String var27 = String.valueOf(var18);
                     float var21 = var9.width(var27);
                     float var22 = 14.0F;
                     float var23 = Math.min(1.0F, var22 / var21);
                     float var24 = var23 * var10;
                     Matrix3x2fStack var25 = var1.pose();
                     var25.pushMatrix();
                     var25.scale(var24, var24);
                     var1.text(var9, var27, (int)((var16 + 0.5F) / var24), (int)((var17 + 0.5F) / var24), var19 | 0xFF000000, true);
                     var25.popMatrix();
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"extractContents"},
      at = {@At("TAIL")}
   )
   private void pulse$itemScrollerTick(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      this.pulse$handleItemScroller();
   }

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void pulse$initDefaults(CallbackInfo var1) {
      this.pulse$ensureDefaults();
   }

   @Unique
   private void pulse$ensureDefaults() {
      if (this.pulse$tabHover == null) {
         this.pulse$tabHover = new Z[]{new Z(), new Z()};
         this.pulse$tabHovered = new boolean[2];
         this.pulse$lockEditAnim = new Z();
         this.pulse$lockAnim = new Z[9];
         this.pulse$lockShown = new boolean[9];
      }
   }

   @Unique
   private List<ItemStack> pulse$panelRows() {
      if (this.pulse$panelRowsList == null) {
         this.pulse$panelRowsList = new ArrayList<>();
      }

      return this.pulse$panelRowsList;
   }

   @Inject(
      method = {"extractContents"},
      at = {@At("TAIL")}
   )
   private void pulse$renderInventoryBuilderOverlay(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      this.pulse$panelRows().clear();
      this.pulse$managerBtnVisible = false;
      this.pulse$sortBtnVisible = false;
      if (this instanceof InventoryScreen) {
         Minecraft var6 = Minecraft.getInstance();
         if (var6.player != null) {
            Font var7 = var6.font;
            rX.m();
            this.pulse$renderManagerButton(var1, var2, var3);
            iz var8 = ip.k;
            if (!var8.f()) {
               rX.o();
            } else {
               AbstractContainerScreen var9 = (AbstractContainerScreen)this;
               HashMap var10 = new HashMap();
               Inventory var11 = var6.player.getInventory();

               for (int var12 = 0; var12 < var11.getContainerSize(); var12++) {
                  ItemStack var13 = var11.getItem(var12);
                  if (!var13.isEmpty()) {
                     var10.merge(iA.a(var13), var13.getCount(), Integer::sum);
                  }
               }

               LinkedHashMap var29 = new LinkedHashMap();
               HashMap var30 = new HashMap();

               for (ItemStack var15 : var8.g().values()) {
                  if (!var15.isEmpty()) {
                     var29.merge(iA.a(var15), var15.getCount(), Integer::sum);
                     var30.putIfAbsent(iA.a(var15), var15);
                  }
               }

               int var31 = 25 + (int)((Math.sin(System.currentTimeMillis() / 250.0) * 0.5 + 0.5) * 35.0);
               Matrix3x2fStack var32 = var1.pose();
               boolean var16 = false;
               boolean var17 = false;

               for (Entry var19 : var8.g().entrySet()) {
                  int var20 = (Integer)var19.getKey();
                  ItemStack var21 = (ItemStack)var19.getValue();
                  if (!var21.isEmpty()) {
                     ItemStack var22 = var6.player.getInventory().getItem(var20);
                     if (var22.isEmpty() || !iA.a(var22).equals(iA.a(var21))) {
                        Slot var23 = null;

                        for (Slot var25 : var9.getMenu().slots) {
                           if (var25.container == var6.player.getInventory() && var25.getContainerSlot() == var20) {
                              var23 = var25;
                              break;
                           }
                        }

                        if (var23 != null) {
                           var16 = true;
                           boolean var34 = var10.getOrDefault(iA.a(var21), 0) > 0;
                           if (var34) {
                              var17 = true;
                           }

                           int var35 = var34 ? 16757051 : 15946306;
                           int var26 = -536870912 | var35;
                           int var27 = var23.x + this.leftPos;
                           int var28 = var23.y + this.topPos;
                           if (var22.isEmpty()) {
                              var1.fill(var27, var28, var27 + 16, var28 + 16, var31 << 24 | var35);
                              var1.fill(var27, var28, var27 + 16, var28 + 1, var26);
                              var1.fill(var27, var28 + 15, var27 + 16, var28 + 16, var26);
                              var1.fill(var27, var28 + 1, var27 + 1, var28 + 15, var26);
                              var1.fill(var27 + 15, var28 + 1, var27 + 16, var28 + 15, var26);
                              var1.item(var21, var27, var28);
                              var1.itemDecorations(var7, var21, var27, var28);
                              var1.fill(var27, var28, var27 + 16, var28 + 16, 1938525067);
                           } else {
                              var1.fill(var27, var28, var27 + 16, var28 + 1, var26);
                              var1.fill(var27, var28 + 15, var27 + 16, var28 + 16, var26);
                              var1.fill(var27, var28 + 1, var27 + 1, var28 + 15, var26);
                              var1.fill(var27 + 15, var28 + 1, var27 + 16, var28 + 15, var26);
                              var1.fill(var27 + 8, var28 - 1, var27 + 17, var28 + 8, -435154920);
                              var1.fill(var27 + 8, var28 - 1, var27 + 17, var28, var26);
                              var32.pushMatrix();
                              var32.translate(var27 + 8.5F, var28 - 0.5F);
                              var32.scale(0.5F, 0.5F);
                              var1.item(var21, 0, 0);
                              var32.popMatrix();
                           }
                        }
                     }
                  }
               }

               int var33 = this.pulse$renderAssemblyPanel(var1, var7, var29, var30, var10, var16, var2, var3);
               this.pulse$renderSortButton(var1, var7, var33, var17, var2, var3);
               rX.o();
            }
         }
      }
   }

   @Unique
   private void pulse$renderSortButton(GuiGraphicsExtractor var1, Font var2, int var3, boolean var4, int var5, int var6) {
      iz var7 = ip.k;
      boolean var8 = var7.i();
      if (var4 || var8) {
         String var9 = kh.a(var8 ? "Раскладываю... (стоп)" : "Разложить всё");
         int var10 = var2.width(var9) + 10;
         int var11 = this.leftPos + this.imageWidth + 4;
         int var12 = var3 + 2;
         this.pulse$sortBtnVisible = true;
         this.pulse$sortBtnX = var11;
         this.pulse$sortBtnY = var12;
         this.pulse$sortBtnW = var10;
         this.pulse$sortBtnH = 14;
         boolean var13 = var5 >= var11 && var5 < var11 + var10 && var6 >= var12 && var6 < var12 + 14;
         var1.fill(var11, var12, var11 + var10, var12 + 14, -804253672);
         if (var13) {
            var1.fill(var11, var12, var11 + var10, var12 + 14, 687865855);
         }

         int var14 = var8 ? -20165 : (var13 ? -4815105 : -1);
         var1.text(var2, var9, var11 + 5, var12 + 3, var14, true);
         if (var13) {
            rX.k();
         }
      }
   }

   @Unique
   private void pulse$renderManagerButton(GuiGraphicsExtractor var1, int var2, int var3) {
      this.pulse$managerBtnVisible = true;
      this.pulse$managerBtnW = 20;
      this.pulse$managerBtnH = 14;
      this.pulse$managerBtnX = this.leftPos + this.imageWidth - this.pulse$managerBtnW;
      this.pulse$managerBtnY = this.topPos - this.pulse$managerBtnH - 2;
      this.pulse$drawTabButton(
         var1,
         this.pulse$managerBtnX,
         this.pulse$managerBtnY,
         this.pulse$managerBtnW,
         this.pulse$managerBtnH,
         var2,
         var3,
         false,
         false,
         "\ue04f",
         "Менеджер инвентарей",
         0
      );
      lA var4 = kC.al;
      this.pulse$lockBtnVisible = var4 != null && var4.l();
      if (!this.pulse$lockBtnVisible) {
         this.pulse$lockEdit = false;
      } else {
         this.pulse$lockBtnX = this.pulse$managerBtnX - this.pulse$managerBtnW - 2;
         this.pulse$lockBtnY = this.pulse$managerBtnY;
         this.pulse$drawTabButton(
            var1,
            this.pulse$lockBtnX,
            this.pulse$lockBtnY,
            this.pulse$managerBtnW,
            this.pulse$managerBtnH,
            var2,
            var3,
            this.pulse$lockEdit,
            false,
            this.pulse$lockEdit ? "\ue05b" : "\ue0ab",
            this.pulse$lockEdit ? "Нажмите на слоты хотбара" : "Блокировка слотов",
            1
         );
      }
   }

   @Unique
   private static int pulse$hotbarIndex(Slot var0) {
      if (!(var0.container instanceof Inventory)) {
         return -1;
      } else {
         int var1 = var0.getContainerSlot();
         return var1 >= 0 && var1 < 9 ? var1 : -1;
      }
   }

   @Unique
   private static boolean pulse$altDown() {
      long var0 = Minecraft.getInstance().getWindow().handle();
      return aU.j(226) || aU.j(230);
   }

   @Unique
   private int pulse$hotbarAt(double var1, double var3) {
      for (Slot var6 : ((AbstractContainerScreen)this).getMenu().slots) {
         int var7 = pulse$hotbarIndex(var6);
         if (var7 >= 0) {
            int var8 = this.leftPos + var6.x;
            int var9 = this.topPos + var6.y;
            if (var1 >= var8 - 1 && var1 < var8 + 17 && var3 >= var9 - 1 && var3 < var9 + 17) {
               return var7;
            }
         }
      }

      return -1;
   }

   @Override
   public void pulse$renderOverlay(int var1, int var2) {
      ob var3 = a.j().n();
      if (var3 == null) {
         this.pulse$tabQueued[0] = this.pulse$tabQueued[1] = false;
      } else {
         PoseStack var4 = new PoseStack();
         this.pulse$renderPickedSlots(var3, var4);
         this.pulse$renderLockedSlots(var3, var4, var1, var2);

         for (int var5 = 0; var5 < this.pulse$tabQueued.length; var5++) {
            if (this.pulse$tabQueued[var5]) {
               this.pulse$tabQueued[var5] = false;
               this.pulse$paintTabButton(var3, var4, var5);
            }
         }
      }
   }

   @Unique
   private void pulse$renderLockedSlots(ob var1, PoseStack var2, int var3, int var4) {
      lA var5 = kC.al;
      if (var5 != null && var5.l()) {
         this.pulse$ensureDefaults();
         if (this.pulse$lockEdit != this.pulse$lockEditShown) {
            this.pulse$lockEditShown = this.pulse$lockEdit;
            this.pulse$lockEditAnim.a(this.pulse$lockEdit ? 1.0 : 0.0, 0.15, ac.h);
         }

         this.pulse$lockEditAnim.a();
         float var6 = (float)Math.max(0.0, Math.min(1.0, this.pulse$lockEditAnim.i()));
         int var7 = this.pulse$lockEdit ? this.pulse$hotbarAt(var3, var4) : -1;
         float var8 = (float)(Minecraft.getInstance().getWindow().getGuiScale() / 2.0);

         for (Slot var10 : ((AbstractContainerScreen)this).getMenu().slots) {
            int var11 = pulse$hotbarIndex(var10);
            if (var11 >= 0) {
               boolean var12 = var5.b(var11);
               Z var13 = this.pulse$lockAnim[var11];
               if (var13 == null) {
                  var13 = this.pulse$lockAnim[var11] = new Z();
                  var13.d(var12 ? 1.0 : 0.0);
                  this.pulse$lockShown[var11] = var12;
               } else if (var12 != this.pulse$lockShown[var11]) {
                  this.pulse$lockShown[var11] = var12;
                  var13.a(var12 ? 1.0 : 0.0, 0.15, ac.h);
               }

               var13.a();
               float var14 = (float)Math.max(0.0, Math.min(1.0, var13.i()));
               if (!(var14 <= 0.01F) || !(var6 <= 0.01F)) {
                  float var15 = (this.leftPos + var10.x) * var8;
                  float var16 = (this.topPos + var10.y) * var8;
                  float var17 = 16.0F * var8;
                  if (var6 > 0.01F) {
                     Color var18 = cB.a(cB.b(cB.t, 0.45F), cB.m, var14);
                     cG.a(
                        var1,
                        var2,
                        var15 - var8,
                        var16 - var8,
                        var17 + 2.0F * var8,
                        var17 + 2.0F * var8,
                        2.0F * var8,
                        var11 == var7 ? cB.b(cB.s, 0.14F * var6) : null,
                        cB.a(var18, var6)
                     );
                  }

                  if (var14 > 0.01F) {
                     cG.a(var1, var2, var15, var16, var17, var17, 2.0F * var8, cB.b(cB.m, 0.18F * var14));
                     float var22 = 8.0F * var8;
                     float var19 = var15 + var17 - var22 + var8;
                     float var20 = var16 - var8;
                     cG.a(var1, var2, var19, var20, var22, var22, var22 / 2.0F, cB.a(cB.c, var14));
                     int var21 = Math.max(8, Math.min(64, Math.round(12.0F * var8)));
                     eH.a(var2, "\ue05b", var21, var19, var20, var22, var22, cB.a(cB.s, var14));
                  }
               }
            }
         }
      }
   }

   @Unique
   private void pulse$renderPickedSlots(ob var1, PoseStack var2) {
      lx var3 = kC.av;
      if (var3 != null && var3.l()) {
         float var4 = (float)(Minecraft.getInstance().getWindow().getGuiScale() / 2.0);
         Color var5 = cB.a(cB.m, Color.WHITE, 0.55F);
         float var6 = 16.0F * var4;
         lA var7 = kC.al;
         this.pulse$ensureDefaults();
         float var8 = var7 != null && var7.l() ? (float)Math.max(0.0, Math.min(1.0, this.pulse$lockEditAnim.i())) : 0.0F;

         for (Slot var10 : ((AbstractContainerScreen)this).getMenu().slots) {
            if (var10.container instanceof Inventory) {
               float var11 = var3.b(var10.getContainerSlot());
               if (!(var11 <= 0.01F)) {
                  float var12 = var3.c(var10.getContainerSlot());
                  float var13 = (1.0F - var12) * (1.0F - var12) * 3.0F * var4;
                  float var14 = (this.leftPos + var10.x) * var4;
                  float var15 = (this.topPos + var10.y) * var4;
                  var1.a(
                     var14 - var13, var15 - var13, var6 + 2.0F * var13, var6 + 2.0F * var13, 5.0F * var4 + var13, 2.0F * var4, cB.b(cB.m, 0.28F * var11), var2
                  );
                  if (pulse$hotbarIndex(var10) >= 0) {
                     var11 *= 1.0F - var8;
                  }

                  if (!(var11 <= 0.01F)) {
                     float var16 = var4 / 2.0F + var13;
                     cG.a(
                        var1, var2, var14 - var16, var15 - var16, var6 + 2.0F * var16, var6 + 2.0F * var16, 2.0F * var4 + var16, null, cB.a(var5, 0.9F * var11)
                     );
                  }
               }
            }
         }
      }
   }

   @Unique
   private void pulse$drawTabButton(
      GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, String var10, String var11, int var12
   ) {
      boolean var13 = var6 >= var2 && var6 < var2 + var4 && var7 >= var3 && var7 < var3 + var5;
      if (var13 && !var9) {
         rX.k();
      }

      this.pulse$ensureDefaults();
      if (var13 != this.pulse$tabHovered[var12]) {
         this.pulse$tabHovered[var12] = var13;
         this.pulse$tabHover[var12].a(var13 ? 1.0 : 0.0, 0.15, ac.h);
      }

      this.pulse$tabQueued[var12] = true;
      this.pulse$tabRect[var12][0] = var2;
      this.pulse$tabRect[var12][1] = var3;
      this.pulse$tabRect[var12][2] = var4;
      this.pulse$tabRect[var12][3] = var5;
      this.pulse$tabActive[var12] = var8;
      this.pulse$tabLocked[var12] = var9;
      this.pulse$tabGlyph[var12] = var10;
      this.pulse$tabLabel[var12] = var11;
   }

   @Unique
   private void pulse$paintTabButton(ob var1, PoseStack var2, int var3) {
      this.pulse$tabHover[var3].a();
      float var4 = (float)Math.max(0.0, Math.min(1.0, this.pulse$tabHover[var3].i()));
      boolean var5 = this.pulse$tabActive[var3];
      boolean var6 = this.pulse$tabLocked[var3];
      String var7 = this.pulse$tabLabel[var3];
      float var8 = (float)(Minecraft.getInstance().getWindow().getGuiScale() / 2.0);
      float var9 = this.pulse$tabRect[var3][0] * var8;
      float var10 = this.pulse$tabRect[var3][1] * var8;
      float var11 = this.pulse$tabRect[var3][2] * var8;
      float var12 = this.pulse$tabRect[var3][3] * var8;
      cG.a(var1, var2, var9, var10, var11, var12, 5.0F, var6 ? cB.c : cB.a(cB.c, cB.j, var4), cB.B);
      Color var13 = var6 ? cB.v : (var5 ? cB.m : cB.a(cB.t, cB.s, var4));
      eH.a(var2, this.pulse$tabGlyph[var3], 16, var9, var10, var11, var12, var13);
      if (var4 > 0.01F) {
         ou var14 = nP.b[13];
         float var15 = var14.a(var7) + 12.0F;
         float var16 = 16.0F;
         float var17 = Minecraft.getInstance().getWindow().getGuiScaledWidth() * var8;
         float var18 = Math.max(2.0F, Math.min(var17 - var15 - 2.0F, var9 + (var11 - var15) / 2.0F));
         float var19 = var10 - var16 - 3.0F + (1.0F - var4) * 4.0F;
         cG.a(var1, var2, var18, var19, var15, var16, 5.0F, cB.a(cB.c, var4), cB.a(cB.B, var4));
         var14.a(var7, var18 + 6.0F, cD.a(var14, var7, var19, var16), cB.a(cB.s, var4), var2);
      }
   }

   @Inject(
      method = {"extractContents"},
      at = {@At("TAIL")}
   )
   private void pulse$renderChestSortButton(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      this.pulse$chestSortVisible = false;
      boolean var6 = this instanceof ShulkerBoxScreen;
      if (var6 || this instanceof ContainerScreen) {
         if (var6 || this.pulse$isRealChestTitle()) {
            this.pulse$chestSortLocked = var6 && !ip.o.a(((AbstractContainerScreen)this).getMenu().containerId);
            rX.m();
            boolean var7 = ip.o.d();
            this.pulse$chestSortVisible = true;
            this.pulse$chestSortW = 20;
            this.pulse$chestSortH = 14;
            this.pulse$chestSortX = this.leftPos + this.imageWidth - this.pulse$chestSortW;
            this.pulse$chestSortY = this.topPos - this.pulse$chestSortH - 2;
            this.pulse$drawTabButton(
               var1,
               this.pulse$chestSortX,
               this.pulse$chestSortY,
               this.pulse$chestSortW,
               this.pulse$chestSortH,
               var2,
               var3,
               var7,
               this.pulse$chestSortLocked,
               "\ue058",
               this.pulse$chestSortLocked
                  ? "Поставьте шалкер в мире, чтобы отсортировать"
                  : (var7 ? "Сортировка... (клик - стоп)" : "Отсортировать содержимое"),
               0
            );
            rX.o();
         }
      }
   }

   @Unique
   private boolean pulse$isRealChestTitle() {
      AbstractContainerScreen var1 = (AbstractContainerScreen)this;
      Component var2 = var1.getTitle();
      return var2 != null && var2.getContents() instanceof TranslatableContents var3 && var3.getKey().startsWith("container.");
   }

   @Unique
   private int pulse$renderAssemblyPanel(
      GuiGraphicsExtractor var1, Font var2, Map<iA, Integer> var3, Map<iA, ItemStack> var4, Map<iA, Integer> var5, boolean var6, int var7, int var8
   ) {
      ArrayList var9 = new ArrayList();
      HashMap var10 = new HashMap();

      for (Entry var12 : var3.entrySet()) {
         int var13 = (Integer)var12.getValue() - var5.getOrDefault(var12.getKey(), 0);
         if (var13 > 0) {
            var9.add((iA)var12.getKey());
            var10.put((iA)var12.getKey(), var13);
         }
      }

      HashMap var26 = new HashMap();

      for (iA var29 : var9) {
         var26.put(var29, ((ItemStack)var4.get(var29)).getHoverName().getString());
      }

      var9.sort(
         Comparator.<iA, String>comparing(var1x -> (String)var26.get(var1x), String.CASE_INSENSITIVE_ORDER).thenComparing(var1x -> -(Integer)var10.get(var1x))
      );
      int var28 = this.leftPos + this.imageWidth + 4;
      int var30 = this.topPos;
      int var14;
      if (var9.isEmpty()) {
         this.pulse$panelScroll = 0;
         String var15 = kh.a(var6 ? "Разложите по местам" : "Инвентарь собран ✔");
         int var16 = var6 ? -20165 : -9709208;
         int var17 = var2.width(var15) + 10;
         var1.fill(var28, var30, var28 + var17, var30 + 16, -804253672);
         var1.text(var2, var15, var28 + 5, var30 + 4, var16, true);
         var14 = var30 + 16;
      } else {
         String var31 = kh.a("Не хватает:");

         for (iA var34 : var9) {
            this.pulse$panelRows().add((ItemStack)var4.get(var34));
         }

         int var33 = var9.size();
         int var35 = Math.min(var33, 8);
         this.pulse$panelVisibleRows = var35;
         int var18 = var33 - var35;
         this.pulse$panelScroll = Math.max(0, Math.min(this.pulse$panelScroll, var18));
         int var19 = var2.width(var31) + 10;

         for (iA var21 : var9) {
            var19 = Math.max(var19, 20 + var2.width("×" + var10.get(var21)) + 10);
         }

         int var36 = 14 + var35 * 18 + 4;
         var14 = var30 + var36;
         var1.fill(var28, var30, var28 + var19, var30 + var36, -804253672);
         var1.text(var2, var31, var28 + 5, var30 + 4, -830910, true);
         this.pulse$panelRowsX = var28;
         this.pulse$panelRowsY = var30 + 14;
         this.pulse$panelRowsW = var19;
         int var37 = var30 + 14;

         for (int var22 = 0; var22 < var35; var22++) {
            iA var23 = (iA)var9.get(this.pulse$panelScroll + var22);
            ItemStack var24 = (ItemStack)var4.get(var23);
            boolean var25 = var7 >= var28 && var7 < var28 + var19 && var8 >= var37 - 1 && var8 < var37 + 17;
            if (var25) {
               var1.fill(var28, var37 - 1, var28 + var19, var37 + 17, 687865855);
               rX.k();
            }

            var1.item(var24, var28 + 5, var37);
            var1.text(var2, "×" + var10.get(var23), var28 + 5 + 16 + 4, var37 + 4, var25 ? -4815105 : -1, true);
            var37 += 18;
         }

         if (var18 > 0) {
            int var38 = var30 + 14;
            int var39 = var35 * 18 - 2;
            int var40 = Math.max(8, var39 * var35 / var33);
            int var41 = var38 + (var39 - var40) * this.pulse$panelScroll / var18;
            var1.fill(var28 + var19 - 2, var38, var28 + var19 - 1, var38 + var39, 1090519039);
            var1.fill(var28 + var19 - 2, var41, var28 + var19 - 1, var41 + var40, -7631973);
         }
      }

      return var14;
   }

   @Unique
   private int pulse$panelRowIndexAt(double var1, double var3) {
      if (this.pulse$panelRows().isEmpty()) {
         return -1;
      } else if (var1 < this.pulse$panelRowsX || var1 >= this.pulse$panelRowsX + this.pulse$panelRowsW) {
         return -1;
      } else if (var3 < this.pulse$panelRowsY - 1) {
         return -1;
      } else {
         int var5 = (int)((var3 - (this.pulse$panelRowsY - 1)) / 18.0);
         if (var5 >= 0 && var5 < this.pulse$panelVisibleRows) {
            int var6 = this.pulse$panelScroll + var5;
            return var6 < this.pulse$panelRows().size() ? var6 : -1;
         } else {
            return -1;
         }
      }
   }

   @Inject(
      method = {"mouseScrolled"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$scrollAssemblyPanel(double var1, double var3, double var5, double var7, CallbackInfoReturnable<Boolean> var9) {
      if (this.pulse$panelRows().size() > this.pulse$panelVisibleRows) {
         if (!(var1 < this.pulse$panelRowsX) && !(var1 >= this.pulse$panelRowsX + this.pulse$panelRowsW)) {
            int var10 = this.pulse$panelRowsY - 14;
            int var11 = this.pulse$panelRowsY + this.pulse$panelVisibleRows * 18 + 4;
            if (!(var3 < var10) && !(var3 >= var11)) {
               int var12 = this.pulse$panelRows().size() - this.pulse$panelVisibleRows;
               this.pulse$panelScroll = Math.max(0, Math.min(this.pulse$panelScroll - (int)Math.signum(var7), var12));
               var9.setReturnValue(true);
            }
         }
      }
   }

   @Inject(
      method = {"removed"},
      at = {@At("TAIL")}
   )
   private void pulse$resetCursorOnRemoved(CallbackInfo var1) {
      rX.m();
      rX.r();
   }

   @Inject(
      method = {"onClose"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$blockCloseWhileSorting(CallbackInfo var1) {
      if (ip.k.i()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"onClose"},
      at = {@At("HEAD")}
   )
   private void pulse$saveCursorBeforeAuctionClose(CallbackInfo var1) {
      if (iz.b(this)) {
         rX.p();
      }
   }

   @Inject(
      method = {"onClose"},
      at = {@At("TAIL")}
   )
   private void pulse$returnAfterAuction(CallbackInfo var1) {
      if (iz.b(this)) {
         iz.a var2 = iz.d();
         if (var2 != iz.a.a) {
            Minecraft var3 = Minecraft.getInstance();
            if (var3.player != null) {
               if (var2 == iz.a.b) {
                  var3.gui.setScreen(new InventoryScreen(var3.player));
               } else {
                  var3.gui.setScreen(new cL(new InventoryScreen(var3.player)));
               }

               rX.q();
            }
         }
      }
   }

   @Inject(
      method = {"extractTooltip"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$shulkerPreviewTooltip(GuiGraphicsExtractor var1, int var2, int var3, CallbackInfo var4) {
      lI var5 = kC.aB;
      if (var5 != null && this.hoveredSlot != null && this.hoveredSlot.hasItem()) {
         if (var5.d(this.hoveredSlot.getItem())) {
            var5.a(var1, this.hoveredSlot.getItem(), var2, var3);
            var4.cancel();
         }
      }
   }

   @Unique
   private void pulse$handleItemScroller() {
      ly var1 = kC.ak;
      if (var1 != null && var1.l()) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player != null && var2.gui.screen() != null) {
            if (this.hoveredSlot != null && this.hoveredSlot.hasItem() && this.hoveredSlot.getItem().getItem() != Items.AIR) {
               long var3 = var2.getWindow().handle();
               boolean var5 = aU.k(0);
               boolean var6 = aU.j(225);
               if (var5 && var6) {
                  long var7 = var1.c.c().longValue();
                  if (this.pulse$getScrollTime().a(var7)) {
                     AbstractContainerScreen var9 = (AbstractContainerScreen)this;
                     var2.gameMode.handleContainerInput(var9.getMenu().containerId, this.hoveredSlot.index, 0, ContainerInput.QUICK_MOVE, var2.player);
                     this.pulse$getScrollTime().b();
                  }
               }
            }
         }
      }
   }

   @Unique
   private boolean pulse$hasAnarchyModeSelected() {
      AbstractContainerScreen var1 = (AbstractContainerScreen)this;

      for (Slot var3 : var1.getMenu().slots) {
         if (var3 != null && var3.hasItem()) {
            ItemStack var4 = var3.getItem();
            if ((var4.getItem() == Items.TNT || var4.getItem() == Items.RESPAWN_ANCHOR) && var4.hasFoil()) {
               return true;
            }
         }
      }

      return false;
   }

   @Unique
   private void pulse$renderAnarchyFinderButton(GuiGraphicsExtractor var1, int var2, int var3) {
      Minecraft var4 = Minecraft.getInstance();
      boolean var5 = !this.pulse$hasAnarchyModeSelected();
      boolean var6 = var2 >= this.pulse$anarchyBtnX
         && var2 < this.pulse$anarchyBtnX + 10
         && var3 >= this.pulse$anarchyBtnY
         && var3 < this.pulse$anarchyBtnY + 10;
      Identifier var7;
      if (var5) {
         var7 = PULSE$ANARCHY_BTN_LOCKED;
      } else {
         var7 = var6 ? PULSE$ANARCHY_BTN_HOVER : PULSE$ANARCHY_BTN;
      }

      var1.blit(RenderPipelines.GUI_TEXTURED, var7, this.pulse$anarchyBtnX, this.pulse$anarchyBtnY, 0.0F, 0.0F, 10, 10, 10, 10);
      if (var6 && var4.gui.screen() != null) {
         if (var5) {
            var1.setTooltipForNextFrame(var4.font, Component.literal(kh.a("Сначала выберите режим (1.16.5 или 1.21.8)")), var2, var3);
         } else {
            var1.setTooltipForNextFrame(var4.font, Component.literal(kh.a("Зайти на анархию с самым маленьким онлайном")), var2, var3);
         }
      }
   }
}
