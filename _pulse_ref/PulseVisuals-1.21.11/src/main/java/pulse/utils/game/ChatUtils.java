package pulse.utils.game;

import pulse.utils.render.ColorUtils;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import pulse.Pulse;
import pulse.core.api.IMinecraft;
import pulse.features.modules.ModuleRegistry;
import pulse.features.modules.hud.ClientColorModule;

@Environment(EnvType.CLIENT)
public final class ChatUtils implements IMinecraft {
   private static final String a = "[pulse] ";

   public static void a(Text var0) {
      if (d.player != null) {
         d.player.sendMessage(var0, false);
      }
   }

   public static void a(String var0) {
      if (d.player != null) {
         d.player.networkHandler.sendChatCommand(var0);
      }
   }

   public static void a(Object var0) {
      if (var0 == null) {
         var0 = "null";
      }

      if (d.player == null) {
         Pulse.m().info("(CHAT) " + var0);
      } else {
         Object var1 = var0;
         Runnable var2 = () -> {
            MutableText var1x = b("[Pulse] ")
               .append(Text.literal("» ").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(16777215))))
               .append(Text.literal(("§7" + var1).replace("&", "§")));
            d.inGameHud.getChatHud().addMessage(var1x);
         };
         if (RenderSystem.isOnRenderThread()) {
            var2.run();
         } else {
            d.execute(var2);
         }
      }
   }

   public static void b(Text var0) {
      if (d.player != null) {
         Runnable var1 = () -> {
            MutableText var1x = b("[Pulse] ").append(Text.literal("» ").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(16777215)))).append(var0);
            d.inGameHud.getChatHud().addMessage(var1x);
         };
         if (RenderSystem.isOnRenderThread()) {
            var1.run();
         } else {
            d.execute(var1);
         }
      }
   }

   public static MutableText b(String var0) {
      MutableText var1 = Text.literal("");
      Color var2 = new Color(a());
      Color var3 = a(var2);
      int var4 = var0.length();

      for (int var5 = 0; var5 < var4; var5++) {
         float var6 = var4 > 1 ? (float)var5 / (var4 - 1) : 0.0F;
         Color var7 = ColorUtils.a(var2, var3, var6);
         var1.append(Text.literal(String.valueOf(var0.charAt(var5))).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(var7.getRGB()))));
      }

      return var1;
   }

   private static int a() {
      ClientColorModule var0 = ModuleRegistry.aw;
      return var0.o();
   }

   private static Color a(Color var0) {
      float[] var1 = Color.RGBtoHSB(var0.getRed(), var0.getGreen(), var0.getBlue(), null);
      float var2 = Math.max(0.0F, var1[1] - 0.3F);
      float var3 = Math.min(1.0F, var1[2] + 0.2F);
      return new Color(Color.HSBtoRGB(var1[0], var2, var3));
   }

   @Generated
   private ChatUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
