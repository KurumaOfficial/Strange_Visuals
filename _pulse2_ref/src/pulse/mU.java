package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import net.minecraft.client.multiplayer.PlayerInfo;

@kB(
   a = "Tab Customizer",
   b = "Кастомизация списка игроков (TAB)",
   c = kz.VISUALS,
   d = "Подсвечивает строки в списке игроков (TAB): `Подсветка себя` выделяет ваш ник, `Подсветка друзей` выделяет друзей цветом `Цвет друзей`, `Подсветка группы` выделяет участников вашей группы, если вы в ней состоите. `Друзья наверху` поднимает их выше остальных. `Пинг` показывает полоски, цифры или скрывает пинг, а `Головы игроков`, `Скрыть шапку` и `Скрыть подвал` меняют оформление. Команд в чат не шлёт."
)
public class mU extends kA {
   public final qz c;
   public final qz d;
   public final qA g;
   public final qz h;
   public final qz i;
   public final qG j;
   public final qz k;
   public final qz l;
   public final qz m;
   private static final int n = 72;
   private static final int o = 4244735;

   public mU() {
      this.compiled$init$5e8b4fbe$1483();
   }

   public native boolean p();

   public native Integer a(PlayerInfo var1);

   public native int b(PlayerInfo var1);

   public native boolean q();

   public native boolean r();

   public native boolean s();

   public native boolean t();

   public native boolean u();

   public native boolean v();

   public native int b(int var1);

   private static native String c(PlayerInfo var0);

   private native boolean a(String var1);

   private native boolean b(String var1);

   private native Integer c(String var1);

   private native boolean a(re var1, String var2);

   private static native int a(Color var0);

   static {
      NativeMethodLookup.lookup(mU.class, 1389);
   }
}
