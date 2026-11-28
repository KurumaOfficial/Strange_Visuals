package pulse;

import aethereal.NativeMethodLookup;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.IntConsumer;

public final class nD {
   static final int a;
   private static final AtomicInteger b;
   private static final ExecutorService c;

   private nD() {
   }

   private static native int a();

   public static native nD.a a(IntConsumer var0);

   static {
      NativeMethodLookup.lookup(nD.class, 1436);
      compiled$clinit$5e8b4fcc();
   }

   public static final class a {
      final IntConsumer a;
      final AtomicInteger b;
      final AtomicInteger c;
      final AtomicReference<Throwable> d;
      volatile int e;
      volatile int f;

      a(IntConsumer var1) {
         this.compiled$init$68f69189$1529(var1);
      }

      native void a();

      public native void a(int var1);

      public native Throwable b(int var1);

      private native void c(int var1);

      native void b();

      static {
         NativeMethodLookup.lookup(nD.a.class, 1435);
      }
   }
}
