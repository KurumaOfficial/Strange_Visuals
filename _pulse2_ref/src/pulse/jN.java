package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.function.Supplier;

public class jN extends jK {
   private static final Color l;
   private static final Color m;
   private static final Color n;
   private static final float o = 128.0F;
   private static final float p = 5.0F;
   private static final float q = 1.0F;
   private static final float r = 8.0F;
   private static final int s = 16;
   private static final float t = 7.0F;
   private static final float u = 8.5F;
   private static final float v = 48.0F;
   private static final float w = 4.0F;
   private static final float x = 13.0F;
   private static final float y = 6.0F;
   private static final float z = 0.2F;
   private static final float A = 0.32F;
   private static final float B = 2.0F;
   private static final float C = 8.0F;
   private static final float D = 2.0F;
   private static final int E = 14;
   private static final int F = 13;
   private final jN.b G;
   private final String H;
   private final String I;
   private final String J;
   private final Runnable K;
   private final String L;
   private final Runnable M;
   private final Color N;
   private final Color O;
   private final Color P;
   private final Supplier<Boolean> Q;
   private final Supplier<Float> R;
   private final boolean S;
   private List<String> T;
   private List<String> U;
   private float V;
   private float W;
   private boolean X;
   private boolean Y;
   private final Z Z;
   private final Z aa;
   private Boolean ab;
   private Boolean ac;
   private float ad;
   private float ae;
   private float af;
   private float ag;
   private float ah;
   private float ai;
   private float aj;
   private float ak;
   private static final double[] al;
   private static final double[] am;

   private jN(jN.a var1) {
      this.compiled$init$5e8b4f5a$1259(var1);
   }

   @Override
   public native void f();

   public native String n();

   public native boolean o();

   private native ou r();

   private native ou s();

   private native float b(String var1);

   private native float t();

   private native float u();

   private native boolean v();

   private native float w();

   private native float x();

   private native float y();

   private native void z();

   private static native List<String> a(String var0, ou var1, float var2);

   private native boolean A();

   @Override
   public native float a();

   @Override
   public native float b();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, float var7);

   private native float a(Z var1, boolean var2, boolean var3);

   private native void a(PoseStack var1, ob var2, ou var3, String var4, float var5, float var6, float var7, float var8, Color var9, float var10, float var11);

   private native void B();

   public native void p();

   private native void C();

   public native boolean a(double var1, double var3, int var5);

   public native boolean q();

   public static native jN.a a(String var0);

   static {
      NativeMethodLookup.lookup(jN.class, 1175);
      compiled$clinit$5e8b4f5a();
   }

   public static class a {
      private jN.b a;
      private final String b;
      private String c;
      private String d;
      private Runnable e;
      private String f;
      private Runnable g;
      private Color h;
      private Color i;
      private Color j;
      private long k;
      private Supplier<Boolean> l;
      private Supplier<Float> m;
      private boolean n;

      public a(String var1) {
         this.compiled$init$68f4e597$1257(var1);
      }

      public native jN.a a(jN.b var1);

      public native jN.a a(String var1);

      public native jN.a a(String var1, Runnable var2);

      public native jN.a a(String var1, Color var2, Runnable var3);

      public native jN.a a(Color var1);

      public native jN.a b(Color var1);

      public native jN.a a(long var1);

      public native jN.a a(Supplier<Boolean> var1);

      public native jN.a b(Supplier<Float> var1);

      public native jN.a a();

      public native jN b();

      static {
         NativeMethodLookup.lookup(jN.a.class, 1173);
      }
   }

   public static enum b {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k;

      private final String l;
      private final Color m;

      private b(String var3, Color var4) {
         this.compiled$init$68f4e598$1258(var1, var2, var3, var4);
      }

      public native String a();

      public native Color b();

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(jN.b.class, 1174);
         compiled$clinit$68f4e598();
      }
   }
}
