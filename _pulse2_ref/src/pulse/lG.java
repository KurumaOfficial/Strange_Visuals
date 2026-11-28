package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.apache.logging.log4j.Logger;

@kB(
   a = "RW Joiner",
   b = "Автоматически подключается к выбранному грифу ReallyWorld",
   c = kz.UTILITIES,
   d = "Сам подключает к выбранному грифу ReallyWorld: берёт компас из хотбара, в меню выбирает «ГРИФЕРСКОЕ ВЫЖИВАНИЕ», листает страницы и нажимает нужный гриф, номер которого задаётся в `Номер грифа`. Работает только в лобби, где в шапке списка игроков написано «Вы находитесь в: Lobby»; в другом месте модуль сразу выключается. Компас нужен в первых девяти слотах хотбара. После успешного входа модуль выключается сам. При ошибке подключения пробует снова."
)
public class lG extends kA {
   private static final Logger c;
   private final qD d;
   private static final String g = "ГРИФЕРСКОЕ ВЫЖИВАНИЕ";
   private static final int h = 5000;
   private static final int i = 32;
   private final sm j;
   private int k;
   private String l;
   private boolean m;
   private boolean n;
   private boolean o;
   private List<ItemStack> p;
   private int q;
   private int r;
   private long s;
   private static final long t = 100L;
   private static final long u = 1000L;
   private boolean v;
   private long w;
   private long x;
   private static final long y = 3000L;

   public lG() {
      this.compiled$init$5e8b4f91$1398();
   }

   @EventHandler
   public native void a(cr var1);

   private native Optional<Integer> a(Item var1);

   private native void a(String var1);

   @EventHandler
   public native void a(cf var1);

   @EventHandler
   public native void a(cs var1);

   @EventHandler
   public native void a(cd var1);

   @Override
   public native void e();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lG.class, 1311);
      compiled$clinit$5e8b4f91();
   }
}
