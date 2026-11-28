package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

final class cT extends df {
   static final int a = 0;
   static final int b = 1;
   private final l c;
   private final cQ.a d;
   private final cS e;
   private final List<cW> f;
   private final Z g;
   private static final float h = 3.0F;
   private boolean x;
   private boolean y;
   private float z;
   private float A;
   private final Z B;
   private final cT.a C;
   private n D;
   private int E;
   private float F;
   private final float[] G;
   private int H;
   private int I;
   private boolean J;

   cT(cQ.a var1, Consumer<String> var2) {
      this.compiled$init$5e8b4e87$416(var1, var2);
   }

   private static native float a(int var0);

   private native boolean d();

   @Override
   native void a();

   native void b();

   private native void e();

   native void a(PoseStack var1, ob var2, float var3, float var4, float var5, int var6, float var7, boolean var8);

   private native void b(float var1, float var2);

   native void a(double var1);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(cT.class, 368);
   }

   private final class a extends df {
      private float b;

      a() {
         Objects.requireNonNull(cT.this);
         super();
         this.compiled$init$68f1cd84$415(cT.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(cT.a.class, 367);
      }
   }
}
