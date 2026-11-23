package pulse.utils.render.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class DrawEntry {
   private final float a;
   private final float b;
   private final int c;
   private final Glyph d;

   public DrawEntry(float var1, float var2, int var3, Glyph var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   public float a() {
      return this.a;
   }

   public float b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   public Glyph d() {
      return this.d;
   }

   public float e() {
      return this.a;
   }

   public float f() {
      return this.b;
   }

   public int g() {
      return this.c;
   }

   public Glyph h() {
      return this.d;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         DrawEntry var2 = (DrawEntry)var1;
         if (Float.compare(var2.a, this.a) != 0) {
            return false;
         } else if (Float.compare(var2.b, this.b) != 0) {
            return false;
         } else if (this.c != var2.c) {
            return false;
         } else {
            return this.d != null ? this.d.equals(var2.d) : var2.d == null;
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.a != 0.0F ? Float.floatToIntBits(this.a) : 0;
      var1 = 31 * var1 + (this.b != 0.0F ? Float.floatToIntBits(this.b) : 0);
      var1 = 31 * var1 + this.c;
      return 31 * var1 + (this.d != null ? this.d.hashCode() : 0);
   }

   @Override
   public String toString() {
      return "DrawEntry{atX=" + this.a + ", atY=" + this.b + ", color=" + this.c + ", toDraw=" + this.d + "}";
   }
}
