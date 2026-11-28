package pulse;

import aethereal.NativeMethodLookup;

public class ex extends da {
   private static final int a = 2;
   private float x;

   public ex() {
      super();
   }

   private native float a();

   @Override
   public native void c();

   @Override
   public native void c(float var1, float var2);

   static {
      NativeMethodLookup.lookup(ex.class, 541);
   }

   public interface a {
      boolean a();
   }

   public interface b {
      void a(float var1, float var2, float var3, float var4);
   }
}
