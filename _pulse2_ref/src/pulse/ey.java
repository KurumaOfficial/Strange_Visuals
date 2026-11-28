package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;

public class ey extends da {
   private final Z a;
   private boolean x;
   private qA y;
   private Object z;
   private final de A;
   private final eU B;
   private final eJ C;
   private final ey.f D;
   private boolean E;
   private static final float F = 0.2F;
   private static final float G = 0.1F;

   public ey() {
      super();
      this.compiled$init$5e8b4eea$597();
   }

   public native qA a();

   public native Object b();

   public native boolean d();

   public native void a(qA var1, Object var2);

   public native void e();

   public native float g();

   private native Color i();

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

   @Override
   public native boolean a_(float var1, float var2, int var3);

   private static native float e(float var0);

   static {
      NativeMethodLookup.lookup(ey.class, 550);
   }

   private class a extends ey.g {
      private a() {
         Objects.requireNonNull(ey.this);
         super();
      }

      @Override
      protected native float a();

      @Override
      protected native void a(float var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3);

      static {
         NativeMethodLookup.lookup(ey.a.class, 542);
      }
   }

   private class b extends df {
      private boolean b;

      b() {
         Objects.requireNonNull(ey.this);
         super();
         this.compiled$init$68f34128$590(ey.this);
      }

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      @Override
      public native boolean b_(float var1, float var2, int var3);

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native void b(float var1, float var2);

      static {
         NativeMethodLookup.lookup(ey.b.class, 543);
      }
   }

   private class c extends ey.g {
      private c() {
         Objects.requireNonNull(ey.this);
         super();
      }

      @Override
      protected native float a();

      @Override
      protected native void a(float var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3);

      static {
         NativeMethodLookup.lookup(ey.c.class, 544);
      }
   }

   private class d extends dc {
      d() {
         Objects.requireNonNull(ey.this);
         super();
         this.compiled$init$68f3412a$592(ey.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ey.d.class, 545);
      }
   }

   private static class e extends df {
      private Color a;

      e() {
         super(cJ.ds / 2.0F, cJ.ds / 2.0F);
         this.compiled$init$68f3412b$593();
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ey.e.class, 546);
      }
   }

   private class f extends dc {
      private final ey.e x;
      private final eJ y;
      private final Z z;
      private Boolean A;

      f() {
         Objects.requireNonNull(ey.this);
         super();
         this.compiled$init$68f3412c$594(ey.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ey.f.class, 547);
      }
   }

   private abstract class g extends df {
      private boolean a;

      g() {
         Objects.requireNonNull(ey.this);
         super();
         this.compiled$init$68f3412d$595(ey.this);
      }

      protected abstract float a();

      protected abstract void a(float var1);

      protected abstract void a(PoseStack var1, ob var2, float var3);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      @Override
      public native boolean b_(float var1, float var2, int var3);

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native void b(float var1);

      static {
         NativeMethodLookup.lookup(ey.g.class, 548);
      }
   }

   private class h extends df {
      h() {
         Objects.requireNonNull(ey.this);
         super(cJ.dp, cJ.dp);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ey.h.class, 549);
      }
   }
}
