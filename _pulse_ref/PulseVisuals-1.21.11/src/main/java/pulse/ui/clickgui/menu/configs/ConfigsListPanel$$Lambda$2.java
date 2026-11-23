package pulse.ui.clickgui.menu.configs;

import java.util.function.Consumer;

public final class ConfigsListPanel$$Lambda$2 implements Consumer {
   private final ConfigsListPanel c0;

   public ConfigsListPanel$$Lambda$2(ConfigsListPanel var1) {
      this.c0 = var1;
   }

   @Override
   public void accept(Object var1) {
      this.c0.c((ConfigEntry)var1);
   }
}
