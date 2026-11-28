package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class jo {
   private jo() {
   }

   public static native void a(GuiGraphicsExtractor var0);

   public static native void a();

   public static native boolean b();

   public static native void a(Consumer<GuiGraphicsExtractor> var0);

   static {
      NativeMethodLookup.lookup(jo.class, 1130);
   }
}
