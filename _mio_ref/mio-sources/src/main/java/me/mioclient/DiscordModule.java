package me.mioclient;

import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.entities.ActivityType;
import com.jagrosh.discordipc.entities.DiscordBuild;
import com.jagrosh.discordipc.entities.RichPresence;
import com.jagrosh.discordipc.entities.RichPresence$RichPresence$Builder;
import com.jagrosh.discordipc.entities.StatusDisplayType;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ServerInfo;

public class DiscordModule extends Module {
   private MioType0042 m$$bRN4widwWNHBwfCIlZwCY7nIm2nKKPpEku8Q4mHe2vNuFJ99MfBQpIZnG6hi1WNPKIDvnbgGLI0iyLKoiJOaWtuSWVAUjaS2J;
   private MioType0042 m$$VHQUiuXmwNZekTHffRWqh3nkDMtcj53JYbR4pnIXpOwEtc9Lbg0Lohc5grkkDvCMIs9lIMv0psEPo64FvwPfdf3DUEXHIyKTh;
   private CompletableFuture m$$s4Tdcm6Zhe83mWex6VNCIpkrM0jWP3OUzQpsCYrrnusnaUhla2J0D1eDVausF9nlJ0XBmw535Hdm9dpjmivzCmw3D43H5K2wd;
   private long m$$KUGsZLNNwcK2B1Gnw27ixQVDWSBTqeR17269yuC4QzriMkrOx119PXO61GMo9gZX3vNIgTDglOLkyEP1bNbHHGcIsvISInCVR;
   private final MioType0557 m$$d2YieJw7TmtPxXhRY5KgcP5reDrGePPRpStcUb5ajhsicFJiRAnoWiGoTdJy2tPEvfb6X9mm47nhlTQHEyMoY5Wpe2BZNXq3x;

   public DiscordModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.CLIENT);
      DiscordModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$KUGsZLNNwcK2B1Gnw27ixQVDWSBTqeR17269yuC4QzriMkrOx119PXO61GMo9gZX3vNIgTDglOLkyEP1bNbHHGcIsvISInCVR = System.currentTimeMillis();
      this.m$$d2YieJw7TmtPxXhRY5KgcP5reDrGePPRpStcUb5ajhsicFJiRAnoWiGoTdJy2tPEvfb6X9mm47nhlTQHEyMoY5Wpe2BZNXq3x = new MioType0557();
      int var4 = 11325847;
      boolean var3 = false;
      DiscordModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   @Override
   public void onEnable() {
      IPCClient var1 = new IPCClient(1162833254580228176L);
      Supplier<IPCClient> lambdaLocal2 = () -> {
         try {
            DiscordBuild[] var3x = new DiscordBuild[0];
            IPCClient var2x = var1;
            var2x.connect(var3x);
            return var1;
         } catch (Exception var4x) {
            throw new RuntimeException(var4x);
         }
      };
      CompletableFuture var10001 = CompletableFuture.supplyAsync(lambdaLocal2);
      Function<Throwable, IPCClient> lambdaLocal4 = var1x -> {
         DiscordModule var2x = this;
         if (var2x.isToggled()) {
            DiscordModule var3x = this;
            var3x.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
         }

         return null;
      };
      CompletableFuture var3 = var10001;
      this.m$$s4Tdcm6Zhe83mWex6VNCIpkrM0jWP3OUzQpsCYrrnusnaUhla2J0D1eDVausF9nlJ0XBmw535Hdm9dpjmivzCmw3D43H5K2wd = var3.exceptionally(lambdaLocal4);
   }

   @Override
   public void onDisable() {
      int var2 = 793137333;
      DiscordModule var1 = this;
      var1.m$$VZ56YGhbA52iVfCVMhxho4zjAfvpjtCsIUks7rTRluJSUHjNYmB38gL32JaQqqkd8Rz4kQ5nzc8wONXI0PuTOWKMjxVqejhsS(var2);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0755 var1) {
      try {
         CompletableFuture var7 = this.m$$s4Tdcm6Zhe83mWex6VNCIpkrM0jWP3OUzQpsCYrrnusnaUhla2J0D1eDVausF9nlJ0XBmw535Hdm9dpjmivzCmw3D43H5K2wd;
         if (var7.isDone()) {
            int var11 = -1642444778;
            long var9 = 2500L;
            MioType0557 var8 = this.m$$d2YieJw7TmtPxXhRY5KgcP5reDrGePPRpStcUb5ajhsicFJiRAnoWiGoTdJy2tPEvfb6X9mm47nhlTQHEyMoY5Wpe2BZNXq3x;
            if (var8.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var9, var11)) {
               int var13 = -1036018400;
               MioType0557 var12 = this.m$$d2YieJw7TmtPxXhRY5KgcP5reDrGePPRpStcUb5ajhsicFJiRAnoWiGoTdJy2tPEvfb6X9mm47nhlTQHEyMoY5Wpe2BZNXq3x;
               var12.reset(var13);
               Object var15 = null;
               CompletableFuture var14 = this.m$$s4Tdcm6Zhe83mWex6VNCIpkrM0jWP3OUzQpsCYrrnusnaUhla2J0D1eDVausF9nlJ0XBmw535Hdm9dpjmivzCmw3D43H5K2wd;
               IPCClient var2 = (IPCClient)var14.getNow(var15);
               if (var2 == null) {
                  return;
               }

               RichPresence$RichPresence$Builder var3 = new RichPresence$RichPresence$Builder();
               String var10001 = recoveredText$2();
               int var17 = -1854203704;
               DiscordModule var16 = this;
               String var10002 = var16.m$$sdWoU8pcfr2FquzKwVdSldRhTPndeOl5uIKLDMIleIvWnrzUrUDHsodRgsQo3n7soLlFn1iF9SNyGHaPVT6dv9FtYXAADbdbi(var17);
               String var21 = recoveredText$2();
               String var20 = var10002;
               String var19 = var10001;
               RichPresence$RichPresence$Builder var18 = var3;
               var18.setLargeImage(var19, var20, var21);
               long var23 = this.m$$KUGsZLNNwcK2B1Gnw27ixQVDWSBTqeR17269yuC4QzriMkrOx119PXO61GMo9gZX3vNIgTDglOLkyEP1bNbHHGcIsvISInCVR;
               RichPresence$RichPresence$Builder var22 = var3;
               var22.setStartTimestamp(var23);
               ActivityType var26 = ActivityType.Playing;
               RichPresence$RichPresence$Builder var25 = var3;
               var25.setActivityType(var26);
               StatusDisplayType var28 = StatusDisplayType.Name;
               RichPresence$RichPresence$Builder var27 = var3;
               var27.setStatusDisplayType(var28);
               boolean var4 = false;
               MioType0042 var29 = this.m$$bRN4widwWNHBwfCIlZwCY7nIm2nKKPpEku8Q4mHe2vNuFJ99MfBQpIZnG6hi1WNPKIDvnbgGLI0iyLKoiJOaWtuSWVAUjaS2J;
               Boolean var30 = (Boolean)var29.getValue();
               if (var30) {
                  int var32 = -601738308;
                  MioType0956 var31 = MioClient.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg;
                  String var34 = new MioType1511()
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var31.m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH(var32)
                     )
                     .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$3());
                  RichPresence$RichPresence$Builder var33 = var3;
                  var33.setDetails(var34);
                  var4 = true;
               }

               MioType0042 var35 = this.m$$VHQUiuXmwNZekTHffRWqh3nkDMtcj53JYbR4pnIXpOwEtc9Lbg0Lohc5grkkDvCMIs9lIMv0psEPo64FvwPfdf3DUEXHIyKTh;
               Boolean var36 = (Boolean)var35.getValue();
               if (var36) {
                  String var6 = recoveredText$4();
                  DiscordModule var37 = this;
                  if (!var37.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
                     ClientPlayNetworkHandler var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                        .networkHandler;
                     ServerInfo var5 = var38.getServerInfo();
                     MinecraftClient var39 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                     String var10000;
                     if (!var39.isInSingleplayer() && var5 != null) {
                        var10000 = var5.address;
                        var10000 = new MioType1511()
                           .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
                           .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$6());
                     } else {
                        var10000 = recoveredText$5();
                     }

                     var6 = new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7());
                  }

                  if (var4) {
                     String var41 = var6;
                     RichPresence$RichPresence$Builder var40 = var3;
                     var40.setState(var41);
                  } else {
                     String var43 = var6;
                     RichPresence$RichPresence$Builder var42 = var3;
                     var42.setDetails(var43);
                  }
               }

               RichPresence$RichPresence$Builder var44 = var3;
               RichPresence var46 = var44.build();
               IPCClient var45 = var2;
               var45.sendRichPresence(var46);
               return;
            }
         }
      } catch (Exception var47) {
      }
   }

   public void m$$VZ56YGhbA52iVfCVMhxho4zjAfvpjtCsIUks7rTRluJSUHjNYmB38gL32JaQqqkd8Rz4kQ5nzc8wONXI0PuTOWKMjxVqejhsS(int var1) {
      CompletableFuture var3 = this.m$$s4Tdcm6Zhe83mWex6VNCIpkrM0jWP3OUzQpsCYrrnusnaUhla2J0D1eDVausF9nlJ0XBmw535Hdm9dpjmivzCmw3D43H5K2wd;
      if (var3.isDone()) {
         CompletableFuture var4 = this.m$$s4Tdcm6Zhe83mWex6VNCIpkrM0jWP3OUzQpsCYrrnusnaUhla2J0D1eDVausF9nlJ0XBmw535Hdm9dpjmivzCmw3D43H5K2wd;
         if (!var4.isCancelled()) {
            try {
               Object var6 = null;
               CompletableFuture var5 = this.m$$s4Tdcm6Zhe83mWex6VNCIpkrM0jWP3OUzQpsCYrrnusnaUhla2J0D1eDVausF9nlJ0XBmw535Hdm9dpjmivzCmw3D43H5K2wd;
               IPCClient var2 = (IPCClient)var5.getNow(var6);
               if (var2 == null) {
                  return;
               }

               Object var8 = null;
               IPCClient var7 = var2;
               var7.sendRichPresence((RichPresence)var8);
               IPCClient var9 = var2;
               var9.close();
            } catch (Exception var10) {
            }
         }
      }
   }

   private String m$$sdWoU8pcfr2FquzKwVdSldRhTPndeOl5uIKLDMIleIvWnrzUrUDHsodRgsQo3n7soLlFn1iF9SNyGHaPVT6dv9FtYXAADbdbi(int var1) {
      return new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            MioContract1416.m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt()
         )
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$8());
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Discord";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Displays mioclient.me as your discord activity.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "https://mioclient.me/assets/dcrpc3.png";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "uid \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Not playing";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "singleplayer";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "on \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Playing \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Mio v\u0001";
   }
}
