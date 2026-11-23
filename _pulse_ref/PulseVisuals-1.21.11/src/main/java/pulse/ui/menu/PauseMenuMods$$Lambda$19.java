package pulse.ui.menu;

import net.minecraft.client.gui.widget.ButtonWidget;

public final class PauseMenuMods$$Lambda$19 implements Runnable {
   private final ButtonWidget c0;

   public PauseMenuMods$$Lambda$19(ButtonWidget var1) {
      this.c0 = var1;
   }

   @Override
   public void run() {
      PauseMenuMods.b(this.c0);
   }
}
