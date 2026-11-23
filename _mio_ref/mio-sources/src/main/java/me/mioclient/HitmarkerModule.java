package me.mioclient;

import java.awt.Color;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1980;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.world.World;

public class HitmarkerModule extends Module {
   private static CrosshairModule m$$LFeMzTOQdmVPnn4Uk3RwvPaJKjXbjlBnmhwZ0JjYQHb1nW1Qtedl8C2N2cv9kNzKKKb15Gq5imydnAZxnXTBV4xgqaOZ4otPX;
   private MioType0042 m$$YKq4hGyXxhbxXf1X8K61Lu4gMQp9EbkLxHkVJpbCq4aHSb58eSSDoycWB8u2aqpuvbHaJI3PD6vrPEBUCUh2lrpBWD30EsbOx;
   private MioType0042 m$$c6SzL4H7BE5A9UvRrJA32AXR3v4DTYy9xhCzwv9YL6t7DSLP9fyH35QyNM5bx1XUXneUbOMgLofUrw5fCLEYvJJYDCZU98sr2;
   private MioType0042 m$$CXh9UxR1KE3mhlSxmDiJ6Ui4lepSRqrAND8TL6qa7K2v36kJ4Ko3njhA8Ic4prKVuVVLWSvvMeibRB771724gxZjQuyGYZuHz;
   private MioType0042 m$$Z3xMmZW9S0rURVk1cC8KzxVFaxaZLpXAKJN2BEbOL2Vr3zjbO5NfnzHP4UyFN58jOmFNLj4q62Ik0SjZI3fOZmdmKgg7AGfEv;
   private MioType0042 m$$i45RXzR308CMGl8ijzo6q5c0r8gNK9t6Wx8nIO9wcRMsYGmU22WgBHEfnZaL2MYElWekO30nhNqrj2COfNPe7l6lwl7UJEQXP;
   private MioType0042 m$$FQb4I5CrhjUPOudhOqyh0ZolfjJDTuOVz3HCYExytmBpGcDwgIRkI3ew4um3UOvBFFBZaaI2tHLMJEONdiOQqUUq0gqvHEyjb;
   private MioType0042 m$$ppvbil1UyVrX3Cr2RZNeDXSkJRynhqMgeknw2iBufA0p5mpUqLzqRQkk4eeK5ffdjfXzO51Q87BskW4xvo3dJCU2WEtSeiHSv;
   private MioType0042 m$$HAQXohFEgyDN3wdJYFJUEhx6DgWX2BNz31bEo3AxKMFLREGQlZ4JmBvWahR0y9WpGHwT0gzEQyuPZA2QD4N8eLIXbCY84RRRb;
   private MioType0042 m$$7FMn0s4SYDbBImcS7W1aTaZDzOls1nVbSnjycVOGSd2KIfgKjYNrKybFL7CImQm9KrEepY2mlxe6DGDp8mLXJhD37Xwnnuw6J;
   private MioType0042 m$$enI6ZHshBi5ZisPLkLFrBe0SlY7BzKxjp6eTnqxidMHZa67luiP5Eo7qOIS7pqPSaCaP1i5C2VvmiHK8osbkWI2SskfqZnDKk;
   private MioType0042 m$$ZrOIaeJJIwIYfjV5GlyxMigdMzd63Mu2IAARZpamekwA2E4d6oam0y4eZ2Dfv5FqxkcT1VIVmShniV4btWAFQFAknUvhAmmTT;
   private MioType0042 m$$fvuSknBTddSHrIJF86wq3uyGS8lk0B7oUSKTIq6ikXIWTwgA21mTNbsanQb7NxFzYIQ9A23UsbemO3wXLCisaj0LVvbaCYb9V;
   private MioType0042 m$$s5Mm2TiLC6xxFr9zdlKO36Dv25VRjcqvaOJuEkk9C4y5JLJeyUQvCdI52WMk7VazXjqvRxoFO6bKv13vSdXKOkkS4XktapG0n;
   public long m$$ddde0mojDdn1n7FwwMNWDU5RxR6mc6cP91ca2Q6L8mom6C2j39xMtfoGhuEI4mZtBBhKaGM7f8SseDiQHtdsMRwdefO8cOWyL;
   public boolean m$$lyLsNTEsfPbcpq7wMe1TgINTKeQt0nnvLGV4YnJkFMPOtd2cjdtgsdykjblYY4CYOWlwOXzkoGuM2yZm55sWAp2Y66vSY9jdf;
   private static int protectionSeed = 2039790946;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public HitmarkerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      HitmarkerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$ddde0mojDdn1n7FwwMNWDU5RxR6mc6cP91ca2Q6L8mom6C2j39xMtfoGhuEI4mZtBBhKaGM7f8SseDiQHtdsMRwdefO8cOWyL = -1L;
      this.m$$lyLsNTEsfPbcpq7wMe1TgINTKeQt0nnvLGV4YnJkFMPOtd2cjdtgsdykjblYY4CYOWlwOXzkoGuM2yZm55sWAp2Y66vSY9jdf = false;
      int var4 = 11325847;
      boolean var3 = false;
      HitmarkerModule var2 = this;
      var2.setDrawn(var3, var4);
      MioType0042 var10000 = this.m$$ppvbil1UyVrX3Cr2RZNeDXSkJRynhqMgeknw2iBufA0p5mpUqLzqRQkk4eeK5ffdjfXzO51Q87BskW4xvo3dJCU2WEtSeiHSv;
      String var10001 = recoveredText$2();
      int var7 = 1473752668;
      String var6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var6, var7);
   }

   @Override
   public void onToggle() {
      this.m$$ddde0mojDdn1n7FwwMNWDU5RxR6mc6cP91ca2Q6L8mom6C2j39xMtfoGhuEI4mZtBBhKaGM7f8SseDiQHtdsMRwdefO8cOWyL = -1L;
      this.m$$lyLsNTEsfPbcpq7wMe1TgINTKeQt0nnvLGV4YnJkFMPOtd2cjdtgsdykjblYY4CYOWlwOXzkoGuM2yZm55sWAp2Y66vSY9jdf = false;
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1643 var1) {
      HitmarkerModule var13 = this;
      if (!var13.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         if (this.m$$lyLsNTEsfPbcpq7wMe1TgINTKeQt0nnvLGV4YnJkFMPOtd2cjdtgsdykjblYY4CYOWlwOXzkoGuM2yZm55sWAp2Y66vSY9jdf) {
            this.m$$lyLsNTEsfPbcpq7wMe1TgINTKeQt0nnvLGV4YnJkFMPOtd2cjdtgsdykjblYY4CYOWlwOXzkoGuM2yZm55sWAp2Y66vSY9jdf = false;
            MioType0042 var14 = this.m$$FQb4I5CrhjUPOudhOqyh0ZolfjJDTuOVz3HCYExytmBpGcDwgIRkI3ew4um3UOvBFFBZaaI2tHLMJEONdiOQqUUq0gqvHEyjb;
            Boolean var15 = (Boolean)var14.getValue();
            if (var15) {
               MioType0285 var10000 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa;
               MioType0042 var16 = this.m$$ppvbil1UyVrX3Cr2RZNeDXSkJRynhqMgeknw2iBufA0p5mpUqLzqRQkk4eeK5ffdjfXzO51Q87BskW4xvo3dJCU2WEtSeiHSv;
               MioType0478 var10001 = (MioType0478)var16.getValue();
               MioType0042 var17 = this.m$$HAQXohFEgyDN3wdJYFJUEhx6DgWX2BNz31bEo3AxKMFLREGQlZ4JmBvWahR0y9WpGHwT0gzEQyuPZA2QD4N8eLIXbCY84RRRb;
               Float var18 = (Float)var17.getValue();
               float var21 = var18;
               MioType0478 var20 = var10001;
               MioType0285 var19 = var10000;
               var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21);
            }
         }

         if (!m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.hudHidden) {
            GameRenderer var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
            Camera var23 = var22.getCamera();
            if (!var23.isThirdPerson()) {
               if (this.m$$ddde0mojDdn1n7FwwMNWDU5RxR6mc6cP91ca2Q6L8mom6C2j39xMtfoGhuEI4mZtBBhKaGM7f8SseDiQHtdsMRwdefO8cOWyL != -1L) {
                  long var2 = System.currentTimeMillis()
                     - this.m$$ddde0mojDdn1n7FwwMNWDU5RxR6mc6cP91ca2Q6L8mom6C2j39xMtfoGhuEI4mZtBBhKaGM7f8SseDiQHtdsMRwdefO8cOWyL;
                  MioType0042 var24 = this.m$$CXh9UxR1KE3mhlSxmDiJ6Ui4lepSRqrAND8TL6qa7K2v36kJ4Ko3njhA8Ic4prKVuVVLWSvvMeibRB771724gxZjQuyGYZuHz;
                  Float var25 = (Float)var24.getValue();
                  float var92 = var25;
                  int var26 = 1148846080;
                  long var4 = (long)(var92 * 1000.0F);
                  if (var2 > var4) {
                     this.m$$ddde0mojDdn1n7FwwMNWDU5RxR6mc6cP91ca2Q6L8mom6C2j39xMtfoGhuEI4mZtBBhKaGM7f8SseDiQHtdsMRwdefO8cOWyL = -1L;
                     return;
                  }

                  int var28 = -106024155;
                  HitmarkerModule var27 = this;
                  float var6 = var27.m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco(var28);
                  if (var6 > 0.0F) {
                     MioType0042 var29 = this.m$$YKq4hGyXxhbxXf1X8K61Lu4gMQp9EbkLxHkVJpbCq4aHSb58eSSDoycWB8u2aqpuvbHaJI3PD6vrPEBUCUh2lrpBWD30EsbOx;
                     Boolean var30 = (Boolean)var29.getValue();
                     if (var30) {
                        float var89;
                        float var91;
                        label33: {
                           int var31 = 1065353216;
                           MinecraftClient var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                           Window var33 = var32.getWindow();
                           float var7 = 1.0F / var33.getScaleFactor();
                           MinecraftClient var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                           Window var35 = var34.getWindow();
                           var92 = var35.getScaledWidth();
                           int var36 = 1073741824;
                           var89 = var92 / 2.0F;
                           MinecraftClient var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                           Window var38 = var37.getWindow();
                           var92 = var38.getScaledHeight();
                           int var39 = 1073741824;
                           var91 = var92 / 2.0F - var7;
                           int var40 = 1077936128;
                           var89 += var7 * 3.0F;
                           int var41 = 1077936128;
                           var91 += var7 * 3.0F;
                           CrosshairModule var42 = (CrosshairModule)NativeBridge.module(CrosshairModule.class);
                           if (var42.isToggled()) {
                              CrosshairModule var95 = (CrosshairModule)NativeBridge.module(CrosshairModule.class);
                              int var44 = -2012809567;
                              CrosshairModule var43 = var95;
                              if (var43.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var44)) {
                                 var91 += var7;
                                 break label33;
                              }
                           }

                           var91 -= var7;
                        }

                        int var45 = 1073741824;
                        MioType0042 var46 = this.m$$c6SzL4H7BE5A9UvRrJA32AXR3v4DTYy9xhCzwv9YL6t7DSLP9fyH35QyNM5bx1XUXneUbOMgLofUrw5fCLEYvJJYDCZU98sr2;
                        Float var47 = (Float)var46.getValue();
                        float var10 = 2.0F + var47;
                        MioType0042 var48 = this.m$$i45RXzR308CMGl8ijzo6q5c0r8gNK9t6Wx8nIO9wcRMsYGmU22WgBHEfnZaL2MYElWekO30nhNqrj2COfNPe7l6lwl7UJEQXP;
                        Color var11 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                           (Color)var48.getValue(), var6
                        );
                        VertexConsumer var12 = MioType0235.m$$9zN56PHqKrqkH3bP1MXuAaNE5KvzHtAg2PWx685zBsBwDcZzONnwZUTkrKa7cPutgOOsaHJ9eT2HJeQZS2ru76ID4YCYSWYqG();
                        MioType1643 var49 = var1;
                        MatrixStack var96 = var49.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                        float var10003 = var89 - var10;
                        float var10004 = var91 - var10;
                        int var50 = 1073741824;
                        float var10005 = var89 - 2.0F;
                        int var51 = 1073741824;
                        float var58 = var91 - 2.0F;
                        float var57 = var10005;
                        float var56 = var10004;
                        float var55 = var10003;
                        Color var54 = var11;
                        VertexConsumer var53 = var12;
                        MatrixStack var52 = var96;
                        m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var52, var53, var54, var55, var56, var57, var58
                        );
                        MioType1643 var59 = var1;
                        MatrixStack var97 = var59.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                        var10003 = var89 - var10;
                        var10004 = var91 + var10;
                        int var60 = 1073741824;
                        var10005 = var89 - 2.0F;
                        int var61 = 1073741824;
                        float var68 = var91 + 2.0F;
                        float var67 = var10005;
                        float var66 = var10004;
                        float var65 = var10003;
                        Color var64 = var11;
                        VertexConsumer var63 = var12;
                        MatrixStack var62 = var97;
                        m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var62, var63, var64, var65, var66, var67, var68
                        );
                        MioType1643 var69 = var1;
                        MatrixStack var98 = var69.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                        int var70 = 1073741824;
                        var10003 = var89 + 2.0F;
                        int var71 = 1073741824;
                        var10004 = var91 - 2.0F;
                        var10005 = var89 + var10;
                        float var78 = var91 - var10;
                        float var77 = var10005;
                        float var76 = var10004;
                        float var75 = var10003;
                        Color var74 = var11;
                        VertexConsumer var73 = var12;
                        MatrixStack var72 = var98;
                        m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var72, var73, var74, var75, var76, var77, var78
                        );
                        MioType1643 var79 = var1;
                        MatrixStack var99 = var79.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                        int var80 = 1073741824;
                        var10003 = var89 + 2.0F;
                        int var81 = 1073741824;
                        var10004 = var91 + 2.0F;
                        var10005 = var89 + var10;
                        float var88 = var91 + var10;
                        float var87 = var10005;
                        float var86 = var10004;
                        float var85 = var10003;
                        Color var84 = var11;
                        VertexConsumer var83 = var12;
                        MatrixStack var82 = var99;
                        m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var82, var83, var84, var85, var86, var87, var88
                        );
                     }
                  }
               }

               return;
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(MioType1552.MioType1555 var1) {
      HitmarkerModule var5 = this;
      if (!var5.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType1552.MioType1555 var6 = var1;
         if (var6.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractEntityC2SPacket var2
            )
          {
            PlayerInteractEntityC2SPacket var7 = var2;
            if (MioType0927.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7)
               == MioType0927.MioEnum0928.ATTACK) {
               ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               int var9 = ((MioContract1980)var2).getEntityId();
               ClientWorld var8 = var10000;
               Entity var18 = var8.getEntityById(var9);
               if (System.currentTimeMillis() - this.m$$ddde0mojDdn1n7FwwMNWDU5RxR6mc6cP91ca2Q6L8mom6C2j39xMtfoGhuEI4mZtBBhKaGM7f8SseDiQHtdsMRwdefO8cOWyL
                  <= 100L) {
                  return;
               }

               PlayerInteractEntityC2SPacket var10 = var2;
               boolean var4 = MioType0927.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10) instanceof FakeplayerComponent.MioType0483;
               MioType1552.MioType1555 var11 = var1;
               if (var11.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q() && !var4) {
                  return;
               }

               if (var18 != null) {
                  Entity var12 = var18;
                  if (var12.getEntityWorld() != null
                     && var18 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
                     Entity var13 = var18;
                     World var14 = var13.getEntityWorld();
                     if (var14.isClient()) {
                        int var17 = 185027844;
                        Entity var16 = var18;
                        HitmarkerModule var15 = this;
                        if (var15.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var16, var17)) {
                           this.m$$ddde0mojDdn1n7FwwMNWDU5RxR6mc6cP91ca2Q6L8mom6C2j39xMtfoGhuEI4mZtBBhKaGM7f8SseDiQHtdsMRwdefO8cOWyL = System.currentTimeMillis();
                           this.m$$lyLsNTEsfPbcpq7wMe1TgINTKeQt0nnvLGV4YnJkFMPOtd2cjdtgsdykjblYY4CYOWlwOXzkoGuM2yZm55sWAp2Y66vSY9jdf = true;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private float m$$Yyd1FNgDvM5mI70OA1IMwFFRmIAyKcBJbjYRfeaIBsg9wn9CvKtr8rM7RSoHnWL15UiIhjr1swpEE53Ti78CxHZSFX7nakrco(int var1) {
      MioType0042 var8 = this.m$$CXh9UxR1KE3mhlSxmDiJ6Ui4lepSRqrAND8TL6qa7K2v36kJ4Ko3njhA8Ic4prKVuVVLWSvvMeibRB771724gxZjQuyGYZuHz;
      Float var9 = (Float)var8.getValue();
      float var10000 = var9;
      int var10 = ((897197477 + var1 >>> 15 | 897197477 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      long var2 = (long)(var10000 * Float.intBitsToFloat(var10));
      MioType0042 var11 = this.m$$Z3xMmZW9S0rURVk1cC8KzxVFaxaZLpXAKJN2BEbOL2Vr3zjbO5NfnzHP4UyFN58jOmFNLj4q62Ik0SjZI3fOZmdmKgg7AGfEv;
      Float var12 = (Float)var11.getValue();
      var10000 = var12;
      int var13 = ((-449562862 + var1 >>> 5 | -449562862 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      long var4 = (long)(var10000 * Float.intBitsToFloat(var13));
      long var6 = System.currentTimeMillis() - this.m$$ddde0mojDdn1n7FwwMNWDU5RxR6mc6cP91ca2Q6L8mom6C2j39xMtfoGhuEI4mZtBBhKaGM7f8SseDiQHtdsMRwdefO8cOWyL;
      if (var6 < var2 - var4) {
         int var14 = (1345050790 ^ var1 >>> 4) - 430770804 ^ protectionSeed & var1;
         return Float.intBitsToFloat(var14);
      } else {
         int var15 = (((1845664665 ^ var1 + 7) + 13 >>> 13 | (1845664665 ^ var1 + 7) + 13 << 19) ^ protectionSeed) - 7;
         float var16 = Float.intBitsToFloat(var15) - (float)(var6 - (var2 - var4)) / (float)var4;
         return MioType1663.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var16);
      }
   }

   public boolean m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(Entity var1, int var2) {
      MioType0042 var3 = this.m$$enI6ZHshBi5ZisPLkLFrBe0SlY7BzKxjp6eTnqxidMHZa67luiP5Eo7qOIS7pqPSaCaP1i5C2VvmiHK8osbkWI2SskfqZnDKk;
      Boolean var4 = (Boolean)var3.getValue();
      if (!var4 || !(var1 instanceof PassiveEntity)) {
         MioType0042 var5 = this.m$$ZrOIaeJJIwIYfjV5GlyxMigdMzd63Mu2IAARZpamekwA2E4d6oam0y4eZ2Dfv5FqxkcT1VIVmShniV4btWAFQFAknUvhAmmTT;
         Boolean var6 = (Boolean)var5.getValue();
         if (!var6 || !(var1 instanceof Monster)) {
            MioType0042 var7 = this.m$$fvuSknBTddSHrIJF86wq3uyGS8lk0B7oUSKTIq6ikXIWTwgA21mTNbsanQb7NxFzYIQ9A23UsbemO3wXLCisaj0LVvbaCYb9V;
            Boolean var8 = (Boolean)var7.getValue();
            if (!var8 || !(var1 instanceof PlayerEntity)) {
               MioType0042 var9 = this.m$$s5Mm2TiLC6xxFr9zdlKO36Dv25VRjcqvaOJuEkk9C4y5JLJeyUQvCdI52WMk7VazXjqvRxoFO6bKv13vSdXKOkkS4XktapG0n;
               Boolean var10 = (Boolean)var9.getValue();
               if (!var10 || !(var1 instanceof EndCrystalEntity)) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, VertexConsumer var1, Color var2, float var3, float var4, float var5, float var6
   ) {
      MatrixStack var7 = var0;
      Entry var10001 = var7.peek();
      int var8 = 1065353216;
      Color var9 = var2;
      MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1, var10001, var3, var4, 0.0F, var5, var6, 0.0F, 1.0F, var9.hashCode()
      );
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00edN\u0088\u00e0\u008a\u00aew\u008c\u009a",
         "\u00afhc+#C\u0000##\u0094\u009f\u00dd\u00b4\u00d4\u00fc\u00c38\u0091\u00d3~\u0086\u00c49Blk/\u00de\u00a8\u00caq\u00c6deF\"\u00e5\u00db\u008b\u009c",
         "\u0016\u00a6l\u00e7"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         2005047305799451737L,
         1149682657219579317L,
         -4333403991534168806L,
         -5886337863788363727L,
         3840257730954456432L,
         2469761335324142247L,
         7094509266344224181L,
         -6678117222589696627L,
         1518526593286336289L,
         9130535550596079585L,
         1666572565684737220L,
         6056597783401321156L,
         -3673990727842833876L,
         -4368449776731404778L,
         -2586512240628478650L,
         3849414566849018180L,
         8896436958468824582L,
         -6366245371289589836L,
         9223322101020288915L,
         3658765860855716896L,
         -4071178224284626399L,
         432603955860304986L,
         -3428483359028458253L,
         -8568909838094399492L,
         -3078597255923652432L,
         -906119577920243347L,
         1459809753068235920L,
         -1355098269913750475L,
         7096571783534853509L,
         -1845910044739624805L,
         -934990581921051319L,
         561385984443810818L,
         -7673679740303007872L,
         8235207917852767256L,
         6814133074418995688L,
         -1805065707122380053L,
         -3627214404695548409L,
         -8815655695958028869L,
         7283458333607818904L,
         6367988147822028462L,
         -6796564613967084018L,
         -8008874149540945889L,
         -368104086590615760L,
         -4372792882435460105L,
         -5291860204375471434L,
         387051300274805959L,
         -7274798110879619175L,
         4874607723125946L,
         9177047576543607470L,
         4257512245260895782L,
         -4396260017230491891L,
         8855766719136392713L,
         -4047022869576493840L,
         3917739995481537493L,
         -5901473272093677805L,
         4870168059394754083L,
         -8176355724752622918L,
         1962841479860823535L,
         5736968453091329547L,
         2861277989156993621L,
         4988494780352754586L,
         -7958239206359207330L,
         -4200866473581331848L,
         6380534915096192195L,
         7319927235360454144L,
         -5113495663735184693L
      };
      g = var2;
      Integer[] var3 = new Integer[66];
      h = var3;
      long[] var4 = new long[]{
         359894391464958503L,
         -7079028033916198583L,
         -182245252720109258L,
         4409310623974038984L,
         3580603576065262722L,
         7109714784456975588L,
         4051171444068788745L,
         -7793716443363870214L,
         4850052048195205660L,
         4301844731774952058L,
         730477420467339491L,
         3402109759567204346L
      };
      i = var4;
      Long[] var5 = new Long[12];
      j = var5;
      Object[] var6 = new Object[]{
         "`W5H6ykX$\u0007KlyB&D",
         long.class,
         "&\u0007\nk\u001c\t(\u000eMc\u001b\u0012e\u000f\u0000\"\u0002W\u0003'Ji#\u0001-;pDD\u000f3\u000b~e>6%5\u001dA\u001dT\f\u000bmNM\u0007\u001b*o>\u00190\f\u0001mq\u0019\n1\u000frO:\u000b9ZU4\u0016_\u0019\u001aH\\\u001353\u0003GHF\u000e|[ud%\u000e\f3EP\u000f\u0010\u0002:\\O\u00176\u0000(H|6$=*\u0016~\u0012",
         float.class,
         "\u0019\u0017}bhR\u0012\u0018l-\u0000R\u001c\u0017\u007f",
         int.class,
         "\u0017\n\u001f6\u001eT\u0019\u0003X>\u0019OT\u0002\u0015\u007fGl45E\u0001DZ?\u0005\b,D\u0002H]Y0;A\u0010\u001fe\u0015!TI*y\u001c?K\b\bB\u0015\u0004R\u0003\"}8\u001ev \u001fZ.-UB\u0007\u0001(CS>\u0003\u0003\n\u0016n\u000e;wo6P5\fU+1\t <i\u001e/k37\b\u001d>p5W\u0007<\u0006C\u0017\u0000V\u0012\u0013",
         "6@6j\u0011\u0006=O'%p\b6D#\u007f",
         "(\n\u001dcO\u0000#\u0005\f,#\u0003-\u0007\u000ec\u000f",
         boolean.class,
         "&\u0012Q\u001c@\u0015(\u001b\u0016\u0014G\u000ee\u001a[Ul9<2\u001a\u001dbL\u0004\u001a:BE=$\u0013.\u0017gB}0\u001b\u001aP+9@\b\u0005\u001c\u0014)\u0004\u0017'`?\u0005\u0011\u00196k5\t@\n\u001bk5\u00133\u0018\u001bH)8\u0016+6h-\u000e\u0000\u0016Id3\u001a\u0015\u00140cMy\u0010\u0017'\u001f#?'5\u001dN\u001c\u007f\"H<e\u001f\u001fN:<h",
         "\u0016\u001bt\f-\t\u001d\u0014eCP\u0011\u000e\u0013l\n",
         void.class,
         "\nc::\u0001\u0006\u0004j}2\u0006\u001dIk0s)9T7V\u0011\u0000\u000b5>Z\u0012X\n\tQm?\u0006Z\u0012?`\u001b?\n+jv\u0005\f\u0005Rn_a\u0012'\tjp/\\=$iv%]_,il3\u0006\u0002/KZ\u0005\u0006\u001c_3e0\"\\\u0004M#\u0007]Y\u0016U#\u001d+\u0019_G{\u0016:\u001a?ry\u0014\r]Pj,\u00010",
         "J\u0001$(6\u0007W\u0014|\nw\nO\u0012",
         "i\u000f-SBFi\u000f:\u000fNIsD:\u0011N\\t5mH\u0017\u0018",
         "\bE SG\t\bE7\u000fK\u0006\u0012\u000e7\u0011K\u0013\u0015\u007f`H\u0012WBC8\u001cY\u00139\u0014bK\u001f",
         "cuF\u0015$\fm|\u0001\u001d#\u0017 }L\\\u0019[wz8N\u00073Z#\u0004;z\"\u007fY2)\u001b\u001a~Y)\"84LR<\t\u0015\"Xc\u0004\r\t\u0014a|Y\u001e+\u00139f\r\t\u0004\u0000^u\u001a/>\u0004FD\r0\u0017 Vg10;(o_05x'~\u007f\r\u001b\u001c\u0007;e\u0011<8W<\"[\u0011\u0018%m%^,~",
         "T:7\u000f\u007f\u0019T: Ss\u0016Nq Ms\u0003I\u0000r\u0011&A",
         "\u001cVw\u0015qb\u0012_0\u001dvy_^}\\nZ(\u00006=wT\u0012jh3t[G\n\t\u000fKKAk`Nw;\u001eT\u001b@qc@A\r\u000f|g!w\u00016*}#W!\u001bT4IX\u0011\u0015mO#tj+BFGzj<@E\u0010C:\u0010Te(\u0006\u001e0*o;{3\u001ar<3X.:QaAZh-\\",
         "j{}\u001ay\bj{jFu\u0007p0jXu\u0012wA=\u0005,U",
         "7)nr\f{9 )z\u000b`t!d;\u000fXc\u000b4n6^)\u00048nPPn \u0017y\"Uo~\u0017x\u0006v\u0013\u001b\tn3~\"4\u0012s)}8}\u0014f\fD(\u0019(v(z1\b$NT\\):\u0017u\u001f^m\u0003\u000fx/-\u000f\u001b\u0005J?e3\u0019x{W%?\n\u0016g!s3}y)3z\u0019t#v\"",
         "q8KcAf\u007f1\fkF}20A*GM*\u0013Wxx`So5ic\\f0\u0006A[_x??>m1~\u001b0=y]$\r\"oCdf4-WlBR,*;lBR'RjL>-o'[\u0010mP\u0019\noR^Z\u0014\t7X8f(\u000fjzFP''X\\aQ:PTl]%.6{~",
         "`d~\u001e88`diB47z/i\\4\"}^9\u0001e",
         "[k~Wg\u0014[ki\u000bk\u001bA i\u0015k\u000eFQ=L=",
         "b!\fPZ'l(KX]<!)\u0006\u0019r\t|\u001d\u0012KA*\\,mh\u00039d1@\nIp{tLo]\u0002>>wlk\nD\u0001V\u000eK$U&szg\tN\u001c\u001anC\u0000u-[ZQ%8q\u0014\u000e\u007f)i\noG[/~/wG\u0005y\u007fuAR\u0001\u000fx2A\u000f\u0006\u0001A\u0003x\u007fa}x|\u0014[v",
         "&6`\u0019V\b(?'\u0011Q\u0013e>jPx*\u001d8\u0001FI %:)@g6\u001b+;$X\u0002\u001ag-?}\b\u001c\u0002\u00026I$\u00012v\u001ax4\u0003 \f\u001aXT\u001f%\u00171]0{$!\u0013v_\u0003\u0004?=E$\u0003\u0010w@R\u0006:>?DU08`\n\u0003q\u0014\u001f\u00147!}?\u0003c\u001c g_2\u0016*A\\",
         "%k\u007f!\u0003\r%kh}\u000f\u0002? hc\u000f\u00178Q?:V\\",
         "\\ys1\u0003B\\ydm\u000fMF2ds\u000fXAC6-W\u001c",
         "}\u0014w\u0018\u0012\u0016}\u0014`D\u001e\u0019g_`Z\u001e\f`.2\u000fLH",
         "D\tpJq\u0015J\u00007Bv\u000e\u0007\u0001z\u0003)7\u007f\u001emBR N4*jN\u0010HT\neHLJ\u0004\u001c~j\u0002j[\u001f\u001e]\u0000l\b\bTu\u0016\\9\u000bb~\u001c\u001bX\u001b\u0017v\u000bE]=TtMXX\nk-8[!iOj-`]:^_\u000ee)\u000eUa=~ ,uu\u001e\u001f\b3bw\u0012mT&\u0010q",
         "HA/G,XFHhO+C\u000bI%\u000e\u0012V\u0011vH~\u000f\u0002@BS]tnwr3\u0013\u000bxD}8s\u0003\u0004|J9d+\u007fRMY\u001f)\\H]f}=Z\u0015~Y\u001c\fN`H[y?tTQ0l\u0017Qnt7`\u0007sC\u0014Vz\fq\u0012v7g}NnaTL\u0006g\\VI[2UV\u001dT[\u0014",
         "6K|\u0000'56Kk\\+:,\u0000kB+/+q:\u0016xh",
         "*$p%o7$-7-h,i,zlQ9s\u0013\u0017\u001cLm\"'\f?7\u0001\u0015\u0017lqH\u0017&\u0018g\u0011@k\u001e/f\u0006h\u00100(\u0006}j3*89\u001f~5w\u001b\u0006~O!\u0002-\u0004\u001b|\u001b64o\u000eT>\f\u0011h\u0002D\u001c!q\t\u0018O\u001ep\u0013h\u0005>!\f\u0004\u000b.E\b>3\u00169q:4x\u000b9W|*ez\u001cN\u0001$\u001bk&R6.)5)n12\u0007\u0007\u0019k\u001c5\u00158|c-u\u0005\u001d\u0019r\u001c)1?8q\u0019\u0004&\u001395134\u0004xsi0\"\u0004qQ5\n\u0002\u0007\u00026\u000b3v+!Q:\"\u000e\r1W\u0000\u0016\u00133\u0006e3\u001d2\u0013'W,\u0014'(;1o\t\u00037\u0005",
         "`5F\"\u0016cn<\u0001*\u0011x#=Lk\fcZ1\u001f*\u001c4<8\u001e\u0018);c\u0000<;\nMO`\f6\b@5\"\u001b9\u0013id\u0018Y?\u0016?A\u0012?-6b<i\u000e|NFd#8\u000e(`^)2<\u000f^c2%(\u0012mTa[w';;\u001e.~'=T!=\u0003\u0005~e\u001d\u001d;\nX92Z)G",
         "X\u0004v2\u007fEX\u0004ansJBOaps_E>0)+\u001a",
         "W+F_stW+Q\u0003\u007f{M`Q\u001d\u007fnJ\u0011\u0004B&",
         "\u0001f\"\u0019*\t\u0001y(\u001dM\u0015\u0007\u007f#\u0001!'V>{\\MK\u0015d ^w\u0002Wg=f",
         "5<<}P\u0006w*\u007fo,\u0002%lbyk\u0016o,nM~$4\u001dPz\u0017ZKysfI\u00180:2mr(9%oC\u0011\"wz\\Gn-[\fBZ\u0014#X\u001eI!B]wy2tu\td\u007f9w~\u0001`xO&c n8}Q\u00155P8_dG*D}Lp]\u0005i$~ll\u001cL\u0007<\u001d\u0013\u0017l?x#\u0016\bd,\u0002&S\u0000jx8o\u0011\u0003w@2{\u0014\\6&mrB\u001a\t",
         "0:\u0010_\rol2vNL.z%\u0010Ym5e%3DU0a3v\\\u000e2m8\u0014L\u000eh\u0000",
         "M\u0002\u0018uQt\u0018\u0010Y/-`XB,\u0004wg\u001a\u0016\u000b\u0012Li\n*\u001d\u0010hJ\u0013+\u001b$ChJ\u0001-r\u001cf\u0018\u0003\u0015\u0012F|M\u001eY=Gl\u000fU\n=rg7<\n\u0013\\AO5]5aG\u001a\u0000\u001fr}G2V'\u0006|<0)\b\u0010lBN\"\u001e\u001fQeM\b\u0003/pB\u0013\u0005[\u000bdi\u0012\rZM\u0017fE\bV6Hk\t\u0003gwN4\u0012_\u001c(Cx\u0019n",
         "\u0013\u0001NUbS\u0018\rTY\r@O\u000fuRqZu\u0014qWjHUs\u0004LjB\u0011IM\u000ei_)I\\\u0002k\u0010R\u0016QN`!",
         "kqgs\u0014%knmws9mhfk\u001f\u000b<(71sg\u007fse4I.=px\f",
         "s+\u00156[o+yL'079LI5_2/|.d^9{,K=\u000e&#\u0010",
         "U#)k)\"\t|?8Oy\u001d5\u001aY?Lh[ar\u0000^[ejr\u0017qRX\rO\u0015yZgiH\nEXE1k\bf\fTlL\bX\u007fD6s\frQ'lT\u001eY[znxw~RP=orX{`\u0017L5wAC9O/nr#on?q]t0@+'A$3f$wX()\tqr^ ll(\"AxP",
         "jU\u0005oH\ty\f\u0003d.\u001e(F=6\\\u0019[\t\r5l%[R56TD8[\u000b\u0002cDF\f\u000e\u000er\u001cI )=\u007f\u0010i#=o_\u0006?*?8_::7_<V\u000bhU \u0010i\u0005T'%\u0018C0_\u0005)\u0002L\u000bB\u0001.&I\u0019h\u0015\u001caA\u001bD%\r2EC=\u0011=\u001b\u0013;[7\t_\u0015\u0004c\t\\e\\F`\u0014da@\u0014=V\u00018\u0010\u000bej",
         "83;j$tju,a_WCs\u0004\\>nhhhWb<yK\nI`\\^l1v:=:K2\u007f.=^Kom\u0016^vU\u00050 \\NF<f\"aE5?1\u0011hIl\u001aw\u0013\u007f^d\bQ\u0007~X[dG\u001b`G47w-k;H2P\u000fCi2\u0004V\u001fnML%4\u001fugG\u0015\r&:af%o6:;\u000bnr8f?1'0;{\u0007",
         "oMjHtwc\u00072J\fwo\u000eohk{ku4\\kt>O}\u001ehi\u0006",
         ".V\u0018*||$T\rl\u0016)d\u00019iHw!M\u0018,/q'J\u0010sY\r2N5aD(\u0014o\u0016]H/\u0010G\u0016O'4:\\\u0015ALupS6n&v!i\u001eSO'p\u0010N~Q\b\u0011n\u001dUj\u0015!w>o'\u0014\u0003\u0015\u0015Vl\u000b+N\b{p\u0001\u0010G?+n\u0002:H.uwu:|8\u0011q !\u0014\u001dxy%4St",
         "\u0017IS\u0015\u0005o\u0001\u0014\rO4o\u0015\t\\\u0019X]BO\u0002N\u000f\n\u0013\u0010]\u0001Ss\u0013\u000fW\u00054",
         "idk\u00173u6ya\u0007Ij%9])\u0018d[(g5/nivh\t(rGDX\f\u0005uU{=\u000445E^X\u0015\u0005iq|y\u0016\u0000DfPxR(stG9\u0014ppbG06,JBDCQ\u0012s6h`6#bNNp0\u0019VSpG\u0002*]rPf05TgkzVvICtDi(3qt|\u000e$d9t\u0001S*>o$z\f'rd\u00151\u000fq46sn\u0006'r\t",
         "I[[\u0011D\u001e\u000bM\u0018\u00038\u0010\u0018[;\u0018\\\u0002\u0018'Y\u000fJDKF\n\u0015R\u000eu",
         "Fj$u\u0017\u0012Tr|pn\u0014\u0001,\u001aM?\u001a\u007f= Q\b\u0010Mc/m\u000f\fcQ\u001fh\"\u000bqnz`\u0013KaK\u001fq\"\u0017Ui>r':BE?6\u000f\rPR~pW\u000eFRwR\u000b4fQ\u000455\r\u0012}'R\u0004\u001cj[7T>(we\u0000f\r#VE!T\u0012*C~=2Q7ga\u0003\r\u0007\u000b\u0012?9f\tL\u0016zFoQ\rJ98`\u001e\u0018\u0016\u0000/5\u000b\u001aU`#\u007fS\u0018-:%<\b@Ve(p\u0003q\u0017cwk_\nHn;`nKN1 <\u0015\u0014C}+\rT\u0012\u001cfwv\u000b\u001fPmF=\bI\u0016? b\u0001\u001fP\u0000",
         "L\u000f~7\u0011\nLTz1l\u0011\u0005\u001eF\u001a=\u001f{\u000f|\u0006\n\u0015IQs:\r\tgcC? \u000eu\\&7\u0011NeyC& \u0012Q[b%%?Fwca\r\bT`\"'U\u000bB`+\u0005\t1bcXb7\b\u0016O{\u0005\u0006\u0019nik\u0003<-sW\\1\u000f&Rw}\u0003\u0010/GLaeS2cS_Z\t\n\u0015]q1U\u0018R\b\u001a8\n\u0018QS 5WHN2",
         "+\u001ce\u001ev\u00059\u0004=\u001b\u000f\u0003lZV\u0017c_\u000e0h*q#}\u0013FY7!\tOF#p(\u000e,b'F\u0017\u0003\u001dM$e\u0004\u0011,i\u000bf'\n\rhWp\u0000q=y%s\u001cp\fBYU='6a9K_}+f'o\u0004:O|\u0019w+\rK<:nYp=w&]=\u000e&8\u0000f\u0005:\u001d`f4\u0019'\u0015?\\}[$\b\u0007\\lW&G|\u0003a\u001b-v",
         "\u001cpG/9\u0013\u0011-\u00170XL\u0013jK04~A-\u0012gc)\u001dyJ-%YEoI0X",
         "~c*\u00033\u0015w`)F^\t>3)`\u0018.|~\u0007z\u0006]k/uW\u0005\u0000yV\u0010v\u001d\bT$\rK=>Ya\u0002\u0007\u0015\u001cLA\"}'\u0016`N\u000e|=&[vr\u0000\u0010 kp\u0016q\u001b,UC't=\f|$6V\u001c\u001eM\"7\u0003n\u0010M[,v\u0013*iE\u0012\u007f4\u0017`zva?2*as;7\u0016- 3P9Q)eL",
         "MBq?\\Y\u0015Tr\"!LCQp\"M~\u001e\u0013(u!\u0017@B)yDN\u0010]qE",
         "\u0005V>C0#\u0013R<ZRy\u0005A$X>KQ\f\u007f\u0004i\u001cVS+\u0006ny\u000f\u00034^R",
         "4u\u001f\u0001*n7kLW\u001bdn`G]rhWnGMv\u000e7iL\t'kn9SQ\u001b",
         "YsI\bxi\u0001!\u0010\u0019\u0013+\u00054>\u001ez/\u000eHL\n|iT-\u0015Zc1hs\r\u0003phR:O\u0000mPX.J_,6\u0007'\u001c\u0019\u0013",
         "\u0018B_i|;\u0013NEe\u0013'FWGsM FMC\u000f)*\u0013V\u001ftv'_].",
         "IK\u0014I9k\u001cF_\u0017\u0003k\u000b\u0003'rsb\u001da\u0017V?~ZP<jI|\\`;J[MEj<d3_L\u0017Uomja\u001fUOHqdU\u0005}oV`w8e`J\u001cKXRY1]f\u0007hxH]\u0016;ksgGj\u0019\u00173E`n \u0017J_u\u0012[\u007fxMC\u0012\fDI`x\u0017!/=`H\u0016YJd0WNe",
         " \u0017oU\u0000> LkS}%i\u0006qI\u001a<\trNJ?\u0018?wMfG}\u001cptQ#1\u001cFty\"//FWz\u0003|)`jq7\u0010>J0i\u0005+*dd\\\u0001>\u0007JnA@:\u0003V6\u0003\u0000z9r1g\u0005\r=Q1w9;/VnU\u0013\n\u0001CV\u00028\u0011x\u0015fC\u0010.4gY8\u0018>yE`SD,>\u0010\u000b]\r#4M1T\u0016:)*",
         "a\u001b{i|J3]lb\u0007]%FHsX}#\u001fMD[b\u001dJrCig\u000f^{w[w\u0002\u007ftRub7dOVDcglp?kX\u0013IlPe[aD.OXdfd*DZX:\u001b~Hik\u0005O)V:@\u0014]k|>\u0007\u0010HQCct$^J|kQ\u001fx[C}A%Gg\u000e;E,\u0018+oh_4R\u0015>a\u0003e\u001csahU##",
         "|'Y\u0014y0|8S\u0010\u001e,z>X\fr\u001e+~\bU\u001erh%[S$;*&Fk",
         "hdVR\u0010A>xMIoJjc\\O\u0003x>.\u0000\u0011_/jtFT\r\u0010|pDMo",
         "\u0001T C\u000e\u0004\u000f\u0013$\u0006q\n\u0005R\u007f\u001b\u001d8R\u0015 BIo\u0002Bm\u0004\u000b\u0003VArDq",
         "\u007fOwr\u001ej=\u001f.%uwj\u0002q|\u0019E7B/*u)x\u0019r#O`:\u001ao\u001b\u0017tk\u0006p!\u001a);\u0019\u0011",
         "\u0002~vFcV\u0010f.C\u001aPE8nDFm\u0010-yq\u007fX\u0003Nf\u000f*_\u001bQ_fgn0tyQZhW[PtXT0QNaZiTe^gvd\u0004fwC[[\u0013_SQjU4JnwWt\bEUZ\\q\u001bSPoGs\u000f{Ns&d\u0003y{[~Q&kYq}[9(V>xS\u0005lu\u0004u\u000eUs\u0014\u0005eR\n,.L'Q\u0017\u0014*Pu\fUqs\u0000jTi"
      };
      m = var6;
      String[] var7 = new String[70];
      var7[1] = "java/lang/Long";
      var7[3] = "java/lang/Float";
      var7[5] = "java/lang/Integer";
      var7[9] = "java/lang/Boolean";
      var7[12] = "java/lang/Void";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Hitmarker";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Marks your screen when you hit entities.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Type";
   }

   public static class VisibilityRule01 implements Predicate {
      private HitmarkerModule m$$4PeJ4f1BTBRd1zDRXqfTdWHwUMKnFsSCl3hf5WFIDcIOw1vxljTxWzoeje3GQa9rITVtAn8QBIgnspfORqhIFrnZXsBITOtca;

      public VisibilityRule01(HitmarkerModule var1) {
         this.m$$4PeJ4f1BTBRd1zDRXqfTdWHwUMKnFsSCl3hf5WFIDcIOw1vxljTxWzoeje3GQa9rITVtAn8QBIgnspfORqhIFrnZXsBITOtca = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$4PeJ4f1BTBRd1zDRXqfTdWHwUMKnFsSCl3hf5WFIDcIOw1vxljTxWzoeje3GQa9rITVtAn8QBIgnspfORqhIFrnZXsBITOtca.m$$YKq4hGyXxhbxXf1X8K61Lu4gMQp9EbkLxHkVJpbCq4aHSb58eSSDoycWB8u2aqpuvbHaJI3PD6vrPEBUCUh2lrpBWD30EsbOx;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private HitmarkerModule m$$rPwmfzzB2IW60yycLwxPbwbKzCa9Hen74zyUDdarUURRtAEn8waYpxrJ2uTKTlRIjufPxK5CQsrO0tKSSm1Ijk8Z3mOu7sw5Y;

      public VisibilityRule02(HitmarkerModule var1) {
         this.m$$rPwmfzzB2IW60yycLwxPbwbKzCa9Hen74zyUDdarUURRtAEn8waYpxrJ2uTKTlRIjufPxK5CQsrO0tKSSm1Ijk8Z3mOu7sw5Y = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$rPwmfzzB2IW60yycLwxPbwbKzCa9Hen74zyUDdarUURRtAEn8waYpxrJ2uTKTlRIjufPxK5CQsrO0tKSSm1Ijk8Z3mOu7sw5Y.m$$YKq4hGyXxhbxXf1X8K61Lu4gMQp9EbkLxHkVJpbCq4aHSb58eSSDoycWB8u2aqpuvbHaJI3PD6vrPEBUCUh2lrpBWD30EsbOx;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private HitmarkerModule m$$dz1h4q7VPh9Mf6glo0KgliD6GE0XfGmNv85Mk8BS8e5Vqk92rPZe02F9ZGWOet3fo2oN9sJPTW9TYDA9oieRCGmJjHypKOId1;

      public VisibilityRule03(HitmarkerModule var1) {
         this.m$$dz1h4q7VPh9Mf6glo0KgliD6GE0XfGmNv85Mk8BS8e5Vqk92rPZe02F9ZGWOet3fo2oN9sJPTW9TYDA9oieRCGmJjHypKOId1 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$dz1h4q7VPh9Mf6glo0KgliD6GE0XfGmNv85Mk8BS8e5Vqk92rPZe02F9ZGWOet3fo2oN9sJPTW9TYDA9oieRCGmJjHypKOId1.m$$YKq4hGyXxhbxXf1X8K61Lu4gMQp9EbkLxHkVJpbCq4aHSb58eSSDoycWB8u2aqpuvbHaJI3PD6vrPEBUCUh2lrpBWD30EsbOx;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private HitmarkerModule m$$MX0zcKSEyytGwaWhBrqqdzHpMsKih1qHOadA6sAENug1Z2nFlN1MuyhUO0ADBG1ejAJ8138bQ3eQ8JS8DXApPRT8e5uvDzCBk;

      public VisibilityRule04(HitmarkerModule var1) {
         this.m$$MX0zcKSEyytGwaWhBrqqdzHpMsKih1qHOadA6sAENug1Z2nFlN1MuyhUO0ADBG1ejAJ8138bQ3eQ8JS8DXApPRT8e5uvDzCBk = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$MX0zcKSEyytGwaWhBrqqdzHpMsKih1qHOadA6sAENug1Z2nFlN1MuyhUO0ADBG1ejAJ8138bQ3eQ8JS8DXApPRT8e5uvDzCBk.m$$YKq4hGyXxhbxXf1X8K61Lu4gMQp9EbkLxHkVJpbCq4aHSb58eSSDoycWB8u2aqpuvbHaJI3PD6vrPEBUCUh2lrpBWD30EsbOx;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private HitmarkerModule m$$AToh7Tko5ZeLXu3O2YIhrcI9fio7EkNZGWBvka6lTLUVVFD5QPQZOe5Bw997Ir13tlakXni6ic7PvneOFrMEaYv7RR5qCLwgq;

      public VisibilityRule05(HitmarkerModule var1) {
         this.m$$AToh7Tko5ZeLXu3O2YIhrcI9fio7EkNZGWBvka6lTLUVVFD5QPQZOe5Bw997Ir13tlakXni6ic7PvneOFrMEaYv7RR5qCLwgq = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$AToh7Tko5ZeLXu3O2YIhrcI9fio7EkNZGWBvka6lTLUVVFD5QPQZOe5Bw997Ir13tlakXni6ic7PvneOFrMEaYv7RR5qCLwgq.m$$FQb4I5CrhjUPOudhOqyh0ZolfjJDTuOVz3HCYExytmBpGcDwgIRkI3ew4um3UOvBFFBZaaI2tHLMJEONdiOQqUUq0gqvHEyjb;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private HitmarkerModule m$$mCE4IoeNTsjDuER7Ka04j76KpyKxrH38PnHBZPtBuveeABwDmqN4a5AJbkGNo0KoyqQUVvnlRoyG9uNHYcRB75TKBHzd8Q0XP;

      public VisibilityRule06(HitmarkerModule var1) {
         this.m$$mCE4IoeNTsjDuER7Ka04j76KpyKxrH38PnHBZPtBuveeABwDmqN4a5AJbkGNo0KoyqQUVvnlRoyG9uNHYcRB75TKBHzd8Q0XP = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$mCE4IoeNTsjDuER7Ka04j76KpyKxrH38PnHBZPtBuveeABwDmqN4a5AJbkGNo0KoyqQUVvnlRoyG9uNHYcRB75TKBHzd8Q0XP.m$$7FMn0s4SYDbBImcS7W1aTaZDzOls1nVbSnjycVOGSd2KIfgKjYNrKybFL7CImQm9KrEepY2mlxe6DGDp8mLXJhD37Xwnnuw6J;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private HitmarkerModule m$$U7CrxcuDUtsUV4m6YAQIJfuwK2c9CTBgULY8l1NEvis86BNVahtaD9btySboBrJr4LwyURBlhLya0Aov8jsNUc66zkMBAG1fQ;

      public VisibilityRule07(HitmarkerModule var1) {
         this.m$$U7CrxcuDUtsUV4m6YAQIJfuwK2c9CTBgULY8l1NEvis86BNVahtaD9btySboBrJr4LwyURBlhLya0Aov8jsNUc66zkMBAG1fQ = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$U7CrxcuDUtsUV4m6YAQIJfuwK2c9CTBgULY8l1NEvis86BNVahtaD9btySboBrJr4LwyURBlhLya0Aov8jsNUc66zkMBAG1fQ.m$$7FMn0s4SYDbBImcS7W1aTaZDzOls1nVbSnjycVOGSd2KIfgKjYNrKybFL7CImQm9KrEepY2mlxe6DGDp8mLXJhD37Xwnnuw6J;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule08 implements Predicate {
      private HitmarkerModule m$$ICs5E7CdylkNScIGc0LU3GZJjWqVTFiG6qKdWIDWYQQP5ATRaFnwnqzgUofVCE2772ndQhISqWGWvKZiINHijVF1D95dVfaId;

      public VisibilityRule08(HitmarkerModule var1) {
         this.m$$ICs5E7CdylkNScIGc0LU3GZJjWqVTFiG6qKdWIDWYQQP5ATRaFnwnqzgUofVCE2772ndQhISqWGWvKZiINHijVF1D95dVfaId = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$ICs5E7CdylkNScIGc0LU3GZJjWqVTFiG6qKdWIDWYQQP5ATRaFnwnqzgUofVCE2772ndQhISqWGWvKZiINHijVF1D95dVfaId.m$$7FMn0s4SYDbBImcS7W1aTaZDzOls1nVbSnjycVOGSd2KIfgKjYNrKybFL7CImQm9KrEepY2mlxe6DGDp8mLXJhD37Xwnnuw6J;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule09 implements Predicate {
      private HitmarkerModule m$$e0c69mdSR3fhHC9IoJ8LpKenmI2idmtroFcqXxphqBX3ntNLFCxKNvD9qvrOetNK09cGhpbF7EYVWiq0EHnbuAHNrpXeFWb18;

      public VisibilityRule09(HitmarkerModule var1) {
         this.m$$e0c69mdSR3fhHC9IoJ8LpKenmI2idmtroFcqXxphqBX3ntNLFCxKNvD9qvrOetNK09cGhpbF7EYVWiq0EHnbuAHNrpXeFWb18 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$e0c69mdSR3fhHC9IoJ8LpKenmI2idmtroFcqXxphqBX3ntNLFCxKNvD9qvrOetNK09cGhpbF7EYVWiq0EHnbuAHNrpXeFWb18.m$$7FMn0s4SYDbBImcS7W1aTaZDzOls1nVbSnjycVOGSd2KIfgKjYNrKybFL7CImQm9KrEepY2mlxe6DGDp8mLXJhD37Xwnnuw6J;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
