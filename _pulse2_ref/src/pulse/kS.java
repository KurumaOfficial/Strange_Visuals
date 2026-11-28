package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;

@kB(
   a = "Target HUD",
   b = "Show target info",
   c = kz.HUD,
   d = "Выводит на экран карточку с информацией о цели. Настройки: `Размытие фона` размывает кадр под карточкой, `Предметы и броня` показывает снаряжение цели, `Прогресс использования` показывает рядом кружок с предметом, который цель сейчас ест, пьёт или натягивает, `Масштаб` меняет размер карточки, `Время жизни таргета` задаёт, как долго карточка висит на экране. Особых условий, серверов, рангов или предметов модуль не требует."
)
public class kS extends kA {
   public final qz c;
   public final qz d;
   public final qz g;
   private final qH h;
   private final qH i;

   public kS() {
      this.compiled$init$5e8b4f7e$1345();
   }

   @Generated
   public native qz p();

   @Generated
   public native qz q();

   @Generated
   public native qz r();

   @Generated
   public native qH s();

   @Generated
   public native qH t();

   static {
      NativeMethodLookup.lookup(kS.class, 1257);
   }
}
