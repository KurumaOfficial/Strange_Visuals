package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;

public class hF {
   private static final float a = 0.25F;
   private static final float b = 0.25F;
   private static final float c = 0.1F;
   private static final float d = 0.25F;
   private static volatile boolean e;
   private static volatile boolean f;
   private static volatile HumanoidArm g;
   private static volatile ItemStack h;
   private boolean i;
   private boolean j;
   private boolean k;
   private boolean l;
   private fQ m;
   private long n;
   private InteractionHand o;
   private boolean p;
   private hF.b q;
   private fQ r;
   private fQ s;
   private fQ t;
   private gr.g u;
   private ItemStack v;
   private ItemStack w;

   public hF() {
      this.compiled$init$5e8b4f14$1055();
   }

   public native void a(Minecraft var1);

   public static native boolean a();

   public static native boolean b();

   public static native ItemStack a(HumanoidArm var0);

   public static native String b(HumanoidArm var0);

   private native void a(InteractionHand var1, ItemStack var2);

   private static native void d();

   private native void a(Minecraft var1, InteractionHand var2, ItemStack var3, fQ var4, gr.g var5);

   private native void a(Minecraft var1, InteractionHand var2, ItemStack var3, hF.a var4);

   private native void b(Minecraft var1, InteractionHand var2, ItemStack var3, fQ var4, gr.g var5);

   private native void a(Minecraft var1, InteractionHand var2, fQ var3, gr.g var4, boolean var5);

   private native void a(InteractionHand var1);

   native boolean a(fO var1);

   native void a(boolean var1, ItemStack var2);

   native void a(fO var1, fQ var2, gr.g var3, boolean var4);

   native void a(fO var1, fQ var2, gr.g var3);

   native boolean b(fO var1, fQ var2, gr.g var3, boolean var4);

   native void b(fO var1, fQ var2, gr.g var3);

   private native void a(fO var1, fQ var2, gr.g var3, hF.b var4, boolean var5, float var6);

   private native void a(fO var1, fQ var2, hF.b var3, gr.g var4);

   native void b(fO var1);

   native void c(fO var1);

   private static native float a(fQ var0);

   private native boolean a(ItemStack var1, ItemStack var2);

   private native ItemStack c(ItemStack var1);

   private native void e();

   public static native boolean a(ItemStack var0);

   private static native boolean d(ItemStack var0);

   private native hF.a e(ItemStack var1);

   private native gr.g a(ItemStack var1, ItemUseAnimation var2, boolean var3);

   private native gr.g b(ItemStack var1, ItemUseAnimation var2, boolean var3);

   public native boolean c();

   private native boolean b(Minecraft var1);

   native boolean b(ItemStack var1);

   private native void a(Minecraft var1, InteractionHand var2);

   private native boolean c(Minecraft var1);

   private native hF.a a(Minecraft var1, InteractionHand var2, ItemStack var3, gr.g var4);

   private native fQ a(String var1, Minecraft var2, InteractionHand var3, String var4);

   static {
      NativeMethodLookup.lookup(hF.class, 970);
      compiled$clinit$5e8b4f14();
   }

   private record a() {
      private final fQ a;
      private final gr.g b;
      private final fQ c;
      private final fQ d;
      private final fQ e;

      private a(fQ var1, gr.g var2, fQ var3, fQ var4, fQ var5) {
         this.compiled$init$68f3ded1$1052(var1, var2, var3, var4, var5);
      }

      private static native hF.a a(fQ var0, gr.g var1);

      private static native hF.a a(fQ var0, fQ var1, fQ var2, gr.g var3);

      private native boolean f();

      private native boolean g();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native gr.g b();

      public native fQ c();

      public native fQ d();

      public native fQ e();

      static {
         NativeMethodLookup.lookup(hF.a.class, 967);
      }
   }

   private static enum b {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(hF.b.class, 968);
         compiled$clinit$68f3ded2();
      }
   }

   private static final class c {
      private native boolean a(fQ var1);

      private native boolean a(fQ var1, float var2);

      private native boolean b(fQ var1);

      static {
         NativeMethodLookup.lookup(hF.c.class, 969);
      }
   }
}
