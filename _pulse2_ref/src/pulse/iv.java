package pulse;

import aethereal.NativeMethodLookup;
import java.util.Set;
import meteordevelopment.orbit.EventHandler;

@io(
   a = true
)
public class iv extends in implements jY {
   private static final long a = 1000L;
   private final Set<Integer> b;
   private long c;

   public iv() {
      this.compiled$init$5e8b4f63$1145();
   }

   @EventHandler
   public native void a(cr var1);

   private static native String a(long var0);

   private native void a(String var1, String var2);

   static {
      NativeMethodLookup.lookup(iv.class, 1058);
   }
}
