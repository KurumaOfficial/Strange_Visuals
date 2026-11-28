package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class cp extends bN {
   private final GuiGraphicsExtractor a;
   private final long b;
   private final long c;

   @Generated
   public native GuiGraphicsExtractor a();

   @Generated
   public native long b();

   @Generated
   public native long c();

   @Generated
   public cp(GuiGraphicsExtractor var1, long var2, long var4) {
      this.compiled$init$5e8b4ea3$366(var1, var2, var4);
   }

   static {
      NativeMethodLookup.lookup(cp.class, 323);
   }
}
