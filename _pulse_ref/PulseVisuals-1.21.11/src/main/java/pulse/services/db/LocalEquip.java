package pulse.services.db;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class LocalEquip {
   private LocalEquip() {
   }

   public static void later(Runnable task) {
      Thread thread = new Thread(() -> {
         int[] delays = new int[]{1500, 5000, 15000};
         for (int delay : delays) {
            try {
               Thread.sleep(delay);
            } catch (InterruptedException var3) {
               return;
            }

            try {
               task.run();
            } catch (Throwable var4) {
            }
         }
      }, "Pulse-LocalEquip");
      thread.setDaemon(true);
      thread.start();
   }
}
