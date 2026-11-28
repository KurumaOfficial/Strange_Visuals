package pulse;

import aethereal.NativeMethodLookup;

public class qF extends qK<Integer> {
   public qF(String var1, String var2, int var3) {
      super(var1, var2, var3);
   }

   public qF(String var1, int var2) {
      this(var1, "", var2);
   }

   public qF(String var1) {
      this(var1, "", -1);
   }

   public native int d();

   public native void a(int var1);

   public native boolean e();

   public native boolean b(int var1);

   public native boolean c(int var1);

   public native boolean g();

   public native void h();

   public native String i();

   static {
      NativeMethodLookup.lookup(qF.class, 1661);
   }
}
