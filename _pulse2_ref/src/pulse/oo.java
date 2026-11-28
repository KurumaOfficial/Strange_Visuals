package pulse;

import aethereal.NativeMethodLookup;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class oo {
   private final int a;

   public oo(String var1, String var2) {
      this.compiled$init$5e8b5016$1580(var1, var2);
   }

   public static native oo a(String var0, String var1);

   private static native int a(int var0, String var1);

   public native void a();

   public native void b();

   public native int c();

   public native int a(String var1);

   static {
      NativeMethodLookup.lookup(oo.class, 1480);
   }
}
