package me.mioclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;

public class MioType0670 implements MioContract1416 {
   private static final String m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH = "\u2746";
   private static final float m$$y8VCi3rAvhm5pHJg5YcTEI9J9STtjnsEtGkClfgVF6m1nfPwSprnE3qdztwhUk3usZE5t04KqT7OxdXJV2xTNvE3prLttauhz = 0.033F;
   private final float m$$bYG2avhD1QwVq2dGHYUGvN9qRFj9SdUbQFYL0fzj2zdodJUzQVR0bOFinermadqoRFWi5wEw17FnDl4FX7YoPCqTVqC1y5JOy;
   private final float m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik;
   private final double m$$GDwIxZbgYOYg3cFxXrPc0aOaIWlJ30zikLgmBea6qv3pKCxwhwvJ5zOJO2k6zqNc1CQog4mCNGXemk7jToULJu3XicGLRK8R0;
   private final double m$$0i5wkBBy4yJh6YAXZVXf2sOfRS9MivZPe6KYHRx6vxPsoyRW1npa0wEkmtm5BXkSdgDFCt7xLjZQe01KsRqNXXvVTAk3HyWRI;
   private float m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;

   public MioType0670() {
      double var10001 = Math.random();
      long var1 = 4589708452267294720L;
      long var3 = 4595653204011646976L;
      double var9 = 0.18F;
      double var7 = 0.07F;
      double var5 = var10001;
      this.m$$bYG2avhD1QwVq2dGHYUGvN9qRFj9SdUbQFYL0fzj2zdodJUzQVR0bOFinermadqoRFWi5wEw17FnDl4FX7YoPCqTVqC1y5JOy = (float)MathHelper.clamp(var5, var7, var9);
      float var21 = (float)MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      int var11 = 1066611507;
      float var13 = 1.15F;
      float var12 = var21;
      this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik = MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var12, var13
      );
      this.m$$GDwIxZbgYOYg3cFxXrPc0aOaIWlJ30zikLgmBea6qv3pKCxwhwvJ5zOJO2k6zqNc1CQog4mCNGXemk7jToULJu3XicGLRK8R0 = Math.random();
      int var14 = -1123603710;
      int var15 = 1023879938;
      float var17 = 0.033F;
      float var16 = -0.033F;
      this.m$$0i5wkBBy4yJh6YAXZVXf2sOfRS9MivZPe6KYHRx6vxPsoyRW1npa0wEkmtm5BXkSdgDFCt7xLjZQe01KsRqNXXvVTAk3HyWRI = MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var16, var17
      );
      int var18 = -1092196762;
      float var20 = 0.0F;
      float var19 = -0.45F;
      this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 = MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var19, var20
      );
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      TextRenderer var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer;
      double var3 = this.m$$GDwIxZbgYOYg3cFxXrPc0aOaIWlJ30zikLgmBea6qv3pKCxwhwvJ5zOJO2k6zqNc1CQog4mCNGXemk7jToULJu3XicGLRK8R0
         + this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4
            * this.m$$0i5wkBBy4yJh6YAXZVXf2sOfRS9MivZPe6KYHRx6vxPsoyRW1npa0wEkmtm5BXkSdgDFCt7xLjZQe01KsRqNXXvVTAk3HyWRI;
      MinecraftClient var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var11 = var10.getWindow();
      int var5 = var11.getScaledWidth();
      MinecraftClient var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var13 = var12.getWindow();
      int var6 = var13.getScaledHeight();
      float var7 = (float)(var3 * var5);
      float var10000 = this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 * var6;
      int var14 = 1056964608;
      var10000 *= 0.5F;
      int var16 = 1091567616;
      var10000 -= 9.0F;
      int var17 = 1065353216;
      float var8 = var10000 - 1.0F;
      int var18 = 1056964608;
      int var21 = 1344863942;
      float var20 = 0.5F;
      MioType0205 var19 = MioClient.m$$nsR17iH5wJHLjSTYrGE0hcxBeL8FLk4Muy51DLlkFQTS3wyyIcVlRKLYV1FQikKMQe9tzN5qaDWcPXn0bwVUhvwCWagzVqAO5;
      this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 = this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4
         + var19.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(var20, var21)
            * this.m$$bYG2avhD1QwVq2dGHYUGvN9qRFj9SdUbQFYL0fzj2zdodJUzQVR0bOFinermadqoRFWi5wEw17FnDl4FX7YoPCqTVqC1y5JOy;
      int var22 = 1065353216;
      float var24 = 1.0F;
      float var23 = this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4;
      this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 = Math.min(var23, var24);
      MioType0042 var25 = UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc.m$$dP21hgxD25aHXaeygZzwD82BLpHKmvqptC3IEMfBKQkvkoEMeRCuVoOyY7fBn1PuaYlSoOYBgACGYDrIaCXlIslSutX8UBCuc;
      Boolean var26 = (Boolean)var25.getValue();
      if (var26 && this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 >= 0.0F) {
         int var27 = 1132396544;
         int var28 = 1132396544;
         var10000 = 255.0F - this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 * 255.0F;
         int var29 = 1082130432;
         float var31 = 4.0F;
         float var30 = var10000;
         float var32 = Math.max(var30, var31);
         int var9 = MathHelper.ceil(var32);
         MatrixStack var33 = var1;
         var33.push();
         int var34 = 1065353216;
         float var38 = 1.0F;
         float var37 = this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik;
         float var36 = this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik;
         MatrixStack var35 = var1;
         var35.scale(var36, var37, var38);
         float var10001 = var7 / this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik;
         float var10002 = var8 / this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik;
         float var42 = 0.0F;
         float var41 = var10002;
         float var40 = var10001;
         MatrixStack var39 = var1;
         var39.translate(var40, var41, var42);
         byte var44 = -1;
         int var43 = var9;
         MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1, "\u2746", 0, 0, ColorHelper.withAlpha(var43, var44), true
         );
         MatrixStack var45 = var1;
         var45.pop();
      }
   }

   public double m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms(int var1) {
      return this.m$$GDwIxZbgYOYg3cFxXrPc0aOaIWlJ30zikLgmBea6qv3pKCxwhwvJ5zOJO2k6zqNc1CQog4mCNGXemk7jToULJu3XicGLRK8R0;
   }

   public boolean m$$1BNwsAhJXRoxNPBBdDPgTMN3mTxgeuLfoszVxRhcdARPalYX70qG1jaZfsJ8e3VEV4pHEttH6GsXeBxuMgibd9aTVBlJ9YwSO() {
      int var1 = 1065353216;
      return this.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4 >= 1.0F;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
