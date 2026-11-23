package pulse.ui.clickgui.common.settings;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.InputSetting;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;
import pulse.utils.animation.TextScrollAnimation;

@Environment(EnvType.CLIENT)
public class InputSettingElement implements SettingElement {
   private static final Set<InputSettingElement> b = Collections.newSetFromMap(new WeakHashMap<>());
   public static final float a = 20.0F;
   private static final float c = 8.0F;
   private static final float d = 40.0F;
   private static final float e = 100.0F;
   private static final float f = 14.0F;
   private static final float g = 4.0F;
   private static final float h = 5.0F;
   private static final int i = 16;
   private final String j;
   private final InputSettingElement.InputType k;
   private String l = "";
   private String m = "";
   private final InputSetting n;
   private boolean o = false;
   private int p = 0;
   private int q = -1;
   private int r = -1;
   private final Animation s = new Animation();
   private final Animation t = new Animation();
   private final Animation u = new Animation();
   private final Animation v = new Animation();
   private final TextScrollAnimation w = new TextScrollAnimation();
   private boolean x = false;
   private boolean y = true;
   private float z;
   private float A;
   private float B;
   private float C = 1.0F;
   private float D;
   private String E = "";

   public InputSettingElement(InputSetting var1, InputSettingElement.InputType var2) {
      this.n = var1;
      this.j = var1.l();
      this.k = var2;
      this.m = var1.k();
      this.u.d(1.0);
      this.D = 40.0F;
      this.v.d(40.0);
      b.add(this);
      this.a(var1.i());
   }

   public InputSettingElement(String var1, InputSettingElement.InputType var2) {
      this.n = null;
      this.j = var1;
      this.k = var2;
      this.u.d(1.0);
      this.D = 40.0F;
      this.v.d(40.0);
      b.add(this);
   }

   public InputSettingElement(String var1, InputSettingElement.InputType var2, String var3) {
      this(var1, var2);
      this.m = var3;
   }

   public InputSettingElement(String var1, InputSettingElement.InputType var2, String var3, String var4) {
      this(var1, var2, var4);
      this.a(var3);
   }

   @Override
   public String a() {
      return this.j;
   }

   @Override
   public float b() {
      return 20.0F;
   }

   public InputSettingElement.InputType e() {
      return this.k;
   }

   public String f() {
      return this.l;
   }

   public String g() {
      switch (this.k) {
         case a:
            return "/" + this.l;
         case b:
            return "$" + this.l;
         default:
            return this.l;
      }
   }

   public String h() {
      return this.k == InputSettingElement.InputType.b ? this.l.replace(",", "") : this.l;
   }

   public int i() {
      if (this.k == InputSettingElement.InputType.d) {
         try {
            return Integer.parseInt(this.l);
         } catch (NumberFormatException var2) {
            return 0;
         }
      } else if (this.k == InputSettingElement.InputType.b) {
         try {
            return Integer.parseInt(this.l.replace(",", ""));
         } catch (NumberFormatException var3) {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public void a(String var1) {
      if (var1 == null) {
         var1 = "";
      }

      StringBuilder var2 = new StringBuilder();

      for (char var6 : var1.toCharArray()) {
         if (this.b(var6, var2.length())) {
            var2.append(var6);
         }
      }

      this.l = var2.toString();
      if (this.k == InputSettingElement.InputType.b) {
         this.l = this.d(this.l.replace(",", ""));
      }

      this.p = Math.min(this.p, this.l.length());
      this.I();
      this.u();
      this.q();
   }

   private void q() {
      if (this.n != null) {
         this.n.b(this.l);
      }
   }

   public boolean k() {
      return this.o;
   }

   @Override
   public boolean a_() {
      return this.o;
   }

   private String r() {
      switch (this.k) {
         case a:
            return "/";
         case b:
            return "$";
         default:
            return "";
      }
   }

   private String s() {
      return this.r() + this.l;
   }

   private boolean b(char var1, int var2) {
      switch (this.k) {
         case a:
            return var1 >= 'a' && var1 <= 'z' || var1 >= 'A' && var1 <= 'Z' || var1 >= '0' && var1 <= '9' || var1 == ' ';
         case b:
            return var1 >= '0' && var1 <= '9';
         case c:
            return var1 >= 'a' && var1 <= 'z' || var1 >= 'A' && var1 <= 'Z' || var1 >= '0' && var1 <= '9' || var1 == '_';
         case d:
            return var1 >= '0' && var1 <= '9' || var1 == '-' && var2 == 0 && !this.l.contains("-");
         default:
            return true;
      }
   }

   private boolean a(char var1) {
      return this.b(var1, this.p);
   }

   private boolean b(String var1) {
      if (this.n == null || !this.n.e()) {
         return false;
      } else if (var1.isEmpty()) {
         return false;
      } else {
         int var2 = this.n.f();
         int var3 = this.n.g();
         if (var1.equals("-")) {
            return var2 >= 0;
         } else if (var1.startsWith("0") && var2 >= 1) {
            return true;
         } else if (var1.startsWith("-0")) {
            return true;
         } else {
            try {
               long var4 = Long.parseLong(var1);
               return var4 > var3 ? true : var4 < 0L && var4 < var2;
            } catch (NumberFormatException var6) {
               return true;
            }
         }
      }
   }

   private String c(String var1) {
      String var2 = this.l;
      int var3 = this.p;
      if (this.H()) {
         int var4 = Math.min(this.q, this.r);
         int var5 = Math.max(this.q, this.r);
         var2 = this.l.substring(0, var4) + this.l.substring(var5);
         var3 = var4;
      }

      var3 = Math.min(var3, var2.length());
      return var2.substring(0, var3) + var1 + var2.substring(var3);
   }

   private void t() {
      if (this.n != null && this.n.e()) {
         long var1;
         try {
            var1 = Long.parseLong(this.l.trim());
         } catch (NumberFormatException var4) {
            var1 = this.n.f();
         }

         var1 = Math.max((long)this.n.f(), Math.min((long)this.n.g(), var1));
         String var3 = String.valueOf(var1);
         if (!var3.equals(this.l)) {
            this.l = var3;
            this.p = Math.min(this.p, this.l.length());
            this.I();
            this.u();
            this.q();
         }
      }
   }

   @Compile
   private String d(String var1) {
      if (var1.isEmpty()) {
         return "";
      }
      try {
         long value = Long.parseLong(var1);
         StringBuilder result = new StringBuilder();
         String digits = String.valueOf(value);
         int count = 0;
         for (int index = digits.length() - 1; index >= 0; index--) {
            if (count > 0 && count % 3 == 0) {
               result.insert(0, ",");
            }
            result.insert(0, digits.charAt(index));
            count++;
         }
         return result.toString();
      } catch (NumberFormatException ignored) {
         return var1;
      }
   }

   private void u() {
      FontRenderer var1 = Fonts.a[14];
      String var2 = this.s();
      float var3 = var1.a(var2.isEmpty() ? this.r() + this.m : var2);
      float var4 = var3 + 10.0F;
      var4 = Math.max(40.0F, Math.min(100.0F, var4));
      if (Math.abs(var4 - this.D) > 1.0F) {
         this.v.a(var4, 0.15000001333434435, Easings.h);
      }
   }

   private void v() {
      this.E = "";
      if (this.k == InputSettingElement.InputType.c && !this.l.isEmpty()) {
         List<String> var1 = this.w();
         String var2 = this.l.toLowerCase(Locale.ROOT);

         for (String var4 : var1) {
            if (var4.toLowerCase(Locale.ROOT).startsWith(var2) && !var4.equalsIgnoreCase(this.l)) {
               this.E = var4.substring(this.l.length());
               break;
            }
         }
      }
   }

   private List<String> w() {
      ArrayList<String> var1 = new ArrayList<>();
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.getNetworkHandler() != null) {
         for (PlayerListEntry var5 : var2.getNetworkHandler().getPlayerList()) {
            if (var5.getProfile() != null && var5.getProfile().name() != null) {
               var1.add(var5.getProfile().name());
            }
         }
      }

      return var1;
   }

   private void x() {
      if (!this.E.isEmpty()) {
         this.l = this.l + this.E;
         this.p = this.l.length();
         this.E = "";
         this.I();
         this.u();
      }
   }

   private static void a(InputSettingElement var0) {
      for (InputSettingElement var2 : b) {
         if (var2 != var0 && var2.o) {
            var2.o = false;
            var2.s.a(0.0, 0.19999998548592873, Easings.h);
            var2.E = "";
            var2.t();
         }
      }
   }

   public static boolean m() {
      for (InputSettingElement var1 : b) {
         if (var1.o) {
            return true;
         }
      }

      return false;
   }

   public static InputSettingElement n() {
      for (InputSettingElement var1 : b) {
         if (var1.o) {
            return var1;
         }
      }

      return null;
   }

   public static void o() {
      for (InputSettingElement var1 : b) {
         if (var1.o) {
            var1.o = false;
            var1.s.d(0.0);
            var1.E = "";
            var1.I();
            var1.t();
         }
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      FontRenderer var10 = Fonts.a[14];
      float var11 = 20.0F * var9;
      float var12 = 8.0F * var9;
      this.C = var9;
      boolean var13 = MouseUtil.a(var3, var4, var5, var11, (double)var6, (double)var7);
      this.w.a(var13);
      this.s.a();
      this.t.a();
      this.v.a();
      this.D = (float)this.v.j();
      if (this.o) {
         this.u.a();
         if (this.u.d()) {
            this.y = !this.y;
            this.u.a(this.y ? 1.0 : 0.30000002678319987, 0.5, Easings.i);
         }
      } else {
         this.u.d(1.0);
         this.y = true;
      }

      int var14 = (int)(255.0F * var8);
      float var15 = this.D * var9;
      float var16 = 14.0F * var9;
      float var17 = var3 + var5 - var12 - var15;
      float var18 = var4 + var11 / 2.0F - var16 / 2.0F;
      float var19 = var17 - (var3 + var12) - 4.0F * var9;
      float var20 = var4 + var11 / 2.0F - var10.b(this.j) * var9 / 4.0F - 1.0F;
      this.w.a(var1, var2, var10, this.j, var3 + var12, var20, var19, var9, ClickGuiColors.a, var8);
      this.z = var17;
      this.A = var18;
      this.B = var15;
      boolean var21 = MouseUtil.a(var17, var18, var15, var16, (double)var6, (double)var7);
      if (var21 != this.x) {
         this.t.a(var21 ? 1.0 : 0.0, 0.15000001333434435, Easings.h);
         this.x = var21;
      }

      float var22 = (float)this.s.j();
      float var23 = (float)this.t.j();
      Color var24 = ColorUtils.a(ClickGuiColors.m, ClickGuiColors.y, var22);
      Color var25 = ColorUtils.a(ClickGuiColors.r, ClickGuiColors.z, var22);
      Color var26 = ClickGuiColors.a(var24, var14);
      Color var27 = ClickGuiColors.a(var25, var14);
      var2.a(var17 - 0.5F * var9, var18 - 0.5F * var9, var15 + var9, var16 + var9, 4.0F * var9, var26, var26, var27, var27, var1);
      int var28 = (int)(var23 * 3.0F);
      Color var29 = ClickGuiColors.a(ClickGuiColors.b(ClickGuiColors.e, var28), var14);
      Color var30 = ClickGuiColors.a(ClickGuiColors.b(ClickGuiColors.f, var28), var14);
      var2.a(var17, var18, var15, var16, 4.0F * var9, var29, var29, var30, var30, var1);
      float var31 = 5.0F * var9;
      float var32 = var17 + var31;
      float var33 = var15 - var31 * 2.0F;
      var2.a().a(var32 - 1.0F, var18, var33 + 2.0F, var16, var1);
      String var34 = this.r();
      String var35 = this.s();
      float var36 = var18 + var16 / 2.0F - var10.b("A") * var9 / 4.0F;
      if (this.l.isEmpty() && !this.o) {
         String var45 = var34 + this.m;
         if (!var45.isEmpty()) {
            Color var49 = ClickGuiColors.a(ClickGuiColors.b, var14);
            var1.push();
            var1.translate(var32, var36, 0.0F);
            var1.scale(var9, var9, 1.0F);
            var1.translate(-var32, -var36, 0.0F);
            var10.a(var45, var32, var36, var49, var1);
            var1.pop();
         }
      } else {
         if (this.H()) {
            int var37 = Math.min(this.q, this.r);
            int var38 = Math.max(this.q, this.r);
            float var39 = var10.a(var34) * var9;
            float var40 = var32 + var39 + var10.a(this.l, var37) * var9;
            float var41 = var32 + var39 + var10.a(this.l, var38) * var9;
            float var42 = var41 - var40;
            Color var43 = new Color(
               ClickGuiColors.A.getRed(), ClickGuiColors.A.getGreen(), ClickGuiColors.A.getBlue(), (int)(ClickGuiColors.A.getAlpha() * var8)
            );
            var2.a(var40, var18 + 2.0F * var9, var42, var16 - 4.0F * var9, 2.0F * var9, var43, var1);
         }

         Color var44 = ClickGuiColors.a(ClickGuiColors.a, var14);
         var1.push();
         var1.translate(var32, var36, 0.0F);
         var1.scale(var9, var9, 1.0F);
         var1.translate(-var32, -var36, 0.0F);
         var10.a(var35, var32, var36, var44, var1);
         var1.pop();
         if (this.k == InputSettingElement.InputType.c && !this.E.isEmpty() && this.o) {
            float var47 = var32 + var10.a(var35) * var9;
            Color var51 = ClickGuiColors.a(ClickGuiColors.d, var14);
            var1.push();
            var1.translate(var47, var36, 0.0F);
            var1.scale(var9, var9, 1.0F);
            var1.translate(-var47, -var36, 0.0F);
            var10.a(this.E, var47, var36, var51, var1);
            var1.pop();
         }

         if (this.o && !this.H()) {
            float var48 = (float)this.u.j();
            if (var48 > 0.3F) {
               float var52 = var10.a(var34) * var9;
               float var54 = var32 + var52 + var10.a(this.l, this.p) * var9;
               Color var56 = ClickGuiColors.a(ClickGuiColors.a, (int)(255.0F * var8 * var48));
               var2.a(var54, var18 + 3.0F * var9, 1.0F * var9, var16 - 6.0F * var9, var56, var1);
            }
         }
      }

      if (this.l.isEmpty() && this.o && !this.H()) {
         float var46 = (float)this.u.j();
         float var50 = var10.a(var34) * var9;
         Color var53 = ClickGuiColors.a(ClickGuiColors.a, var14);
         var1.push();
         var1.translate(var32, var36, 0.0F);
         var1.scale(var9, var9, 1.0F);
         var1.translate(-var32, -var36, 0.0F);
         var10.a(var34, var32, var36, var53, var1);
         var1.pop();
         Color var55 = ClickGuiColors.a(ClickGuiColors.a, (int)(255.0F * var8 * var46));
         var2.a(var32 + var50, var18 + 3.0F * var9, 1.0F * var9, var16 - 6.0F * var9, var55, var1);
      }

      var2.a().a(var1);
      if (var21 || this.o) {
         MouseUtil.g();
      }
   }

   @Override
   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      float var6 = 8.0F;
      float var7 = this.D;
      float var8 = 14.0F;
      float var9 = var1 + var3 - var6 - var7;
      float var10 = var2 + 10.0F - var8 / 2.0F;
      if (MouseUtil.a(var9, var10, var7, var8, (double)var4, (double)var5)) {
         a(this);
         if (!this.o) {
            this.o = true;
            this.s.a(1.0, 0.19999998548592873, Easings.h);
            this.u.d(1.0);
            this.y = false;
            this.u.a(0.30000002678319987, 0.5, Easings.i);
         }

         FontRenderer var11 = Fonts.a[14];
         String var12 = this.r();
         float var13 = var11.a(var12);
         float var14 = 5.0F;
         float var15 = var9 + var14 + var13;
         float var16 = var4 - var15;
         this.p = var11.a(this.l, var16);
         this.I();
         this.v();
         return true;
      } else {
         if (this.o) {
            this.o = false;
            this.s.a(0.0, 0.19999998548592873, Easings.h);
            this.E = "";
            this.t();
         }

         return false;
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      if (!this.o) {
         return false;
      } else {
         boolean var4 = (var3 & 2) != 0;
         boolean var5 = (var3 & 1) != 0;
         if (var4) {
            switch (var1) {
               case 65:
                  this.D();
                  return true;
               case 67:
                  this.E();
                  return true;
               case 86:
                  this.F();
                  return true;
               case 88:
                  this.G();
                  return true;
            }
         }

         switch (var1) {
            case 256:
               this.o = false;
               this.s.a(0.0, 0.19999998548592873, Easings.h);
               this.E = "";
               this.I();
               this.t();
               return true;
            case 257:
               this.o = false;
               this.s.a(0.0, 0.19999998548592873, Easings.h);
               this.E = "";
               this.I();
               this.t();
               return true;
            case 258:
               if (this.k == InputSettingElement.InputType.c) {
                  this.x();
                  return true;
               }

               return false;
            case 259:
               this.z();
               return true;
            case 260:
            case 264:
            case 265:
            case 266:
            case 267:
            default:
               return false;
            case 261:
               this.A();
               return true;
            case 262:
               this.b(var5, var4);
               return true;
            case 263:
               this.a(var5, var4);
               return true;
            case 268:
               this.a(var5);
               return true;
            case 269:
               this.b(var5);
               return true;
         }
      }
   }

   @Override
   public boolean a(char var1, int var2) {
      if (!this.o) {
         return false;
      } else if (Character.isISOControl(var1)) {
         return false;
      } else if (!this.a(var1)) {
         return true;
      } else if (this.b(this.c(String.valueOf(var1)))) {
         return true;
      } else if (this.l.length() >= 16 && !this.H()) {
         return true;
      } else {
         if (this.H()) {
            this.J();
         }

         if (this.l.length() < 16) {
            this.l = this.l.substring(0, this.p) + var1 + this.l.substring(this.p);
            this.p++;
            if (this.k == InputSettingElement.InputType.b) {
               int var3 = this.y();
               this.l = this.d(this.l.replace(",", ""));
               this.p = this.a(var3);
            }

            this.K();
            this.v();
            this.u();
            this.q();
         }

         return true;
      }
   }

   private int y() {
      String var1 = this.l.substring(0, this.p);
      return var1.replace(",", "").length();
   }

   private int a(int var1) {
      String var2 = this.l.replace(",", "");
      if (var1 > var2.length()) {
         var1 = var2.length();
      }

      int var3 = 0;
      int var4 = 0;

      for (int var5 = 0; var5 < this.l.length() && var3 < var1; var5++) {
         if (this.l.charAt(var5) != ',') {
            var3++;
         }

         var4 = var5 + 1;
      }

      return var4;
   }

   private void z() {
      if (this.H()) {
         this.J();
      } else if (this.p > 0) {
         this.l = this.l.substring(0, this.p - 1) + this.l.substring(this.p);
         this.p--;
         if (this.k == InputSettingElement.InputType.b) {
            int var1 = this.y();
            this.l = this.d(this.l.replace(",", ""));
            this.p = this.a(var1);
         }
      }

      this.K();
      this.v();
      this.u();
      this.q();
   }

   private void A() {
      if (this.H()) {
         this.J();
      } else if (this.p < this.l.length()) {
         this.l = this.l.substring(0, this.p) + this.l.substring(this.p + 1);
         if (this.k == InputSettingElement.InputType.b) {
            int var1 = this.y();
            this.l = this.d(this.l.replace(",", ""));
            this.p = this.a(var1);
         }
      }

      this.K();
      this.v();
      this.u();
      this.q();
   }

   private void a(boolean var1, boolean var2) {
      int var3 = this.p;
      if (var2) {
         var3 = this.B();
      } else {
         var3 = Math.max(0, this.p - 1);
      }

      if (var1) {
         if (!this.H()) {
            this.q = this.p;
         }

         this.r = var3;
      } else {
         if (this.H()) {
            var3 = Math.min(this.q, this.r);
         }

         this.I();
      }

      this.p = var3;
      this.K();
   }

   private void b(boolean var1, boolean var2) {
      int var3 = this.p;
      if (var2) {
         var3 = this.C();
      } else {
         var3 = Math.min(this.l.length(), this.p + 1);
      }

      if (var1) {
         if (!this.H()) {
            this.q = this.p;
         }

         this.r = var3;
      } else {
         if (this.H()) {
            var3 = Math.max(this.q, this.r);
         }

         this.I();
      }

      this.p = var3;
      this.K();
   }

   private void a(boolean var1) {
      if (var1) {
         if (!this.H()) {
            this.q = this.p;
         }

         this.r = 0;
      } else {
         this.I();
      }

      this.p = 0;
      this.K();
   }

   private void b(boolean var1) {
      if (var1) {
         if (!this.H()) {
            this.q = this.p;
         }

         this.r = this.l.length();
      } else {
         this.I();
      }

      this.p = this.l.length();
      this.K();
   }

   private int B() {
      if (this.p == 0) {
         return 0;
      } else {
         int var1 = this.p - 1;

         while (var1 > 0 && Character.isWhitespace(this.l.charAt(var1))) {
            var1--;
         }

         while (var1 > 0 && !Character.isWhitespace(this.l.charAt(var1 - 1))) {
            var1--;
         }

         return var1;
      }
   }

   private int C() {
      if (this.p >= this.l.length()) {
         return this.l.length();
      } else {
         int var1 = this.p;

         while (var1 < this.l.length() && !Character.isWhitespace(this.l.charAt(var1))) {
            var1++;
         }

         while (var1 < this.l.length() && Character.isWhitespace(this.l.charAt(var1))) {
            var1++;
         }

         return var1;
      }
   }

   private void D() {
      this.q = 0;
      this.r = this.l.length();
      this.p = this.l.length();
   }

   private void E() {
      if (this.H()) {
         int var1 = Math.min(this.q, this.r);
         int var2 = Math.max(this.q, this.r);
         String var3 = this.l.substring(var1, var2);
         MinecraftClient.getInstance().keyboard.setClipboard(var3);
      }
   }

   private void F() {
      String var1 = MinecraftClient.getInstance().keyboard.getClipboard();
      if (var1 != null && !var1.isEmpty()) {
         var1 = var1.replaceAll("[\\r\\n\\t]", "");
         StringBuilder var2 = new StringBuilder();

         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4 = var1.charAt(var3);
            if (this.b(var4, this.p + var2.length())) {
               var2.append(var4);
            }
         }

         var1 = var2.toString();
         if (!this.b(this.c(var1))) {
            if (this.H()) {
               this.J();
            }

            int var7 = 16 - this.l.length();
            if (var1.length() > var7) {
               var1 = var1.substring(0, var7);
            }

            if (!var1.isEmpty()) {
               this.l = this.l.substring(0, this.p) + var1 + this.l.substring(this.p);
               this.p = this.p + var1.length();
               if (this.k == InputSettingElement.InputType.b) {
                  int var8 = this.y();
                  this.l = this.d(this.l.replace(",", ""));
                  this.p = this.a(var8);
               }
            }

            this.K();
            this.v();
            this.u();
            this.q();
         }
      }
   }

   private void G() {
      if (this.H()) {
         this.E();
         this.J();
      }
   }

   private boolean H() {
      return this.q != -1 && this.r != -1 && this.q != this.r;
   }

   private void I() {
      this.q = -1;
      this.r = -1;
   }

   private void J() {
      if (this.H()) {
         int var1 = Math.min(this.q, this.r);
         int var2 = Math.max(this.q, this.r);
         this.l = this.l.substring(0, var1) + this.l.substring(var2);
         this.p = var1;
         this.I();
         if (this.k == InputSettingElement.InputType.b) {
            int var3 = this.y();
            this.l = this.d(this.l.replace(",", ""));
            this.p = this.a(var3);
         }

         this.v();
         this.u();
         this.q();
      }
   }

   private void K() {
      this.u.d(1.0);
      this.y = false;
      this.u.a(0.30000002678319987, 0.5, Easings.i);
   }

   public boolean p() {
      return this.k != InputSettingElement.InputType.c ? true : this.l.length() >= 3;
   }

   @Override
   public boolean d() {
      return this.n == null || this.n.r();
   }

   static {
      NativeMethodLookup.lookup(InputSettingElement.class, 5);
   }

   @Environment(EnvType.CLIENT)
   public static enum InputType {
      a,
      b,
      c,
      d;

      private static InputSettingElement.InputType[] a() {
         return new InputSettingElement.InputType[]{a, b, c, d};
      }
   }
}
