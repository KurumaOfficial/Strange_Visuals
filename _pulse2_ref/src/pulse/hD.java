package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class hD {
   private static final float a = 0.1F;
   private static final float b = 0.25F;
   private static final float c = 0.05F;
   private boolean d;
   private fQ e;
   private InteractionHand f;
   private int g;
   private ItemStack h;
   private fQ i;
   private InteractionHand j;
   private ItemStack k;
   private gr.g l;
   private long m;
   private float n;

   public hD() {
      this.compiled$init$5e8b4f12$1050();
   }

   public native void a(Minecraft var1);

   native void a(fO var1);

   private native void a(Minecraft var1, InteractionHand var2, hD.a var3);

   native void a(fO var1, fQ var2, boolean var3, boolean var4);

   private native hD.a a(Minecraft var1, InteractionHand var2, ItemStack var3);

   private native boolean a(Minecraft var1, InteractionHand var2, ItemStack var3, int var4);

   private native void b(Minecraft var1);

   native void a(fO var1, fQ var2, float var3);

   native boolean b(fO var1);

   native boolean a(fO var1, fQ var2);

   private native void a();

   static {
      NativeMethodLookup.lookup(hD.class, 965);
   }

   private record a() {
      private final fQ a;
      private final boolean b;

      private a(fQ var1, boolean var2) {
         this.compiled$init$68f3d74f$1049(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native boolean b();

      static {
         NativeMethodLookup.lookup(hD.a.class, 964);
      }
   }
}
