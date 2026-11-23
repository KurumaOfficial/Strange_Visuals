package pulse.ui.clickgui.menu.configs;

import java.util.function.BiConsumer;

public final class ConfigsListPanel$$Lambda$3 implements BiConsumer {
   private final ConfigsListPanel c0;
   private final ConfigEntry c1;

   public ConfigsListPanel$$Lambda$3(ConfigsListPanel var1, ConfigEntry var2) {
      this.c0 = var1;
      this.c1 = var2;
   }

   @Override
   public void accept(Object var1, Object var2) {
      this.c0.a(this.c1, (String)var1, (String)var2);
   }
}
