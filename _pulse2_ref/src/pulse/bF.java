package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;

public final class bF {
   private final List<bF.a> a;
   private final List<bF.b> b;
   private final Map<String, Integer> c;
   private final bE d;
   private final int[] e;
   private final List<String> f;
   private final float[][] g;
   private final float[] h;
   private final float[] i;

   bF(List<bF.a> var1, List<bF.b> var2) {
      this.compiled$init$5e8b4e5a$326(var1, var2);
   }

   public native bE a();

   public native int b();

   public native List<bF.b> c();

   public native int a(String var1);

   public native float[] a(int var1);

   public native float[][] a(bB var1, float var2);

   public native void a(bB var1, float var2, float[][] var3);

   private static native float a(bB.a var0, float var1, float var2);

   private static native void a(float[] var0, float[] var1, float[] var2);

   static {
      NativeMethodLookup.lookup(bF.class, 288);
   }

   static final class a {
      final int a;
      final String b;
      final int c;
      final float[] d;
      final float[] e;
      final float f;
      final float g;
      final float h;

      a(int var1, String var2, int var3, float[] var4, float[] var5) {
         this.compiled$init$68f12497$324(var1, var2, var3, var4, var5);
      }

      static {
         NativeMethodLookup.lookup(bF.a.class, 286);
      }
   }

   public static final class b {
      public final float a;
      public final float b;
      public final float c;
      public final float d;
      public final float e;
      public final float f;
      public final float g;
      public final float h;
      public final int[] i;
      public final float[] j;

      b(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int[] var9, float[] var10) {
         this.compiled$init$68f12498$325(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      }

      static {
         NativeMethodLookup.lookup(bF.b.class, 287);
      }
   }
}
