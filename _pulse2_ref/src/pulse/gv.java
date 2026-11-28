package pulse;

import aethereal.NativeMethodLookup;
import org.joml.Vector3f;

public class gv {
   private final String a;
   private final String b;
   private final Vector3f c;
   private final Vector3f d;
   private final Vector3f e;

   public gv(String var1, String var2, Vector3f var3, Vector3f var4, Vector3f var5) {
      this.compiled$init$5e8b4f25$916(var1, var2, var3, var4, var5);
   }

   public native String a();

   public native String b();

   public native Vector3f c();

   public native Vector3f d();

   public native Vector3f e();

   static {
      NativeMethodLookup.lookup(gv.class, 835);
   }
}
