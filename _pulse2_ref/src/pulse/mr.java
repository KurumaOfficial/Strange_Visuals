package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Armor Durability",
   b = "Красит броню по остатку прочности: от зелёной к красной",
   c = kz.VISUALS,
   d = "Окрашивает броню по остатку прочности: целая вещь зелёная, по мере износа она становится жёлтой, а затем красной, как ванильная полоска прочности в инвентаре. Окраска применяется к броне, которую видно на персонажах, включая других игроков. Нашивки и блеск зачарования не меняются, а вещи без прочности считаются целыми. Настройка `Только незеритовая броня` (включена по умолчанию) оставляет покраску только на незерите, чтобы алмазную, железную и кожаную броню было видно как обычно и её не путали с незеритом; если её выключить, красится любая броня."
)
public class mr extends kA {
   private final qz c;

   public mr() {
      this.compiled$init$5e8b4fdb$1445();
   }

   public native int a(ItemStack var1);

   private static native boolean c(ItemStack var0);

   public static native int b(ItemStack var0);

   static {
      NativeMethodLookup.lookup(mr.class, 1355);
   }
}
