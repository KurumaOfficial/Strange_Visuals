package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.InputConstants.Key;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import lombok.Generated;
import net.minecraft.client.KeyMapping;

public final class rT {
   private static final Int2ObjectMap<String> a;

   public static native String a(int var0);

   private static native String b(int var0);

   public static native String a(KeyMapping var0);

   public static native String a(Key var0);

   @Generated
   private rT() {
      this.compiled$init$5e8b5058$1902();
   }

   static {
      NativeMethodLookup.lookup(rT.class, 1773);
      compiled$clinit$5e8b5058();
   }
}
