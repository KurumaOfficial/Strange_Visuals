package me.mioclient;

import java.awt.Color;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class MioType1275 {
   public static final int m$$5XkSlCnRVt5G9wKZvriHx7hIlJYRaWyXcJgWlPuNg9HY8NDJPjbzRKp0FrGEAtYMD67IQ5XnYoAXakHTz97bsur5y82VOSnjr = 1644825;
   private static final Identifier m$$CCRLRe3WgTkUfyZdEpyAQGI1E8YomknuF3zEqEGRjmIkc7Xlez6rkaZkOz1xjGcEFZrEzQjrvKwjvTzhcxTyDOIiRwLNDiNmj = Identifier.of(
      "mio", "textures/mio.png"
   );
   private static int protectionSeed = -1548113247;

   private MioType1275() {
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var0, float var1, float var2
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1, var2, 0.5F);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var0, float var1, float var2, float var3
   ) {
      var1 = MathHelper.clamp(var1, 0.0F, 1.0F);
      int var4 = (int)(
         (MioType0375.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo(1262428833) - 256.0F * var3) / 2.0F
      );
      int var5 = (int)(
         (MioType0375.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt(-316349325) - 256.0F * var3) / 2.0F
      );
      int var6 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         new Color(1644825, false), var2 * var1
      );
      int var7 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Color.white, var1);
      var0.fill(
         0,
         0,
         MioType0375.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo(1262428833),
         MioType0375.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt(-316349325),
         var6
      );
      var0.getMatrices().pushMatrix();
      var0.getMatrices().translate(var4, var5);
      var0.getMatrices().scale(var3, var3);
      var0.drawTexture(
         RenderPipelines.GUI_TEXTURED,
         m$$CCRLRe3WgTkUfyZdEpyAQGI1E8YomknuF3zEqEGRjmIkc7Xlez6rkaZkOz1xjGcEFZrEzQjrvKwjvTzhcxTyDOIiRwLNDiNmj,
         0,
         0,
         0.0F,
         0.0F,
         256,
         256,
         256,
         256,
         var7
      );
      var0.getMatrices().popMatrix();
   }
}
