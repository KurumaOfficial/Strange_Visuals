package pulse;

import aethereal.NativeMethodLookup;
import java.util.Set;
import org.slf4j.Logger;

public final class oI {
   private static final Logger a;
   private static final Set<AutoCloseable> b;

   private oI() {
   }

   static synchronized native void a(AutoCloseable var0);

   static synchronized native void b(AutoCloseable var0);

   public static native void a();

   static {
      NativeMethodLookup.lookup(oI.class, 1504);
      compiled$clinit$5e8b4ff0();
   }
}
