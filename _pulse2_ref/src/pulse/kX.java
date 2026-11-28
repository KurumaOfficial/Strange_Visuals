package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Auc Helper",
   b = "Автоматически перевыставляет предметы на аукционе",
   c = kz.UTILITIES,
   d = "Помогает на аукционе: после сообщения о перевыставлении сам переставляет предметы, через меню или командой `/ah resell`, открывает аукцион и закрывает окна после обновления. Не работает в PvP. Клавиша «Поиск предмета в руке» пишет `/ah search` с названием предмета из руки, поэтому клавишу нужно назначить. Настройки: `Режим перевыставления`, `Авто открытие аукциона`, `Подсветка мечей с отдачей`, которая выключена по умолчанию."
)
public class kX extends kA {
   private final qz h;
   private final qG i;
   private final qz j;
   private final qz k;
   private final qJ l;
   private final qF m;
   private final qJ n;
   private final qz o;
   private final qA p;
   private final qJ q;
   private final qz r;
   private final qG s;
   public volatile boolean c;
   public sm d;
   public volatile int g;
   private boolean t;
   private static final int u = 52;
   private static final int v = 46;
   private static final long w = 200L;
   private static final long x = 5000L;
   private static final int y = 60000;
   private static final long z = 1500L;
   private volatile kX.a A;
   private final sm B;
   private int C;
   private int D;
   private int E;
   private final sm F;
   private volatile boolean G;
   private final sm H;
   private boolean I;
   private static final Pattern J;

   public kX() {
      this.compiled$init$5e8b4f83$1351();
   }

   @EventHandler
   public native void a(cf var1);

   private native void b(int var1);

   @EventHandler
   public native void a(cr var1);

   private native void a(kX.a var1);

   private static native boolean a(AbstractContainerMenu var0, int var1);

   @EventHandler
   public native void a(cb var1);

   public native void a(ItemStack var1);

   private native String b(ItemStack var1);

   public native void a(ItemStack var1, List<Component> var2);

   public native boolean p();

   public native lV.b q();

   public native int r();

   private static native boolean a(String var0);

   private native boolean c(ItemStack var1);

   private native String b(String var1);

   @Override
   public native void e();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(kX.class, 1262);
      compiled$clinit$5e8b4f83();
   }

   private static enum a {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(kX.a.class, 1261);
         compiled$clinit$68f57f80();
      }
   }
}
