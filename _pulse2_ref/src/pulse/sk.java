package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.NativeImage;
import java.util.Map;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

public class sk {
   private static final Map<String, sk.a> N;
   public static final String a = "arrow_v";
   public static final String b = "logo";
   public static final String c = "logo_free";
   public static final String d = "speaker";
   public static final String e = "pointer";
   public static final String f = "track_cover";
   public static final String g = "absorption";
   public static final String h = "bad_omen";
   public static final String i = "blindness";
   public static final String j = "conduit_power";
   public static final String k = "dolphins_grace";
   public static final String l = "fire_resistance";
   public static final String m = "glowing";
   public static final String n = "haste";
   public static final String o = "health_boost";
   public static final String p = "hero_of_the_village";
   public static final String q = "hunger";
   public static final String r = "instant_damage";
   public static final String s = "instant_health";
   public static final String t = "invisibility";
   public static final String u = "jump_boost";
   public static final String v = "levitation";
   public static final String w = "luck";
   public static final String x = "mining_fatigue";
   public static final String y = "nausea";
   public static final String z = "night_vision";
   public static final String A = "poison";
   public static final String B = "regeneration";
   public static final String C = "resistance";
   public static final String D = "saturation";
   public static final String E = "slow_falling";
   public static final String F = "slowness";
   public static final String G = "speed";
   public static final String H = "strength";
   public static final String I = "unluck";
   public static final String J = "water_breathing";
   public static final String K = "weakness";
   public static final String L = "wither";
   public static final String M = "kb_arrow";

   public static native void a();

   private static native void a(String var0, String var1);

   private static native void b(String var0, String var1);

   private static native NativeImage a(NativeImage var0);

   public static native Identifier a(String var0);

   @Nullable
   public static native sk.a b(String var0);

   static {
      NativeMethodLookup.lookup(sk.class, 1797);
      compiled$clinit$5e8b508e();
   }

   public static class a {
      private final Identifier a;
      private final int b;
      private final int c;

      public a(Identifier var1, int var2, int var3) {
         this.compiled$init$68f969cb$1926(var1, var2, var3);
      }

      public native Identifier a();

      public native int b();

      public native int c();

      static {
         NativeMethodLookup.lookup(sk.a.class, 1796);
      }
   }
}
