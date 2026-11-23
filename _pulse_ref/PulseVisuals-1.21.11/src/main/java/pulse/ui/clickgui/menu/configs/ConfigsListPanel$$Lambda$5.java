package pulse.ui.clickgui.menu.configs;

import java.util.function.Consumer;
import pulse.config.ConfigData;
import pulse.config.cloud.CloudConfigManager;

public final class ConfigsListPanel$$Lambda$5 implements Consumer {
   private final CloudConfigManager c0;
   private final ConfigEntry c1;

   public ConfigsListPanel$$Lambda$5(CloudConfigManager var1, ConfigEntry var2) {
      this.c0 = var1;
      this.c1 = var2;
   }

   @Override
   public void accept(Object var1) {
      ConfigsListPanel.a(this.c0, this.c1, (ConfigData)var1);
   }
}
