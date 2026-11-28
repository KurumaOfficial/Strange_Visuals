package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class dp extends dt {
   private final dl a;
   private final ej x;
   private final eJ y;
   private final eJ z;
   private final en A;
   private final en B;
   private final df C;
   private final da D;
   private final da E;
   private final da F;
   private final eC G;
   private final da H;
   private final da I;
   private final da J;
   private final eC K;
   private final eC L;
   private final dp.c M;
   private final dp.c N;
   private final eJ O;
   private final ek P;
   private final ek Q;
   private dJ R;
   private boolean S;

   public dp(dl var1) {
      this.compiled$init$5e8b4ec2$475(var1);
   }

   private static native eC m();

   public native dJ b();

   public native void a(dJ var1);

   @Override
   public native void e();

   private native void G();

   private native void H();

   private native void I();

   private native void J();

   private native void K();

   @Override
   public native void c();

   static {
      NativeMethodLookup.lookup(dp.class, 428);
   }

   private class a extends dc {
      a() {
         Objects.requireNonNull(dp.this);
         super();
         this.compiled$init$68f2aaff$472(dp.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(dp.a.class, 425);
      }
   }

   private class b extends df {
      private final int b;
      private final Z c;
      private Boolean d;

      b(int var2) {
         Objects.requireNonNull(dp.this);
         super(8.0F, 8.0F);
         this.compiled$init$68f2ab00$473(dp.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(dp.b.class, 426);
      }
   }

   private class c extends df {
      private final boolean b;

      c(boolean var2) {
         Objects.requireNonNull(dp.this);
         super(16.0F, 10.0F);
         this.compiled$init$68f2ab01$474(dp.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(dp.c.class, 427);
      }
   }
}
