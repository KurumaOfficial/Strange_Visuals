package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.function.Consumer;

public class ez extends dc {
   private final da a;
   private final da x;
   private final List<eL> y;
   private kz z;
   private kA A;
   private final Z B;
   private float C;
   private static final float D = 3.0F;
   private boolean E;
   private boolean F;
   private float G;
   private float H;
   private float I;
   private float J;
   private float K;
   private long L;
   private Consumer<eL> M;
   private Consumer<eL> N;

   public ez() {
      super();
      this.compiled$init$5e8b4eeb$598();
   }

   public native void a(kz var1);

   public native float a();

   public native void a(kz var1, float var2);

   public native void a(kA var1);

   public native kz b();

   public native void a(Consumer<eL> var1);

   public native void b(Consumer<eL> var1);

   public native void e(float var1);

   public native List<eL> d();

   public native boolean a(eL var1);

   public native boolean b(eL var1);

   public native boolean c(eL var1);

   private native List<kA> e();

   private native void g();

   private native void h();

   private native void a(List<kA> var1);

   @Override
   public native void c(float var1, float var2);

   private native void f(float var1);

   private native float i();

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   public native boolean b_(float var1, float var2, int var3);

   private native void g(float var1);

   static {
      NativeMethodLookup.lookup(ez.class, 551);
   }
}
