package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.item.ItemStack;

public class jq extends je {
   private static final float n = 5.0F;
   private static final float o = 4.0F;
   private static final float p = 12.0F;
   private static final float q = 4.0F;
   private static final float r = 1.0F;
   private static final float s = 1.0F;
   private static final int t = 9;
   private static final float u = 5.0F;
   private static final float v = 60.0F;
   private static final float w = 5.0F;
   private static final float x = 8.0F;
   private static final double y = 0.2;
   private static final ItemStackRenderState z;
   private final Z A;
   private List<ItemStack> B;
   private final Z C;
   private final Z D;
   private final Z E;
   private final Z F;
   private final Map<Integer, jq.a> G;
   private boolean H;
   private boolean I;
   private float J;
   private Boolean K;
   private boolean L;
   private boolean M;

   public jq(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f7d$1218(var1, var2);
   }

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native float y();

   private native List<ItemStack> C();

   private native boolean a(List<ItemStack> var1);

   private native boolean D();

   private native void c(boolean var1);

   private native int E();

   private native float F();

   private native boolean G();

   private native boolean H();

   private native void I();

   private native void J();

   @Override
   protected native void e();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void b(PoseStack var1, ob var2, float var3, float var4);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, boolean var6, float var7);

   private native int d(float var1);

   @Override
   public native void b(double var1, double var3, int var5);

   private native float a(ItemStack var1);

   private native Color e(float var1);

   private native boolean K();

   private static native float a(float var0, float var1, float var2);

   private native void a(PoseStack var1, ItemStack var2, float var3, float var4, float var5, float var6);

   static {
      NativeMethodLookup.lookup(jq.class, 1132);
      compiled$clinit$5e8b4f7d();
   }

   private static class a {
      ItemStack a;
      final Z b;
      final Z c;

      private a() {
         this.compiled$init$68f568fa$1217();
      }

      static {
         NativeMethodLookup.lookup(jq.a.class, 1131);
      }
   }
}
