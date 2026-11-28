package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.network.chat.Component;

@kB(
   a = "Chat Helper",
   b = "Антиспам и сохранение истории чата",
   c = kz.UTILITIES,
   d = "Три функции для чата. `Анти спам` склеивает одинаковые сообщения, пришедшие подряд, в одну строку с числом повторов. `Сохранять историю` не даёт очистить чат, пока модуль включён. `Фикс раскладки команд`: если команда набрана русскими буквами, модуль сам отправляет её в английской раскладке вместо вашего ввода; смешанные команды не трогает. Ранг, предметы и сервер не важны, отдельной клавиши не нужно."
)
public class li extends kA {
   private final qz c;
   private final qz d;
   private final qz g;
   private static final String h = "йцукенгшщзхъфывапролджэячсмитьбю.ЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮ,";
   private static final String i = "qwertyuiop[]asdfghjkl;'zxcvbnm,./QWERTYUIOP{}ASDFGHJKL:\"ZXCVBNM<>?";
   private String j;
   private int k;
   private GuiMessage l;
   private static boolean m;

   public li() {
      this.compiled$init$5e8b4fb3$1363();
   }

   public native boolean a(ChatComponent var1, Component var2);

   @EventHandler
   public native void a(bS var1);

   public native boolean p();

   static {
      NativeMethodLookup.lookup(li.class, 1274);
      compiled$clinit$5e8b4fb3();
   }
}
