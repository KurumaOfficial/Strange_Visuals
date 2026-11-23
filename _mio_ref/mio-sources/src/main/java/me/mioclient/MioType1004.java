package me.mioclient;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.ColorHelper;
import org.joml.Vector4f;

public final class MioType1004 {
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Vector4f var2, int var3, int var4, int var5
   ) {
      int var14 = var5;
      float var13 = 0.0F;
      int var6 = ColorHelper.withAlpha(var13, var14);
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var2.x, var2.y, var2.z, var2.w, var4
      );
      int var7 = (int)(var2.x + var3);
      int var8 = (int)(var2.y + var3);
      float var10000 = var2.z - var2.x - var3 * 2;
      int var15 = 1065353216;
      int var9 = (int)(var10000 - 1.0F);
      var10000 = var2.w - var2.y - var3 * 2;
      int var16 = 1065353216;
      int var10 = (int)(var10000 - 1.0F);
      int var11 = var10 / 2;
      int var12 = var10 - var11;
      MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1, var7, var8, var9, var11, var5, var5, var6, var6
      );
      MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1, var7, var8 + var11, var9, var12, var6, var6, var5, var5
      );
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Vector4f var2, int var3, int var4
   ) {
      float var5 = var2.x;
      float var6 = var2.y;
      float var7 = var2.z;
      float var8 = var2.w;
      int var9 = var3 / 2;
      int var10 = var3 - var9;
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var5 - var10, var6 - var10, var7 + var9, var6 + var9, var4
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var5 - var10, var8 - var10, var7 + var9, var8 + var9, var4
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var5 - var10, var6 + var9, var5 + var9, var8 - var10, var4
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var7 - var10, var6 + var9, var7 + var9, var8 - var10, var4
      );
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Vector4f var2, float var3, float var4, int var5
   ) {
      float var6 = var2.x;
      float var7 = var2.y;
      float var8 = var2.z;
      float var9 = var2.w;
      float var10000 = var8 - var6;
      int var14 = 1073741824;
      float var10 = var10000 / 2.0F * var4;
      var10000 = var9 - var7;
      int var15 = 1073741824;
      float var11 = var10000 / 2.0F * var4;
      int var16 = 1073741824;
      int var12 = (int)(var3 / 2.0F);
      int var13 = (int)(var3 - var12);
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var6 - var13, var7 - var13, var6 + var10 + var12, var7 + var12, var5
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var6 - var13, var7 + var12, var6 + var12, var7 + var11 + var12, var5
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var8 - var10 - var13, var7 - var13, var8 + var12, var7 + var12, var5
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var8 - var13, var7 + var12, var8 + var12, var7 + var11 + var12, var5
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var6 - var13, var9 - var13, var6 + var10 + var12, var9 + var12, var5
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var6 - var13, var9 - var11 - var13, var6 + var12, var9 - var13, var5
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var8 - var10 - var13, var9 - var13, var8 + var12, var9 + var12, var5
      );
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var8 - var13, var9 - var11 - var13, var8 + var12, var9 - var13, var5
      );
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Vector4f var2, float var3, int var4, int var5, int var6
   ) {
      int var7 = (int)(var2.w - var2.y) + 1;
      int var10 = 1082130432;
      int var8 = (int)(var2.x - 4.0F);
      int var11 = 1065353216;
      int var9 = (int)(var2.x - 1.0F);
      float var10001 = var8;
      int var12 = 1073741824;
      float var10002 = var2.y - 2.0F;
      float var10003 = var9;
      int var13 = 1065353216;
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var10001, var10002, var10003, var2.w + 1.0F, var4
      );
      var10001 = var8 + 1;
      int var14 = 1065353216;
      var10002 = var2.y + (1.0F - var3) * var7;
      int var15 = 1065353216;
      var10002 -= 1.0F;
      int var16 = 1065353216;
      float var10004 = var7 * var3;
      int var19 = var5;
      int var18 = var6;
      float var17 = var3;
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1, var10001, var10002, 1.0F, var10004, ColorHelper.lerp(var17, var18, var19), var6
      );
   }
}
