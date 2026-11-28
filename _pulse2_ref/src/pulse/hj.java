package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;

public final class hj {
   private static final float a = 0.65F;
   private static final float b = 0.1F;
   private static final float c = 0.12F;
   private static final EnumMap<InteractionHand, Float> d;

   private hj() {
   }

   public static native float a(LocalPlayer var0, InteractionHand var1);

   public static native void a(InteractionHand var0);

   static {
      NativeMethodLookup.lookup(hj.class, 920);
      compiled$clinit$5e8b4f38();
   }
}
