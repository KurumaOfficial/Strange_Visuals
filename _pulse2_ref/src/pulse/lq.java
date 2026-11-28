package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.function.Predicate;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Fast Swap",
   b = "Быстрый выбор предметов по нажатию клавиш",
   c = kz.UTILITIES,
   d = "Нажатие назначенной клавиши переключает выбранный слот хотбара на нужный предмет, если он найден у вас. Срабатывает только когда не открыт никакой экран. Клавиши по умолчанию не назначены, их нужно задать отдельно для каждого предмета, например `Кнопка хоруса`, `Кнопка эндерпёрла` или `Кнопка зелья исцеления`. Команд в чат и трат денег модуль не делает. `Отображать бинды` показывает назначенные клавиши, `Размер шрифта биндов` меняет их размер от 0.5 до 2.0."
)
public class lq extends kA {
   private final qF c;
   private final qF d;
   private final qF g;
   private final qF h;
   private final qF i;
   private final qF j;
   private final qF k;
   private final qF l;
   private final qF m;
   private final qF n;
   private final qF o;
   private final qF p;
   private final qF q;
   private final qF r;
   private final qF s;
   private final qF t;
   private final qF u;
   private final qF v;
   private final qz w;
   private final qH x;
   private final List<lq.a> y;

   public lq() {
      this.compiled$init$5e8b4fbb$1374();
   }

   @EventHandler
   public native void a(cb var1);

   public native boolean a(ItemStack var1);

   @Generated
   public native qF p();

   @Generated
   public native qF q();

   @Generated
   public native qF r();

   @Generated
   public native qF s();

   @Generated
   public native qF t();

   @Generated
   public native qF u();

   @Generated
   public native qF v();

   @Generated
   public native qF w();

   @Generated
   public native qF x();

   @Generated
   public native qF y();

   @Generated
   public native qF z();

   @Generated
   public native qF A();

   @Generated
   public native qF B();

   @Generated
   public native qF D();

   @Generated
   public native qF E();

   @Generated
   public native qF F();

   @Generated
   public native qF G();

   @Generated
   public native qF H();

   @Generated
   public native qz I();

   @Generated
   public native qH J();

   @Generated
   public native List<lq.a> K();

   static {
      NativeMethodLookup.lookup(lq.class, 1286);
   }

   public static final class a {
      private final qF a;
      private final Predicate<ItemStack> b;

      public a(qF var1, Predicate<ItemStack> var2) {
         this.compiled$init$68f651b8$1373(var1, var2);
      }

      public native qF a();

      public native Predicate<ItemStack> b();

      static {
         NativeMethodLookup.lookup(lq.a.class, 1285);
      }
   }
}
