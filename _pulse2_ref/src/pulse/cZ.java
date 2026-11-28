package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

final class cZ extends df {
   private final l a;
   private final cV b;
   private final eO c;
   private final da d;
   private final Runnable e;
   private int f;

   cZ(Runnable var1, Runnable var2) {
      this.compiled$init$5e8b4e8d$434(var1, var2);
   }

   private native void a();

   @Override
   public native void c();

   @Override
   public native void c(float var1, float var2);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   public native boolean b_(float var1, float var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   static {
      NativeMethodLookup.lookup(cZ.class, 386);
   }

   private static final class a extends cV {
      a(Runnable var1) {
         super("\ue075", "Новый диалог", cV.a.b);
         this.compiled$init$68f1e40a$431(var1);
      }

      @Override
      public native void c();

      static {
         NativeMethodLookup.lookup(cZ.a.class, 383);
      }
   }

   private final class b extends df {
      private static final long b = 3000L;
      private final n c;
      private final cZ.b.a d;
      private long e;

      b(n var2) {
         Objects.requireNonNull(cZ.this);
         super();
         this.compiled$init$68f1e40b$433(cZ.this, var2);
      }

      private native boolean a();

      @Override
      public native void c();

      @Override
      public native void c(float var1, float var2);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      protected native void b(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(cZ.b.class, 385);
      }

      private final class a extends df {
         a() {
            Objects.requireNonNull(b.this);
            super();
            this.compiled$init$74091208$432(b.this);
         }

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         static {
            NativeMethodLookup.lookup(cZ.b.a.class, 384);
         }
      }
   }
}
