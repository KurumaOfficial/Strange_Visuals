package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

public class hV {
   private static final long a = 250000000L;
   private static final long b = 90000000L;
   private static final long c = 180000000L;
   private static final long d = 2L;
   private static final long e = 1L;
   private static final long f = 6L;
   private static final long g = 6L;
   private static final float h = 1.0F;
   private static final float i = 2.35F;
   private static final float j = 0.45F;
   private static final float k = 0.25F;
   private static final float l = 0.3F;
   private static final int m = 2;
   private static final int n = 1;
   private static final int o = 2;
   private boolean p;
   private boolean q;
   private long r;
   private static final long s = 4L;
   private int t;
   private boolean u;
   private boolean v;
   private fQ w;
   private HumanoidArm x;
   private ItemStack y;
   private long z;
   private hV.a A;
   private gr.g B;
   private fQ C;
   private fQ D;
   private fQ E;
   private ItemStack F;
   private long G;
   private float H;
   private long I;
   private long J;
   private long K;

   public hV() {
      this.compiled$init$5e8b4f24$1093();
   }

   public static native boolean a(ItemStack var0);

   public native void a(Minecraft var1);

   private native void a();

   private native ItemStack b(ItemStack var1);

   native boolean a(boolean var1, boolean var2, long var3);

   private native boolean a(ItemStack var1, ItemStack var2);

   private native boolean a(DataComponentType<?> var1);

   private native boolean a(Minecraft var1, ItemStack var2);

   private native fQ a(Minecraft var1, ItemStack var2, gr.g var3);

   private native boolean b(Minecraft var1, ItemStack var2);

   private native void a(Minecraft var1, ItemStack var2, boolean var3, boolean var4, boolean var5);

   private native void a(fQ var1);

   private native void b(fQ var1);

   private native void a(fQ var1, boolean var2);

   private native void c(fQ var1);

   private native void a(fQ var1, fO.c var2, float var3);

   private native void b();

   private native void c();

   private native float d(fQ var1);

   private native void e(fQ var1);

   private native boolean d();

   private native boolean a(boolean var1, Minecraft var2, long var3);

   private native boolean b(Minecraft var1);

   private native boolean c(Minecraft var1);

   private native boolean e();

   private native boolean f();

   private native void a(Minecraft var1, boolean var2);

   private native void g();

   private native long h();

   private native void i();

   private native boolean j();

   private native boolean d(Minecraft var1);

   private native void a(Minecraft var1, InteractionHand var2, HumanoidArm var3);

   private native void k();

   private native hV.b b(Minecraft var1, ItemStack var2, gr.g var3);

   static native boolean a(gr.g var0);

   private native fQ a(String var1, Minecraft var2, String var3);

   private native boolean e(Minecraft var1);

   static {
      NativeMethodLookup.lookup(hV.class, 1008);
   }

   private static enum a {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(hV.a.class, 1005);
         compiled$clinit$68f41ae1();
      }
   }

   private record b() {
      private final fQ a;
      private final fQ b;
      private final fQ c;
      private static final hV.b d;

      private b(fQ var1, fQ var2, fQ var3) {
         this.compiled$init$68f41ae2$1091(var1, var2, var3);
      }

      private native boolean d();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native fQ b();

      public native fQ c();

      static {
         NativeMethodLookup.lookup(hV.b.class, 1006);
         compiled$clinit$68f41ae2();
      }
   }

   private static final class c {
      private native boolean a(fQ var1);

      private native boolean a(fQ var1, float var2);

      private native boolean b(fQ var1);

      static {
         NativeMethodLookup.lookup(hV.c.class, 1007);
      }
   }
}
