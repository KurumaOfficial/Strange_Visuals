package pulse.ui.clickgui.menu.configs;

import java.util.function.BiConsumer;

public final class ConfigsListPanel$$Lambda$1 implements BiConsumer {
   private final ConfigsListPanel c0;

   public ConfigsListPanel$$Lambda$1(ConfigsListPanel var1) {
      this.c0 = var1;
   }

   @Override
   public void accept(Object var1, Object var2) {
      this.c0.a((ConfigEntry)var1, (Float[])var2);
   }
}
