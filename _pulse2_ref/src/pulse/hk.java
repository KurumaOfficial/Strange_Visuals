package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;

public final class hk {
   private static final float a = 0.3F;
   private static final float b = 2.0F;
   private static final float c = 0.75F;
   private static final float d = 0.05F;
   private static final float e = 0.7F;

   private hk() {
   }

   public static native float a(Player var0);

   public static native float a(EnumMap<InteractionHand, Float> var0, EnumMap<InteractionHand, Long> var1, InteractionHand var2, float var3);

   public static native float a(float var0, float var1, long var2, long var4);

   static {
      NativeMethodLookup.lookup(hk.class, 921);
   }
}
