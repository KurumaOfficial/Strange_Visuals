package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public enum me {
   a,
   b,
   c,
   d,
   e,
   f;

   private final Block g;
   private final int h;

   private me(Block var3, int var4) {
      this.compiled$init$5e8b4fce$1430(var1, var2, var3, var4);
   }

   public native Block a();

   public native int b();

   public native String c();

   public native int d();

   public native me e();

   public native me f();

   public static native me a(int var0);

   public static native me a(Item var0);

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NativeMethodLookup.lookup(me.class, 1341);
      compiled$clinit$5e8b4fce();
   }
}
