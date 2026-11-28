package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public abstract class qg {
   public static final int a = 1;
   public static final int b = 2;
   public static final int c = 3;
   public static final int d = 4;
   public static final int e = 5;
   public static final int f = 6;
   public static final int g = 7;
   public static final int h = 8;
   public static final int i = 9;
   public static final int j = 10;
   public static final int k = 11;
   public static final int l = 15;
   public static final int m = 16;
   protected static final float n = 0.9F;
   private static final float q = 13.0F;
   protected static final float o = 24.0F;
   protected final qf p;
   private final List<float[]> r;

   protected qg(qf var1) {
      this.compiled$init$5e8b504c$1731(var1);
   }

   public abstract float a();

   protected abstract void a(float var1, float[] var2);

   public final native void b(float var1, float[] var2);

   public native qf b();

   protected native void a(float var1, int var2, float var3);

   public native int c();

   public native float a(int var1);

   public native int b(int var1);

   public native float c(int var1);

   protected native void a(float[] var1, boolean var2);

   static {
      NativeMethodLookup.lookup(qg.class, 1626);
   }
}
