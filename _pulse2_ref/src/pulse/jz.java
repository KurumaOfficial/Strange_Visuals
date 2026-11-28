package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import net.minecraft.world.item.ItemStack;

public class jz extends je {
   private static final float n = 15.0F;
   private static final float o = 4.0F;
   private static final float p = 3.0F;
   private static final float q = 10.0F;
   private static final float r = 110.0F;
   private static final float s = 8.0F;
   private static final float t = 1.0F;
   private static final int u = 6;
   private static final String v = "x";
   private static final double w = 0.22;
   private static final double x = 0.3;
   private final List<jz.a> y;
   private boolean z;
   private boolean A;

   public jz(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f86$1235(var1, var2);
   }

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native String a();

   @Override
   public native boolean h();

   @Override
   public native boolean z();

   @Override
   public native boolean i_();

   @Override
   public native float y();

   private native boolean C();

   private native void D();

   private static native Color a(ItemStack var0);

   private native void a(ItemStack var1, int var2, boolean var3, boolean var4, long var5);

   private static native void a(jz.a var0);

   private native void E();

   private native String b(jz.a var1);

   private native float a(jz.a var1, float var2);

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   static {
      NativeMethodLookup.lookup(jz.class, 1150);
   }

   private static final class a {
      final ItemStack a;
      final String b;
      final Color c;
      final boolean d;
      final Z e;
      final Z f;
      int g;
      long h;
      boolean i;
      final boolean j;

      a(ItemStack var1, int var2, boolean var3, boolean var4) {
         this.compiled$init$68f58ac3$1234(var1, var2, var3, var4);
      }

      static {
         NativeMethodLookup.lookup(jz.a.class, 1149);
      }
   }
}
