package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;

@kB(
   a = "Damager Helper",
   b = "В блоке дамагере забирает монеты и опыт, заливает пустые бутылки",
   c = kz.UTILITIES,
   d = "Работает только при открытом окне блока дамагера, в заголовке которого есть «блок дамагер». Сам кликает по слотам этого окна: забирает монеты с золотого слитка «Монеты: $N», заливает пустые бутылки из вашего инвентаря, пока в дамагере не наберётся полный запас, и вытаскивает пузырьки опыта. Ждёт, если на курсоре лежит предмет. Если сервер несколько раз подряд отбивает клики, задача глохнет до повторного открытия окна. `Собирать монеты`, `Заливать бутылки` и `Забирать опыт` выключаются по отдельности."
)
public class ll extends kA {
   private static final String c = "блок дамагер";
   private static final long d = 200L;
   private static final int g = 60;
   private static final int h = 3;
   private static final int i = 320;
   private static final int j = 0;
   private static final int k = 1;
   private static final int l = 2;
   private final qz m;
   private final qz n;
   private final qz o;
   private final sm p;
   private int q;
   private final int[] r;
   private final boolean[] s;
   private int t;
   private int u;
   private int v;
   private int w;

   public ll() {
      this.compiled$init$5e8b4fb6$1366();
   }

   @EventHandler
   private native void a(cr var1);

   private native boolean p();

   private native int b(AbstractContainerMenu var1);

   private native int a(AbstractContainerMenu var1, boolean var2, Item var3);

   private native int b(AbstractContainerMenu var1, boolean var2, Item var3);

   private static native boolean a(char var0);

   @EventHandler
   private native void a(cs var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(ll.class, 1277);
   }
}
