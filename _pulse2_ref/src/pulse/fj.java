package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class fj extends da {
   private static final qH a;
   private final List<fz> x;
   private final Z y;
   private boolean z;
   private Runnable A;
   private Consumer<fr> B;
   private Consumer<fs> C;
   private float D;
   private float E;
   private float F;
   private final Z G;

   public fj() {
      super();
      this.compiled$init$5e8b4efa$705();
   }

   public native List<fz> a();

   @Override
   public native void c();

   public native void e(float var1);

   private native float j();

   @Override
   public native void c(float var1, float var2);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   public native fj a(Consumer<fr> var1);

   public native fj b(Consumer<fs> var1);

   public native fj a(Runnable var1);

   private native da k();

   private native eT a(String var1);

   public native boolean b();

   public native void d();

   public native void e();

   public native void g();

   public native void h();

   public native float i();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(fj.class, 655);
      compiled$clinit$5e8b4efa();
   }

   private static class a extends dc {
      private static final cP a;
      private static final cP x;
      private final int y;
      private final IntSupplier z;
      private final IntConsumer A;
      private final eJ B;
      private final Z C;
      private Boolean D;

      a(int var1, String var2, IntSupplier var3, IntConsumer var4) {
         super();
         this.compiled$init$68f37d37$703(var1, var2, var3, var4);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fj.a.class, 653);
         compiled$clinit$68f37d37();
      }
   }

   private static class b extends df {
      private final Color a;
      private final Supplier<Color> b;
      private final Consumer<Color> c;
      private final Z d;
      private Boolean e;

      b(Color var1, Supplier<Color> var2, Consumer<Color> var3) {
         super(cJ.cj, cJ.cj);
         this.compiled$init$68f37d38$704(var1, var2, var3);
      }

      private native boolean a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fj.b.class, 654);
      }
   }
}
