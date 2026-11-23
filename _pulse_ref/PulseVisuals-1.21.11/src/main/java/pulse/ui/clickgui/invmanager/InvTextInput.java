package pulse.ui.clickgui.invmanager;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.KbColors;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class InvTextInput {
   private static final int a = 12;
   private static final float b = 6.0F;
   private final String c;
   private String d = "";
   private int e = 0;
   private int f = -1;
   private boolean g;
   private final Animation h = new Animation();
   private boolean i = true;

   public InvTextInput(String var1) {
      this.c = var1;
      this.h.d(1.0);
   }

   public void a(boolean var1) {
      if (var1 && !this.g) {
         this.e = this.d.length();
         this.g();
      }

      this.g = var1;
   }

   public boolean a() {
      return this.g;
   }

   public String b() {
      return this.d;
   }

   public void c() {
      this.d = "";
      this.e = 0;
      this.g();
   }

   public void a(String var1) {
      String var2 = var1 == null ? "" : var1;
      if (var2.length() > 20) {
         var2 = var2.substring(0, 20);
      }

      this.d = var2;
      this.e = this.d.length();
      this.g();
   }

   private boolean d() {
      return this.f >= 0 && this.f != this.e;
   }

   private int e() {
      return Math.min(this.e, this.f);
   }

   private int f() {
      return Math.max(this.e, this.f);
   }

   private void g() {
      this.f = -1;
   }

   private void h() {
      int var1 = this.e();
      int var2 = this.f();
      this.d = this.d.substring(0, var1) + this.d.substring(var2);
      this.e = var1;
      this.g();
   }

   private boolean b(char var1) {
      return Character.isLetterOrDigit(var1) || var1 == ' ' || var1 == '_' || var1 == '-';
   }

   private void b(String var1) {
      if (this.d()) {
         this.h();
      }

      StringBuilder var2 = new StringBuilder();

      for (char var6 : var1.toCharArray()) {
         if (this.b(var6) && this.d.length() + var2.length() < 20) {
            var2.append(var6);
         }
      }

      if (var2.length() != 0) {
         this.d = this.d.substring(0, this.e) + var2 + this.d.substring(this.e);
         this.e = this.e + var2.length();
      }
   }

   public boolean a(char var1) {
      if (this.g && this.b(var1)) {
         this.b(String.valueOf(var1));
         return true;
      } else {
         return false;
      }
   }

   public boolean a(int var1, int var2) {
      if (!this.g) {
         return false;
      } else {
         boolean var3 = (var2 & 2) != 0;
         boolean var4 = (var2 & 1) != 0;
         if (var3) {
            switch (var1) {
               case 65:
                  this.f = 0;
                  this.e = this.d.length();
                  return true;
               case 67:
                  this.i();
                  return true;
               case 86:
                  this.j();
                  return true;
               case 88:
                  if (this.d()) {
                     this.i();
                     this.h();
                  }

                  return true;
            }
         }

         switch (var1) {
            case 259:
               if (this.d()) {
                  this.h();
               } else if (this.e > 0) {
                  this.d = this.d.substring(0, this.e - 1) + this.d.substring(this.e);
                  this.e--;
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
               if (this.d()) {
                  this.h();
               } else if (this.e < this.d.length()) {
                  this.d = this.d.substring(0, this.e) + this.d.substring(this.e + 1);
               }

               return true;
            case 262:
               this.a(var3 ? this.b(this.e) : Math.min(this.d.length(), this.e + 1), var4);
               return true;
            case 263:
               this.a(var3 ? this.a(this.e) : Math.max(0, this.e - 1), var4);
               return true;
            case 268:
               this.a(0, var4);
               return true;
            case 269:
               this.a(this.d.length(), var4);
               return true;
         }
      }
   }

   private void a(int var1, boolean var2) {
      if (var2) {
         if (this.f < 0) {
            this.f = this.e;
         }

         this.e = var1;
         if (this.f == this.e) {
            this.g();
         }
      } else {
         this.e = var1;
         this.g();
      }
   }

   private int a(int var1) {
      int var2 = var1;

      while (var2 > 0 && this.d.charAt(var2 - 1) == ' ') {
         var2--;
      }

      while (var2 > 0 && this.d.charAt(var2 - 1) != ' ') {
         var2--;
      }

      return var2;
   }

   private int b(int var1) {
      int var2 = var1;
      int var3 = this.d.length();

      while (var2 < var3 && this.d.charAt(var2) == ' ') {
         var2++;
      }

      while (var2 < var3 && this.d.charAt(var2) != ' ') {
         var2++;
      }

      return var2;
   }

   private void i() {
      if (this.d()) {
         MinecraftClient.getInstance().keyboard.setClipboard(this.d.substring(this.e(), this.f()));
      }
   }

   private void j() {
      String var1 = MinecraftClient.getInstance().keyboard.getClipboard();
      if (var1 != null && !var1.isEmpty()) {
         this.b(var1.replaceAll("[\\r\\n\\t]", ""));
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.a[12];
      float var8 = var3 + 6.0F;
      float var9 = KbUtil.a(var7);
      float var10 = var4 + (var5 - var9) / 2.0F;
      Color var11 = KbUtil.b(KbColors.e, var6);
      Color var12 = KbUtil.b(KbColors.f, var6);
      if (!this.g && this.d.isEmpty()) {
         var7.a(this.c, var8, var10, var11, var1);
      } else {
         if (this.d()) {
            float var13 = var8 + var7.a(this.d.substring(0, this.e()));
            float var14 = var8 + var7.a(this.d.substring(0, this.f()));
            var2.a(var13, var10 - 1.0F, var14 - var13, var9 + 2.0F, KbUtil.a(KbColors.d, var6 * 0.45F), var1);
         }

         var7.a(this.d, var8, var10, var12, var1);
         if (this.g && !this.d()) {
            this.h.a();
            if (this.h.d()) {
               this.i = !this.i;
               this.h.a(this.i ? 1.0 : 0.15000008947362145, 0.5, Easings.i);
            }

            float var16 = (float)this.h.j();
            if (var16 > 0.2F) {
               float var17 = var8 + var7.a(this.d.substring(0, this.e));
               Color var15 = KbUtil.b(KbColors.f, var6 * var16);
               var2.a(var17 + 0.5F, var10, 0.5F, var9, var15, var1);
            }
         }
      }
   }
}
