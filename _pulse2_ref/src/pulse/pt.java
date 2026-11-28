package pulse;

import aethereal.NativeMethodLookup;

public final class pt {
   private static final float d = (float) Math.PI;
   private static final float e = (float) (Math.PI * 2);
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   private static final float[][] f;
   private static final int g = 8;
   private static final int h = 4;

   private pt() {
   }

   public static native void a(pn var0, pt.a var1, float var2, float var3, float var4, float var5, float var6, float var7, float[] var8, float[] var9);

   private static native void a(pn var0, float var1, float var2, float var3, float var4, float var5, float var6);

   private static native float a(float var0, float var1);

   private static native float a(float var0);

   private static native float a(float var0, float var1, float var2);

   private static native float b(float var0);

   private static native float c(float var0);

   private static native float d(float var0);

   static {
      NativeMethodLookup.lookup(pt.class, 1548);
      compiled$clinit$5e8b503a();
   }

   public interface a {
      void draw(int var1, pn var2, boolean var3);
   }
}
