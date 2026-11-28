package pulse;

import aethereal.NativeMethodLookup;
import org.json.JSONObject;

public record S() {
   private final boolean a;
   private final String b;

   public S(boolean var1, String var2) {
      this.compiled$init$72889f5d$87(var1, var2);
   }

   public static native S a(JSONObject var0);

   public static native S a(String var0);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native boolean a();

   public native String b();

   static {
      NativeMethodLookup.lookup(S.class, 85);
   }
}
