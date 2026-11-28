package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Healing Helper",
   b = "Подсвечивает предмет, который нужно сейчас съесть",
   c = kz.UTILITIES,
   d = "Не ест за игрока, а подсвечивает в инвентаре предмет, который сейчас стоит съесть: зелье исцеления при низком здоровье, зачарованное яблоко (чарку), золотое яблко (гэпл) или золотую морковь. По умолчанию работает только в PvP, это настройка `Только в PvP`. Главные настройки: `Порог зелья исцеления (здоровье)`, `Порог чарки (сек)` и `Порог гэпла (насыщение)`. Предметы на перезарядке не подсвечиваются."
)
public class lv extends kA {
   private final qz c;
   private final qH d;
   private final qH g;
   private final qH h;
   private final Map<Item, Integer> i;
   private List<Item> j;
   private long k;
   private int l;

   public lv() {
      this.compiled$init$5e8b4fc0$1381();
   }

   @EventHandler
   public native void a(cr var1);

   public native boolean a(ItemStack var1);

   public native int p();

   public native List<Item> q();

   private native List<Item> z();

   public native int a(Item var1);

   @Generated
   public native qz r();

   @Generated
   public native qH s();

   @Generated
   public native qH t();

   @Generated
   public native qH u();

   @Generated
   public native Map<Item, Integer> v();

   @Generated
   public native List<Item> w();

   @Generated
   public native long x();

   @Generated
   public native int y();

   static {
      NativeMethodLookup.lookup(lv.class, 1294);
   }
}
