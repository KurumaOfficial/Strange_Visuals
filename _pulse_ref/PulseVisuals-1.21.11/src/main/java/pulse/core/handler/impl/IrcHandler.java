package pulse.core.handler.impl;

import meteordevelopment.orbit.EventHandler;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.json.JSONObject;
import pulse.Pulse;
import pulse.core.event.impl.ChatEvent;
import pulse.core.handler.Handler;
import pulse.core.handler.HandlerInfo;
import pulse.services.accounts.UserInfo;
import pulse.services.tracker.v2.RealtimeSyncServiceV2;

@Environment(EnvType.CLIENT)
@HandlerInfo(a = true)
public class IrcHandler extends Handler {
   private static final String PREFIX = ".irc ";

   public IrcHandler() {
      IrcClient.start();
   }

   @EventHandler
   public void a(ChatEvent event) {
      if (event == null || event.d() == null) {
         return;
      }

      String message = event.d();
      if (!message.startsWith(PREFIX)) {
         return;
      }

      String text = message.substring(PREFIX.length()).trim();
      if (text.isEmpty()) {
         return;
      }

      IrcClient.sendMessage(text);
      event.b();
   }
}
