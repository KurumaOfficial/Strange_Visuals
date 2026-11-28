package pulse;

import aethereal.NativeMethodLookup;
import org.joml.Vector3f;

public record fU() {
   private final fR a;
   private final fR b;
   private final fR c;

   public fU(fR var1, fR var2, fR var3) {
      this.compiled$init$5e8b4ee5$823(var1, var2, var3);
   }

   public native boolean a();

   public native Vector3f a(Vector3f var1, float var2);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native fR b();

   public native fR c();

   public native fR d();

   static {
      NativeMethodLookup.lookup(fU.class, 767);
   }
}
