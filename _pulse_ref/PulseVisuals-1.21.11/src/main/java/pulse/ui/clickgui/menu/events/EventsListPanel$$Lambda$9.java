package pulse.ui.clickgui.menu.events;

import java.util.function.Consumer;

public final class EventsListPanel$$Lambda$9 implements Consumer {
   private final EventsListPanel c0;

   public EventsListPanel$$Lambda$9(EventsListPanel var1) {
      this.c0 = var1;
   }

   @Override
   public void accept(Object var1) {
      this.c0.e((EventEntry)var1);
   }
}
