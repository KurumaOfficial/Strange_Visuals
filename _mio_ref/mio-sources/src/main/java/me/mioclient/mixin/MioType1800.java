package me.mioclient.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import me.mioclient.HUDModule;
import me.mioclient.MioClient;
import me.mioclient.MioContract1416;
import me.mioclient.MioEnum0858;
import me.mioclient.PanicComponent;
import me.mioclient.UIModule;
import me.mioclient.WatermarkModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.ColorHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class MioType1800 extends Screen {
   private static WatermarkModule m$$9qteir0gbzy89Ed9udD8Y0SGNA6Ji4FAbLiu8pqsK5sWfUtxDh47xfm9Bb4LvFK9lsBtB370BXD345LVFuUM1M0qxLMRVByFP;
   private static HUDModule m$$GlFr23EfqhlqFj3T5y3JPb9fimQh2G9hPic3vykSqUq4VFu97oZrF8CMH6Xgh9HsMKXvNqmr2tUPRnEdhmw8E57EcdO2ALvBv;
   private static UIModule m$$CqOyxEaJOcTQYkQpTG1ITqVinyNi1Uvze0ySJCMSkmHTcroNv6aBJEprXMlkuvTlbjUMNa1EFV8JOQ1iCDpVq34lzwP2tth80;
   private static int protectionSeed;

   protected MioType1800(Text var1) {
      super(var1);
   }

   @Inject(method = "render", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, int var2, int var3, float var4, CallbackInfo var5, @Local(ordinal = 1) float var6
   ) {
      if (!PanicComponent.m$$OyX2E5PYYoSaRHDncmi6mVgv0l9ulBum2YkJ5DjJ8aGvVpoSJP3hnmktlQjahWJ52VlOuyeLaGrhk7qaNiyM12S8uOS8KteAx) {
         MinecraftClient var7 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         int var8 = ((MioEnum0858)((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn
               .getValue())
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               (HUDModule)NativeBridge.module(HUDModule.class), 0.0F
            )
            .getRGB();
         String var9 = Formatting.WHITE
            + ((WatermarkModule)NativeBridge.module(WatermarkModule.class))
               .m$$JGgp2aHPH3QZ9CYQFzwui8AsJ4GQLBUE3Qy96jhfaNxrghnUQRHa7ZJ6FOhhIKmfpIIR9uqnOUJBTlvZj8PkNJlE1ClGKCpoD(
                  ((int)(44038L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                     | (int)(78644L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
               );
         var1.drawTextWithShadow(
            var7.textRenderer,
            "Mio "
               + var9
               + Formatting.GRAY
               + " (patch "
               + "03/11/2026 14:29".substring(0, 2062737335 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed)
               + ")",
            ((int)(43085L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
               | (int)(43083L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535,
            (22447 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535),
            ColorHelper.withAlpha(var6, var8)
         );
      }
   }

   public boolean keyPressed(KeyInput var1) {
      if (!((UIModule)NativeBridge.module(UIModule.class))
            .getKeybind()
            .m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(
               (~(236015109 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )
         && ((UIModule)NativeBridge.module(UIModule.class))
               .getKeybind()
               .m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                  ((-2039248876 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-2039248876 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                     ^ protectionSeed >>> 8
               )
            == var1.key()) {
         ((UIModule)NativeBridge.module(UIModule.class)).enable();
         MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(
               (~(264133168 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
            )
            .m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(
               ((-972144381 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-972144381 ^ protectionSeed ^ protectionSeed << 1) << 29)
                  ^ protectionSeed
                  ^ protectionSeed >>> 1
            );
      }

      return super.keyPressed(var1);
   }
}
