package pulse;

import aethereal.NativeMethodLookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class gm {
   private static final int a = 4;
   private static final long b = 2000000000L;
   private static final float c = 0.27F;
   private static final float d = 0.08F;
   private static final long e = 4L;
   private static Method f;
   private static Method g;
   private static Method h;
   private static Method i;
   private static Field j;
   private static Field k;
   private static boolean l;
   private static Screen m;
   private static ItemStack n;
   private static ItemStack o;
   private static int p;
   private static boolean q;
   private static long r;
   private static long s;
   private static long t;
   private static gm.b u;
   private static fQ v;
   private static fQ w;
   private static fQ x;
   private static gm.a y;
   private static fQ z;
   private static fQ A;
   private static fQ B;
   private static Object C;
   private static long D;
   private static boolean E;

   private gm() {
   }

   public static native void a(Minecraft var0);

   public static native void a(AbstractContainerScreen<?> var0, Slot var1, ItemStack var2, ItemStack var3, ContainerInput var4);

   private static native void d(Minecraft var0);

   public static native void a(AbstractContainerScreen<?> var0, ItemStack var1);

   public static native void a(CreativeModeInventoryScreen var0);

   public static native void a();

   public static native boolean b(Minecraft var0);

   public static native boolean c(Minecraft var0);

   private static native boolean c(Player var0, HumanoidArm var1);

   public static native hw.a a(Player var0, HumanoidArm var1, hw.a var2);

   public static native ht.f a(Player var0, HumanoidArm var1);

   public static native void a(Screen var0);

   private static native void e(Minecraft var0);

   public static native ItemStack b(Player var0, HumanoidArm var1);

   public static native void b();

   public static native void c();

   public static native void a(Minecraft var0, fQ var1);

   private static native void f(Minecraft var0);

   private static native void g(Minecraft var0);

   private static native void e();

   private static native boolean a(fQ var0);

   private static native void b(Minecraft var0, fQ var1);

   public static native void d();

   private static native Screen h(Minecraft var0);

   static {
      NativeMethodLookup.lookup(gm.class, 815);
      compiled$clinit$5e8b4f1c();
   }

   private static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gm.a.class, 813);
         compiled$clinit$68f3fcd9();
      }
   }

   private static enum b {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gm.b.class, 814);
         compiled$clinit$68f3fcda();
      }
   }
}
