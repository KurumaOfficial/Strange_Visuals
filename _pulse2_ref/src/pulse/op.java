package pulse;

import aethereal.NativeMethodLookup;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class op {
   private static final op a;
   private long b;
   private int c;
   private int d;
   private volatile op.a e;

   private op() {
      this.compiled$init$5e8b5017$1582();
   }

   public static native op a();

   public native void a(int var1, int var2);

   public native void a(int var1);

   public native void b();

   public native op.a c();

   static {
      NativeMethodLookup.lookup(op.class, 1482);
      compiled$clinit$5e8b5017();
   }

   @Environment(EnvType.CLIENT)
   public record a() {
      private final long a;
      private final int b;
      private final int c;

      public a(long var1, int var3, int var4) {
         this.compiled$init$68f7ab14$1581(var1, var3, var4);
      }

      public native double a();

      public native double b();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native long c();

      public native int d();

      public native int e();

      static {
         NativeMethodLookup.lookup(op.a.class, 1481);
      }
   }
}
