package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Set;

public class aC implements aE {
   private static final Set<aC> b;
   public static final float a = 25.0F;
   private static final float c = 8.0F;
   private static final float d = 17.0F;
   private static final float e = 6.0F;
   private static final float f = 20.0F;
   private static final float g = 7.5F;
   private static final float h = 6.0F;
   private static final float i = -2.0F;
   private static final float j = 7.5F;
   private static final float k = 6.0F;
   private static final float l = 1.5F;
   private static final float m = 15.0F;
   private static final Color n;
   private final String o;
   private final String[] p;
   private final boolean q;
   private final qG r;
   private int s;
   private final Set<Integer> t;
   private boolean u;
   private final Z v;
   private final Z w;
   private final sj x;
   private final List<Z> y;
   private final List<Boolean> z;
   private boolean A;
   private boolean B;
   private boolean C;
   private float D;
   private float E;
   private float F;
   private float G;
   private float H;
   private float I;
   private float J;
   private float K;

   public aC(qG var1) {
      this.compiled$init$5e8b4e38$175(var1);
   }

   public aC(String var1, String[] var2, int var3) {
      this(var1, var2, var3, false);
   }

   public aC(String var1, String[] var2, int var3, boolean var4) {
      this.compiled$init$5e8b4e38$177(var1, var2, var3, var4);
   }

   public aC(String var1, String[] var2, String var3) {
      this(var1, var2, var3, false);
   }

   public aC(String var1, String[] var2, String var3, boolean var4) {
      this.compiled$init$5e8b4e38$179(var1, var2, var3, var4);
   }

   public aC(String var1, String[] var2, int[] var3) {
      this.compiled$init$5e8b4e38$180(var1, var2, var3);
   }

   public aC(String var1, String[] var2, Set<String> var3) {
      this.compiled$init$5e8b4e38$181(var1, var2, var3);
   }

   private native void q();

   @Override
   public native String a();

   @Override
   public native float b();

   public native boolean c();

   public native String e();

   public native int g();

   public native void a(int var1);

   public native void a(String var1);

   public native Set<Integer> h();

   public native Set<String> i();

   public native boolean b(int var1);

   public native void c(int var1);

   public native void a(Set<Integer> var1);

   public native void b(Set<String> var1);

   public native String[] k();

   public native boolean m();

   public native float n();

   public native boolean o();

   private native String r();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9);

   private native void a(ob var1, float var2, float var3, float var4, float var5, float var6, int var7, PoseStack var8);

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9, float var10);

   @Override
   public native boolean j();

   @Override
   public native boolean a(float var1, float var2, float var3, int var4, int var5);

   @Override
   public native boolean b(float var1, float var2, float var3, int var4, int var5);

   private native boolean d(int var1, int var2);

   @Override
   public native boolean l();

   public native void p();

   public native boolean b(int var1, int var2);

   public native boolean c(int var1, int var2);

   private native void s();

   private native Color a(Color var1, float var2);

   @Override
   public native boolean d();

   static {
      NativeMethodLookup.lookup(aC.class, 157);
      compiled$clinit$5e8b4e38();
   }
}
