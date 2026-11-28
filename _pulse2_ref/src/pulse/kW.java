package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.EquipmentSlot;

@kB(
   a = "Armor Notifier",
   b = "Уведомляет о низкой прочности брони",
   c = kz.UTILITIES,
   d = "Предупреждает, когда прочность одной из частей брони падает до порога: шлема, нагрудника, поножей или ботинок. Показывает уведомление с названием части и процентом прочности. Настройка `Порог (%)` от 1 до 50, по умолчанию 20: уведомление приходит, когда прочность не выше этого значения. Про одну и ту же часть повторно не напоминает, пока её не починят выше порога. Предметы без прочности игнорируются. Серверов и рангов не проверяет."
)
public class kW extends kA {
   private final qH c;
   private static final EquipmentSlot[] d;
   private static final String[] g;
   private final boolean[] h;
   private long i;

   public kW() {
      this.compiled$init$5e8b4f82$1349();
   }

   @EventHandler
   private native void a(cr var1);

   static {
      NativeMethodLookup.lookup(kW.class, 1260);
      compiled$clinit$5e8b4f82();
   }
}
