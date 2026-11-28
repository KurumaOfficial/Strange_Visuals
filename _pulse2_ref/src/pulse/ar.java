package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Consumer;

public final class ar {
   public static final String a = "PulseBrowser/1.0";
   private static final String b = "/auth/game";
   private static final String c = "https://127.0.0.1";
   private static final String d = "pulse-external";

   public static native void a(Consumer<String> var0);

   public static native void b(Consumer<String> var0);

   public static native String a(String var0, String var1);

   public static native boolean a(String var0);

   static native boolean b(String var0);

   public static native String c(String var0);

   private ar() {
   }

   static {
      NativeMethodLookup.lookup(ar.class, 144);
   }
}
