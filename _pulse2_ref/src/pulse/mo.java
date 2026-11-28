package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos.MutableBlockPos;

public final class mo implements mk {
   private final Minecraft a;
   private final MutableBlockPos b;
   private ClientLevel c;

   public mo() {
      this.compiled$init$5e8b4fd8$1442();
   }

   @Override
   public native boolean a(int var1, int var2);

   @Override
   public native boolean a(int var1, int var2, int var3);

   @Override
   public native void a();

   static {
      NativeMethodLookup.lookup(mo.class, 1351);
   }
}
