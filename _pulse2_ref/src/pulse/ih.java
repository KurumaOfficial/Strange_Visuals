package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

public class ih {
   private static final Map<Integer, Boolean> a;

   public static native void a(InteractionHand var0);

   public native void a(Minecraft var1);

   private native void a(Minecraft var1, ih.a var2);

   private native ih.a a(Minecraft var1, String var2, int var3, String var4);

   private native ih.a a(Minecraft var1, ItemStack var2, InteractionHand var3, String var4, int var5, String var6);

   private native gr.g a(List<gr.g> var1, int var2, String var3);

   private native ie.a b(Minecraft var1);

   private native void a(List<ih.b> var1, List<gr.g> var2, InteractionHand var3);

   private native boolean a(Minecraft var1, InteractionHand var2);

   private native void a(Minecraft var1, InteractionHand var2, HumanoidArm var3);

   static {
      NativeMethodLookup.lookup(ih.class, 1030);
      compiled$clinit$5e8b4f55();
   }

   private record a() {
      private final fQ a;
      private final InteractionHand b;
      private final gr.g c;

      private a(fQ var1, InteractionHand var2, gr.g var3) {
         this.compiled$init$68f4d2d2$1114(var1, var2, var3);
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
         NativeMethodLookup.lookup(ih.a.class, 1028);
      }
   }

   private record b() {
      private final InteractionHand a;
      private final int b;
      private final String c;
      private final gr.g d;

      private b(InteractionHand var1, int var2, String var3, gr.g var4) {
         this.compiled$init$68f4d2d3$1115(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native InteractionHand a();

      public native int b();

      public native String c();

      public native gr.g d();

      static {
         NativeMethodLookup.lookup(ih.b.class, 1029);
      }
   }
}
