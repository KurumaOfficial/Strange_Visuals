package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.function.BooleanSupplier;

public abstract class df {
   private static final double a = 0.15;
   protected float i;
   protected float j;
   protected float k;
   protected float l;
   protected float m;
   protected float n;
   protected boolean o;
   protected boolean p;
   protected boolean q;
   protected boolean r;
   protected boolean s;
   private BooleanSupplier b;
   protected boolean t;
   private float[] c;
   protected boolean u;
   private final Z d;
   private boolean e;
   protected df v;
   protected final List<df> w;

   protected df() {
      this.compiled$init$5e8b4eb8$442();
   }

   protected df(float var1, float var2) {
      this.compiled$init$5e8b4eb8$443(var1, var2);
   }

   public native df a(df var1);

   public native df a(df... var1);

   public native df a(int var1, df var2);

   public native void b(df var1);

   public native void o();

   public native <T extends df> T e(float var1, float var2);

   public native <T extends df> T c(float var1);

   public native <T extends df> T d(float var1);

   public native <T extends df> T p();

   public native <T extends df> T b(boolean var1);

   public native <T extends df> T q();

   public native <T extends df> T r();

   public native <T extends df> T c(boolean var1);

   public native <T extends df> T a(BooleanSupplier var1);

   protected final native void s();

   public native void c();

   public native void c(float var1, float var2);

   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   protected native void b(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a();

   public native float t();

   public native <T extends df> T u();

   public native <T extends df> T d(boolean var1);

   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   public native boolean a_(float var1, float var2, int var3);

   public native boolean b_(float var1, float var2, int var3);

   public native boolean a_(float var1, float var2, double var3);

   public native boolean a_(int var1, int var2, int var3);

   public native boolean a(char var1, int var2);

   public native boolean a_(float var1, float var2);

   private native boolean b(float var1, float var2);

   public native float v();

   public native float w();

   public native float x();

   public native float y();

   public native df z();

   public native boolean A();

   public native List<df> B();

   public native boolean C();

   public native boolean D();

   protected native <T extends df> T E();

   static {
      NativeMethodLookup.lookup(df.class, 394);
   }
}
