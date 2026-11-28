package pulse;

import aethereal.NativeMethodLookup;
import java.lang.reflect.Method;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class go {
   private static final String[] a;
   private static final String b = "fuzs.puzzleslib.api.event.v1.core.EventResult";
   private static boolean c;
   private static boolean d;
   private static Method e;
   private static Method f;
   private static Object g;
   private static InteractionHand h;

   private go() {
   }

   public static native void a();

   public static native boolean b();

   public static native boolean a(InteractionHand var0);

   public static native void a(Player var0, InteractionHand var1);

   public static native void b(Player var0, InteractionHand var1);

   public static native boolean a(LivingEntity var0);

   public static native double b(LivingEntity var0);

   public static native Object c();

   private static native Method a(Class<?> var0, String var1, int var2);

   static {
      NativeMethodLookup.lookup(go.class, 817);
      compiled$clinit$5e8b4f1e();
   }

   private static native Class<?> a(String... var0);
}
