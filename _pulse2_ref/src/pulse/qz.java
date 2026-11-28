package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Supplier;

public class qz extends qK<Boolean> {
   public qz(String var1, String var2, boolean var3) {
      super(var1, var2, var3);
   }

   public qz(String var1, boolean var2) {
      this(var1, "", var2);
   }

   public native boolean d();

   public native void a(boolean var1);

   public native void e();

   public native qz a(Supplier<Boolean> var1);

   static {
      NativeMethodLookup.lookup(qz.class, 1652);
   }
}
