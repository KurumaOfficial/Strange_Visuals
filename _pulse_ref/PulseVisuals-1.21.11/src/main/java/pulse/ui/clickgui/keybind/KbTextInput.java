package pulse.ui.clickgui.keybind;

import java.awt.Color;
import java.util.IdentityHashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.features.modules.Module;
import pulse.features.modules.ModuleRegistry;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class KbTextInput {
   private static final int a = 12;
   private static final float b = 6.0F;
   private static final float c = 6.0F;
   private static final int d = 256;
   private static final int e = 64;
   private final boolean f;
   private final String g;
   private String h = "";
   private int i = 0;
   private int j = -1;
   private boolean k;
   private final Animation l = new Animation();
   private boolean m = true;
   private String n;
   private Module o;
   private boolean p = false;
   private static Map<Module, String> q;
   private int r;
   private int s;
   private String t = "";
   private String u;
   private int v = -1;
   private float w = -1.0F;

   public KbTextInput(boolean var1, String var2) {
      this.f = var1;
      this.g = var2;
      this.l.d(1.0);
   }

   public void a(boolean var1) {
      if (var1 && !this.k) {
         this.i = this.h.length();
         this.j();
      }

      this.k = var1;
   }

   public boolean a() {
      return this.k;
   }

   public String b() {
      return this.h;
   }

   public boolean c() {
      return this.h.isEmpty();
   }

   private boolean g() {
      return this.j >= 0 && this.j != this.i;
   }

   private int h() {
      return Math.min(this.i, this.j);
   }

   private int i() {
      return Math.max(this.i, this.j);
   }

   private void j() {
      this.j = -1;
   }

   private void k() {
      int var1 = this.h();
      int var2 = this.i();
      this.h = this.h.substring(0, var1) + this.h.substring(var2);
      this.i = var1;
      this.j();
   }

   private boolean b(char var1) {
      if (var1 < ' ' || var1 == 127) {
         return false;
      } else {
         return this.f ? true : Character.isLetterOrDigit(var1) || var1 == ' ';
      }
   }

   private int l() {
      return this.f ? 256 : 64;
   }

   public boolean a(char var1) {
      if (this.k && this.b(var1)) {
         int var2 = this.h.length() - (this.g() ? this.i() - this.h() : 0);
         if (var2 >= this.l()) {
            return false;
         } else {
            if (this.g()) {
               this.k();
            }

            this.h = this.h.substring(0, this.i) + var1 + this.h.substring(this.i);
            this.i++;
            return true;
         }
      } else {
         return false;
      }
   }

   public boolean a(int var1, int var2) {
      if (!this.k) {
         return false;
      } else {
         boolean var3 = (var2 & 2) != 0;
         boolean var4 = (var2 & 1) != 0;
         if (var3) {
            switch (var1) {
               case 65:
                  this.j = 0;
                  this.i = this.h.length();
                  return true;
               case 67:
                  this.m();
                  return true;
               case 86:
                  this.n();
                  return true;
               case 88:
                  if (this.g()) {
                     this.m();
                     this.k();
                  }

                  return true;
            }
         }

         switch (var1) {
            case 259:
               if (this.g()) {
                  this.k();
               } else if (this.i > 0) {
                  this.h = this.h.substring(0, this.i - 1) + this.h.substring(this.i);
                  this.i--;
               }

               return true;
            case 260:
            case 264:
            case 265:
            case 266:
            case 267:
            default:
               return false;
            case 261:
               if (this.g()) {
                  this.k();
               } else if (this.i < this.h.length()) {
                  this.h = this.h.substring(0, this.i) + this.h.substring(this.i + 1);
               }

               return true;
            case 262:
               this.a(var3 ? this.b(this.i) : Math.min(this.h.length(), this.i + 1), var4);
               return true;
            case 263:
               this.a(var3 ? this.a(this.i) : Math.max(0, this.i - 1), var4);
               return true;
            case 268:
               this.a(0, var4);
               return true;
            case 269:
               this.a(this.h.length(), var4);
               return true;
         }
      }
   }

   private void a(int var1, boolean var2) {
      if (var2) {
         if (this.j < 0) {
            this.j = this.i;
         }

         this.i = var1;
         if (this.j == this.i) {
            this.j();
         }
      } else {
         this.i = var1;
         this.j();
      }
   }

   private int a(int var1) {
      int var2 = var1;

      while (var2 > 0 && this.h.charAt(var2 - 1) == ' ') {
         var2--;
      }

      while (var2 > 0 && this.h.charAt(var2 - 1) != ' ') {
         var2--;
      }

      return var2;
   }

   private int b(int var1) {
      int var2 = var1;
      int var3 = this.h.length();

      while (var2 < var3 && this.h.charAt(var2) == ' ') {
         var2++;
      }

      while (var2 < var3 && this.h.charAt(var2) != ' ') {
         var2++;
      }

      return var2;
   }

   private void m() {
      if (this.g()) {
         MinecraftClient.getInstance().keyboard.setClipboard(this.h.substring(this.h(), this.i()));
      }
   }

   private void n() {
      String var1 = MinecraftClient.getInstance().keyboard.getClipboard();
      if (var1 != null && !var1.isEmpty()) {
         var1 = var1.replaceAll("[\\r\\n\\t]", "");
         StringBuilder var2 = new StringBuilder();

         for (char var6 : var1.toCharArray()) {
            if (this.b(var6)) {
               var2.append(var6);
            }
         }

         if (var2.length() != 0) {
            if (this.g()) {
               this.k();
            }

            int var8 = this.l() - this.h.length();
            if (var8 > 0) {
               if (var2.length() > var8) {
                  var2.setLength(var8);
               }

               this.h = this.h.substring(0, this.i) + var2 + this.h.substring(this.i);
               this.i = this.i + var2.length();
            }
         }
      }
   }

   private static String a(String var0) {
      return var0.toLowerCase().replace(" ", "");
   }

   public Module d() {
      if (this.f) {
         return null;
      } else if (this.p && this.h.equals(this.n)) {
         return this.o;
      } else {
         this.n = this.h;
         this.o = this.o();
         this.p = true;
         return this.o;
      }
   }

   private Module o() {
      if (this.h.isEmpty()) {
         return null;
      } else {
         String var1 = a(this.h);
         if (var1.isEmpty()) {
            return null;
         } else {
            Module var2 = null;
            Module var3 = null;

            for (Module var5 : ModuleRegistry.b()) {
               String var6 = a(var5);
               if (var6.equals(var1)) {
                  return var5;
               }

               if (var6.startsWith(var1)) {
                  if (var2 == null || var5.g().length() < var2.g().length()) {
                     var2 = var5;
                  }
               } else if (var3 == null && var6.contains(var1)) {
                  var3 = var5;
               }
            }

            return var2 != null ? var2 : var3;
         }
      }
   }

   private static String a(Module var0) {
      Map<Module, String> var1 = q;
      if (var1 == null) {
         var1 = new IdentityHashMap<>();

         for (Module var3 : ModuleRegistry.b()) {
            var1.put(var3, a(var3.g()));
         }

         q = (Map<Module, String>)var1;
      }

      String var4 = (String)var1.get(var0);
      return var4 != null ? var4 : a(var0.g());
   }

   public boolean e() {
      Module var1 = this.d();
      if (var1 == null) {
         return false;
      } else {
         this.h = var1.g();
         this.i = this.h.length();
         this.j();
         return true;
      }
   }

   public String f() {
      if (this.f) {
         return this.h.trim();
      } else {
         Module var1 = this.d();
         return var1 != null ? var1.g() : this.h.trim();
      }
   }

   private void a(FontRenderer var1, float var2) {
      if (this.v != this.i || this.w != var2 || !this.h.equals(this.u)) {
         int var3 = this.h.length();
         if (this.r > var3) {
            this.r = var3;
         }

         if (this.i < this.r) {
            this.r = this.i;
         }

         this.r = Math.max(this.r, this.a(var1, this.i, var2));
         this.r = Math.min(this.r, this.a(var1, var3, var2));
         this.s = this.b(var1, this.r, var2);
         this.t = this.h.substring(this.r, this.s);
         this.u = this.h;
         this.v = this.i;
         this.w = var2;
      }
   }

   private int a(FontRenderer var1, int var2, float var3) {
      int var4 = 0;
      int var5 = var2;

      while (var4 < var5) {
         int var6 = var4 + var5 >>> 1;
         if (var1.a(this.h.substring(var6, var2)) <= var3) {
            var5 = var6;
         } else {
            var4 = var6 + 1;
         }
      }

      return var4;
   }

   private int b(FontRenderer var1, int var2, float var3) {
      int var4 = var2;
      int var5 = this.h.length();

      while (var4 < var5) {
         int var6 = var4 + var5 + 1 >>> 1;
         if (var1.a(this.h.substring(var2, var6)) <= var3) {
            var4 = var6;
         } else {
            var5 = var6 - 1;
         }
      }

      return var4;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, float var7) {
      FontRenderer var8 = Fonts.a[12];
      float var9 = var3 + 6.0F;
      float var10 = KbUtil.a(var8, "A");
      float var11 = var4 + (var6 - var10) / 2.0F;
      Color var12 = KbUtil.b(KbColors.e, var7);
      Color var13 = KbUtil.b(KbColors.f, var7);
      float var14 = Math.max(0.0F, var5 - 6.0F - 6.0F);
      if (!this.k && this.h.isEmpty()) {
         var8.a(KbUtil.a(var8, this.g, var14), var9, var11, var12, var1);
      } else {
         float var15 = var9;
         if (this.f) {
            var8.a("/", var9, var11, var12, var1);
            float var16 = var8.a("/");
            var15 = var9 + var16;
            var14 = Math.max(0.0F, var14 - var16);
         }

         this.a(var8, var14);
         int var21 = this.r;
         if (this.g()) {
            int var17 = Math.max(this.h(), var21);
            int var18 = Math.min(this.i(), this.s);
            if (var18 > var17) {
               float var19 = var15 + var8.a(this.h.substring(var21, var17));
               float var20 = var15 + var8.a(this.h.substring(var21, var18));
               var2.a(var19, var11 - 1.0F, var20 - var19, var10 + 2.0F, KbUtil.a(KbColors.d, var7 * 0.45F), var1);
            }
         }

         var8.a(this.t, var15, var11, var13, var1);
         if (!this.f && this.s == this.h.length()) {
            Module var22 = this.d();
            if (var22 != null) {
               String var24 = var22.g();
               if (var24.toLowerCase().startsWith(this.h.toLowerCase()) && var24.length() > this.h.length()) {
                  float var26 = var8.a(this.t);
                  String var28 = KbUtil.a(var8, var24.substring(this.h.length()), var14 - var26);
                  if (!var28.isEmpty()) {
                     var8.a(var28, var15 + var26, var11, var12, var1);
                  }
               }
            }
         }

         if (this.k && !this.g()) {
            this.l.a();
            if (this.l.d()) {
               this.m = !this.m;
               this.l.a(this.m ? 1.0 : 0.1500000896872736, 0.5, Easings.i);
            }

            float var23 = (float)this.l.j();
            if (var23 > 0.2F) {
               int var25 = Math.max(var21, Math.min(this.i, this.s));
               float var27 = var15 + var8.a(this.h.substring(var21, var25));
               Color var29 = KbUtil.b(KbColors.f, var7 * var23);
               var2.a(var27 + 0.5F, var11, 0.5F, var10, var29, var1);
            }
         }
      }
   }
}
