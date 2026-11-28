package pulse;

import aethereal.NativeMethodLookup;
import java.io.InputStream;

public final class by {
   private static final String a = "/assets/pulse/emotes/bobj/";

   private by() {
   }

   public static native void a();

   private static native String a(String var0);

   private static native InputStream b(String var0);

   static {
      NativeMethodLookup.lookup(by.class, 265);
   }
}
