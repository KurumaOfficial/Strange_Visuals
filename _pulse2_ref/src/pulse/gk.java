package pulse;

import aethereal.NativeMethodLookup;
import java.lang.reflect.Method;

public final class gk {
   private static volatile boolean a;
   private static Object b;
   private static Method c;

   private gk() {
   }

   public static native boolean a();

   public static native Boolean b();

   private static native Method c();

   private static native void a(String var0);

   static {
      NativeMethodLookup.lookup(gk.class, 811);
   }
}
