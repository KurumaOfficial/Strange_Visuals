package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Shulker Preview",
   b = "Показывает содержимое шалкер-бокса при наведении",
   c = kz.UTILITIES,
   d = "При наведении на шалкер-бокс в открытом окне, например в инвентаре, показывает его содержимое сеткой 3 на 9 и название. По умолчанию превью появляется только с зажатым Shift, это `Только с Shift`. `Показывать название` прячет или показывает заголовок, а `Смещение X` и `Смещение Y` сдвигают окно относительно курсора. Есть также переключатель `Показывать в мире`, но как он работает, в этом модуле не описано, поэтому на его поведение не ссылайся."
)
public class lI extends kA {
   private static final int c = 3;
   private static final int d = 9;
   private static final int g = 18;
   private final qz h;
   private final qz i;
   private final qH j;
   private final qH k;
   private final qz l;

   public lI() {
      this.compiled$init$5e8b4f93$1400();
   }

   public static native boolean a(ItemStack var0);

   public static native NonNullList<ItemStack> b(ItemStack var0);

   public static native boolean c(ItemStack var0);

   public native boolean p();

   public native boolean d(ItemStack var1);

   private static native boolean q();

   public native void a(GuiGraphicsExtractor var1, ItemStack var2, int var3, int var4);

   static {
      NativeMethodLookup.lookup(lI.class, 1313);
   }
}
