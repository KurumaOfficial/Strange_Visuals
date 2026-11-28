package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

final class cW extends df {
   private final h a;
   private final cQ.a b;
   private final cX[] c;
   private final String[] d;
   private final float[] e;
   private final Z f;
   private final cV g;
   private final cW.a h;
   private cQ x;
   private int y;
   private float z;
   private float A;
   private float B;

   cW(h var1, boolean var2, cQ.a var3, Runnable var4) {
      this.compiled$init$5e8b4e8a$423(var1, var2, var3, var4);
   }

   native h a();

   private native boolean d();

   private native float b(int var1, float var2);

   private native cX c(int var1, float var2);

   native void a(int var1, float var2);

   native float b();

   @Override
   public native void c(float var1, float var2);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(PoseStack var1, ob var2, cX var3, float var4, float var5);

   @Override
   protected native void b(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(cW.class, 375);
   }

   private final class a extends df {
      private static final long b = 1500L;
      private long c;

      a() {
         Objects.requireNonNull(cW.this);
         super();
         this.compiled$init$68f1d8c7$422(cW.this);
      }

      native boolean a();

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(cW.a.class, 374);
      }
   }
}
