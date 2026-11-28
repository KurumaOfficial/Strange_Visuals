package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class eA extends df {
   private static final int[] a;
   private static final Color b;
   private static final cP c;
   private static final float d = 0.7F;
   private static final float e = 12.5F;
   private static eA.a f;
   private static int g;
   private final Supplier<nk> h;
   private final IntSupplier x;
   private final dc y;
   private final eA.c z;
   private final eA.c A;

   public eA(Supplier<nk> var1, IntSupplier var2, eA.c var3, eA.c var4) {
      this.compiled$init$5e8b4eb2$603(var1, var2, var3, var4);
   }

   public static native eA a(mz var0, Runnable var1);

   @Override
   public native void c(float var1, float var2);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   public static native boolean a(float var0, float var1, df... var2);

   private static native void a(ob var0, PoseStack var1, nk var2, float var3, float var4, float var5, float var6, float var7, int var8, Color var9);

   public static native float a();

   public static native eA.a b();

   public static native void a(ob var0, PoseStack var1, eA.a var2, float var3, float var4, float var5, float var6, float var7);

   private static native dc d();

   private static native void a(ob var0, PoseStack var1, float var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(eA.class, 556);
      compiled$clinit$5e8b4eb2();
   }

   public static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(eA.a.class, 553);
         compiled$clinit$68f26eef();
      }
   }

   private static class b extends df {
      private final eA.a a;
      private final Z b;
      private Boolean c;

      b(eA.a var1) {
         super(cJ.cA, cJ.cA);
         this.compiled$init$68f26ef0$601(var1);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eA.b.class, 554);
      }
   }

   public static class c extends df {
      private static final cP a;
      private final String b;
      private final Supplier<String> c;
      private String d;
      private Runnable e;

      public c(String var1, Supplier<String> var2) {
         this.compiled$init$68f26ef1$602(var1, var2);
      }

      public native eA.c a(Runnable var1);

      private static native ou a();

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eA.c.class, 555);
         compiled$clinit$68f26ef1();
      }
   }
}
