package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.IntSupplier;
import net.minecraft.client.Minecraft;

public final class gu {
   private final IntSupplier a;
   private boolean b;
   private int c;

   public gu(IntSupplier var1) {
      this.compiled$init$5e8b4f24$915(var1);
   }

   public native void a(Minecraft var1);

   public native boolean a();

   public native boolean b();

   public native void c();

   public static native boolean a(Minecraft var0, int var1);

   static {
      NativeMethodLookup.lookup(gu.class, 834);
   }
}
