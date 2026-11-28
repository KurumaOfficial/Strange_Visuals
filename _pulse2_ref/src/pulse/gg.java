package pulse;

import aethereal.NativeMethodLookup;
import java.lang.reflect.Method;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class gg {
   private static final String a = "net.bettercombat.api.client.BetterCombatClientEvents";
   private static final String b = "net.bettercombat.api.client.BetterCombatClientEvents$PlayerAttackStart";
   private static final String c = "net.bettercombat.api.client.BetterCombatClientEvents$PlayerAttackHit";
   private static final String d = "net.bettercombat.client.BetterCombatClientMod";
   private static final String e = "com.zigythebird.playeranim.api.PlayerAnimationAccess";
   private static final String f = "net.bettercombat.logic.WeaponRegistry";
   private static boolean g;
   private static boolean h;
   private static Object i;
   private static Boolean j;
   private static Boolean k;
   private static Method l;

   private gg() {
   }

   public static native void a();

   public static native boolean b();

   public static native boolean a(ItemStack var0);

   public static native void a(LocalPlayer var0);

   public static native void b(LocalPlayer var0);

   public static native void a(boolean var0);

   private static native void a(Object var0, Object var1);

   private static native void b(Object var0, Object var1);

   private static native boolean a(Object var0);

   private static native void c(LocalPlayer var0);

   private static native boolean a(Player var0);

   private static native Method a(Object var0, Class<?> var1);

   private static native Object a(String var0, String var1, Method var2);

   private static native void a(Object var0, boolean var1);

   private static native void b(Object var0);

   private static native Method a(Class<?> var0, String var1, int var2);

   private static native Object a(Class<?> var0, String var1);

   static {
      NativeMethodLookup.lookup(gg.class, 805);
      compiled$clinit$5e8b4f16();
   }

   private static native boolean a(String var0);
}
