package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.resources.Identifier;

@kB(
   a = "Sound Controller",
   b = "Контроль громкости определённых звуков",
   c = kz.UTILITIES,
   d = "Меняет громкость отдельных звуков: фейерверка, броска, разбивания и подбора пузырька опыта, трезубца, удочки, удара, крита, сплеша и звука повышения уровня, который здесь называется «Крит FunTime». У каждого звука свой переключатель, по умолчанию выключенный, и свой ползунок громкости от 0 до 100. Звуки, которых нет в этом списке, модуль не трогает. Громкость 0 делает звук беззвучным."
)
public class lJ extends kA {
   private final qJ c;
   private final qz d;
   private final qH g;
   private final qJ h;
   private final qz i;
   private final qH j;
   private final qz k;
   private final qH l;
   private final qz m;
   private final qH n;
   private final qJ o;
   private final qz p;
   private final qH q;
   private final qz r;
   private final qH s;
   private final qJ t;
   private final qz u;
   private final qH v;
   private final qJ w;
   private final qz x;
   private final qH y;
   private final qz z;
   private final qH A;
   private final qJ B;
   private final qz C;
   private final qH D;
   private final qz E;
   private final qH F;
   private final Map<Identifier, lJ.a> G;

   public lJ() {
      this.compiled$init$5e8b4f94$1402();
   }

   @EventHandler
   public native void a(cg var1);

   static {
      NativeMethodLookup.lookup(lJ.class, 1315);
   }

   private static class a {
      private final qz a;
      private final qH b;

      public a(qz var1, qH var2) {
         this.compiled$init$68f5bf51$1401(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(lJ.a.class, 1314);
      }
   }
}
