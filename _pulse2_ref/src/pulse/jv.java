package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class jv extends je {
   private static final Color n;
   private static final Color o;
   private static final Color p;
   private static final Color q;
   private static final Color r;
   private static final Color s;
   private static final Color t;
   private static final Color u;
   private static final Color v;
   private static final Color w;
   private static final Color x;
   private static final float y = 5.0F;
   private static final float z = 6.0F;
   private static final float A = 9.0F;
   private static final float B = 4.0F;
   private static final float C = 82.0F;
   private static final double D = 0.2;
   private static final long E = 1000L;
   private static final Comparator<jv.c> F;
   private static final Map<Integer, String> G;
   private final Map<kA, jv.a> H;
   private final List<jv.b> I;
   private final Z J;
   private final Z K;
   private final Z L;
   private long M;
   private int N;
   private boolean O;
   private float P;
   private boolean Q;
   private boolean R;
   private final Z S;
   private Boolean T;
   private boolean U;
   private List<jv.c> V;
   private int W;
   private int X;

   public jv(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f82$1229(var1, var2);
   }

   private native void C();

   private native boolean a(List<jv.c> var1);

   private native void D();

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(PoseStack var1, ob var2, ou var3, ou var4, float var5, float var6, String var7, String var8, float var9, float var10, float var11);

   private native float a(ou var1, ou var2, String var3, String var4, float var5);

   private native boolean E();

   private native float d(float var1);

   private native float e(float var1);

   private native boolean F();

   private native Color a(Color var1, float var2);

   private native List<jv.c> G();

   private native String b(int var1);

   private native String c(int var1);

   static {
      NativeMethodLookup.lookup(jv.class, 1144);
      compiled$clinit$5e8b4f82();
   }

   private static class a {
      final kA a;
      String b;
      String c;
      final Z d;
      final Z e;
      final Z f;
      boolean g;

      a(kA var1, String var2, String var3) {
         this.compiled$init$68f57bbf$1226(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(jv.a.class, 1141);
      }
   }

   private static class b {
      final String a;
      final String b;

      b(String var1, String var2) {
         this.compiled$init$68f57bc0$1227(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(jv.b.class, 1142);
      }
   }

   private static class c {
      final kA a;
      final String b;
      final String c;

      c(kA var1, String var2, String var3) {
         this.compiled$init$68f57bc1$1228(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(jv.c.class, 1143);
      }
   }
}
