package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;

@kB(
   a = "Hotkeys",
   b = "Display hotkey bindings",
   c = kz.HUD,
   d = "Выводит на экран список назначенных горячих клавиш отдельным элементом HUD. Сервер, ранг и предметы модуль не проверяет и команд не шлёт. Настройки: `Заголовок` - строка с иконкой и названием над списком, `Размытие фона` - размытие кадра под элементом, `Масштаб` - размер от 0.8 до 2.0. Других настроек у модуля нет."
)
public class kK extends kA {
   public final qz c;
   public final qz d;
   private final qH g;

   public kK() {
      this.compiled$init$5e8b4f76$1334();
   }

   @Generated
   public native qz p();

   @Generated
   public native qz q();

   @Generated
   public native qH r();

   static {
      NativeMethodLookup.lookup(kK.class, 1248);
   }
}
