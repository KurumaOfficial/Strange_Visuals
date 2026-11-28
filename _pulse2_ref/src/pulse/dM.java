package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public final class dM {
   private final dM.b a;
   private final String b;
   private final BooleanSupplier c;
   private final Consumer<Boolean> d;
   private final IntSupplier e;
   private final IntConsumer f;
   private BooleanSupplier g;
   private dM.a h;

   public static native dM a(String var0, dM.a var1);

   public native dM.a a();

   private dM(dM.b var1, String var2, BooleanSupplier var3, Consumer<Boolean> var4, IntSupplier var5, IntConsumer var6) {
      this.compiled$init$5e8b4e9f$515(var1, var2, var3, var4, var5, var6);
   }

   public static native dM a(String var0, BooleanSupplier var1, Consumer<Boolean> var2);

   public static native dM a(String var0, IntSupplier var1, IntConsumer var2);

   public native dM a(BooleanSupplier var1);

   public native dM.b b();

   public native String c();

   public native boolean d();

   public native boolean e();

   public native void f();

   public native int g();

   public native void a(int var1);

   static {
      NativeMethodLookup.lookup(dM.class, 468);
   }

   public interface a {
      String a();

      void a(int var1, int var2);

      void b();
   }

   public static enum b {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(dM.b.class, 466);
         compiled$clinit$68f2279d();
      }
   }

   public record c() {
      private final String a;
      private final String b;
      private final List<dM> c;

      public c(String var1, String var2, List<dM> var3) {
         this.compiled$init$68f2279e$514(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native List<dM> c();

      static {
         NativeMethodLookup.lookup(dM.c.class, 467);
      }
   }
}
