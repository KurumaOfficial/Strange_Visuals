package pulse;

import aethereal.NativeMethodLookup;

@kB(
   a = "HW Joiner",
   b = "Автоматически подключается к выбранной анархии HolyWorld",
   c = kz.UTILITIES,
   d = "Сам подключает к выбранной анархии HolyWorld, чтобы не заходить вручную. Настройки: `Режим` (Лайт 1.16 или Лайт 1.20), затем `Номер анархии 1.16` (от 1 до 74) или `Номер анархии 1.20` (от 1 до 3); значения вне диапазона ввести нельзя. После успешного входа модуль выключается сам. Выключение вручную отменяет подключение. Если подключение не запустилось, модуль сразу выключается. `Дебаг в файл` нужен только для диагностики."
)
public class lu extends kA {
   private static final String c = "Лайт 1.16";
   private static final String d = "Лайт 1.20";
   private static final int g = 1;
   private static final int h = 74;
   private static final int i = 1;
   private static final int j = 3;
   private final qG k;
   private final qD l;
   private final qD m;
   private final qz n;

   public lu() {
      this.compiled$init$5e8b4fbf$1380();
   }

   @Override
   public native void e();

   @Override
   public native void f();

   private native int a(qD var1, int var2, int var3);

   static {
      NativeMethodLookup.lookup(lu.class, 1293);
   }
}
