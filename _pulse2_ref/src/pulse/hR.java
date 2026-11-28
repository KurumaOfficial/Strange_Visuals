package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class hR {
   public native void a(Minecraft var1);

   private native void a(Minecraft var1, hR.a var2);

   private native hR.a a(Minecraft var1, String var2);

   private native hR.a a(Minecraft var1, ItemStack var2, InteractionHand var3, String var4);

   static {
      NativeMethodLookup.lookup(hR.class, 995);
   }

   private record a() {
      private final fQ a;
      private final InteractionHand b;
      private final gr.g c;

      private a(fQ var1, InteractionHand var2, gr.g var3) {
         this.compiled$init$68f40bdd$1079(var1, var2, var3);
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
         NativeMethodLookup.lookup(hR.a.class, 994);
      }
   }
}
