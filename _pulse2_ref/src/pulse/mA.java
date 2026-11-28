package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Custom Enchant",
   b = "Свой блеск зачарований: цвет и узоры вместо ванильного или поверх",
   c = kz.VISUALS,
   d = "Меняет блеск зачарований: цвет и узор. `Режим` выбирает цвет: `Статичный` - один цвет, `Градиент` - переход между `Цвет` и `Второй цвет`, `Перламутр` - оттенок мягко плывёт вокруг `Цвет`. `Узор` - `Шёлк`, `Змейка` или `Пиксели`, а `Скорость`, `Масштаб` и `Яркость` его настраивают. `Поверх ванильного блеска` накладывает блеск поверх ванильного, `Блеск без зачарований` добавляет блеск всему снаряжению с прочностью. Цвет и узор одинаковы у всех вещей."
)
public class mA extends kA {
   private static final String c = "Статичный";
   private static final String d = "Градиент";
   private static final String g = "Перламутр";
   private static final String h = "Шёлк";
   private static final String i = "Змейка";
   private static final String j = "Пиксели";
   private static final float k = 4.0F;
   private static final double l = 3600.0;
   private static volatile mA m;
   private final qG n;
   private final qJ o;
   private final qL p;
   private final qA q;
   private final qJ r;
   private final qG s;
   private final qH t;
   private final qH u;
   private final qH v;
   private final qJ w;
   private final qz x;
   private final qz y;
   private final qz z;
   private final qz A;
   private double B;
   private long C;
   private final float[] D;

   public mA() {
      this.compiled$init$5e8b4faa$1456();
   }

   public native boolean a(po.a var1);

   public native boolean p();

   public native float[] b(po.a var1);

   public static native boolean a(ItemStack var0);

   private native void q();

   static {
      NativeMethodLookup.lookup(mA.class, 1365);
   }
}
