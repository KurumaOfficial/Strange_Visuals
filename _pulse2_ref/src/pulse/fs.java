package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.Consumer;

public class fs extends fz {
   private static final cP z;
   private static final double A = 0.35;
   private final qG B;
   private final eJ C;
   private final fs.b D;
   private final Z E;
   private final Z F;
   private Consumer<fs> G;
   private boolean H;

   public fs(qG var1) {
      super(var1);
      this.compiled$init$5e8b4f03$744(var1);
   }

   public native qG b();

   public native df d();

   public native fs a(Consumer<fs> var1);

   public native boolean e();

   public native void a(boolean var1);

   private native float j();

   @Override
   public native void c();

   private native String k();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(fs.class, 695);
      compiled$clinit$5e8b4f03();
   }

   private class a extends df {
      a() {
         Objects.requireNonNull(fs.this);
         super(cJ.dY / 2.0F, cJ.dY / 2.0F);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fs.a.class, 693);
      }
   }

   private class b extends dc {
      private b() {
         Objects.requireNonNull(fs.this);
         super();
      }

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fs.b.class, 694);
      }
   }
}
