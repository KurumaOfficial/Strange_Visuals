package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class jF extends je {
   static final float n = 26.0F;
   static final float o = 14.0F;
   private static final float u = 10.5F;
   private static final float v = 2.0F;
   private static final float w = 7.0F;
   private static final int x = 20;
   static final int p = -1;
   static final float q = 0.97F;
   private static final double y = 0.24;
   private static final double z = 0.14;
   private static final double A = 0.36;
   private static final float B = 0.14F;
   private static final float C = 0.09F;
   static final long r = 1600L;
   static final long s = 2400L;
   static final rV t;
   private final Z D;
   private final Z E;
   private final Z F;
   private boolean G;
   private boolean H;
   private boolean I;
   private float J;
   private boolean K;
   private ItemStack L;

   public jF(float var1, float var2) {
      super(var1, var2);
      this.compiled$init$5e8b4f52$1249(var1, var2);
   }

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native float y();

   @Override
   public native boolean B();

   private native boolean C();

   private native void D();

   private native ItemStack E();

   private native int a(ItemStack var1);

   static native int a(ItemStack var0, LivingEntity var1);

   private static native int b(ItemStack var0, LivingEntity var1);

   private static native int c(ItemStack var0, LivingEntity var1);

   @Override
   protected native void e();

   private native void c(boolean var1);

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4);

   private native void a(float var1, float var2, float var3, float var4, float var5);

   static native void a(float var0, float var1, float var2, float var3, float var4, float var5);

   private native boolean F();

   static {
      NativeMethodLookup.lookup(jF.class, 1165);
      compiled$clinit$5e8b4f52();
   }
}
