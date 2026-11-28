package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Optional;

public class pa {
   private final Map<String, pb> a;
   private int b;

   public pa() {
      this.compiled$init$5e8b5027$1630();
   }

   public native void a(String var1, pb var2);

   public native Optional<pb> a(String var1);

   public native pb b(String var1);

   public native void b(String var1, pb var2);

   public native int a();

   static {
      NativeMethodLookup.lookup(pa.class, 1527);
   }
}
