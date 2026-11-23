package pulse.ui.menu;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import pulse.Pulse;
import pulse.services.accounts.AltAccount;
import pulse.services.accounts.AltManager;
import pulse.services.accounts.MicrosoftAuth;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.common.InputFieldElement;
import pulse.ui.clickgui.common.ScrollElement;
import pulse.ui.clickgui.keybind.HoverAnim;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class AltOverlay {
   private static final Color a = new Color(25, 25, 33);
   private static final Color b = new Color(17, 17, 23);
   private static final Color c = new Color(38, 38, 49);
   private static final Color d = new Color(86, 86, 102);
   private static final Color e = new Color(223, 223, 243);
   private static final Color f = new Color(255, 255, 255);
   private static final Color g = new Color(100, 72, 227);
   private static final Color h = new Color(100, 72, 227, 51);
   private static final Color i = new Color(100, 72, 227, 82);
   private static final Color j = new Color(87, 215, 106);
   private static final Color k = new Color(243, 82, 66);
   private static final Color l = new Color(34, 34, 44);
   private static final Color m = new Color(38, 38, 49);
   private static final float n = 251.0F;
   private static final float o = 8.0F;
   private static final float p = 6.0F;
   private static final float q = 12.0F;
   private static final float r = 12.0F;
   private static final float s = 4.0F;
   private static final float t = 24.0F;
   private static final float u = 4.0F;
   private static final float v = 6.0F;
   private static final float w = 12.0F;
   private static final float x = 24.0F;
   private static final float y = 20.0F;
   private static final float z = 8.0F;
   private static final float A = 5.0F;
   private static final int B = 5;
   private static final float C = 2.0F;
   private static final float D = 7.0F;
   private static final float E = 1.5F;
   private final Animation F = new Animation();
   private boolean G;
   private AltOverlay.View H = AltOverlay.View.a;
   private AltAccount I;
   private AltAccount.Type J = AltAccount.Type.a;
   private String K;
   private String L;
   private volatile String M;
   private volatile boolean N;
   private volatile String O;
   private long P;
   private final InputFieldElement Q = new InputFieldElement(InputFieldElement.InputType.d, "Никнейм");
   private final Map<String, HoverAnim> R = new HashMap<>();
   private final List<AltOverlay.Region> S = new ArrayList<>();
   private float T;
   private float U;
   private float V;
   private final ScrollElement W = new ScrollElement(2.0F, 28.0F);
   private float X;
   private float Y;
   private float Z;
   private float aa;
   private float ab;
   private static final String ac = "Откроется браузер Microsoft — введите код и подтвердите вход, аккаунт добавится в список сам";

   public AltOverlay() {
      this.Q.a(16);
      this.Q.a(true);
      this.Q.a(b, b);
      this.Q.a(6.0F);
      this.W.a(c);
      this.W.b(d);
      this.W.c(12.0F);
   }

   public void a() {
      this.G = true;
      this.H = AltOverlay.View.a;
      this.I = null;
      this.K = null;
      this.L = null;
      this.M = null;
      this.W.e();
      AltManager.a(MinecraftClient.getInstance());
      AltManager.b();
      this.F.d(0.0);
      this.F.a(1.0, 0.1800000182636205, Easings.h);
   }

   public void b() {
      if (this.G) {
         this.G = false;
         this.o();
         this.Q.c(false);
         this.F.a(0.0, 0.15000009038944997, Easings.h);
      }
   }

   public boolean c() {
      return this.G;
   }

   public boolean d() {
      this.F.a();
      return this.G || this.F.j() > 0.010000003318291881;
   }

   public float e() {
      return (float)Math.max(0.0, Math.min(1.0, this.F.j()));
   }

   private HoverAnim a(String var1) {
      return this.R.computeIfAbsent(var1, var0 -> new HoverAnim());
   }

   public void a(Render var1, MatrixStack var2, float var3, float var4, int var5, int var6) {
      this.S.clear();
      FontRenderer var7 = Fonts.d[24];
      FontRenderer var8 = Fonts.b[20];
      FontRenderer var9 = Fonts.a[16];
      float var10 = 227.0F;
      String var11 = this.H == AltOverlay.View.a ? "Аккаунты" : (this.I != null ? "Изменение аккаунта" : "Новый аккаунт");
      String var12 = this.H == AltOverlay.View.a
         ? "Нажмите на аккаунт, чтобы войти в него"
         : (this.J != AltAccount.Type.a && this.I == null ? "Авторизация пройдёт в браузере Microsoft" : "Введите никнейм для оффлайн-аккаунта");
      String var13 = "\ue90d";
      float var14 = KbUtil.a(var7, var13);
      float var15 = KbUtil.a(var8);
      float var16 = Math.max(var14, var15);
      float var17 = KbUtil.a(var9, var12, var10, 1.0F);
      float var18 = this.H == AltOverlay.View.a ? this.a(var9, var10) : this.b(var9, var10);
      this.V = 12.0F + var16 + 4.0F + var17 + 12.0F + var18 + 12.0F;
      this.T = var3 / 2.0F - 125.5F;
      this.U = var4 / 2.0F - this.V / 2.0F;
      var1.a(this.T, this.U, 251.0F, this.V, 8.0F, a, var2);
      float var19 = this.T + 12.0F;
      float var20 = this.U + 12.0F;
      float var21;
      if (this.H == AltOverlay.View.b) {
         FontRenderer var22 = Fonts.d[16];
         String var23 = "\ue92a";
         float var24 = var22.a(var23);
         float var25 = KbUtil.a(var22, var23);
         float var26 = var20 + (var16 - var25) / 2.0F;
         boolean var27 = this.G && KbUtil.a(var5, var6, var19 - 2.0F, var26 - 2.0F, var24 + 4.0F, var25 + 4.0F);
         float var28 = this.a("back").a(var27);
         KbUtil.a(var27);
         var22.a(var23, var19, var26, KbUtil.a(d, f, var28), var2);
         this.S.add(new AltOverlay.Region(var19 - 2.0F, var26 - 2.0F, var24 + 4.0F, var25 + 4.0F, this::l));
         var21 = var19 + (var24 + 6.0F);
      } else {
         float var32 = var7.a(var13);
         var7.a(var13, var19, var20 + (var16 - var14) / 2.0F, d, var2);
         var21 = var19 + (var32 + 6.0F);
      }

      var8.a(var11, var21, var20 + (var16 - var15) / 2.0F, f, var2);
      FontRenderer var33 = Fonts.d[16];
      String var34 = "\ue92b";
      float var35 = var33.a(var34);
      float var36 = KbUtil.a(var33, var34);
      float var37 = var19 + var10 - var35;
      float var38 = var20 + (var16 - var36) / 2.0F;
      boolean var39 = this.G && KbUtil.a(var5, var6, var37 - 2.0F, var38 - 2.0F, var35 + 4.0F, var36 + 4.0F);
      float var29 = this.a("close").a(var39);
      KbUtil.a(var39);
      KbUtil.a(var2, var37 + var35 / 2.0F, var38 + var36 / 2.0F, var36, KbUtil.a(d, f, var29));
      this.S.add(new AltOverlay.Region(var37 - 2.0F, var38 - 2.0F, var35 + 4.0F, var36 + 4.0F, this::b));
      float var30 = var20 + var16 + 4.0F;
      KbUtil.a(var2, var1, var9, var12, var19, var30, var10, 1.0F, d);
      float var31 = var30 + var17 + 12.0F;
      if (this.H == AltOverlay.View.a) {
         this.a(var1, var2, var19, var31, var10, var5, var6, var9);
      } else {
         this.b(var1, var2, var19, var31, var10, var5, var6, var9);
      }
   }

   private List<AltAccount> g() {
      return AltManager.a();
   }

   private float h() {
      int var1 = Math.max(1, this.g().size());
      return var1 * 24.0F + (var1 - 1) * 4.0F;
   }

   private float i() {
      float var1 = 136.0F;
      return Math.min(this.h(), var1);
   }

   private float a(FontRenderer var1, float var2) {
      float var3 = this.i() + 12.0F + 24.0F;
      if (this.M != null) {
         var3 += 6.0F + KbUtil.a(var1, this.M, var2, 1.0F);
      }

      if (this.L != null) {
         var3 += 6.0F + KbUtil.a(var1, this.L, var2, 1.0F);
      }

      return var3;
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, float var5, int var6, int var7, FontRenderer var8) {
      float var9 = this.i();
      float var10 = this.h();
      this.W.a();
      this.W.b(var10, var9);
      float var11 = this.W.b();
      this.X = var3;
      this.Y = var4;
      this.Z = var5;
      this.aa = var9;
      this.ab = var10;
      float var12 = this.W.a(var10, var9) ? var5 - 2.0F - 4.0F : var5;
      var1.a().a(var3, var4, var5, var9, var2);
      List<AltAccount> var13 = this.g();
      if (var13.isEmpty()) {
         FontRenderer var14 = Fonts.a[16];
         String var15 = "Аккаунтов пока нет";
         float var16 = KbUtil.a(var14);
         var14.a(var15, var3 + (var5 - var14.a(var15)) / 2.0F, Math.round(var4 + (var9 - var16) / 2.0F), d, var2);
      } else {
         float var17 = var4 - var11;

         for (AltAccount var23 : var13) {
            this.a(var1, var2, var3, var17, var12, var4, var9, var6, var7, var23);
            var17 += 28.0F;
         }
      }

      var1.a().a(var2);
      this.W.a(var2, var1, var3 + var5 - 2.0F, var4, var9, var10, var9, var6, var7, !this.G);
      float var18 = var4 + var9;
      if (this.M != null) {
         var18 += 6.0F;
         var18 += KbUtil.a(var2, var1, var8, this.M, var3, var18, var5, 1.0F, d);
      }

      if (this.L != null) {
         var18 += 6.0F;
         var18 += KbUtil.a(var2, var1, var8, this.L, var3, var18, var5, 1.0F, k);
      }

      float var22 = var18 + 12.0F;
      this.a(var1, var2, var3, var22, var5, null, true, "Добавить аккаунт", "add", var6, var7, true, true, () -> {
         this.H = AltOverlay.View.b;
         this.I = null;
         this.J = AltAccount.Type.a;
         this.K = null;
         this.L = null;
         this.Q.b("");
         this.Q.c(true);
      });
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, AltAccount var10) {
      var4 = Math.round(var4);
      if (!(var4 + 24.0F < var6) && !(var4 > var6 + var7)) {
         String var11 = "row:" + var10.k();
         boolean var12 = AltManager.e(var10);
         String var13 = var10.b();
         String var14 = var10.a().a();
         float var15 = Math.max(var4, var6);
         float var16 = Math.min(var4 + 24.0F, var6 + var7) - var15;
         boolean var17 = this.G && KbUtil.a(var8, var9, var3, var15, var5, var16);
         float var18 = this.a(var11).a(var17);
         Color var19 = KbUtil.a(b, c, var18);
         var1.a(var3, var4, var5, 24.0F, 6.0F, var19, var2);
         if (var16 > 0.0F) {
            this.S.add(new AltOverlay.Region(var3, var15, var5, var16, () -> {
               if (!AltManager.e(var10)) {
                  this.M = null;
                  if (var10.a() == AltAccount.Type.b && var10.f() == null && !AltManager.d(var10)) {
                     this.c(var10);
                  } else {
                     this.L = AltManager.c(var10);
                  }
               }
            }));
         }

         float var20 = Math.round(var3 + 6.0F);
         float var21 = Math.round(var4 + 6.0F);
         Identifier var22 = this.a(var10);
         if (var22 != null) {
            var1.a(var22, var20, var21, 12.0F, 12.0F, 3.0F, 0.125F, 0.125F, 0.125F, 0.125F, f, var2);
            var1.a(var22, var20, var21, 12.0F, 12.0F, 3.0F, 0.625F, 0.125F, 0.125F, 0.125F, f, var2);
         }

         FontRenderer var23 = Fonts.b[16];
         FontRenderer var24 = Fonts.a[12];
         float var25 = KbUtil.a(var23);
         var23.a(var13, var20 + 12.0F + 6.0F, var4 + (24.0F - var25) / 2.0F, var12 ? f : e, var2);
         float var26 = var3 + var5 - 6.0F;
         FontRenderer var27 = Fonts.d[12];
         float var28 = var26 - 8.0F;
         float var29 = var4 + 8.0F;
         float var30 = this.a("sel:" + var11).a(var12);
         Color var31 = KbUtil.a(l, KbUtil.a(j, 0.2F), var30);
         Color var32 = KbUtil.a(m, j, var30);
         var1.a(var28, var29, 8.0F, 8.0F, 8.0F, var31, var2);
         float var33 = 1.5F;
         var1.a(var28 + var33, var29 + var33, 5.0F, 5.0F, 5.0F, var32, var2);
         var26 = var28 - 6.0F;
         String var34 = "\ue924";
         float var35 = var27.a(var34);
         float var36 = KbUtil.a(var27, var34);
         float var37 = var26 - var35;
         float var38 = var4 + (24.0F - var36) / 2.0F;
         boolean var39 = var17 && KbUtil.a(var8, var9, var37 - 2.0F, var38 - 2.0F, var35 + 4.0F, var36 + 4.0F);
         float var40 = this.a("del:" + var11).a(var39);
         var27.a(var34, var37, var38, KbUtil.a(d, k, var40), var2);
         var26 = var37 - 6.0F;
         float var41 = var26;
         if (var10.a() == AltAccount.Type.a) {
            String var42 = "\ue909";
            float var43 = var27.a(var42);
            float var44 = KbUtil.a(var27, var42);
            float var45 = var26 - var43;
            float var46 = var4 + (24.0F - var44) / 2.0F;
            boolean var47 = var17 && KbUtil.a(var8, var9, var45 - 2.0F, var46 - 2.0F, var43 + 4.0F, var44 + 4.0F);
            float var48 = this.a("edit:" + var11).a(var47);
            var27.a(var42, var45, var46, KbUtil.a(d, f, var48), var2);
            var41 = var45 - 6.0F;
            if (var16 > 0.0F) {
               this.S.add(new AltOverlay.Region(var45 - 2.0F, Math.max(var46 - 2.0F, var15), var43 + 4.0F, var44 + 4.0F, () -> this.b(var10)));
            }
         }

         float var53 = var24.a(var14);
         float var54 = KbUtil.a(var24);
         var24.a(var14, var41 - var53, var4 + (24.0F - var54) / 2.0F, d, var2);
         if (var16 > 0.0F) {
            this.S.add(new AltOverlay.Region(var37 - 2.0F, Math.max(var38 - 2.0F, var15), var35 + 4.0F, var36 + 4.0F, () -> {
               AltManager.b(var10);
               this.L = null;
               this.M = null;
            }));
         }

         if (var17) {
            KbUtil.a(true);
         }
      }
   }

   private Identifier a(AltAccount var1) {
      try {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (AltManager.e(var1)) {
            return var2.getSkinProvider().supplySkinTextures(var2.getGameProfile(), false).get().body().texturePath();
         } else {
            UUID var3 = null;
            if (var1.c() != null) {
               try {
                  var3 = UUID.fromString(var1.c());
               } catch (IllegalArgumentException var5) {
               }
            }

            if (var3 == null) {
               var3 = AltManager.a(var1.b());
            }

            return DefaultSkinHelper.getSkinTextures(var3).body().texturePath();
         }
      } catch (Exception var6) {
         return DefaultSkinHelper.getTexture();
      }
   }

   private boolean j() {
      return this.I != null || this.J == AltAccount.Type.a;
   }

   private float b(FontRenderer var1, float var2) {
      float var3 = 0.0F;
      if (this.I == null) {
         var3 += 36.0F;
      }

      if (this.j()) {
         var3 += 52.0F;
      } else if (this.N) {
         var3 += KbUtil.a(var1, this.k(), var2, 1.0F) + 8.0F;
         if (this.O != null) {
            var3 += 28.0F + KbUtil.a(Fonts.a[12]) + 8.0F;
         }

         var3 += 24.0F;
      } else {
         var3 += KbUtil.a(var1, "Откроется браузер Microsoft — введите код и подтвердите вход, аккаунт добавится в список сам", var2, 1.0F) + 8.0F + 24.0F;
      }

      if (this.K != null) {
         var3 += 6.0F + KbUtil.a(var1, this.K, var2, 1.0F);
      }

      return var3;
   }

   private String k() {
      return this.O == null ? "Запрашиваем код у Microsoft..." : "Подтвердите вход в браузере — введите этот код:";
   }

   private void b(Render var1, MatrixStack var2, float var3, float var4, float var5, int var6, int var7, FontRenderer var8) {
      float var9 = var4;
      if (this.I == null) {
         float var10 = (var5 - 4.0F) / 2.0F;
         this.a(var1, var2, var3, var4, var10, "\ue93f", "Оффлайн", AltAccount.Type.a, var6, var7);
         this.a(var1, var2, var3 + var10 + 4.0F, var4, var10, "\ue912", "Microsoft", AltAccount.Type.b, var6, var7);
         var9 = var4 + 36.0F;
      }

      if (this.j()) {
         this.Q.a(var2, var1, var3, var9, var5, 20.0F, var6, var7, 1.0F);
         var9 += 28.0F;
         boolean var25 = AltManager.b(this.Q.b());
         String var11 = this.I != null ? "Сохранить" : "Добавить";
         this.a(var1, var2, var3, var9, var5, null, true, var11, "submit", var6, var7, var25, true, this::m);
         var9 += 24.0F;
      } else if (this.N) {
         var9 += KbUtil.a(var2, var1, var8, this.k(), var3, var9, var5, 1.0F, d) + 8.0F;
         if (this.O != null) {
            String var26 = this.O;
            boolean var27 = this.G && KbUtil.a(var6, var7, var3, var9, var5, 24.0F);
            float var12 = this.a("mscode").a(var27);
            KbUtil.a(var27);
            var1.a(var3, var9, var5, 24.0F, 6.0F, KbUtil.a(b, c, var12), var2);
            FontRenderer var13 = Fonts.b[20];
            float var14 = var13.a(var26);
            float var15 = KbUtil.a(var13);
            var13.a(var26, var3 + (var5 - var14) / 2.0F, var9 + (24.0F - var15) / 2.0F, f, var2);
            this.S.add(new AltOverlay.Region(var3, var9, var5, 24.0F, () -> {
               MinecraftClient.getInstance().keyboard.setClipboard(var26);
               this.P = System.currentTimeMillis() + 1500L;
            }));
            var9 += 28.0F;
            FontRenderer var17 = Fonts.a[12];
            String var18 = System.currentTimeMillis() < this.P ? "Скопировано!" : "Нажмите на код, чтобы скопировать";
            var17.a(var18, var3 + (var5 - var17.a(var18)) / 2.0F, var9, d, var2);
            var9 += KbUtil.a(var17) + 8.0F;
         }

         this.a(var1, var2, var3, var9, var5, null, false, "Отмена", "mscancel", var6, var7, true, false, this::o);
         var9 += 24.0F;
      } else {
         var9 += KbUtil.a(
               var2, var1, var8, "Откроется браузер Microsoft — введите код и подтвердите вход, аккаунт добавится в список сам", var3, var9, var5, 1.0F, d
            )
            + 8.0F;
         this.a(var1, var2, var3, var9, var5, "\ue912", false, "Войти через Microsoft", "ms", var6, var7, true, true, this::n);
         var9 += 24.0F;
      }

      if (this.K != null) {
         var9 += 6.0F;
         KbUtil.a(var2, var1, var8, this.K, var3, var9, var5, 1.0F, k);
      }
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, float var5, String var6, String var7, AltAccount.Type var8, int var9, int var10) {
      boolean var11 = this.J == var8;
      boolean var12 = this.G && KbUtil.a(var9, var10, var3, var4, var5, 24.0F);
      float var13 = this.a("type:" + var8).a(var12);
      float var14 = this.a("typeSel:" + var8).a(var11);
      KbUtil.a(var12);
      Color var15 = KbUtil.a(KbUtil.a(b, c, var13), h, var14);
      Color var16 = KbUtil.a(KbUtil.a(d, e, var13), g, var14);
      var1.a(var3, var4, var5, 24.0F, 6.0F, var15, var2);
      FontRenderer var17 = Fonts.d[16];
      FontRenderer var18 = Fonts.b[16];
      float var19 = var17.a(var6);
      float var20 = KbUtil.a(var17, var6);
      float var21 = var18.a(var7);
      float var22 = KbUtil.a(var18);
      float var23 = var19 + 6.0F + var21;
      float var24 = var3 + (var5 - var23) / 2.0F;
      var17.a(var6, var24, var4 + (24.0F - var20) / 2.0F, var16, var2);
      var18.a(var7, var24 + var19 + 6.0F, var4 + (24.0F - var22) / 2.0F, var16, var2);
      this.S.add(new AltOverlay.Region(var3, var4, var5, 24.0F, () -> {
         this.J = var8;
         this.K = null;
         if (var8 == AltAccount.Type.a) {
            this.Q.c(true);
         } else {
            this.Q.c(false);
         }
      }));
   }

   private void a(
      Render var1,
      MatrixStack var2,
      float var3,
      float var4,
      float var5,
      String var6,
      boolean var7,
      String var8,
      String var9,
      int var10,
      int var11,
      boolean var12,
      boolean var13,
      Runnable var14
   ) {
      boolean var15 = this.G && var12 && KbUtil.a(var10, var11, var3, var4, var5, 24.0F);
      float var16 = this.a("btn:" + var9).a(var15);
      KbUtil.a(var15);
      float var17 = var12 ? 1.0F : 0.45F;
      Color var18;
      Color var19;
      if (var13) {
         var18 = KbUtil.b(KbUtil.a(h, i, var16), var17);
         var19 = KbUtil.b(g, var17);
      } else {
         var18 = KbUtil.b(KbUtil.a(b, c, var16), var17);
         var19 = KbUtil.b(KbUtil.a(d, e, var16), var17);
      }

      var1.a(var3, var4, var5, 24.0F, 8.0F, var18, var2);
      FontRenderer var20 = Fonts.d[16];
      FontRenderer var21 = Fonts.b[16];
      float var22 = var7 ? 7.0F : (var6 != null ? var20.a(var6) : 0.0F);
      float var23 = var22 > 0.0F ? 6.0F : 0.0F;
      float var24 = var21.a(var8);
      float var25 = KbUtil.a(var21);
      float var26 = var22 + var23 + var24;
      float var27 = var3 + (var5 - var26) / 2.0F;
      if (var7) {
         this.a(var1, var2, var27 + 3.5F, var4 + 12.0F, var19);
      } else if (var6 != null) {
         float var28 = KbUtil.a(var20, var6);
         var20.a(var6, var27, var4 + (24.0F - var28) / 2.0F, var19, var2);
      }

      var21.a(var8, var27 + var22 + var23, var4 + (24.0F - var25) / 2.0F, var19, var2);
      if (var12) {
         this.S.add(new AltOverlay.Region(var3, var4, var5, 24.0F, var14));
      }
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, Color var5) {
      float var6 = 3.5F;
      float var7 = 1.5F;
      var1.a(var3 - var6, var4 - var7 / 2.0F, 7.0F, var7, var7, var5, var2);
      var1.a(var3 - var7 / 2.0F, var4 - var6, var7, 7.0F, var7, var5, var2);
   }

   private void b(AltAccount var1) {
      this.H = AltOverlay.View.b;
      this.I = var1;
      this.J = var1.a();
      this.K = null;
      this.Q.b(var1.b());
      this.Q.c(true);
   }

   private void l() {
      this.H = AltOverlay.View.a;
      this.I = null;
      this.K = null;
      this.o();
      this.Q.c(false);
   }

   private void m() {
      String var1 = this.Q.b();
      if (!AltManager.b(var1)) {
         this.K = "Никнейм: 3–16 символов, латиница, цифры и _";
      } else {
         if (this.I != null) {
            if (!this.I.b().equalsIgnoreCase(var1) && AltManager.a(AltAccount.Type.a, var1)) {
               this.K = "Такой аккаунт уже добавлен";
               return;
            }

            AltManager.a(this.I, var1);
         } else {
            if (AltManager.a(AltAccount.Type.a, var1)) {
               this.K = "Такой аккаунт уже добавлен";
               return;
            }

            AltAccount var2 = new AltAccount(AltAccount.Type.a, var1);
            AltManager.a(var2);
            AltManager.c(var2);
         }

         this.l();
      }
   }

   private void n() {
      if (!MicrosoftAuth.a()) {
         this.K = null;
         this.O = null;
         this.P = 0L;
         this.N = true;
         MicrosoftAuth.a(new MicrosoftAuth.Listener() {
            @Override
            public void a(String var1, String var2) {
               AltOverlay.this.O = var1;
               AltOverlay.this.b(var2);
            }

            @Override
            public void a(MicrosoftAuth.Result var1) {
               MinecraftClient.getInstance().execute(() -> {
                  AltOverlay.this.N = false;
                  AltOverlay.this.O = null;
                  AltAccount var2 = AltManager.a(var1);
                  AltManager.c(var2);
                  AltOverlay.this.l();
               });
            }

            @Override
            public void a(String var1) {
               MinecraftClient.getInstance().execute(() -> {
                  AltOverlay.this.N = false;
                  AltOverlay.this.O = null;
                  AltOverlay.this.K = var1;
               });
            }
         });
      }
   }

   private void c(AltAccount var1) {
      if (!MicrosoftAuth.a()) {
         if (!var1.h()) {
            this.H = AltOverlay.View.b;
            this.I = null;
            this.J = AltAccount.Type.b;
            this.n();
         } else {
            this.L = null;
            this.M = "Входим в " + var1.b() + "...";
            MicrosoftAuth.a(var1::j, new MicrosoftAuth.Listener() {
               @Override
               public void a(String var1, String var2) {
               }

               @Override
               public void a(MicrosoftAuth.Result var1) {
                  MinecraftClient.getInstance().execute(() -> {
                     AltOverlay.this.M = null;
                     AltAccount var2 = AltManager.a(var1);
                     AltOverlay.this.L = AltManager.c(var2);
                  });
               }

               @Override
               public void a(String var1) {
                  MinecraftClient.getInstance().execute(() -> {
                     AltOverlay.this.M = null;
                     AltOverlay.this.L = var1;
                  });
               }
            });
         }
      }
   }

   private void o() {
      if (this.N || MicrosoftAuth.a()) {
         MicrosoftAuth.b();
      }

      this.N = false;
      this.O = null;
   }

   private void b(String var1) {
      try {
         Util.getOperatingSystem().open(new URI(var1));
      } catch (Exception var3) {
         Pulse.m().error("Не удалось открыть ссылку: " + var1, (Throwable)var3);
      }
   }

   @Compile
   public boolean a(int var1, int var2) {
      InputFieldElement input = this.Q;
      ScrollElement scroll = this.W;
      List<AltOverlay.Region> regions = this.S;
      if (!this.G) {
         return false;
      }
      if (this.H == AltOverlay.View.b && this.j()) {
         input.a(var1, var2);
      }
      if (this.H == AltOverlay.View.a && scroll.a(this.X + this.Z - 2.0F, this.Y, this.aa, this.ab, this.aa, var1, var2)) {
         return true;
      }
      for (int index = regions.size() - 1; index >= 0; index--) {
         AltOverlay.Region region = regions.get(index);
         if (KbUtil.a(var1, var2, region.a, region.b, region.c, region.d)) {
            region.e.run();
            return true;
         }
      }
      if (!KbUtil.a(var1, var2, this.T, this.U, 251.0F, this.V)) {
         this.b();
      }
      return true;
   }

   public boolean a(int var1, int var2, double var3) {
      if (!this.G) {
         return false;
      } else {
         if (this.H == AltOverlay.View.a) {
            this.W.a((float)var3, this.ab, this.aa);
         }

         return true;
      }
   }

   public boolean f() {
      if (!this.G) {
         return false;
      } else {
         boolean var1 = this.W.c();
         this.W.d();
         return var1;
      }
   }

   public boolean b(int var1, int var2) {
      if (this.G && this.W.c()) {
         this.W.a(var2, this.ab, this.aa);
         return true;
      } else {
         return false;
      }
   }

   @Compile
   public boolean a(int var1, int var2, int var3) {
      if (!this.G) return false;
      if (this.H == AltOverlay.View.b && this.j() && this.Q.d()) {
         this.Q.a(var1, var2, var3);
         if (var1 == 257 || var1 == 335) this.m();
         return true;
      }
      if (var1 == 256) {
         if (this.H == AltOverlay.View.b) this.l();
         else this.b();
      }
      return true;
   }

   public boolean a(char var1, int var2) {
      if (!this.G) {
         return false;
      } else {
         if (this.H == AltOverlay.View.b && this.j()) {
            this.Q.a(var1, var2);
         }

         return true;
      }
   }

   static {
      NativeMethodLookup.lookup(AltOverlay.class, 38);
   }

   @Environment(EnvType.CLIENT)
   private static final class Region {
      final float a;
      final float b;
      final float c;
      final float d;
      final Runnable e;

      Region(float var1, float var2, float var3, float var4, Runnable var5) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
         this.e = var5;
      }
   }

   @Environment(EnvType.CLIENT)
   private static enum View {
      a,
      b;

      private static AltOverlay.View[] a() {
         return new AltOverlay.View[]{a, b};
      }
   }
}
