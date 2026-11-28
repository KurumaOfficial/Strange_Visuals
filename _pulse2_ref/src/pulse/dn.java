package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class dn extends dt {
   private static final float a = 8.0F;
   private static final float x = 2.0F;
   private static final cP y;
   private final Consumer<String> z;
   private final dn.b A;
   private final dn.b B;
   private final eO C;
   private df D;

   public dn(Consumer<String> var1) {
      this.compiled$init$5e8b4ec0$470(var1);
   }

   public native df b();

   @Override
   public native df d();

   public native void c(df var1);

   @Override
   protected native void a();

   @Override
   public native boolean a_(float var1, float var2, double var3);

   static {
      NativeMethodLookup.lookup(dn.class, 423);
      compiled$clinit$5e8b4ec0();
   }

   private class a extends df {
      private final String b;

      a(String var2) {
         Objects.requireNonNull(dn.this);
         super(8.0F, 8.0F);
         this.compiled$init$68f2a37d$468(dn.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(dn.a.class, 421);
      }
   }

   private class b extends df {
      private final boolean b;
      private List<String> c;

      b(boolean var2) {
         Objects.requireNonNull(dn.this);
         super();
         this.compiled$init$68f2a37e$469(dn.this, var2);
      }

      private native void a();

      @Override
      public native void c();

      @Override
      public native void c(float var1, float var2);

      static {
         NativeMethodLookup.lookup(dn.b.class, 422);
      }
   }
}
