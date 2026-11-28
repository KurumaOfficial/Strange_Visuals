package pulse;

import aethereal.NativeMethodLookup;
import org.jspecify.annotations.Nullable;

public final class oU implements AutoCloseable {
   private static final boolean a;
   private static int b;
   private static int c;
   private static int d;
   private static int e;
   private final boolean f;
   private final boolean g;
   private boolean h;

   private oU(boolean var1, boolean var2) {
      this.compiled$init$5e8b4ffc$1622(var1, var2);
   }

   @Nullable
   public static native oU a(String var0);

   public native oU a(int var1, int var2, int var3);

   public native oU a();

   public native oU a(int var1);

   @Override
   public native void close();

   private static native void b();

   private static native void c();

   static {
      NativeMethodLookup.lookup(oU.class, 1520);
      compiled$clinit$5e8b4ffc();
   }
}
