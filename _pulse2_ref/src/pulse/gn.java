package pulse;

import aethereal.NativeMethodLookup;

public final class gn {
   private static final String a = "net.spell_engine.client.SpellEngineClient";
   private static final String b = "config";
   private static final String c = "firstPersonAnimations";
   private static boolean d;
   private static boolean e;
   private static Object f;

   private gn() {
   }

   public static native void a();

   public static native boolean b();

   public static native void a(boolean var0);

   private static native Object a(Class<?> var0, String var1);

   static {
      NativeMethodLookup.lookup(gn.class, 816);
      compiled$clinit$5e8b4f1d();
   }

   private static native boolean a(String var0);
}
