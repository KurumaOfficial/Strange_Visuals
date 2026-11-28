package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;

public final class nb {
   public static volatile float a;
   private static final Map<Line, nd> b;

   public static native void a(Line var0, nd var1);

   public static native nd a(Line var0);

   public static native boolean b(Line var0);

   public static native void a();

   public static native void b();

   private nb() {
   }

   static {
      NativeMethodLookup.lookup(nb.class, 1402);
      compiled$clinit$5e8b4fea();
   }
}
