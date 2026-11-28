package pulse;

import aethereal.NativeMethodLookup;
import java.lang.reflect.Field;
import java.util.function.Supplier;

public final class gp {
   private static final String a = "entityculling";
   private static final String b = "dev.tr7zw.entityculling.EntityCullingModBase";
   private static volatile boolean c;
   private static volatile boolean d;
   private static volatile boolean e;
   private static volatile Field f;
   private static volatile Field g;

   private gp() {
   }

   public static native void a();

   public static native <T> T a(Supplier<T> var0);

   private static native void b();

   private static native boolean c();

   private static native Object d() throws ReflectiveOperationException;

   private static native Field a(Object var0) throws ReflectiveOperationException;

   static {
      NativeMethodLookup.lookup(gp.class, 818);
   }
}
