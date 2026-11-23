package pulse.ui.clickgui.menu.friends;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Util;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.ScrollElement;
import pulse.ui.clickgui.common.SearchElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.services.tracker.v2.CloudFriendsCache;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class CloudFriendsListPanel {
   private static final float a = 19.5F;
   private static final float b = 5.0F;
   private static final float c = 19.5F;
   private static final float d = 6.5F;
   private static final float e = 5.0F;
   private static final float f = 5.0F;
   private static final float g = 6.5F;
   private static final float h = 6.5F;
   private static final float i = 1.0F;
   private static final float j = 2.0F;
   private static final Color k = ClickGuiColors.I;
   private static final Color l = ClickGuiColors.K;
   private static final Color m = ClickGuiColors.O;
   private final List<CloudFriendEntry> n = new ArrayList<>();
   private final List<CloudFriendItemElement> o = new ArrayList<>();
   private long p = -1L;
   private final SearchElement q;
   private final ScrollElement r;
   private final BottomFadeElement s;
   private final Animation t = new Animation();
   private boolean u = false;
   private String v = "";
   private List<CloudFriendItemElement> w = new ArrayList<>();
   private BiConsumer<CloudFriendEntry, CloudFriendItemElement.ProfileOpenContext> x;
   private float y;
   private float z;
   private float A;
   private float B;
   private float C;

   public CloudFriendsListPanel() {
      this.q = new SearchElement();
      this.q.a(this::a);
      this.r = new ScrollElement(2.0F, 20.0F);
      this.r.b(10.0F);
      this.r.a(ClickGuiColors.b);
      this.r.b(ClickGuiColors.d);
      this.s = new BottomFadeElement(25, 5.0F, 9.0F);
   }

   public void a(BiConsumer<CloudFriendEntry, CloudFriendItemElement.ProfileOpenContext> var1) {
      this.x = var1;

      for (CloudFriendItemElement var3 : this.o) {
         var3.a(var1);
      }
   }

   @Compile
   public void a(CloudFriendEntry var1) {
      this.n.add(var1);
      CloudFriendItemElement item = new CloudFriendItemElement(var1, true, CloudFriendItemElement.PillMode.a, true);
      item.a(this.x);
      this.o.add(item);
      this.e();
   }

   @Compile
   public void b(CloudFriendEntry var1) {
      int index = this.n.indexOf(var1);
      if (index >= 0) {
         this.n.remove(index);
         this.o.remove(index);
         this.e();
      }
   }

   public List<CloudFriendEntry> a() {
      return this.n;
   }

   private void d() {
      CloudFriendsCache var1 = CloudFriendsCache.a();
      long var2 = var1.b();
      if (var2 != this.p) {
         this.p = var2;
         this.n.clear();
         this.o.clear();

         for (CloudFriendEntry var5 : var1.c()) {
            this.n.add(var5);
            CloudFriendItemElement var6 = new CloudFriendItemElement(var5, true, CloudFriendItemElement.PillMode.a, true);
            var6.a(this.x);
            this.o.add(var6);
         }

         this.e();
      }
   }

   private void a(String var1) {
      this.v = var1.toLowerCase().trim();
      this.e();
      this.r.e();
   }

   private void e() {
      if (this.v.isEmpty()) {
         this.w = new ArrayList<>(this.o);
      } else {
         this.w = this.o.stream().filter(var1 -> {
            CloudFriendEntry var2 = var1.a();
            String var3 = var2.k();
            String var4 = var2.l();
            return var3 != null && var3.toLowerCase().contains(this.v) || var4 != null && var4.toLowerCase().contains(this.v);
         }).collect(Collectors.toList());
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      this.d();
      this.y = var3;
      this.z = var4;
      this.A = var5;
      this.B = var6;
      this.r.a();
      this.t.a();
      float var11 = var5 - 19.5F - 5.0F;
      this.q.a(var1, var2, var3, var4, var11, 19.5F, var7, var8);
      float var12 = var3 + var11 + 5.0F;
      this.a(var1, var2, var12, var4, var7, var8, var9);
      float var10 = var4 + 24.5F;
      float var14 = var6 - (var10 - var4);
      this.C = var14;
      this.b(var1, var2, var3, var10, var5, var14, var7, var8, var9);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.b[24];
      FontRenderer var8 = Fonts.a[15];
      String var9 = this.n.isEmpty() ? "У тебя пока-что нету облачных друзей" : "Ничего не найдено";
      String var10 = this.n.isEmpty() ? "Добавляй друзей через сайт pulsevisuals.pro" : "Попробуй изменить запрос";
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
      if (this.w.isEmpty()) {
         this.a(var1, var2, var3, var4, var5, var6);
      } else {
         float var10 = var3 + 1.0F;
         float var11 = var4 + 6.5F;
         float var12 = var5 - 2.0F;
         float var13 = var6 - 6.5F - 6.5F;
         float var14 = this.f();
         boolean var15 = var14 > var13;
         if (!var15) {
            this.r.e();
         }

         byte var16 = 8;
         var2.a().a(var3, var4 + var16 / 2.0F, var5, var6 - var16, var1);
         float var17 = var11 - this.r.b();

         for (int var18 = 0; var18 < this.w.size(); var18++) {
            CloudFriendItemElement var19 = this.w.get(var18);
            float var20 = var17 + var18 * 36.0F;
            if (var20 + 31.0F >= var11 && var20 <= var11 + var13) {
               var19.a(var1, var2, var10, var20, var12, var7, var8, var9);
            }
         }

         var2.a().a(var1);
         if (var15) {
            float var21 = var3 + var5 + 18.0F;
            this.r.a(var1, var2, var21, var11, var13, var14, var13, var7, var8, false);
         }

         this.s.a(var1, var2, var3, var4 + 1.5F, var5, var6, var9);
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7) {
      int var8 = (int)(255.0F * var7);
      boolean var9 = MouseUtil.a(var3, var4, 19.5F, 19.5F, (double)var5, (double)var6);
      if (var9 != this.u) {
         this.t.a(var9 ? 1.0 : 0.0, 0.15000003195630254, Easings.h);
         this.u = var9;
      }

      float var10 = (float)this.t.j();
      Color var11 = ClickGuiColors.b(ClickGuiColors.q, var7);
      Color var12 = ClickGuiColors.b(ClickGuiColors.n, var7);
      var2.a(var3 - 0.5F, var4 - 0.5F, 20.5F, 20.5F, 6.5F, var11, var11, var12, var12, var1);
      Color var13 = ColorUtils.a(ClickGuiColors.f, k, var10);
      Color var14 = ColorUtils.a(ClickGuiColors.e, l, var10);
      var13 = ClickGuiColors.a(var13, var8);
      var14 = ClickGuiColors.a(var14, var8);
      var2.a(var3, var4, 19.5F, 19.5F, 6.5F, var13, var13, var14, var14, var1);
      Color var15 = ColorUtils.a(ClickGuiColors.b, m, var10);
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
      return this.w.isEmpty() ? 0.0F : this.w.size() * 36.0F - 5.0F;
   }

   public boolean a(float var1, float var2, float var3, float var4, int var5, int var6, int var7) {
      if (var7 == 0 && this.q.a(var5, var6)) {
         return true;
      } else {
         float var8 = var3 - 19.5F - 5.0F;
         float var9 = var1 + var8 + 5.0F;
         if (var7 == 0 && MouseUtil.a(var9, var2, 19.5F, 19.5F, (double)var5, (double)var6)) {
            try {
               Util.getOperatingSystem().open(new URI("https://pulsevisuals.pro/dashboard/add-friend"));
            } catch (Exception var19) {
            }

            return true;
         } else {
            float var10 = var2 + 19.5F + 5.0F;
            float var11 = var4 - 19.5F - 5.0F;
            float var12 = var10 + 6.5F;
            float var13 = var11 - 6.5F - 6.5F;
            float var14 = var3 - 2.0F;
            float var15 = this.f();
            if (var7 == 0 && var15 > var13) {
               float var16 = var1 + var3 + 18.0F;
               if (this.r.a(var16, var12, var13, var15, var13, var5, var6)) {
                  return true;
               }
            }

            float var20 = var1 + 1.0F;
            if (MouseUtil.a(var20, var12, var14, var13, (double)var5, (double)var6)) {
               for (CloudFriendItemElement var18 : this.w) {
                  if (var18.a(var5, var6, var7)) {
                     return true;
                  }
               }
            }

            return false;
         }
      }
   }

   public void a(int var1, int var2) {
      this.r.d();
   }

   public void a(int var1, int var2, double var3, double var5) {
      if (this.r.c()) {
         float var7 = this.C - 6.5F - 6.5F;
         float var8 = this.f();
         this.r.a(var2, var8, var7);
      }
   }

   public void a(float var1, int var2, int var3) {
      float var4 = this.z + 19.5F + 5.0F;
      float var5 = this.B - 19.5F - 5.0F;
      if (MouseUtil.a(this.y, var4, this.A, var5, (double)var2, (double)var3)) {
         float var6 = var5 - 6.5F - 6.5F;
         float var7 = this.f();
         this.r.a(var1, var7, var6);
      }
   }

   public boolean a(int var1, int var2, int var3) {
      return this.q.c() ? this.q.a(var1, var2, var3) : false;
   }

   public boolean a(char var1, int var2) {
      return this.q.c() ? this.q.a(var1, var2) : false;
   }

   public boolean b() {
      return this.q.c();
   }

   public void c() {
      this.q.b(false);
   }

   static {
      NativeMethodLookup.lookup(CloudFriendsListPanel.class, 15);
   }
}
