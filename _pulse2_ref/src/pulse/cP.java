package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;

public record cP() {
   private final Color a;
   private final Color b;
   private final Color c;
   private final Color d;

   public cP(Color var1, Color var2, Color var3, Color var4) {
      this.compiled$init$5e8b4e83$407(var1, var2, var3, var4);
   }

   public static native cP a(Color var0);

   public native Color a(boolean var1, boolean var2);

   public native Color a(boolean var1, float var2);

   public native Color a(float var1, float var2);

   public native Color a(cP var1, float var2, float var3);

   private static native Color a(Color var0, Color var1, float var2);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Color a();

   public native Color b();

   public native Color c();

   public native Color d();

   static {
      NativeMethodLookup.lookup(cP.class, 358);
   }
}
