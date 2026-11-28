package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.player.Player;

@kB(
   a = "Players Near",
   b = "Игроки рядом на FunTime: список по команде /near с расстоянием и направлением",
   c = kz.HUD,
   d = "Список игроков рядом на анархиях FunTime. Модуль сам отправляет команду `/near max`, как только у неё проходит откат, и показывает ответ элементом HUD: голова, ник, расстояние и стрелка направления; в заголовке — сколько секунд до следующего обновления. Откат зависит от доната, модуль узнаёт его у сервера сам. Радиус поиска тоже задаёт донат. Расстояние и направление обновляются на ходу от места игрока, снятого в момент ответа: если клиент его видел — по точным координатам, иначе по стрелке и метрам сервера. До следующего ответа это место не двигается; в списке только игроки из ответа. Стрелка поворачивается вместе со взглядом. Ответы на автоматические запросы в чат не попадают, ваши собственные `/near` видны как обычно. `Лимит игроков` ограничивает число строк, `Заголовок`, `Размытие фона` и `Масштаб` настраивают вид. Работает только на FunTime и не в хабе."
)
public class kO extends kA {
   public final qz c;
   private final qH g;
   public final qz d;
   private final qH h;
   private static final String i = "near max";
   private static final Pattern j;
   private static final Pattern k;
   private static final Pattern l;
   private static final Pattern m;
   private static final Pattern n;
   private static final long o = 1000L;
   private static final long p = 250L;
   private static final long q = 5000L;
   private static final long r = 10000L;
   private static final long s = 1500L;
   private static final long t = 5000L;
   private static final int u = 40;
   private final Object v;
   private List<kO.b> w;
   private long x;
   private boolean y;
   private boolean z;
   private volatile int A;
   private volatile boolean B;
   private volatile boolean C;
   private volatile boolean D;
   private volatile long E;
   private volatile long F;
   private volatile long G;
   private long H;
   private long I;
   private boolean J;
   private long K;
   private int L;
   private int M;
   private volatile List<kO.a> N;
   private volatile boolean O;
   private volatile int P;

   public kO() {
      this.compiled$init$5e8b4f7a$1341();
   }

   public native List<kO.a> p();

   public native boolean q();

   public native boolean r();

   public native int s();

   public native int t();

   public native int u();

   @Override
   public native void f();

   @EventHandler
   public native void a(cs var1);

   private native void v();

   @EventHandler
   public native void a(cf var1);

   @EventHandler
   public native void a(cr var1);

   private native void c(boolean var1);

   private native boolean w();

   private native void x();

   private native Player c(String var1);

   static {
      NativeMethodLookup.lookup(kO.class, 1254);
      compiled$clinit$5e8b4f7a();
   }

   public record a() {
      private final String a;
      private final float b;
      private final boolean c;
      private final float d;
      private final boolean e;
      private final boolean f;
      private final double g;
      private final double h;

      public a(String var1, float var2, boolean var3, float var4) {
         this(var1, var2, var3, var4, false, false, 0.0, 0.0);
      }

      public a(String var1, float var2, boolean var3, float var4, boolean var5, boolean var6, double var7, double var9) {
         this.compiled$init$68f55db7$1339(var1, var2, var3, var4, var5, var6, var7, var9);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native float b();

      public native boolean c();

      public native float d();

      public native boolean e();

      public native boolean f();

      public native double g();

      public native double h();

      static {
         NativeMethodLookup.lookup(kO.a.class, 1252);
      }
   }

   private static final class b {
      final String a;
      final float b;
      final float c;

      b(String var1, float var2, float var3) {
         this.compiled$init$68f55db8$1340(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(kO.b.class, 1253);
      }
   }
}
