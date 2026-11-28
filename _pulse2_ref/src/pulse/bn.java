package pulse;

import aethereal.NativeMethodLookup;

public class bn {
   public static final bn a;
   public float b;
   public float c;
   public float d;

   public bn(float var1, float var2, float var3) {
      this.compiled$init$5e8b4e82$289(var1, var2, var3);
   }

   public native float a();

   public native float b();

   public native float c();

   public native void a(float var1);

   public native void b(float var1);

   public native void c(float var1);

   public native void a(float var1, float var2, float var3);

   public native bn a(bn var1);

   @Override
   public native String toString();

   static {
      NativeMethodLookup.lookup(bn.class, 250);
      compiled$clinit$5e8b4e82();
   }
}
