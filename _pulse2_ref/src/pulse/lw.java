package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Item Highliter",
   b = "Подсвечивает указанные предметы в инвентаре",
   c = kz.UTILITIES,
   d = "Подсвечивает в инвентаре выбранные предметы цветом. Каждый предмет включается отдельным переключателем со своим цветом, например `Тотем бессмертия`, `Эндер пёрл` или `Золотое яблоко`. Зелья подсвечиваются по своим эффектам через `Положительные зелья` и `Негативные зелья` с отдельными цветами. `Альфа` задаёт прозрачность, а `Пульсация` делает подсветку плавно мигающей. Работает только при включённом модуле, и только для предметов, которые лежат в инвентаре. Обычные предметы по умолчанию выключены."
)
public class lw extends kA {
   private final qz c;
   private final qH d;
   private final qE g;
   private final qE h;
   private final qE i;
   private final qE j;
   private final qE k;
   private final qE l;
   private final qE m;
   private final qE n;
   private final qE o;
   private final qE p;
   private final qE q;
   private final qE r;
   private final qE s;
   private final qE t;
   private final qE u;
   private final qE v;
   private final qz w;
   private final qA x;
   private final qz y;
   private final qA z;
   private final Map<Item, qE> A;

   public lw() {
      this.compiled$init$5e8b4fc1$1383();
   }

   public native boolean a(ItemStack var1);

   private native boolean b(Item var1);

   private native lw.a c(ItemStack var1);

   public native Color a(Item var1);

   public native Color b(ItemStack var1);

   public native int a(Color var1);

   public native int p();

   public native List<Item> q();

   @Generated
   public native qz r();

   @Generated
   public native qE s();

   @Generated
   public native qE t();

   @Generated
   public native qE u();

   @Generated
   public native qE v();

   @Generated
   public native qE w();

   @Generated
   public native qE x();

   @Generated
   public native qE y();

   @Generated
   public native qE z();

   @Generated
   public native qE A();

   @Generated
   public native qE B();

   @Generated
   public native qE D();

   @Generated
   public native qE E();

   @Generated
   public native qE F();

   @Generated
   public native qE G();

   @Generated
   public native qE H();

   @Generated
   public native qE I();

   @Generated
   public native qz J();

   @Generated
   public native qA K();

   @Generated
   public native qz L();

   @Generated
   public native qA M();

   @Generated
   public native Map<Item, qE> N();

   static {
      NativeMethodLookup.lookup(lw.class, 1296);
   }

   private static enum a {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(lw.a.class, 1295);
         compiled$clinit$68f6683e();
      }
   }
}
