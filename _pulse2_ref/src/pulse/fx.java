package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class fx extends fz {
   private static final cP z;
   private static final cP A;
   private static final cP B;
   private final qI C;
   private final eJ D;
   private final da E;
   private final eJ F;
   private int G;
   private fx.b H;

   public fx(qI var1) {
      super(var1);
      this.compiled$init$5e8b4f08$759(var1);
   }

   private native void b();

   @Override
   public native void c();

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a();

   private native void a(fx.b var1);

   static {
      NativeMethodLookup.lookup(fx.class, 710);
      compiled$clinit$5e8b4f08();
   }

   private class a extends dc {
      private final eH x;
      private final eJ y;

      a() {
         Objects.requireNonNull(fx.this);
         super();
         this.compiled$init$68f3b1c5$754(fx.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fx.a.class, 705);
      }
   }

   private class b extends dc {
      private final qI.a x;
      private final int y;
      private final eJ z;
      private String A;

      b(qI.a var2, int var3) {
         Objects.requireNonNull(fx.this);
         super();
         this.compiled$init$68f3b1c6$755(fx.this, var2, var3);
      }

      private native int b();

      private native void a(int var1);

      native void a(char var1);

      @Override
      native void a();

      private native void d();

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fx.b.class, 706);
      }
   }

   private class c extends da {
      c(qI.a var2, int var3) {
         Objects.requireNonNull(fx.this);
         super();
         this.compiled$init$68f3b1c7$756(fx.this, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(fx.c.class, 707);
      }
   }

   private class d extends dc {
      private final qI.a x;
      private final eJ y;
      private final eJ z;
      private final eH A;

      d(qI.a var2) {
         Objects.requireNonNull(fx.this);
         super();
         this.compiled$init$68f3b1c8$757(fx.this, var2);
      }

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native void a(boolean var1);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fx.d.class, 708);
      }
   }

   private class e extends dc {
      private final eH x;
      private final int y;

      e(int var2) {
         Objects.requireNonNull(fx.this);
         super();
         this.compiled$init$68f3b1c9$758(fx.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fx.e.class, 709);
      }
   }
}
