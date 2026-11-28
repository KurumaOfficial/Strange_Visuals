package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class qv {
   private static final int a = 50;
   private static final int b = 51;
   private static final qv c;
   private final CopyOnWriteArrayList<qv.a> d;
   private volatile boolean e;

   public static native qv a();

   private qv() {
      this.compiled$init$5e8b505b$1753();
   }

   public native List<qv.a> b();

   public native void c();

   public native void d();

   private native void g();

   static {
      NativeMethodLookup.lookup(qv.class, 1648);
      compiled$clinit$5e8b505b();
   }

   public record a() {
      private final String a;
      private final String b;
      private final qs c;

      public a(String var1, String var2, qs var3) {
         this.compiled$init$68f8aa58$1752(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native qs c();

      static {
         NativeMethodLookup.lookup(qv.a.class, 1647);
      }
   }
}
