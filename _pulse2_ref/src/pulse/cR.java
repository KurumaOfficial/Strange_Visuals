package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

final class cR extends df {
   private static final int a = 4000;
   private static final int b = 6;
   private static final long c = 1000L;
   private static final String d = "Спросите про любой модуль";
   private final de e;
   private final Z f;
   private final cR.b g;
   private final cR.a h;
   private final Consumer<String> x;
   private final Runnable y;
   private final BooleanSupplier z;
   private final BooleanSupplier A;
   private final Supplier<g> B;
   private boolean C;
   private long D;
   private List<String> E;
   private int[] F;
   private String G;
   private float H;
   private float I;
   private float J;
   private float K;
   private float L;
   private String M;

   cR(Consumer<String> var1, Runnable var2, BooleanSupplier var3, BooleanSupplier var4, Supplier<g> var5) {
      this.compiled$init$5e8b4e85$412(var1, var2, var3, var4, var5);
   }

   private static native int g();

   private static native float h();

   native boolean a();

   native void b();

   native void d();

   native String e();

   native void a(String var1);

   native g f();

   private static native float i();

   private static native float j();

   private native float k();

   private native void l();

   private native int a(int var1);

   private native float b(int var1, int var2);

   private native int a(int var1, float var2);

   @Override
   public native void c();

   @Override
   public native void c(float var1, float var2);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void m();

   native boolean a(int var1, int var2);

   native boolean a(char var1);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(cR.class, 364);
   }

   private final class a extends df {
      private String b;

      a() {
         Objects.requireNonNull(cR.this);
         super();
         this.compiled$init$68f1c602$410(cR.this);
      }

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(cR.a.class, 362);
      }
   }

   private final class b extends df {
      b() {
         Objects.requireNonNull(cR.this);
         super();
         this.compiled$init$68f1c603$411(cR.this);
      }

      private native boolean a();

      private native boolean b();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(cR.b.class, 363);
      }
   }
}
