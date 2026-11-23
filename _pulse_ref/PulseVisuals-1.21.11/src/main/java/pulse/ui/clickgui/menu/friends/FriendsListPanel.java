package pulse.ui.clickgui.menu.friends;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.InputFieldElement;
import pulse.ui.clickgui.common.ScrollElement;
import pulse.ui.clickgui.common.SearchElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class FriendsListPanel {
   private static final float a = 19.5F;
   private static final float b = 98.5F;
   private static final float c = 5.0F;
   private static final float d = 19.5F;
   private static final float e = 6.5F;
   private static final float f = 5.0F;
   private static final float g = 9.5F;
   private static final float h = 6.5F;
   private static final float i = 6.5F;
   private static final float j = 6.5F;
   private static final float k = 1.0F;
   private static final float l = 9.5F;
   private static final float m = 2.0F;
   private static final int n = 2;
   private static final Color o = ClickGuiColors.I;
   private static final Color p = ClickGuiColors.K;
   private static final Color q = ClickGuiColors.O;
   private final List<FriendEntry> r = new ArrayList<>();
   private final List<FriendItemElement> s = new ArrayList<>();
   private final SearchElement t;
   private final InputFieldElement u;
   private final ScrollElement v;
   private final BottomFadeElement w;
   private final Animation x = new Animation();
   private boolean y = false;
   private String z = "";
   private List<FriendItemElement> A = new ArrayList<>();
   private Consumer<FriendEntry> B;
   private float C;
   private float D;
   private float E;
   private float F;
   private float G;
   private float H;
   private float I;

   public FriendsListPanel() {
      this.t = new SearchElement();
      this.t.a(this::a);
      this.u = new InputFieldElement(InputFieldElement.InputType.d, "Добавить...");
      this.u.a(16);
      this.u.a(9.5F);
      this.u.a(ClickGuiColors.S, ClickGuiColors.T);
      this.v = new ScrollElement(2.0F, 20.0F);
      this.v.b(10.0F);
      this.v.a(ClickGuiColors.b);
      this.v.b(ClickGuiColors.d);
      this.w = new BottomFadeElement(25, 5.0F, 9.0F);
   }

   @Compile
   public void a(FriendEntry var1) {
      this.r.add(var1);
      FriendItemElement item = new FriendItemElement(var1);
      item.a(new FriendsListPanel$$Lambda$10(this));
      this.s.add(item);
      this.e();
      pulse.config.cloud.CloudConfigManager.a().h();
   }

   @Compile
   public void b(FriendEntry var1) {
      int index = this.r.indexOf(var1);
      if (index < 0) {
         return;
      }
      this.r.remove(index);
      this.s.remove(index);
      this.e();
      float viewportHeight = this.H - 6.5F - 6.5F;
      float contentHeight = this.f();
      if (contentHeight <= viewportHeight) {
         this.v.e();
      } else {
         this.v.b(contentHeight, viewportHeight);
      }
      if (this.B != null) {
         this.B.accept(var1);
      }
      pulse.config.cloud.CloudConfigManager.a().h();
   }

   public List<FriendEntry> a() {
      return this.r;
   }

   @Compile
   public void b() {
      this.r.clear();
      this.s.clear();
      this.A.clear();
      this.v.e();
   }

   public void a(Consumer<FriendEntry> var1) {
      this.B = var1;
   }

   private void a(String var1) {
      this.z = var1.toLowerCase().trim();
      this.e();
      this.v.e();
   }

   private void e() {
      if (this.z.isEmpty()) {
         this.A = new ArrayList<>(this.s);
      } else {
         this.A = this.s.stream().filter(var1 -> var1.a().a().toLowerCase().contains(this.z)).collect(Collectors.toList());
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      this.C = var3;
      this.D = var4;
      this.E = var5;
      this.F = var6;
      this.v.a();
      this.x.a();
      float var11 = var5 - 98.5F - 5.0F - 19.5F - 5.0F;
      this.t.a(var1, var2, var3, var4, 98.5F, 19.5F, var7, var8);
      float var12 = var3 + 98.5F + 5.0F;
      this.u.a(var1, var2, var12, var4, var11, 19.5F, var7, var8, var9);
      float var13 = var12 + var11 + 5.0F;
      this.a(var1, var2, var13, var4, var7, var8, var9);
      float var10 = var4 + 24.5F;
      float var15 = var6 - (var10 - var4);
      this.G = var10;
      this.H = var15;
      this.I = var5;
      this.b(var1, var2, var3, var10, var5, var15, var7, var8, var9);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, float var7) {
      Color var8 = ClickGuiColors.b(ClickGuiColors.m, var7);
      Color var9 = ClickGuiColors.b(ClickGuiColors.n, var7);
      var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, var6 + 1.0F, 9.5F, var8, var8, var9, var9, var1);
      int var10 = (int)(255.0F * var7);
      Color var11 = ClickGuiColors.a(ClickGuiColors.e, var10);
      Color var12 = ClickGuiColors.a(ClickGuiColors.f, var10);
      var2.a(var3, var4, var5, var6, 9.5F, var11, var11, var12, var12, var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.b[24];
      FontRenderer var8 = Fonts.a[15];
      String var9 = this.r.isEmpty() ? "У тебя пока-что нету друзей :(" : "Ничего не найдено";
      String var10 = this.r.isEmpty() ? "Введи никнейм друга в поле “Добавить” и нажми на плюсик" : "Попробуй изменить запрос";
      float var11 = var7.a(var9);
      float var12 = var8.a(var10);
      float var13 = var3 + (var5 - var11) / 2.0F;
      float var14 = var4 + var6 / 2.0F - 20.0F;
      float var15 = var3 + (var5 - var12) / 2.0F;
      float var16 = var14 + 15.0F;
      var7.a(var9, var13, var14, ClickGuiColors.a, var1);
      var8.a(var10, var15, var16, ClickGuiColors.b, var1);
   }

   private void b(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      if (this.A.isEmpty()) {
         this.a(var1, var2, var3, var4, var5, var6);
      } else {
         float var10 = var3 + 1.0F;
         float var11 = var4 + 6.5F;
         float var12 = var5 - 2.0F;
         float var13 = var6 - 6.5F - 6.5F;
         float var14 = this.f();
         boolean var15 = var14 > var13;
         if (!var15) {
            this.v.e();
         }

         byte var16 = 8;
         var2.a().a(var3, var4 + var16 / 2.0F, var5, var6 - var16, var1);
         float var17 = (var12 - 9.5F) / 2.0F;
         float var18 = var11 - this.v.b();
         int var19 = 0;

         for (FriendItemElement var21 : this.A) {
            int var22 = var19 % 2;
            int var23 = var19 / 2;
            float var24 = var10 + var22 * (var17 + 9.5F);
            float var25 = var18 + var23 * 43.5F;
            if (var25 + 37.0F >= var11 && var25 <= var11 + var13) {
               var21.a(var1, var2, var24, var25, var17, var7, var8, var9);
            }

            var19++;
         }

         var2.a().a(var1);
         if (var15) {
            float var26 = var3 + var5 + 18.0F;
            this.v.a(var1, var2, var26, var11, var13, var14, var13, var7, var8, false);
         }

         this.w.a(var1, var2, var3, var4 + 1.5F, var5, var6, var9);
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7) {
      int var8 = (int)(255.0F * var7);
      boolean var9 = MouseUtil.a(var3, var4, 19.5F, 19.5F, (double)var5, (double)var6);
      if (var9 != this.y) {
         this.x.a(var9 ? 1.0 : 0.0, 0.15000000000024158, Easings.h);
         this.y = var9;
      }

      float var10 = (float)this.x.j();
      Color var11 = ClickGuiColors.b(ClickGuiColors.q, var7);
      Color var12 = ClickGuiColors.b(ClickGuiColors.n, var7);
      var2.a(var3 - 0.5F, var4 - 0.5F, 20.5F, 20.5F, 6.5F, var11, var11, var12, var12, var1);
      Color var13 = ColorUtils.a(ClickGuiColors.f, o, var10);
      Color var14 = ColorUtils.a(ClickGuiColors.e, p, var10);
      var13 = ClickGuiColors.a(var13, var8);
      var14 = ClickGuiColors.a(var14, var8);
      var2.a(var3, var4, 19.5F, 19.5F, 6.5F, var13, var13, var14, var14, var1);
      Color var15 = ColorUtils.a(ClickGuiColors.b, q, var10);
      var15 = ClickGuiColors.a(var15, var8);
      float var16 = 5.0F;
      float var17 = 1.5F;
      float var18 = var3 + (19.5F - var16) / 2.0F;
      float var19 = var4 + (19.5F - var16) / 2.0F;
      var2.a(var18, var19 + var16 / 2.0F - var17 / 2.0F, var16, var17, var15, var1);
      var2.a(var18 + var16 / 2.0F - var17 / 2.0F, var19, var17, var16, var15, var1);
      if (var9) {
         MouseUtil.g();
      }
   }

   private float f() {
      if (this.A.isEmpty()) {
         return 0.0F;
      } else {
         int var1 = (int)Math.ceil(this.A.size() / 2.0);
         return var1 * 43.5F - 6.5F;
      }
   }

   public boolean a(float var1, float var2, float var3, float var4, int var5, int var6) {
      if (this.t.a(var5, var6)) {
         this.u.c(false);
         return true;
      } else {
         float var7 = var3 - 98.5F - 5.0F - 19.5F - 5.0F;
         float var8 = var1 + 98.5F + 5.0F;
         if (this.u.a(var5, var6)) {
            this.t.b(false);
            return true;
         } else {
            float var9 = var8 + var7 + 5.0F;
            if (MouseUtil.a(var9, var2, 19.5F, 19.5F, (double)var5, (double)var6)) {
               this.g();
               return true;
            } else {
               float var10 = var2 + 19.5F + 5.0F;
               float var11 = var4 - 19.5F - 5.0F;
               float var12 = var10 + 6.5F;
               float var13 = var11 - 6.5F - 6.5F;
               float var14 = var3 - 2.0F;
               float var15 = this.f();
               if (var15 > var13) {
                  float var16 = var1 + var3 + 18.0F;
                  if (this.v.a(var16, var12, var13, var15, var13, var5, var6)) {
                     return true;
                  }
               }

               float var26 = var1 + 1.0F;
               float var17 = (var14 - 9.5F) / 2.0F;
               if (MouseUtil.a(var26, var12, var14, var13, (double)var5, (double)var6)) {
                  float var18 = var12 - this.v.b();
                  int var19 = 0;

                  for (FriendItemElement var21 : this.A) {
                     int var22 = var19 % 2;
                     int var23 = var19 / 2;
                     float var24 = var26 + var22 * (var17 + 9.5F);
                     float var25 = var18 + var23 * 43.5F;
                     if (var21.a(var24, var25, var17, var5, var6)) {
                        return true;
                     }

                     var19++;
                  }
               }

               return false;
            }
         }
      }
   }

   @Compile
   private void g() {
      String name = this.u.a().trim();
      if (name.isEmpty() || name.length() < 3 || name.length() > 16) {
         return;
      }
      if (this.r.stream().anyMatch(new FriendsListPanel$$Lambda$11(name))) {
         return;
      }
      this.a(new FriendEntry(name));
      this.u.b("");
   }

   public void a(int var1, int var2) {
      this.v.d();
   }

   public void a(int var1, int var2, double var3, double var5) {
      if (this.v.c()) {
         float var7 = this.H - 6.5F - 6.5F;
         float var8 = this.f();
         this.v.a(var2, var8, var7);
      }
   }

   public void a(float var1, int var2, int var3) {
      float var4 = this.D + 19.5F + 5.0F;
      float var5 = this.F - 19.5F - 5.0F;
      if (MouseUtil.a(this.C, var4, this.E, var5, (double)var2, (double)var3)) {
         float var6 = var5 - 6.5F - 6.5F;
         float var7 = this.f();
         this.v.a(var1, var7, var6);
      }
   }

   public boolean a(int var1, int var2, int var3) {
      if (this.t.c()) {
         return this.t.a(var1, var2, var3);
      } else {
         return this.u.d() ? this.u.a(var1, var2, var3) : false;
      }
   }

   public boolean a(char var1, int var2) {
      if (this.t.c()) {
         return this.t.a(var1, var2);
      } else {
         return this.u.d() ? this.u.a(var1, var2) : false;
      }
   }

   public boolean c() {
      return this.t.c() || this.u.d();
   }

   public boolean d() {
      return this.r.isEmpty();
   }

   public static boolean a(String var0, FriendEntry var1) {
      return var1.a().equalsIgnoreCase(var0);
   }

   static {
      NativeMethodLookup.lookup(FriendsListPanel.class, 16);
   }
}
