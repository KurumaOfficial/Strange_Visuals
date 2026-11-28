package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;

public final class bB {
   final Map<String, List<bB.a>> a;
   private final String b;
   private float c;
   private final Map<bF, bB.a[]> d;

   bB(String var1) {
      this.compiled$init$5e8b4e56$314(var1);
   }

   public native String a();

   public native float b();

   native List<bB.a> a(String var1);

   native void a(float var1);

   native bB.a[] a(bF var1, List<String> var2);

   static {
      NativeMethodLookup.lookup(bB.class, 276);
   }

   static final class a {
      final String a;
      final int b;
      final List<bB.b> c;
      private bB.b[] d;
      private float[] e;

      a(String var1, int var2) {
         this.compiled$init$68f11593$312(var1, var2);
      }

      native void a();

      native float a(float var1, float var2);

      private static native float a(float var0, float var1, float var2, float var3, float var4);

      static {
         NativeMethodLookup.lookup(bB.a.class, 274);
      }
   }

   static final class b {
      final float a;
      final float b;
      final String c;
      final boolean d;
      final boolean e;
      final boolean f;
      final float g;
      final float h;
      final float i;
      final float j;

      b(String[] var1) {
         this.compiled$init$68f11594$313(var1);
      }

      static {
         NativeMethodLookup.lookup(bB.b.class, 275);
      }
   }
}
