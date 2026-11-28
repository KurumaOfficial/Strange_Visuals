package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Queue;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Item Pickup Logger",
   b = "Показывает поднятые предметы в чате, на экране и в инвентаре",
   c = kz.UTILITIES,
   d = "Сообщает о каждом предмете, который подбирает ваш игрок. `Писать в чат` — сообщение «Поднят: …» с количеством, если их больше одного; видно только вам. `Показывать на экране` — элемент HUD со списком недавно поднятых предметов: иконка, название и количество, одинаковые предметы складываются в одну строку; строка гаснет через `Время показа, сек`, элемент двигается в правке HUD. `Подсвечивать в инвентаре` — слот, в который лёг поднятый предмет, получает акцентный ореол с тонкой светлой рамкой в любом окне с инвентарём игрока; подсветка ждёт, пока игрок откроет инвентарь, и гаснет через `Время подсветки, сек` после этого либо когда предмет из слота убрали. Настройка `Только донат предметы` оставляет только донатные предметы — в чате, на экране и в инвентаре. Донатным считается предмет со звёздочкой ★ в названии или с обфусцированным, мерцающим текстом в названии. Серверных условий и других модулей не требует."
)
public class lx extends kA {
   private final qz d;
   private final qz g;
   private final qz h;
   private final qH i;
   public final qz c;
   private final qH j;
   private final qz k;
   private final qH l;
   private static final int m = 36;
   private static final int n = 20;
   private static final long o = 220L;
   private static final long p = 600L;
   private final Queue<ItemStack> q;
   private final List<lx.a> r;
   private final List<lx.a> s;
   private final ItemStack[] t;
   private final int[] u;
   private boolean v;
   private int w;
   private final boolean[] x;
   private final long[] y;
   private final Queue<lx.b> z;

   public lx() {
      this.compiled$init$5e8b4fc2$1386();
   }

   public native float b(int var1);

   public native float c(int var1);

   @EventHandler
   public native void a(cr var1);

   public native lx.b p();

   @Override
   public native void f();

   @EventHandler
   public native void a(cf var1);

   @Generated
   public native qz q();

   @Generated
   public native qz r();

   @Generated
   public native qz s();

   @Generated
   public native qH t();

   @Generated
   public native qz u();

   @Generated
   public native qH v();

   @Generated
   public native qz w();

   @Generated
   public native qH x();

   @Generated
   public native Queue<ItemStack> y();

   @Generated
   public native List<lx.a> z();

   @Generated
   public native List<lx.a> A();

   @Generated
   public native ItemStack[] B();

   @Generated
   public native int[] D();

   @Generated
   public native boolean E();

   @Generated
   public native int F();

   @Generated
   public native boolean[] G();

   @Generated
   public native long[] H();

   @Generated
   public native Queue<lx.b> I();

   static {
      NativeMethodLookup.lookup(lx.class, 1299);
   }

   private static final class a {
      final int a;
      final ItemStack b;
      final int c;

      a(int var1, ItemStack var2, int var3) {
         this.compiled$init$68f66bff$1384(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(lx.a.class, 1297);
      }
   }

   public record b() {
      private final ItemStack a;
      private final int b;
      private final boolean c;

      public b(ItemStack var1, int var2, boolean var3) {
         this.compiled$init$68f66c00$1385(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native ItemStack a();

      public native int b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(lx.b.class, 1298);
      }
   }
}
