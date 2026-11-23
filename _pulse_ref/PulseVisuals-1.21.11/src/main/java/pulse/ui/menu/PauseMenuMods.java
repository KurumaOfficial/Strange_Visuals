package pulse.ui.menu;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.widget.ButtonWidget;
import pulse.Pulse;
import pulse.mixin.accessor.ButtonWidgetAccessor;

@Environment(EnvType.CLIENT)
public final class PauseMenuMods {
   private static final String[] a = new String[]{
      "menu.returnToGame",
      "menu.options",
      "menu.shareToLan",
      "gui.advancements",
      "gui.stats",
      "menu.sendFeedback",
      "menu.feedback",
      "menu.reportBugs",
      "menu.playerReporting",
      "menu.disconnect",
      "menu.returnToMenu",
      "menu.quit",
      "menu.game"
   };
   private static final Set<String> b = Set.of("Кейбинд менеджер");
   private static final String[] c = new String[]{"recording"};

   private PauseMenuMods() {
   }

   @Compile
   public static List<PauseMenuMods.Entry> a(MinecraftClient var0, int var1, int var2) {
      List<PauseMenuMods.Entry> result = new java.util.ArrayList<>();
      try {
         Set<String> vanilla = new java.util.HashSet<>();
         for (String key : a) {
            vanilla.add(net.minecraft.text.Text.translatable(key).getString());
         }
         var screen = new net.minecraft.client.gui.screen.GameMenuScreen(true);
         var accessor = (pulse.mixin.accessor.ScreenAccessor)screen;
         accessor.pulse$setClient(var0);
         accessor.pulse$setTextRenderer(var0.textRenderer);
         screen.init(var1, var2);
         int children = 0;
         int buttons = 0;
         var iterator = screen.children().iterator();
         while (iterator.hasNext()) {
            Object raw = iterator.next();
            children++;
            net.minecraft.client.gui.Element child;
            try {
               child = (net.minecraft.client.gui.Element)raw;
            } catch (RuntimeException | Error failure) {
               iterator.hasNext();
               throw failure;
            }
            if (!(child instanceof ButtonWidget button)) {
               continue;
            }
            buttons++;
            String label = button.getMessage() == null ? "" : button.getMessage().getString();
            Pulse.m().info("[PauseMenuMods] кнопка: '{}' ({})", label, child.getClass().getName());
            if (!label.isBlank() && !vanilla.contains(label) && !b.contains(label) && !a(label)) {
               result.add(new PauseMenuMods.Entry(label, () -> b(button)));
            }
         }
         Pulse.m().info("[PauseMenuMods] детей={}, кнопок(ButtonWidget)={}, собрано={}", children, buttons, result.size());
      } catch (Throwable failure) {
         Pulse.m().warn("Не удалось собрать кнопки модов из меню паузы", failure);
      }
      return result;
   }

   private static boolean a(String var0) {
      String var1 = var0.toLowerCase();

      for (String var5 : c) {
         if (var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   private static void a(ButtonWidget var0) {
      try {
         ((ButtonWidgetAccessor)var0).pulse$getOnPress().onPress(var0);
      } catch (Throwable var2) {
         Pulse.m().warn("Ошибка запуска кнопки мода из меню паузы", var2);
      }
   }

   public static void b(ButtonWidget var0) {
      a(var0);
   }

   static {
      NativeMethodLookup.lookup(PauseMenuMods.class, 39);
   }

   @Environment(EnvType.CLIENT)
   public static final class Entry {
      public final String a;
      public final Runnable b;

      Entry(String var1, Runnable var2) {
         this.a = var1;
         this.b = var2;
      }
   }
}
