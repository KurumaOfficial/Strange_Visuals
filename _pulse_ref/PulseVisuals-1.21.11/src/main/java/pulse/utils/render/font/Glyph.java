package pulse.utils.render.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class Glyph {
   private final int a;
   private final int b;
   private final int c;
   private final int d;
   private final char e;
   private final GlyphMap f;

   public Glyph(int var1, int var2, int var3, int var4, char var5, GlyphMap var6) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.f = var6;
   }

   public int a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   public int d() {
      return this.d;
   }

   public char e() {
      return this.e;
   }

   public GlyphMap f() {
      return this.f;
   }

   public int g() {
      return this.a;
   }

   public int h() {
      return this.b;
   }

   public int i() {
      return this.c;
   }

   public int j() {
      return this.d;
   }

   public char k() {
      return this.e;
   }

   public GlyphMap l() {
      return this.f;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Glyph var2 = (Glyph)var1;
         if (this.a != var2.a) {
            return false;
         } else if (this.b != var2.b) {
            return false;
         } else if (this.c != var2.c) {
            return false;
         } else if (this.d != var2.d) {
            return false;
         } else if (this.e != var2.e) {
            return false;
         } else {
            return this.f != null ? this.f.equals(var2.f) : var2.f == null;
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.a;
      var1 = 31 * var1 + this.b;
      var1 = 31 * var1 + this.c;
      var1 = 31 * var1 + this.d;
      var1 = 31 * var1 + this.e;
      return 31 * var1 + (this.f != null ? this.f.hashCode() : 0);
   }

   @Override
   public String toString() {
      return "Glyph{u=" + this.a + ", v=" + this.b + ", width=" + this.c + ", height=" + this.d + ", value=" + this.e + ", owner=" + this.f + "}";
   }
}
