package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Cooldowns",
   b = "Добавляет кастомный кулдаун на зелья исцеления",
   c = kz.UTILITIES,
   d = "Добавляет таймер кулдауна на зелья исцеления после того, как вы их выпили. По умолчанию работает только в ПвП, что задаёт настройка `Только в Пвп (Исцеление)`; вне ПвП таймеров нет, и использование зелья не блокируется. Пока таймер идёт, модуль не даёт выпить такое же зелье снова. Настройка `Размер шрифта таймеров` меняет размер подписи таймера."
)
public class lk extends kA {
   private final qz c;
   private final qz d;
   private final qH g;
   private final Map<Item, Long> h;

   public lk() {
      this.compiled$init$5e8b4fb5$1365();
   }

   @Override
   public native void f();

   @EventHandler
   public native void a(ca var1);

   @EventHandler
   public native void a(cn var1);

   @EventHandler
   public native void a(cr var1);

   public static native boolean a(ItemStack var0);

   private native float c(Item var1);

   public native float a(Item var1);

   public native boolean b(Item var1);

   public native boolean p();

   @Generated
   public native qz q();

   @Generated
   public native qz r();

   @Generated
   public native qH s();

   @Generated
   public native Map<Item, Long> t();

   static {
      NativeMethodLookup.lookup(lk.class, 1276);
   }
}
