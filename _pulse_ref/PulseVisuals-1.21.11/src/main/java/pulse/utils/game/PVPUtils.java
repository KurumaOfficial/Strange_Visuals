package pulse.utils.game;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;
import pulse.core.api.IMinecraft;
import pulse.mixin.accessor.BossBarHudAccessor;

@Environment(EnvType.CLIENT)
public final class PVPUtils implements IMinecraft {
   private static final Pattern a = Pattern.compile("(?i)(?:pvp|пвп)");
   private static final Pattern b = Pattern.compile("(\\d+)");
   private static long c = Long.MIN_VALUE;
   private static Object f = null;
   private static PVPUtils.PVPState g = null;

   public static PVPUtils.PVPState a() {
      ClientWorld var0 = d.world;
      if (var0 == null) {
         g = null;
         f = null;
         return new PVPUtils.PVPState(false, 0);
      } else {
         long var1 = d.world.getTime();
         if (g != null && f == var0 && c == var1) {
            return g;
         } else {
            PVPUtils.PVPState var3 = b();
            g = var3;
            c = var1;
            f = var0;
            return var3;
         }
      }
   }

   private static PVPUtils.PVPState b() {
      PVPUtils.PVPState var0 = null;
      BossBarHud var1 = d.inGameHud.getBossBarHud();
      var var2 = ((BossBarHudAccessor)var1).getBossBars();

      for (ClientBossBar var4 : var2.values()) {
         Text var5 = var4.getName();
         String var6 = var5.getString();
         if (var6.toLowerCase().contains("дуэль")) {
            return new PVPUtils.PVPState(true, 0);
         }

         Matcher var7 = a.matcher(var6);
         if (var7.find()) {
            int var8 = 0;
            Matcher var9 = b.matcher(var6);
            if (var9.find()) {
               var8 = Integer.parseInt(var9.group(1));
            }

            if (var0 == null) {
               var0 = new PVPUtils.PVPState(true, var8);
            }
         }
      }

      return var0 != null ? var0 : new PVPUtils.PVPState(false, 0);
   }

   @Generated
   private PVPUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   @Environment(EnvType.CLIENT)
   public static class PVPState {
      private final boolean a;
      private final int b;

      @Generated
      public PVPState(boolean var1, int var2) {
         this.a = var1;
         this.b = var2;
      }

      @Generated
      public boolean a() {
         return this.a;
      }

      @Generated
      public int b() {
         return this.b;
      }
   }
}
