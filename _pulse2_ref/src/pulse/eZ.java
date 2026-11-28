package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;

public class eZ extends da {
   private static final int a = 1;
   private final Z x;
   private boolean y;
   private boolean z;
   private final eJ A;
   private final eJ B;
   private final da C;
   private final de D;
   private final eU E;
   private final de F;
   private final eU G;
   private final eO H;
   private final da I;
   private final eZ.a J;
   private final eZ.a K;
   private final eZ.a L;
   private final eZ.a M;
   private int N;
   private boolean O;
   private final Z P;
   private Boolean Q;
   private boolean R;
   private aI S;
   private List<String> T;

   public eZ() {
      super();
      this.compiled$init$5e8b4ecb$653();
   }

   private native da g();

   private native da a(String var1, eZ.b var2);

   public native boolean a();

   public native boolean b();

   public native void a(aI var1);

   public native void d();

   public native float e();

   private native void j();

   private native void a(String var1);

   private native void k();

   private static native int a(String var0, int var1);

   private static native boolean a(char var0, String var1, int var2);

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   private native float l();

   private native de m();

   private native eU n();

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   static {
      NativeMethodLookup.lookup(eZ.class, 602);
   }

   private class a extends dc {
      private static final cP a;
      private static final cP x;
      private final eH y;
      private final eJ z;
      private final Runnable A;
      private final boolean B;

      a(String var2, String var3, boolean var4, Runnable var5) {
         Objects.requireNonNull(eZ.this);
         super();
         this.compiled$init$68f2ccc8$649(eZ.this, var2, var3, var4, var5);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eZ.a.class, 598);
         compiled$clinit$68f2ccc8();
      }
   }

   private class b extends dc {
      private final int x;
      private final eZ.b.a y;

      b(int var2) {
         Objects.requireNonNull(eZ.this);
         super();
         this.compiled$init$68f2ccc9$651(eZ.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eZ.b.class, 600);
      }

      private class a extends df {
         a() {
            Objects.requireNonNull(b.this);
            super();
            this.compiled$init$7772c346$650(b.this);
         }

         @Override
         public native void c();

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         @Override
         public native boolean a_(float var1, float var2, int var3);

         static {
            NativeMethodLookup.lookup(eZ.b.a.class, 599);
         }
      }
   }

   private static class c extends dc {
      c(String var1) {
         super();
         this.compiled$init$68f2ccca$652(var1);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(eZ.c.class, 601);
      }
   }
}
