package pulse.ui.clickgui.menu.configs;

public final class ConfigsMenu$$Lambda$7 implements Runnable {
   private final ConfigsMenu c0;
   private final String c1;
   private final String c2;

   public ConfigsMenu$$Lambda$7(ConfigsMenu var1, String var2, String var3) {
      this.c0 = var1;
      this.c1 = var2;
      this.c2 = var3;
   }

   @Override
   public void run() {
      this.c0.a(this.c1, this.c2);
   }
}
