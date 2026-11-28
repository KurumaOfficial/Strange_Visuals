package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.world.item.ItemStack;

public class fu extends fr {
   private static final cP z;
   private static final float A = 0.4F;
   private final qE B;
   private final fu.a C;

   public fu(qE var1) {
      super(new fu.c(var1));
      this.compiled$init$5e8b4f05$750(var1);
   }

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   public native void f_();

   @Override
   public native void g_();

   static {
      NativeMethodLookup.lookup(fu.class, 701);
      compiled$clinit$5e8b4f05();
   }

   private class a extends df {
      private final Z b;
      private Boolean c;
      private final cP d;

      a() {
         Objects.requireNonNull(fu.this);
         super(cJ.eg, cJ.eg);
         this.compiled$init$68f3a682$747(fu.this);
      }

      native float a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fu.a.class, 698);
      }
   }

   private class b extends df {
      private final ItemStack b;

      b(ItemStack var2) {
         Objects.requireNonNull(fu.this);
         super(cJ.eg, cJ.eg);
         this.compiled$init$68f3a683$748(fu.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fu.b.class, 699);
      }
   }

   private static final class c extends qA {
      private final qE a;

      c(qE var1) {
         super(var1.p(), var1.h());
         this.compiled$init$68f3a684$749(var1);
      }

      public native void a(Color var1);

      static {
         NativeMethodLookup.lookup(fu.c.class, 700);
      }
   }
}
