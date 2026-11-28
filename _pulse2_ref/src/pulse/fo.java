package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class fo extends eO {
   private static final int a = 3;
   private final List<fz> x;
   private final List<fo.b> y;
   private final da[] z;
   private long A;
   private kA B;
   private boolean C;
   private Consumer<fr> D;
   private Consumer<fs> E;
   private Runnable F;

   public fo() {
      this.compiled$init$5e8b4eff$734();
   }

   public native void a(Consumer<fr> var1);

   public native void b(Consumer<fs> var1);

   public native void a(Runnable var1);

   public native List<fz> d();

   public native kA e();

   public native boolean g();

   public native void a(kA var1);

   private native void h();

   private native List<fo.b> i();

   private static native int a(float[] var0);

   @Override
   public native void c();

   private native void j();

   @Override
   protected native float b();

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(fo.class, 685);
   }

   private final class a extends dc {
      private final cP x;
      private final cP y;
      private final cP z;
      private final eH A;
      private final eJ B;

      a() {
         Objects.requireNonNull(fo.this);
         super();
         this.compiled$init$68f38ffc$731(fo.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fo.a.class, 682);
      }
   }

   private final class b extends da {
      private final qK<?> x;

      b(String var2, qK<?> var3) {
         Objects.requireNonNull(fo.this);
         super();
         this.compiled$init$68f38ffd$732(fo.this, var2, var3);
      }

      native void a(fz var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fo.b.class, 683);
      }
   }

   private final class c extends dc {
      private final cP x;
      private final cP y;
      private final cP z;
      private final eJ A;
      private final eJ B;
      private final eW C;

      c() {
         Objects.requireNonNull(fo.this);
         super();
         this.compiled$init$68f38ffe$733(fo.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fo.c.class, 684);
      }
   }
}
