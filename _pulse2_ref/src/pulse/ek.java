package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class ek extends dc {
   public static final Color a;
   public static final Color x;
   private static final cP y;
   private static final cP z;
   private static final cP A;
   private static final cP B;
   private static final float C = 4.0F;
   private static final float D = 3.0F;
   private static final float E = 4.0F;
   private static final float F = 6.0F;
   private static final int G = 14;
   private static final long H = 3000L;
   private final eH I;
   private final eJ J;
   private ek.a K;
   private boolean L;
   private Runnable M;
   private String N;
   private String O;
   private long P;

   public ek(String var1, String var2, ek.a var3) {
      super();
      this.compiled$init$5e8b4edc$566(var1, var2, var3);
   }

   public native ek a();

   public native ek b();

   public native ek a(Runnable var1);

   public native ek a(String var1);

   public native ek b(String var1);

   private native boolean e();

   public native ek a(ek.a var1);

   public native ek a(boolean var1);

   public native boolean d();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(ek.class, 520);
      compiled$clinit$5e8b4edc();
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ek.a.class, 519);
         compiled$clinit$68f30c99();
      }
   }
}
