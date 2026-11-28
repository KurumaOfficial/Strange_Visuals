package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Auto Fly",
   b = "Включает /fly при надетых элитрах",
   c = kz.UTILITIES,
   d = "Сам отправляет команду `/fly`, когда игрок надевает элитры. Работает только там, где ранг виден в скорборде строкой «Ранг: …», и только у рангов Герцог и Князь. У остальных команда не отправляется. Если флай уже выдан, повторно команду не шлёт, чтобы его не выключить. Настроек нет. Не сработает, пока скорборд не прогрузился после входа на сервер."
)
public class lb extends kA {
   private static final String[] c;
   private static final long d = 3000L;
   private final sm g;
   private boolean h;

   public lb() {
      this.compiled$init$5e8b4fac$1356();
   }

   @EventHandler
   private native void a(cr var1);

   @EventHandler
   private native void a(cs var1);

   @Override
   public native void e();

   static {
      NativeMethodLookup.lookup(lb.class, 1267);
      compiled$clinit$5e8b4fac();
   }

   private static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(lb.a.class, 1266);
         compiled$clinit$68f61969();
      }
   }
}
