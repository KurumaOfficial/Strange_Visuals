package pulse;

import aethereal.NativeMethodLookup;

@kB(
   a = "Streamer Mode",
   b = "Скрывает имя игрока и другую личную информацию",
   c = kz.UTILITIES,
   d = "Скрывает личные данные на экране: ник (`Скрыть ник`), номер анархии (`Скрыть номер анархии`) и координаты (`Скрыть координаты`). Каждый переключатель выключен по умолчанию и включается отдельно. Команды в чат модуль не отправляет. Настроек, связанных с серверами или рангами, нет."
)
public class lL extends kA {
   public final qz c;
   public final qz d;
   public final qz g;
   public static final String h = "pulse";
   private static final ThreadLocal<Integer> i;

   public lL() {
      this.compiled$init$5e8b4f96$1404();
   }

   public static native String a(String var0, String var1);

   public static native String a(String var0);

   public static native boolean p();

   public static native void q();

   public static native void r();

   static {
      NativeMethodLookup.lookup(lL.class, 1317);
      compiled$clinit$5e8b4f96();
   }
}
