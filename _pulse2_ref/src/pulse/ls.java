package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;

@kB(
   a = "FT Regions",
   b = "Зоны регионов FunTime по заданным координатам",
   c = kz.UTILITIES,
   d = "Рисует зоны регионов FunTime в мире по координатам, которые вы вводите сами в списке `Регионы`: блок региона и его размер. Модуль не находит регионы в мире сам, потому что по одному блоку их не отличить от обычной руды. Если в руке блок региона и прицел смотрит на блок, показывается предпросмотр зоны, куда он встанет. Настройки: `Предпросмотр установки`, `Подписи размера` с размером зон и `Цвет`. Модуль только рисует зоны и ничего не ставит."
)
public class ls extends kA {
   private final qI c;
   private final qJ d;
   private final qz g;
   private final qz h;
   private final qJ i;
   private final qL j;

   public ls() {
      this.compiled$init$5e8b4fbd$1377();
   }

   @EventHandler
   public native void a(ci var1);

   @EventHandler
   public native void a(cl var1);

   private native ls.a p();

   private native ls.a a(qI.a var1);

   private native AABB a(ls.a var1);

   private native AABB a(BlockPos var1);

   private static native float a(float var0);

   private native Color q();

   static {
      NativeMethodLookup.lookup(ls.class, 1289);
   }

   private record a() {
      private final BlockPos a;
      private final int b;

      private a(BlockPos var1, int var2) {
         this.compiled$init$68f6593a$1376(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native BlockPos a();

      public native int b();

      static {
         NativeMethodLookup.lookup(ls.a.class, 1288);
      }
   }
}
