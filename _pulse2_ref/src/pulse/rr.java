package pulse;

import aethereal.NativeMethodLookup;

public record rr() {
   private final float a;
   private final float b;
   private final float c;
   private final float d;

   public rr(float var1, float var2, float var3, float var4) {
      this.compiled$init$5e8b5076$1859(var1, var2, var3, var4);
   }

   public static native rr a(float[] var0);

   public native float a();

   public native float b();

   public native float c();

   public native float d();

   public native boolean a(float var1, float var2);

   public native rr a(float var1);

   public native rr a(rr var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native float e();

   public native float f();

   public native float g();

   public native float h();

   static {
      NativeMethodLookup.lookup(rr.class, 1729);
   }
}
