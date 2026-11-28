package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

public class hA {
   private static final long a = 4L;
   private static final double b = 3.5;
   private static final double c = 5.714285714285714;
   private static final float d = 1.12F;
   private static final int e = 8;
   private static final long f = 30L;
   private static final long g = 4L;
   private long h;
   private long i;
   private int j;
   private int k;
   private boolean l;
   private boolean m;
   private boolean n;
   private long o;
   private String p;
   private double q;
   private boolean r;
   private long s;

   public hA() {
      this.compiled$init$5e8b4f0f$1045();
   }

   public native void a(Minecraft var1);

   private native void a(Minecraft var1, InteractionHand var2, boolean var3);

   private native boolean a(Minecraft var1, InteractionHand var2);

   private native ItemStack b(Minecraft var1, InteractionHand var2);

   private native boolean a(ItemStack var1);

   private native boolean b(Minecraft var1);

   private native void a(Minecraft var1, InteractionHand var2, ItemStack var3);

   private native void c(Minecraft var1);

   private native boolean d(Minecraft var1);

   private native void b();

   public native void a();

   private native fQ a(Minecraft var1, InteractionHand var2, gr.g var3);

   private native boolean e(Minecraft var1);

   private native boolean f(Minecraft var1);

   static native boolean a(gr.g var0);

   native void a(long var1, gr.g var3);

   private native void a(long var1);

   private native long c();

   private native boolean c(Minecraft var1, InteractionHand var2);

   private native void a(Minecraft var1, InteractionHand var2, HumanoidArm var3);

   private native fQ a(ItemStack var1, InteractionHand var2, Minecraft var3, gr.g var4);

   private native fQ a(ItemStack var1, InteractionHand var2, Minecraft var3);

   private native List<String> a(gr.c var1);

   private static native void a(List<String> var0, String var1);

   private native int a(long var1, int var3);

   static {
      NativeMethodLookup.lookup(hA.class, 960);
   }
}
