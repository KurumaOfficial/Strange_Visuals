package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public class di extends dt {
   private final dl a;
   private final ej x;
   private final eJ y;
   private final er z;
   private final eO A;
   private final da B;
   private final List<df> C;
   private final List<dM> D;
   private boolean E;
   private final da F;
   private int G;

   public di(dl var1) {
      this.compiled$init$5e8b4ebb$447(var1);
   }

   private static native boolean m();

   private native void F();

   private static native eC G();

   private native void H();

   private static native di.a a(dC.a var0, String var1);

   private static native void I();

   @Override
   protected native void a();

   @Override
   public native void c();

   @Override
   public native boolean a_(float var1, float var2, double var3);

   static {
      NativeMethodLookup.lookup(di.class, 399);
   }

   private record a() {
      private final dC.a a;
      private final String b;

      private a(dC.a var1, String var2) {
         this.compiled$init$68f290b8$446(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native dC.a a();

      public native String b();

      static {
         NativeMethodLookup.lookup(di.a.class, 398);
      }
   }
}
