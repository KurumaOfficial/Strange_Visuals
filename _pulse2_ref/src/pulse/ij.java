package pulse;

import aethereal.NativeMethodLookup;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class ij {
   private static final long a = 4L;
   private static final float b = 0.3F;
   private static ItemStack c;
   private static ItemStack d;
   private static ItemStack e;
   private static ItemStack f;
   private static ItemStack g;
   private static ItemStack h;
   private static ij.a i;
   private static InteractionHand j;
   private static long k;
   private boolean l;
   private boolean m;
   private long n;
   private boolean o;
   private fQ p;
   private boolean q;
   private boolean r;
   private boolean s;
   private InteractionHand t;
   private boolean u;
   private InteractionHand v;

   public ij() {
      this.compiled$init$5e8b4f57$1122();
   }

   public native void a(Minecraft var1);

   private native void b();

   private native void c();

   private native void b(Minecraft var1);

   private native boolean c(Minecraft var1);

   private native void d(Minecraft var1);

   private native void a(Minecraft var1, InteractionHand var2, ii.b var3, BlockState var4, boolean var5);

   private native void a(Minecraft var1, InteractionHand var2, ii.b var3, BlockState var4, boolean var5, String var6);

   private native boolean a(Minecraft var1, InteractionHand var2);

   public static native long a();

   public static native void a(Minecraft var0, InteractionHand var1, BlockHitResult var2);

   public static native void a(Minecraft var0, InteractionHand var1, String var2);

   private static native ij.a e(Minecraft var0);

   private native boolean f(Minecraft var1);

   private native long g(Minecraft var1);

   private native boolean b(Minecraft var1, InteractionHand var2);

   private native boolean a(Minecraft var1, InteractionHand var2, boolean var3, InteractionHand var4);

   private native void a(Minecraft var1, InteractionHand var2, HumanoidArm var3);

   private native fQ a(Minecraft var1, InteractionHand var2, ii.b var3, BlockState var4);

   private native boolean b(Minecraft var1, InteractionHand var2, ii.b var3, BlockState var4);

   private native boolean a(Minecraft var1, ii.a var2);

   private native ij.b c(Minecraft var1, InteractionHand var2, ii.b var3, BlockState var4);

   private native ij.b b(Minecraft var1, InteractionHand var2, ii.b var3, BlockState var4, boolean var5);

   private native boolean a(Minecraft var1, InteractionHand var2, ItemStack var3);

   private native fQ b(Minecraft var1, InteractionHand var2, ItemStack var3);

   private native fQ a(Minecraft var1, InteractionHand var2, ItemStack var3, ii.b var4);

   private native boolean a(ItemStack var1);

   private native ItemStack a(ItemStack var1, InteractionHand var2, ii.b var3);

   public static native void a(InteractionHand var0, ItemStack var1);

   public static native void b(InteractionHand var0, ItemStack var1);

   public static native void c(InteractionHand var0, ItemStack var1);

   public static native boolean a(InteractionHand var0);

   public static native void b(InteractionHand var0);

   private static native InteractionHand d();

   public static native void c(InteractionHand var0);

   private static native ItemStack d(InteractionHand var0);

   private static native void e(InteractionHand var0);

   private static native ItemStack f(InteractionHand var0);

   private native ItemStack b(ItemStack var1, InteractionHand var2, ii.b var3);

   private native ItemStack c(ItemStack var1, InteractionHand var2, ii.b var3);

   private static native void g(InteractionHand var0);

   private static native ItemStack h(InteractionHand var0);

   private native boolean a(ii.b var1);

   private native boolean b(ItemStack var1);

   private static native boolean c(ItemStack var0);

   private static native boolean d(ItemStack var0);

   private native boolean h(Minecraft var1);

   private native boolean a(fQ var1);

   private native void a(boolean var1);

   private native boolean e(ItemStack var1);

   private native boolean c(Minecraft var1, InteractionHand var2);

   private native boolean d(Minecraft var1, InteractionHand var2);

   private native InteractionHand a(Minecraft var1, boolean var2, ii.a var3);

   private static native boolean f(ItemStack var0);

   public static native boolean a(Player var0, InteractionHand var1);

   private native boolean b(ii.b var1);

   private native boolean c(ii.b var1);

   private native BlockState a(Minecraft var1, BlockHitResult var2);

   private native boolean b(fQ var1);

   private native fQ c(Minecraft var1, InteractionHand var2, ItemStack var3);

   private native boolean i(Minecraft var1);

   private native boolean j(Minecraft var1);

   private native boolean k(Minecraft var1);

   private native boolean l(Minecraft var1);

   static {
      NativeMethodLookup.lookup(ij.class, 1036);
      compiled$clinit$5e8b4f57();
   }

   private record a() {
      private final String a;
      private final InteractionHand b;
      private final Level c;
      private final UUID d;
      private final long e;

      private a(String var1, InteractionHand var2, Level var3, UUID var4, long var5) {
         this.compiled$init$68f4da54$1120(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native InteractionHand b();

      public native Level c();

      public native UUID d();

      public native long e();

      static {
         NativeMethodLookup.lookup(ij.a.class, 1034);
      }
   }

   private record b() {
      private final fQ a;
      private final gr.g b;

      private b(fQ var1, gr.g var2) {
         this.compiled$init$68f4da55$1121(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native gr.g b();

      static {
         NativeMethodLookup.lookup(ij.b.class, 1035);
      }
   }
}
