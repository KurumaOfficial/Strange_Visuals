package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Armor Color",
   b = "Перекрашивает броню в свой цвет или градиент",
   c = kz.VISUALS,
   d = "Перекрашивает надетую броню в выбранный цвет. `Режим`: «Статичный» - один цвет на всю броню, «Градиент» - от `Цвет` у шлема до `Второй цвет` у ботинок; при включённом `Перелив` цвета бегут по броне. `Кому`: всем, только себе или только другим игрокам. Прозрачность цвета задаёт силу покраски: при низкой прозрачности броня остаётся почти ванильной. Нашивки и блеск не меняются. Броню, которую красит этот модуль, Armor Durability не трогает."
)
public class mq extends kA {
   private static final String c = "Статичный";
   private static final String d = "Градиент";
   private static final String g = "Всем";
   private static final String h = "Себе";
   private static final String i = "Другим";
   private static final long j = 4000L;
   private final qG k;
   private final qG l;
   private final qJ m;
   private final qL n;
   private final qA o;
   private final qz p;

   public mq() {
      this.compiled$init$5e8b4fda$1444();
   }

   public native int a(ItemStack var1);

   private native boolean p();

   private native Color q();

   private static native float a(EquipmentSlot var0);

   private static native Color a(Color var0, Color var1, float var2);

   static {
      NativeMethodLookup.lookup(mq.class, 1354);
   }
}
