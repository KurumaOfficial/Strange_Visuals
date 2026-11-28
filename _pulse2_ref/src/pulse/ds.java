package pulse;

import aethereal.NativeMethodLookup;

public final class ds {
   private static ds.a a;

   public static native ds.a a();

   public static native boolean a(ds.a var0);

   public static native void b(ds.a var0);

   public static native void b();

   private static native void a(ds.a var0, boolean var1);

   private ds() {
   }

   static {
      NativeMethodLookup.lookup(ds.class, 432);
   }

   public interface a {
      boolean a(int var1, int var2);

      default boolean a(int var1, int var2, int var3) {
         return this.a(var1, var3);
      }

      default void b(int var1, int var2, int var3) {
      }

      boolean a(char var1);

      default boolean b(int var1) {
         return false;
      }

      default boolean f() {
         return false;
      }

      boolean d();

      default boolean g() {
         return true;
      }
   }
}
