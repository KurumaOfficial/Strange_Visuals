package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;
import java.util.function.BooleanSupplier;

public final class rj {
   private static final rj b;
   public static final long a = 15000L;
   private final Map<Integer, rj.a> c;
   private volatile BooleanSupplier d;

   private rj() {
      this.compiled$init$5e8b506e$1845();
   }

   public static native rj a();

   public native void a(int var1, float var2, float var3, float var4);

   public native void a(BooleanSupplier var1);

   public native rj.a a(int var1, String var2);

   public native rj.a a(int var1, String var2, boolean var3);

   private static native ri.a a(String var0);

   public native void a(Set<Integer> var1);

   public native void b();

   static {
      NativeMethodLookup.lookup(rj.class, 1715);
      compiled$clinit$5e8b506e();
   }

   public record a() {
      private final float a;
      private final float b;
      private final float c;
      private final long d;

      public a(float var1, float var2, float var3, long var4) {
         this.compiled$init$68f8f1ab$1844(var1, var2, var3, var4);
      }

      public native boolean a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native float b();

      public native float c();

      public native float d();

      public native long e();

      static {
         NativeMethodLookup.lookup(rj.a.class, 1714);
      }
   }
}
