package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;

public class lS implements lP {
   private final String a;
   private final String b;
   private final CompoundTag c;
   private final Item d;
   private final PotionContents e;
   private final List<Component> f;

   public lS(String var1, String var2, CompoundTag var3, Item var4, int var5, PotionContents var6, List<Component> var7) {
      this.compiled$init$5e8b4f9d$1412(var1, var2, var3, var4, var5, var6, var7);
   }

   public lS(String var1, CompoundTag var2, Item var3, int var4, PotionContents var5, List<Component> var6) {
      this(var1, null, var2, var3, var4, var5, var6);
   }

   public lS(String var1, CompoundTag var2, Item var3, int var4) {
      this(var1, null, var2, var3, var4, null, null);
   }

   @Override
   public native String a();

   @Override
   public native String b();

   @Override
   public native ItemStack c();

   static {
      NativeMethodLookup.lookup(lS.class, 1325);
   }
}
