package me.mioclient.mixin;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.textures.GpuTexture;
import java.awt.Color;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import me.mioclient.MioClient;
import me.mioclient.MioEnum0382;
import me.mioclient.MioEnum0947;
import me.mioclient.MioType0478;
import me.mioclient.MioType1275;
import me.mioclient.SettingsModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Overlay;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.resource.ResourceReload;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
public abstract class MioType1804 extends Overlay {
   private static SettingsModule m$$ucdDsJ08Fxp8Gswkmjuztr5n2xEnDcrPavXnHvs5L7fb04zVsJT7KVUclZQFZk0RE2KliomNkkbn3mFZtgO3h4Yql18HoeC8z;
   @Shadow
   private long reloadCompleteTime;
   @Shadow
   @Final
   private MinecraftClient client;
   @Unique
   private MioEnum0382 m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod;
   @Unique
   private static boolean m$$dfVSpv4pCTwFCPtA8qiw9lJjtGiMSIQa0tpLp9MwsAeSuFiIIaXSHWSSsbZWG6xei0JoNi5YKc0vQ7ddq1ApkaTzBSNjJZddb;
   @Unique
   private static boolean m$$lnqFzqgP5TTCNA3KoC1fhL130Qsnu7KNoXlmbnG7oo8k70TS1MEWenZOFZscl3Dqq2KjEgKqGoPAOoX4jpotOztUVWCMZPrzk;
   @Shadow
   private float progress;
   @Shadow
   private long reloadStartTime;
   private static int protectionSeed;

   @Inject(method = "<init>", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MinecraftClient var1, ResourceReload var2, Consumer var3, boolean var4, CallbackInfo var5
   ) {
      try {
         if (Boolean.getBoolean("mio.disableBackgroundFlag")) {
            throw new RuntimeException();
         }

         try (HttpClient var6 = HttpClient.newHttpClient()) {
            HttpRequest var7 = HttpRequest.newBuilder().uri(new URI("https://api.country.is/")).timeout(Duration.of(3L, ChronoUnit.SECONDS)).GET().build();
            HttpResponse var8 = var6.sendAsync(var7, BodyHandlers.ofString()).orTimeout(3L, TimeUnit.SECONDS).join();
            String var9 = (String)var8.body();
            JsonObject var10 = JsonParser.parseString(var9).getAsJsonObject();
            if (var10.has("country")) {
               this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod = MioEnum0382.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(
                  var10.get("country").getAsString()
               );
            }
         }
      } catch (Throwable var13) {
         this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod = MioEnum0382.DEFAULT;
      }

      Calendar var14 = Calendar.getInstance();
      var14.setTime(new Date());
      int var15 = var14.get(
         (35 ^ protectionSeed & 0xFF) << 24
            | (73 ^ protectionSeed >>> 8 & 0xFF) << 16
            | (253 ^ protectionSeed >>> 16 & 0xFF) << 8
            | 134 ^ protectionSeed >>> 24 & 0xFF
      );
      int var16 = var14.get(-2063790772 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed);
      if (var15 == 1 && var16 == (-2063790758 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed)
         || var15 == (52258 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
            && var16
               == (
                  ((2055436451 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (2055436451 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                     ^ protectionSeed >>> 16
               )) {
         this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod = MioEnum0382.GOOD_DAY;
      }

      if (var15
            == (
               ((int)(52768L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
                  | (int)(52775L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
            )
         && var16 >= (1483805249 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1)) {
         this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod = MioEnum0382.HALLOWEEN;
      }
   }

   @Shadow
   private static int withAlpha(int var0, int var1) {
      return 0;
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void m$$8JEZ0BThuKzPaLZeXGk9jfyc50n8ZvmqhtyGzhGsYALZr70RjQivwGC6hPiEHR71VnREezS7wBukCY9laK2ztJSo0yj3XSXd0(
      DrawContext var1, int var2, int var3, float var4, CallbackInfo var5
   ) {
      if (!m$$dfVSpv4pCTwFCPtA8qiw9lJjtGiMSIQa0tpLp9MwsAeSuFiIIaXSHWSSsbZWG6xei0JoNi5YKc0vQ7ddq1ApkaTzBSNjJZddb
         && m$$lnqFzqgP5TTCNA3KoC1fhL130Qsnu7KNoXlmbnG7oo8k70TS1MEWenZOFZscl3Dqq2KjEgKqGoPAOoX4jpotOztUVWCMZPrzk) {
         if (Boolean.getBoolean("mio.maximizedWindow")) {
            long var6 = this.client.getWindow().getHandle();
            if (GLFW.glfwGetWindowMonitor(var6) == 0L) {
               GLFW.glfwMaximizeWindow(var6);
            }
         }

         MioType0478 var10 = ((SettingsModule)NativeBridge.module(SettingsModule.class))
            .m$$F2Y9obmdSrITEGtLgUpO3cwwy7SveZ22WclK2A1O1Gcqps4GTv70I3xh2eaq2jkYS67MjoETqa9NImO1UK3MfnE4s4vKzGNuz(
               -239183344 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed
            );
         Calendar var7 = Calendar.getInstance();
         var7.setTime(new Date());
         int var8 = var7.get((-2063775437 ^ protectionSeed) >>> (protectionSeed & 31) | (-2063775437 ^ protectionSeed) << 32 - (protectionSeed & 31));
         int var9 = var7.get(1483805278 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1);
         if (var8
               == (
                  ((-1189562693 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-1189562693 ^ protectionSeed ^ protectionSeed << 1) << 29)
                     ^ protectionSeed
                     ^ protectionSeed >>> 1
               )
            && var9 >= (((int)(18723L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 34019L) & 65535)) {
            var10 = MioEnum0947.HORROR.m$$DkDZGxWb9hte8bzl2ZsXQEylTJGaaG3VcAKQFgxcv5YEVgtsYk6L1ISB6OzhLAhUqWI2SWA3vyZfnUr9Qw17fLq40jiMT0hLZ();
         }

         MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10)
            .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(0.5F);
         m$$dfVSpv4pCTwFCPtA8qiw9lJjtGiMSIQa0tpLp9MwsAeSuFiIIaXSHWSSsbZWG6xei0JoNi5YKc0vQ7ddq1ApkaTzBSNjJZddb = true;
      }

      m$$lnqFzqgP5TTCNA3KoC1fhL130Qsnu7KNoXlmbnG7oo8k70TS1MEWenZOFZscl3Dqq2KjEgKqGoPAOoX4jpotOztUVWCMZPrzk = true;
   }

   @WrapWithCondition(
      method = "render",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearColorTexture(Lcom/mojang/blaze3d/textures/GpuTexture;I)V")
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      CommandEncoder var1, GpuTexture var2, int var3
   ) {
      if (this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod == MioEnum0382.DEFAULT) {
         var1.clearColorTexture(var2, 1483213634 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1);
         return false;
      } else {
         return true;
      }
   }

   @WrapWithCondition(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"))
   private boolean m$$5oW47g4JXltHL1QD95CicVF4v6qXtOPLYWg7BNYaozDVPvu2sjzrHSpWIPbCkeXpKw35OxlAGpdleLqCSTZy5O2XX0W8hNYU6(
      DrawContext var1, int var2, int var3, int var4, int var5, int var6
   ) {
      return this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod != MioEnum0382.DEFAULT;
   }

   @WrapWithCondition(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIFFIIIIIII)V"
      )
   )
   private boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1,
      RenderPipeline var2,
      Identifier var3,
      int var4,
      int var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14
   ) {
      return this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod != MioEnum0382.DEFAULT;
   }

   @Inject(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIFFIIIIIII)V",
         ordinal = 0,
         shift = Shift.BEFORE
      )
   )
   private void m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(
      DrawContext var1, int var2, int var3, float var4, CallbackInfo var5
   ) {
      int var6 = this.client.getWindow().getScaledWidth();
      int var7 = this.client.getWindow().getScaledHeight();
      long var8 = Util.getMeasuringTimeMs() - this.reloadStartTime;
      int var10;
      if (var8 <= 500L) {
         var10 = (int)((float)var8 / 500.0F * 255.0F);
      } else {
         long var11 = Util.getMeasuringTimeMs() - this.reloadCompleteTime;
         var10 = MathHelper.ceil((1.0F - MathHelper.clamp((this.reloadCompleteTime > -1L ? (float)var11 / 1000.0F : -1.0F) - 1.0F, 0.0F, 1.0F)) * 255.0F);
      }

      if (this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod == MioEnum0382.DEFAULT) {
         MioType1275.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var10 / 255.0F, 1.0F, 0.75F);
      } else {
         for (int var13 = 0;
            var13
               < this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod
                  .m$$6gCTpY2RuCZNLprjAvpqj7V6ra03n0Nx82lsnHq5a3DNSRZBh8Aq8LD26Ur2Bsbn6t1pCKkOFRhNwjIUOe6SrD72ycJVJ1WEt()
                  .size();
            var13++
         ) {
            var1.fill(
               0,
               var13
                  * (
                     var7
                        / this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod
                           .m$$6gCTpY2RuCZNLprjAvpqj7V6ra03n0Nx82lsnHq5a3DNSRZBh8Aq8LD26Ur2Bsbn6t1pCKkOFRhNwjIUOe6SrD72ycJVJ1WEt()
                           .size()
                  ),
               var6,
               (var13 + 1)
                  * (
                     var7
                        / this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod
                           .m$$6gCTpY2RuCZNLprjAvpqj7V6ra03n0Nx82lsnHq5a3DNSRZBh8Aq8LD26Ur2Bsbn6t1pCKkOFRhNwjIUOe6SrD72ycJVJ1WEt()
                           .size()
                  ),
               withAlpha(
                  ((Color)this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod
                        .m$$6gCTpY2RuCZNLprjAvpqj7V6ra03n0Nx82lsnHq5a3DNSRZBh8Aq8LD26Ur2Bsbn6t1pCKkOFRhNwjIUOe6SrD72ycJVJ1WEt()
                        .get(var13))
                     .hashCode(),
                  var10
               )
            );
         }
      }
   }

   @Inject(method = "renderProgressBar(Lnet/minecraft/client/gui/DrawContext;IIIIF)V", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      DrawContext var1, int var2, int var3, int var4, int var5, float var6, CallbackInfo var7
   ) {
      if (this.m$$j9lCG8I5Wel111BcM2YDhlTlkzL5oW0EQeLBFaejXIgvTsVXSlClqhDyVRg3o4bCEpzSS3uNOYHDHeozZ5HMlxrd7xBNPeqod == MioEnum0382.DEFAULT) {
         int var8 = withAlpha(
            (220 ^ protectionSeed & 0xFF) << 24
               | (181 ^ protectionSeed >>> 8 & 0xFF) << 16
               | (204 ^ protectionSeed >>> 16 & 0xFF) << 8
               | 217 ^ protectionSeed >>> 24 & 0xFF,
            (int)(var6 * 255.0F)
         );
         int var9 = withAlpha(-1, (int)(var6 * 0.1 * 255.0));
         float var10 = var1.getScaledWindowWidth() * this.progress * 1.01F;
         var1.fill(
            0,
            var1.getScaledWindowHeight()
               - (
                  ((-1189562645 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-1189562645 ^ protectionSeed ^ protectionSeed << 1) << 29)
                     ^ protectionSeed
                     ^ protectionSeed >>> 1
               ),
            var1.getScaledWindowWidth(),
            var1.getScaledWindowHeight(),
            var9
         );
         var1.fill(
            0,
            var1.getScaledWindowHeight()
               - (
                  ((-1189562645 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-1189562645 ^ protectionSeed ^ protectionSeed << 1) << 29)
                     ^ protectionSeed
                     ^ protectionSeed >>> 1
               ),
            (int)var10,
            var1.getScaledWindowHeight(),
            var8
         );
         var7.cancel();
      }
   }
}
