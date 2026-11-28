package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class rv extends Screen {
   public rv() {
      super(Component.literal("Pulse"));
   }

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native boolean isPauseScreen();

   public native boolean shouldCloseOnEsc();

   public native void tick();

   static {
      NativeMethodLookup.lookup(rv.class, 1735);
   }
}
