package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class dP extends Screen {
   public dP() {
      super(Component.literal("Control Hub"));
   }

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native boolean isPauseScreen();

   public native void onClose();

   public native void tick();

   static {
      NativeMethodLookup.lookup(dP.class, 471);
   }
}
