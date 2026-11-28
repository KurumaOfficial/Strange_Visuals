package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;

public class ff extends da {
   private final Z a;
   private boolean x;
   private final eJ y;
   private final eJ z;
   private final ff.b A;
   private final ff.a B;
   private final ff.a C;
   private aK D;
   private df E;

   public ff() {
      super();
      this.compiled$init$5e8b4ef6$689();
   }

   public native boolean a();

   public native aK b();

   public native df d();

   public native void a(aK var1, df var2);

   public native void e();

   public native float g();

   private native void i();

   private native void j();

   @Override
   public native void c();

   private native String k();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(ff.class, 638);
   }

   private class a extends dc {
      private static final cP a;
      private static final cP x;
      private final eH y;
      private final eJ z;
      private final Runnable A;

      a(String var2, String var3, Runnable var4) {
         Objects.requireNonNull(ff.this);
         super();
         this.compiled$init$68f36e33$687(ff.this, var2, var3, var4);
      }

      native void a(String var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ff.a.class, 636);
         compiled$clinit$68f36e33();
      }
   }

   private static class b extends dc {
      private final eJ a;
      private Color x;

      b() {
         super();
         this.compiled$init$68f36e34$688();
      }

      native void a(aK var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ff.b.class, 637);
      }
   }
}
