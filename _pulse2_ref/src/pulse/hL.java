package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class hL {
   private static final float a = 0.5F;
   private static final float b = 1.0E-4F;
   private static final double c = 2.0;
   private static final double d = 12.0;
   private static final double e = -0.04;
   private static final float f = 0.24F;
   private static String g;
   private fQ h;
   private gr.g i;

   public native void a(Minecraft var1);

   private native void b();

   public static native String a();

   private native hL.a a(Minecraft var1, String var2, float var3);

   private native hL.a a(Minecraft var1, ItemStack var2, InteractionHand var3, String var4, float var5);

   private native gr.g a(ItemStack var1, String var2, float var3);

   private static native float a(gr.g var0);

   private static native float a(LocalPlayer var0, double var1);

   private static native double a(LocalPlayer var0);

   private static native boolean a(fQ var0);

   static {
      NativeMethodLookup.lookup(hL.class, 982);
   }

   private record a() {
      private final fQ a;
      private final InteractionHand b;
      private final gr.g c;

      private a(fQ var1, InteractionHand var2, gr.g var3) {
         this.compiled$init$68f3f557$1066(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native InteractionHand b();

      public native gr.g c();

      static {
         NativeMethodLookup.lookup(hL.a.class, 981);
      }
   }
}
