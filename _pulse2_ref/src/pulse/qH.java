package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Supplier;

public class qH extends qK<Float> {
   private final float a;
   private final float b;
   private final float c;

   public qH(String var1, String var2, float var3, float var4, float var5, float var6) {
      super(var1, var2, var3);
      this.compiled$init$5e8b502d$1782(var1, var2, var3, var4, var5, var6);
   }

   public qH(String var1, float var2, float var3, float var4, float var5) {
      this(var1, "", var2, var3, var4, var5);
   }

   public qH(String var1, float var2, float var3, float var4) {
      this(var1, "", var2, var3, var4, 0.1F);
   }

   public native float d();

   public native void a(float var1);

   private native int b(float var1);

   public native int e();

   public native float g();

   public native float h();

   public native float i();

   public native qH a(Supplier<Boolean> var1);

   static {
      NativeMethodLookup.lookup(qH.class, 1663);
   }
}
