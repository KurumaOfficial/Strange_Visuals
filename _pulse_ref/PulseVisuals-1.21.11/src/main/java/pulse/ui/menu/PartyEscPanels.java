package pulse.ui.menu;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;
import pulse.Pulse;
import pulse.ui.clickgui.menu.markers.MarkerSettings;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.services.tracker.v2.GroupManagerClient;
import pulse.services.tracker.v2.GroupMemberDto;
import pulse.services.tracker.v2.PartyHealthTracker;
import pulse.services.tracker.v2.PartyInventoryTracker;

@Environment(EnvType.CLIENT)
final class PartyEscPanels {
   private static final Color a = new Color(17, 17, 22, 205);
   private static final Color b = new Color(38, 38, 49);
   private static final Color c = new Color(25, 25, 33);
   private static final Color d = new Color(255, 255, 255);
   private static final Color e = new Color(0, 0, 0, 180);
   private static final Color f = new Color(150, 150, 160);
   private static final Identifier g = Identifier.ofVanilla("textures/gui/sprites/hud/heart/container.png");
   private static final Identifier h = Identifier.ofVanilla("textures/gui/sprites/hud/heart/full.png");
   private static final Identifier i = Identifier.ofVanilla("textures/gui/sprites/hud/heart/half.png");
   private static final Identifier j = Identifier.ofVanilla("textures/gui/sprites/hud/heart/absorbing_full.png");
   private static final Identifier k = Identifier.ofVanilla("textures/gui/sprites/hud/heart/absorbing_half.png");
   private static final float l = 8.0F;
   private static final float m = 8.0F;
   private static final float n = 16.0F;
   private static final float o = 2.0F;
   private static final float p = 2.0F;
   private static final float q = 9.0F;
   private static final float r = 8.0F;
   private static final float s = 4.0F;
   private static final float t = 16.0F;
   private static final float u = 12.0F;
   private static final float v = 5.0F;
   private static final int w = 9;
   private static final List<Object[]> x = new ArrayList<>();

   private PartyEscPanels() {
   }

   static void a(Render var0, MatrixStack var1, float var2, float var3) {
      x.clear();
      List var4 = a();
      if (!var4.isEmpty()) {
         float var5 = b();
         float var6 = c();
         int var7 = (var4.size() + 1) / 2;
         int var8 = var4.size() / 2;
         float var9 = var7 * var6 + Math.max(0, var7 - 1) * 12.0F;
         float var10 = var8 * var6 + Math.max(0, var8 - 1) * 12.0F;
         float var11 = var3 / 2.0F - var9 / 2.0F;
         float var12 = var3 / 2.0F - var10 / 2.0F;
         int var13 = 0;
         int var14 = 0;

         for (int var15 = 0; var15 < var4.size(); var15++) {
            PartyEscPanels.Member var16 = (PartyEscPanels.Member)var4.get(var15);
            boolean var17 = var15 % 2 == 0;
            float var18 = var17 ? 16.0F : var2 - 16.0F - var5;
            float var19 = var17 ? var11 + var13++ * (var6 + 12.0F) : var12 + var14++ * (var6 + 12.0F);
            a(var0, var1, var16, var18, var19, var5, var6);
         }
      }
   }

   private static List<PartyEscPanels.Member> a() {
      GroupManagerClient var0 = GroupManagerClient.a();
      if (!var0.c()) {
         return List.of();
      } else {
         int var1 = Pulse.n() != null ? Pulse.n().f() : -1;
         PartyHealthTracker var2 = PartyHealthTracker.a();
         PartyInventoryTracker var3 = PartyInventoryTracker.a();
         ArrayList var4 = new ArrayList();

         for (GroupMemberDto var6 : var0.d()) {
            if (var6.a() != var1) {
               String var7 = var6.c() != null ? var6.c() : (var6.b() != null ? var6.b() : "?");
               float var8 = -1.0F;
               float var9 = 20.0F;
               float var10 = 0.0F;
               if (MarkerSettings.j()) {
                  PartyHealthTracker.Health var11 = var2.a(var6.a(), var6.c());
                  if (var11 != null) {
                     var8 = var11.hp();
                     var9 = var11.maxHp();
                     var10 = var11.absorption();
                  }
               }

               PartyInventoryTracker.Snapshot var13 = null;
               if (MarkerSettings.k()) {
                  var3.b(var6.a());
                  var13 = var3.a(var6.a());
               }

               int var12 = var6.i() != null ? var6.i() : 7558143;
               var4.add(new PartyEscPanels.Member(var7, var8, var9, var10, var12, a(var13), b(var13), c(var13), d(var13)));
            }
         }

         return var4;
      }
   }

   private static ItemStack a(PartyInventoryTracker.Snapshot var0, int var1) {
      if (var0 != null && !var0.b && var0.a != null) {
         ItemStack var2 = var0.a.get(var1);
         return var2 != null ? var2 : ItemStack.EMPTY;
      } else {
         return ItemStack.EMPTY;
      }
   }

   private static ItemStack[] a(PartyInventoryTracker.Snapshot var0) {
      return new ItemStack[]{a(var0, 39), a(var0, 38), a(var0, 37), a(var0, 36)};
   }

   private static ItemStack b(PartyInventoryTracker.Snapshot var0) {
      return a(var0, 40);
   }

   private static ItemStack[] c(PartyInventoryTracker.Snapshot var0) {
      ItemStack[] var1 = new ItemStack[27];

      for (int var2 = 0; var2 < 27; var2++) {
         var1[var2] = a(var0, 9 + var2);
      }

      return var1;
   }

   private static ItemStack[] d(PartyInventoryTracker.Snapshot var0) {
      ItemStack[] var1 = new ItemStack[9];

      for (int var2 = 0; var2 < 9; var2++) {
         var1[var2] = a(var0, var2);
      }

      return var1;
   }

   private static float b() {
      return 176.0F;
   }

   private static float c() {
      FontRenderer var0 = Fonts.b[16];
      float var1 = var0.b("Ag") / 2.0F;
      return 8.0F + var1 + 3.0F + 9.0F + 5.0F + 16.0F + 5.0F + 48.0F + 4.0F + 5.0F + 16.0F + 8.0F;
   }

   private static void a(Render var0, MatrixStack var1, PartyEscPanels.Member var2, float var3, float var4, float var5, float var6) {
      var0.a(var3, var4, var5, var6, 8.0F, a, var1);
      var0.b(var3, var4, var5, var6, 8.0F, 0.5F, b, var1);
      boolean var7 = var2.hp() <= 0.0F;
      float var8 = var3 + 8.0F;
      float var9 = var4 + 8.0F;
      FontRenderer var10 = Fonts.b[16];
      float var11 = var10.b("Ag") / 2.0F;
      Color var12 = new Color(var2.colorRgb() >> 16 & 0xFF, var2.colorRgb() >> 8 & 0xFF, var2.colorRgb() & 0xFF);
      var0.a(var8, var9 + var11 / 2.0F - 2.0F, 4.0F, 4.0F, 2.0F, var12, var1);
      var10.a(var2.nick(), var8 + 4.0F + 5.0F, var9, var7 ? f : d, var1);
      var9 += var11 + 3.0F;
      a(var0, var1, var2, var8, var9);
      var9 += 14.0F;

      for (int var13 = 0; var13 < 4; var13++) {
         float var14 = var8 + var13 * 18.0F;
         a(var0, var1, var2.armor()[var13], var14, var9);
      }

      a(var0, var1, var2.offhand(), var8 + 144.0F, var9);
      var9 += 21.0F;

      for (int var21 = 0; var21 < 3; var21++) {
         for (int var23 = 0; var23 < 9; var23++) {
            float var15 = var8 + var23 * 18.0F;
            float var16 = var9 + var21 * 18.0F;
            a(var0, var1, var2.main()[var21 * 9 + var23], var15, var16);
         }
      }

      var9 += 57.0F;

      for (int var22 = 0; var22 < 9; var22++) {
         a(var0, var1, var2.hotbar()[var22], var8 + var22 * 18.0F, var9);
      }
   }

   private static void a(Render var0, MatrixStack var1, PartyEscPanels.Member var2, float var3, float var4) {
      int var5 = (int)Math.ceil(var2.maxHp() / 2.0F);
      int var6 = (int)Math.floor(var2.hp() / 2.0F);
      boolean var7 = var2.hp() - var6 * 2.0F >= 1.0F;

      for (int var8 = 0; var8 < var5; var8++) {
         float var9 = var3 + var8 * 8.0F;
         a(var0, g, var9, var4, var1);
         if (var8 < var6) {
            a(var0, h, var9, var4, var1);
         } else if (var8 == var6 && var7) {
            a(var0, i, var9, var4, var1);
         }
      }

      int var14 = (int)Math.floor(var2.absorption() / 2.0F);
      boolean var15 = var2.absorption() - var14 * 2.0F >= 1.0F;
      int var10 = var14 + (var15 ? 1 : 0);

      for (int var11 = 0; var11 < var10; var11++) {
         float var12 = var3 + (var5 + var11) * 8.0F;
         boolean var13 = var15 && var11 == var10 - 1;
         a(var0, var13 ? k : j, var12, var4, var1);
      }
   }

   private static void a(Render var0, Identifier var1, float var2, float var3, MatrixStack var4) {
      var0.a(var1, var2, var3, 9.0F, 9.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, d, var4);
   }

   private static void a(Render var0, MatrixStack var1, ItemStack var2, float var3, float var4) {
      var0.a(var3, var4, 16.0F, 16.0F, 2.0F, c, var1);
      if (var2 != null && !var2.isEmpty()) {
         x.add(new Object[]{var2, var3, var4});
      }
   }

   static void a(DrawContext var0, float var1) {
      if (var0 == null) {
         x.clear();
      } else {
         for (Object[] var3 : x) {
            a(var0, (ItemStack)var3[0], (Float)var3[1], (Float)var3[2], var1);
         }

         x.clear();
      }
   }

   private static void a(DrawContext var0, ItemStack var1, float var2, float var3, float var4) {
      if (!(var4 < 0.01F) && var1 != null && !var1.isEmpty()) {
         MinecraftClient var5 = MinecraftClient.getInstance();
         float var6 = var5.getWindow().getScaleFactor();
         if (var6 <= 0.0F) {
            var6 = 1.0F;
         }

         float var7 = 2.0F / var6;
         Matrix3x2fStack var8 = var0.getMatrices();
         var8.pushMatrix();
         var8.translate(var2 * var7, var3 * var7);
         if (Math.abs(var7 - 1.0F) > 1.0E-4F) {
            var8.scale(var7, var7);
         }

         var0.drawItem(var1, 0, 0);
         var0.drawStackOverlay(var5.textRenderer, var1, 0, 0);
         var8.popMatrix();
      }
   }

   @Environment(EnvType.CLIENT)
   private record Member(
      String nick, float hp, float maxHp, float absorption, int colorRgb, ItemStack[] armor, ItemStack offhand, ItemStack[] main, ItemStack[] hotbar
   ) {
   }
}
