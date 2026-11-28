package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;

public final class rC {
   private static final String[] a;
   private static final int b = 1500;
   private static final int c = 150;
   private static final int d = 443;
   private static final Logger e;
   private static final CompletableFuture<rC.a> f;
   private static final AtomicBoolean g;
   private static volatile List<String> h;
   private static final Object i;

   private rC() {
   }

   public static native List<String> a();

   public static native String b();

   public static native rC.a c();

   static {
      NativeMethodLookup.lookup(rC.class, 1750);
      compiled$clinit$5e8b5047();
   }

   private static native rC.a d();

   private static native List<String> a(int var0);

   public record a() {
      private final String a;
      private final String b;

      public a(String var1, String var2) {
         this.compiled$init$68f85f44$1878(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      static {
         NativeMethodLookup.lookup(rC.a.class, 1749);
      }
   }
}
