package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.Set;

public final class aP {
   private static final Set<Integer> a;
   private static boolean b;

   private aP() {
   }

   public static native boolean a(int var0);

   public static native void a(int var0, boolean var1);

   public static native boolean a(int var0, String var1);

   private static native int a(String var0);

   private static native Path a();

   private static native void b();

   private static native void c();

   static {
      NativeMethodLookup.lookup(aP.class, 178);
      compiled$clinit$5e8b4e45();
   }
}
