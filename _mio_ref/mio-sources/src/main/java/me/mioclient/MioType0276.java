package me.mioclient;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public abstract class MioType0276 implements MioContract1416 {
   protected final TracersModule m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH;

   public MioType0276(TracersModule var1) {
      this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH = var1;
   }

   public abstract void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(MatrixStack var1, float var2);

   protected Color m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(PlayerEntity var1, Vec3d var2) {
      Vec3d var5 = var2;
      PlayerEntity var4 = var1;
      TracersModule var3 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH;
      return var3.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4, var5);
   }

   protected boolean m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(PlayerEntity var1, int var2) {
      int var5 = (485811061 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 16777216;
      PlayerEntity var4 = var1;
      TracersModule var3 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH;
      return var3.m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(var4, var5);
   }
}
