package pulse.ui.clickgui.menu.markers;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.ScrollElement;
import pulse.ui.clickgui.common.SearchElement;
import pulse.core.handler.HandlerRegistry;
import pulse.core.handler.impl.autoevent.AutoEventHandler;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class MarkerListPanel {
   public static final float a = 115.5F;
   private static final float b = 115.5F;
   private static final float c = 134.5F;
   private static final float d = 7.5F;
   private static final float e = 5.0F;
   private static final float f = 10.0F;
   private static final float g = 4.0F;
   private static final float h = 19.5F;
   private static final float i = 5.0F;
   private static final float j = 19.5F;
   private static final float k = 6.5F;
   private static final float l = 5.0F;
   private static final float m = 2.0F;
   private static final Color n = ClickGuiColors.I;
   private static final Color o = ClickGuiColors.K;
   private static final Color p = ClickGuiColors.O;
   private final List<MarkerEntry> q = new ArrayList<>();
   private final List<MarkerItemElement> r = new ArrayList<>();
   private MarkerEntry s = null;
   private final SearchElement t;
   private final ScrollElement u;
   private final BottomFadeElement v;
   private final Animation w = new Animation();
   private boolean x = false;
   private String y = "";
   private List<MarkerItemElement> z = new ArrayList<>();
   private Consumer<MarkerEntry> A;
   private Consumer<MarkerEntry> B;
   private float C;
   private float D;
   private float E;
   private float F;
   private float G;

   public MarkerListPanel() {
      float var1 = 91.0F;
      this.t = new SearchElement(var1, 19.5F);
      this.t.a(this::a);
      this.u = new ScrollElement(2.0F, 20.0F);
      this.u.b(10.0F);
      this.u.a(ClickGuiColors.b);
      this.u.b(ClickGuiColors.d);
      this.v = new BottomFadeElement(25, 5.0F, 7.0F);
   }

   @Compile
   public void a(MarkerEntry var1) {
      this.q.add(var1);
      this.r.add(new MarkerItemElement(var1));
      MarkerManager.a(var1);
      this.i();
   }

   @Compile
   public MarkerEntry b(MarkerEntry var1) {
      int index = this.q.indexOf(var1);
      if (index < 0) {
         return null;
      }
      this.q.remove(index);
      this.r.remove(index);
      MarkerManager.b(var1);
      MarkerEntry next = null;
      if (this.s == var1) {
         this.s = null;
         if (!this.q.isEmpty()) {
            next = this.q.get(index > 0 ? index - 1 : 0);
         }
      }
      this.i();
      float viewportHeight = this.G - 10.0F;
      float contentHeight = this.j();
      if (contentHeight <= viewportHeight) {
         this.u.e();
      } else {
         this.u.b(contentHeight, viewportHeight);
      }
      return next;
   }

   public List<MarkerEntry> a() {
      return this.q;
   }

   public MarkerEntry b() {
      return this.s;
   }

   public void c(MarkerEntry var1) {
      this.s = var1;

      for (MarkerItemElement var3 : this.r) {
         var3.a(var3.a() == var1);
      }
   }

   public MarkerEntry c() {
      return this.q.isEmpty() ? null : this.q.get(0);
   }

   public MarkerEntry d() {
      return this.s != null && this.q.contains(this.s) ? this.s : this.c();
   }

   public void a(Consumer<MarkerEntry> var1) {
      this.A = var1;
   }

   public void b(Consumer<MarkerEntry> var1) {
      this.B = var1;
   }

   private void a(String var1) {
      this.y = var1.toLowerCase().trim();
      this.i();
      this.u.e();
   }

   public void e() {
      List<MarkerEntry> var1 = MarkerManager.a();

      for (MarkerEntry var3 : var1) {
         boolean var4 = false;

         for (MarkerEntry var6 : this.q) {
            if (var6 == var3) {
               var4 = true;
               break;
            }
         }

         if (!var4) {
            this.q.add(var3);
            this.r.add(new MarkerItemElement(var3));
         }
      }

      this.q.removeIf(var2 -> {
         boolean var3x = var1.contains(var2);
         if (!var3x) {
            this.r.removeIf(var1xx -> var1xx.a() == var2);
            if (this.s == var2) {
               this.s = null;
            }
         }

         return !var3x;
      });
      this.i();
      if (this.s != null) {
         boolean var7 = false;

         for (MarkerItemElement var9 : this.z) {
            if (var9.a() == this.s) {
               var7 = true;
               break;
            }
         }

         if (!var7) {
            this.s = null;
            if (this.A != null) {
               this.A.accept(null);
            }
         }
      }
   }

   private void i() {
      List<MarkerItemElement> var1;
      if (this.y.isEmpty()) {
         var1 = new ArrayList<>(this.r);
      } else {
         var1 = this.r.stream().filter(var1x -> var1x.a().a().toLowerCase().contains(this.y)).collect(Collectors.toList());
      }

      MinecraftClient var2 = MinecraftClient.getInstance();
      String var3 = var2.getCurrentServerEntry() != null ? var2.getCurrentServerEntry().address.toLowerCase() : "";
      var1 = var1.stream().filter(var2x -> this.a(var2x.a(), var3)).collect(Collectors.toList());
      var1.sort((var0, var1x) -> {
         boolean var2x = var0.a().j();
         boolean var3x = var1x.a().j();
         if (var2x != var3x) {
            return var2x ? -1 : 1;
         } else {
            return Long.compare(var0.a().k(), var1x.a().k());
         }
      });
      this.z = var1;
   }

   private boolean a(MarkerEntry var1, String var2) {
      if (!var1.j()) {
         return true;
      } else {
         AutoEventHandler var3 = HandlerRegistry.c;
         if (var3 == null) {
            return true;
         } else {
            int var4 = var3.h();
            String var5 = var3.i();
            if (var2.contains("holyworld")) {
               if (var1.l() != var4) {
                  return false;
               }

               if (var1.m() != null && var5 != null && !var1.m().equals(var5)) {
                  return false;
               }
            } else if (!var2.contains("fillcube") && var1.l() != var4) {
               return false;
            }

            return true;
         }
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      this.C = var3;
      this.D = var4;
      this.E = var5;
      this.e();
      this.u.a();
      this.w.a();
      int var9 = (int)(255.0F * var8);
      FontRenderer var10 = Fonts.a[16];
      Color var12 = ClickGuiColors.a(ClickGuiColors.a, var9);
      var10.a("Список меток", var3, var4 - 6.0F, var12, var1);
      float var11 = var4 + 14.0F;
      float var13 = 91.0F;
      this.t.a(var1, var2, var3 - 1.0F, var11 - 3.0F, var13, 19.5F, var6, var7);
      float var14 = var3 + var13 + 5.0F;
      this.a(var1, var2, var14, var11 - 3.0F, var6, var7, var8);
      var11 += 24.5F;
      float var16 = var5 - (var11 - var4);
      this.F = var11;
      this.G = var16;
      this.a(var1, var2, var3, var11, 115.5F, var16, var8);
      this.a(var1, var2, var3, var11, 115.5F, var16, var6, var7, var8);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, float var7) {
      Color var8 = ClickGuiColors.b(ClickGuiColors.m, var7);
      Color var9 = ClickGuiColors.b(ClickGuiColors.n, var7);
      var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, var6 + 1.0F, 7.5F, var8, var8, var9, var9, var1);
      int var10 = (int)(255.0F * var7);
      Color var11 = ClickGuiColors.a(ClickGuiColors.e, var10);
      Color var12 = ClickGuiColors.a(ClickGuiColors.f, var10);
      var2.a(var3, var4, var5, var6, 7.5F, var11, var11, var12, var12, var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      float var10 = var3 + 5.0F;
      float var11 = var4 + 5.0F;
      float var12 = var5 - 10.0F;
      float var13 = var6 - 10.0F;
      float var14 = this.j();
      boolean var15 = var14 > var13;
      if (!var15) {
         this.u.e();
      }

      byte var16 = 8;
      var2.a().a(var3, var4 + var16 / 2.0F, var5, var6 - var16, var1);
      float var17 = var11 - this.u.b();

      for (MarkerItemElement var19 : this.z) {
         if (var17 + 27.5F >= var11 && var17 <= var11 + var13) {
            var19.a(var1, var2, var10, var17, var12, var7, var8, var9);
         }

         var17 += 32.5F;
      }

      var2.a().a(var1);
      if (var15) {
         float var20 = var3 + var5 - 2.0F + 1.0F;
         this.u.a(var1, var2, var20, var11, var13, var14, var13, var7, var8, false);
      }

      this.v.a(var1, var2, var3, var4 + 1.5F, var5, var6, var9);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7) {
      int var8 = (int)(255.0F * var7);
      boolean var9 = MouseUtil.a(var3, var4, 19.5F, 19.5F, (double)var5, (double)var6);
      if (var9 != this.x) {
         this.w.a(var9 ? 1.0 : 0.0, 0.15000000005820793, Easings.h);
         this.x = var9;
      }

      float var10 = (float)this.w.j();
      Color var11 = ClickGuiColors.b(ClickGuiColors.q, var7);
      Color var12 = ClickGuiColors.b(ClickGuiColors.n, var7);
      var2.a(var3 - 0.5F, var4 - 0.5F, 20.5F, 20.5F, 6.5F, var11, var11, var12, var12, var1);
      Color var13 = ColorUtils.a(ClickGuiColors.f, n, var10);
      Color var14 = ColorUtils.a(ClickGuiColors.e, o, var10);
      var13 = ClickGuiColors.a(var13, var8);
      var14 = ClickGuiColors.a(var14, var8);
      var2.a(var3, var4, 19.5F, 19.5F, 6.5F, var13, var13, var14, var14, var1);
      Color var15 = ColorUtils.a(ClickGuiColors.b, p, var10);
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

   private float j() {
      return this.z.isEmpty() ? 0.0F : this.z.size() * 32.5F - 5.0F;
   }

   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      if (this.t.a(var4, var5)) {
         return true;
      } else {
         float var6 = var2 + 10.0F + 4.0F;
         float var7 = 91.0F;
         float var8 = var1 + var7 + 5.0F;
         if (MouseUtil.a(var8, var6 - 3.0F, 19.5F, 19.5F, (double)var4, (double)var5)) {
            this.k();
            return true;
         } else {
            float var9 = var6 + 19.5F + 5.0F;
            float var10 = var3 - (var9 - var2);
            float var11 = var9 + 5.0F;
            float var12 = var10 - 10.0F;
            float var13 = this.j();
            if (var13 > var12) {
               float var14 = var1 + 115.5F - 2.0F + 1.0F;
               if (this.u.a(var14, var11, var12, var13, var12, var4, var5)) {
                  return true;
               }
            }

            float var19 = var1 + 5.0F;
            float var15 = 101.5F;
            if (MouseUtil.a(var19, var11, var15, var12, (double)var4, (double)var5)) {
               float var16 = var11 - this.u.b();

               for (MarkerItemElement var18 : this.z) {
                  if (var18.a(var19, var16, var15, var4, var5)) {
                     if (var18.c()) {
                        this.c(var18.a());
                        if (this.A != null) {
                           this.A.accept(var18.a());
                        }
                     }

                     return true;
                  }

                  var16 += 32.5F;
               }
            }

            return false;
         }
      }
   }

   @Compile
   private void k() {
      MinecraftClient client = MinecraftClient.getInstance();
      int x = 0;
      int y = 64;
      int z = 0;
      if (client.player != null) {
         x = (int)client.player.getX();
         y = (int)client.player.getY();
         z = (int)client.player.getZ();
      }
      MarkerEntry entry = new MarkerEntry("Новая метка", x, y, z, ClickGuiColors.y, MarkerEntry.IconType.a);
      this.a(entry);
      this.c(entry);
      if (this.B != null) {
         this.B.accept(entry);
      }
      if (this.A != null) {
         this.A.accept(entry);
      }
   }

   public void a(int var1, int var2) {
      this.u.d();
   }

   public void a(int var1, int var2, double var3, double var5) {
      if (this.u.c()) {
         float var7 = this.G - 10.0F;
         float var8 = this.j();
         this.u.a(var2, var8, var7);
      }
   }

   public void a(float var1, int var2, int var3) {
      float var4 = this.D + 10.0F + 4.0F + 19.5F + 5.0F;
      float var5 = this.E - 38.5F;
      if (MouseUtil.a(this.C, var4, 115.5F, var5, (double)var2, (double)var3)) {
         float var6 = var5 - 10.0F;
         float var7 = this.j();
         this.u.a(var1, var7, var6);
      }
   }

   public boolean a(int var1, int var2, int var3) {
      return this.t.c() ? this.t.a(var1, var2, var3) : false;
   }

   public boolean a(char var1, int var2) {
      return this.t.c() ? this.t.a(var1, var2) : false;
   }

   public boolean f() {
      return this.t.c();
   }

   public boolean g() {
      return this.q.isEmpty();
   }

   public static float h() {
      return 38.5F;
   }

   static {
      NativeMethodLookup.lookup(MarkerListPanel.class, 19);
   }
}
