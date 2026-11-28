package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public final class bE {
   private final int a;
   private final float[] b;
   private final int[] c;
   private final float[] d;
   private final int e;
   private final int[] f;
   private final float[] g;
   private final float[] h;
   private final float[] i;
   private final float[] j;
   private final int[] k;
   private final int l;
   private final int[] m;
   private final float[] n;
   private final float[] o;
   private final float[] p;

   public static native bE a(List<bF.b> var0);

   private bE(List<bF.b> var1) {
      this.compiled$init$5e8b4e59$323(var1);
   }

   public native int[] a();

   public native int b();

   public native int[] c();

   public native float[] d();

   public native int e();

   public native float[] f();

   public native float[] g();

   private static native int[] a(List<bF.b> var0, int[] var1, int var2, int var3);

   private static native boolean b(List<bF.b> var0, int[] var1, int var2, int var3);

   private static native boolean a(bF.b var0, bF.b var1);

   public native void a(float[][] var1);

   public native int h();

   public native int[] i();

   public native float[] j();

   public native float[] k();

   public native float[] l();

   public native float[] m();

   static {
      NativeMethodLookup.lookup(bE.class, 285);
   }

   private record a() {
      private final int a;
      private final float b;
      private final float c;
      private final float d;

      private a(int var1, float var2, float var3, float var4) {
         this.compiled$init$68f120d6$321(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native float b();

      public native float c();

      public native float d();

      static {
         NativeMethodLookup.lookup(bE.a.class, 283);
      }
   }

   private static final class b {
      private final bF.b a;
      private final int b;

      b(bF.b var1) {
         this.compiled$init$68f120d7$322(var1);
      }

      @Override
      public native int hashCode();

      @Override
      public native boolean equals(Object var1);

      static {
         NativeMethodLookup.lookup(bE.b.class, 284);
      }
   }
}
