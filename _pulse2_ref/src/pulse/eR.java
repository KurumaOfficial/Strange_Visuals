package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.function.Consumer;

public class eR extends da {
   private final eJ a;
   private final List<fz> x;
   private final Z y;
   private final Z z;
   private float A;
   private static final float B = 3.0F;
   private boolean C;
   private boolean D;
   private boolean E;
   private float F;
   private float G;
   private float H;
   private Consumer<fr> I;
   private Consumer<fs> J;
   private Consumer<kA> K;
   private kA L;
   private eL M;
   private Float N;
   private Boolean O;
   private float P;
   private String Q;
   private boolean R;
   private df S;
   private int T;
   private float U;
   private float V;

   public eR() {
      super();
      this.compiled$init$5e8b4ec3$636();
   }

   public native boolean a();

   public native void a(Consumer<fr> var1);

   public native void b(Consumer<fs> var1);

   public native void c(Consumer<kA> var1);

   private native void n();

   public native List<fz> b();

   public native kA d();

   public native eL e();

   public native void a(eL var1);

   public native Boolean g();

   public native void a(boolean var1);

   public native Float h();

   public native void e(float var1);

   public native float i();

   public native boolean j();

   public native boolean k();

   public native void f(float var1);

   public native float l();

   public native void a(kA var1);

   public native void a(kA var1, String var2);

   public native void a(kA var1, String var2, boolean var3);

   public native void b(kA var1);

   public native void m();

   private native void F();

   public static native fz a(qK<?> var0);

   private native df c(kA var1);

   private native float G();

   @Override
   public native void c();

   @Override
   public native void c(float var1, float var2);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(PoseStack var1, ob var2);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void g(float var1);

   private native boolean b(float var1, float var2);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   private native boolean f(float var1, float var2);

   @Override
   public native boolean b_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eR.class, 587);
   }

   private static final class a extends qz {
      private final kA a;

      a(kA var1) {
         super("Включено", var1.l());
         this.compiled$init$68f2aec0$635(var1);
      }

      public native Boolean a();

      public native void a(Boolean var1);

      @Override
      public native void b();

      static {
         NativeMethodLookup.lookup(eR.a.class, 586);
      }
   }
}
