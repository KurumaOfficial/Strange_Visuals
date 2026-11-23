package me.mioclient;

import java.util.stream.IntStream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.crash.CrashException;

public class InventorySorterModule extends Module {
   private static MultiTaskModule m$$yIEix1f7i9MF1EzqlW4TGfqlQBdzDfYWgsrVSg8XTTemWSZ3HMip0boWhSBpFj3FRq9GyI1hnqKJmbR0lcHAshg7dERDEnpjq;
   private static AutoArmorModule m$$rWEQdWLFO2LjqSeCuB4Iid7ss2rGZ1JyRPTVNZucpbj7jK1DMrbU6OYFXkw7J6z5q2Jx0VTozV8AFfpZbcN4meuCWMxqlqwRl;
   private static MainhandModule m$$6jQN3wPfDdvzPyFZWTtefm7GZZbQHa0Q81LUdyy6yPNlWtXzDksQ5I8XaZcxgIcGem05M1aq6q7JzHIyewnCzYv5XFXG5x8Vy;
   private MioType0042 m$$GUUW1w8fGXtxWWNnVFxx1rx5ZM5qsbpVp94cwmxwLchH2HzmzKRPDh6W97873kHJbM2arcRyh3N4jwlOC7afvySItAyGpGGT0;
   private MioType0042 m$$ietNZgbhU98GVogBel0KEJiEY8nx5qDDqXyDOgXknWsIzU3vDwoGMTpTL9IVZ3w7TLgRYyfPyrvtU3et7YLhEiUjPOtMF6ubB;
   private MioType0042 m$$bQbmaKV303AkpA5a97aROgPGhLy8fGy1nZEJ93ksQPfsfrkyHEpTvUDwK4bqFCYhgJpA211ZG8iN2LjHjZJKMWJe4h2z9Ov0J;
   private MioType0042 m$$8hBLlBf4y4oeRekeb5Lu65d59CSevs9iACvXfezNSRiun4jL9Tmr4o8g8BHz48W7QR8bOcnThylxUVA15KTzSZhNdt0LwA8I1;
   private MioType0042 m$$1XJo7y2vI7u5zgV9UTNG7fOUgAxfNHrs8oYzdGRilcRCVRm0920SHwoU0sfLuXTIFDfpYxJUph2vTsG1z2znrk0jnyOiTFucF;
   private MioType0042 m$$BpsZGmg9iAoMU5yB8LTEqmDvrsUjHD6IvoYjDNiyy457ljIjOsHs2lItF5qVNOeuEyFxVjyz7IlAAmrAQ375zRPb52qn1zv6n;
   private final MioType0557 m$$Z2icb3AkKfdNvuZZ2cMx1BJWpuTMgD1CjYqkZH04IyO1Dgfweh71YfoSajNmYCxy1td7PUkt6YBnc2NlmDFfMAtUkprYk9H64;
   private static int protectionSeed = -975790948;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public InventorySorterModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      InventorySorterModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$Z2icb3AkKfdNvuZZ2cMx1BJWpuTMgD1CjYqkZH04IyO1Dgfweh71YfoSajNmYCxy1td7PUkt6YBnc2NlmDFfMAtUkprYk9H64 = new MioType0557();
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      int var12 = -1189388235;
      InventorySorterModule var11 = this;
      if (!var11.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(var12)) {
         MainhandModule var10000 = (MainhandModule)NativeBridge.module(MainhandModule.class);
         int var14 = -1948493718;
         MainhandModule var13 = var10000;
         int var2 = var13.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD(var14);
         MioType0042 var15 = this.m$$ietNZgbhU98GVogBel0KEJiEY8nx5qDDqXyDOgXknWsIzU3vDwoGMTpTL9IVZ3w7TLgRYyfPyrvtU3et7YLhEiUjPOtMF6ubB;
         MioEnum1404 var3 = (MioEnum1404)var15.getValue();
         MioType0042 var16 = this.m$$GUUW1w8fGXtxWWNnVFxx1rx5ZM5qsbpVp94cwmxwLchH2HzmzKRPDh6W97873kHJbM2arcRyh3N4jwlOC7afvySItAyGpGGT0;
         MioEnum0952 var4 = (MioEnum0952)var16.getValue();
         MioEnum1404 var17 = var3;
         MioContract0775 var55 = var17.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV();
         MioEnum0952 var19 = var4;
         MioContract0775 var18 = var55;
         Integer[] var5 = var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19);
         MioEnum1404 var22 = var3;
         MioEnum0952 var21 = var4;
         InventorySorterModule var20 = this;
         IntStream var23 = var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var22);
         int[] var6 = var23.toArray();
         int var7 = 0;
         int var8 = 0;

         while (true) {
            int var10001 = var5.length;
            int var25 = var6.length;
            int var24 = var10001;
            if (var8 >= Math.min(var24, var25)) {
               break;
            }

            label53: {
               MainhandModule var26 = (MainhandModule)NativeBridge.module(MainhandModule.class);
               if (var26.isToggled()) {
                  Integer var27 = var5[var8];
                  if (var2 == var27 || var2 == var6[var8]) {
                     break label53;
                  }
               }

               Integer var28 = var5[var8];
               var10001 = var28;
               int var31 = 93452912;
               int var30 = var10001;
               InventorySorterModule var29 = this;
               ItemStack var9 = var29.m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(var30, var31);
               var10001 = var6[var8];
               int var34 = 93452912;
               int var33 = var10001;
               InventorySorterModule var32 = this;
               ItemStack var10 = var32.m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(var33, var34);
               Integer var35 = var5[var8];
               if (var35 != var6[var8]) {
                  ItemStack var37 = var10;
                  ItemStack var36 = var9;
                  if (!ItemStack.areItemsEqual(var36, var37)) {
                     var10001 = var6[var8];
                     int var39 = -1867425045;
                     int var38 = var10001;
                     var10001 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var38, var39);
                     Integer var40 = var5[var8];
                     int var10002 = var40;
                     int var42 = -1867425045;
                     int var41 = var10002;
                     var10002 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var41, var42);
                     int var46 = 2127087895;
                     int var45 = var10002;
                     int var44 = var10001;
                     InventorySorterModule var43 = this;
                     var43.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var44, var45, var46);
                     var7++;
                  }
               }

               MioType0042 var47 = this.m$$8hBLlBf4y4oeRekeb5Lu65d59CSevs9iACvXfezNSRiun4jL9Tmr4o8g8BHz48W7QR8bOcnThylxUVA15KTzSZhNdt0LwA8I1;
               Integer var48 = (Integer)var47.getValue();
               if (var7 >= var48) {
                  break;
               }

               MioEnum1404 var49 = var3;
               MioContract0775 var56 = var49.m$$Apfm3bMPoC8k9PTIFPQsqmMTaDksMOU5H8RYeLOb1U8AhWxXhEFE6XstfJ11ulApNZtNBw7h6KzGSMf6QS29H7ZgMY2fwJHAV();
               MioEnum0952 var51 = var4;
               MioContract0775 var50 = var56;
               var5 = var50.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var51);
            }

            var8++;
         }

         if (var7 == 0) {
            MioType0042 var52 = this.m$$BpsZGmg9iAoMU5yB8LTEqmDvrsUjHD6IvoYjDNiyy457ljIjOsHs2lItF5qVNOeuEyFxVjyz7IlAAmrAQ375zRPb52qn1zv6n;
            Boolean var53 = (Boolean)var52.getValue();
            if (var53) {
               InventorySorterModule var54 = this;
               var54.disable();
            }
         }
      }
   }

   private boolean m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(int var1) {
      int var2 = ((1206784721 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      ItemStack var3 = MioType1253.m$$FLpZpz8JLn18QzyHAQRxTCmrNbnlhjroHusRtLNxUkWdgmV9DRKFSZZ3lGzIvt75iXmOtEfaRvAwHO0C78VHVFjrTUhBVSSdP(var2);
      if (!var3.isEmpty()) {
         return true;
      }

      MultiTaskModule var10000 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
      InventorySorterModule var5 = this;
      MultiTaskModule var4 = var10000;
      if (var4.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var5)) {
         return true;
      }

      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler
         != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler) {
         return true;
      }

      MioType0042 var6 = this.m$$ietNZgbhU98GVogBel0KEJiEY8nx5qDDqXyDOgXknWsIzU3vDwoGMTpTL9IVZ3w7TLgRYyfPyrvtU3et7YLhEiUjPOtMF6ubB;
      if (var6.getValue() == MioEnum1404.KIT) {
         int var8 = (((1099297819 ^ var1 + 12) + 20 >>> 20 | (1099297819 ^ var1 + 12) + 20 << 12) ^ protectionSeed) - 12;
         MioType0327 var7 = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         if (var7.m$$VqkLMYxPANuqXlFEl9puS7SI2xd73fkxWdYVzd7SXuJonGle8e6wAc8RRnNsba0ajkXyS0lIDzjrQxy7rojSlRdyj30d0XUuo(var8) == null) {
            return true;
         }
      }

      MioType0042 var9 = this.m$$1XJo7y2vI7u5zgV9UTNG7fOUgAxfNHrs8oYzdGRilcRCVRm0920SHwoU0sfLuXTIFDfpYxJUph2vTsG1z2znrk0jnyOiTFucF;
      Boolean var10 = (Boolean)var9.getValue();
      if (!var10
         && !(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof HandledScreen)) {
         return true;
      }

      MioType0557 var17 = this.m$$Z2icb3AkKfdNvuZZ2cMx1BJWpuTMgD1CjYqkZH04IyO1Dgfweh71YfoSajNmYCxy1td7PUkt6YBnc2NlmDFfMAtUkprYk9H64;
      MioType0042 var11 = this.m$$bQbmaKV303AkpA5a97aROgPGhLy8fGy1nZEJ93ksQPfsfrkyHEpTvUDwK4bqFCYhgJpA211ZG8iN2LjHjZJKMWJe4h2z9Ov0J;
      Integer var12 = (Integer)var11.getValue();
      long var10001 = var12.intValue();
      int var16 = (
            (((-1072443550 ^ protectionSeed + var1) >>> 7 | (-1072443550 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1072443550 ^ protectionSeed + var1) >>> 7 | (-1072443550 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      long var14 = var10001;
      MioType0557 var13 = var17;
      return !var13.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var14, var16);
   }

   private void m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(int var1, int var2, int var3) {
      MioType0948 var10000 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
      int var4 = (-1282347844 ^ var3 << 3) + 12965532 ^ var3;
      int var7 = Integer.reverse(var4) - protectionSeed;
      byte var6 = 1;
      MioType0948 var5 = var10000;
      if (!var5.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var6, var7)) {
         MioType0557 var25 = this.m$$Z2icb3AkKfdNvuZZ2cMx1BJWpuTMgD1CjYqkZH04IyO1Dgfweh71YfoSajNmYCxy1td7PUkt6YBnc2NlmDFfMAtUkprYk9H64;
         int var8 = ((1315444698 + (protectionSeed - var3) >>> 6 | 1315444698 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3;
         int var10 = Integer.reverseBytes(var8) ^ protectionSeed;
         MioType0557 var9 = var25;
         var9.reset(var10);
         if (var1
            >= ((-1155639670 - (((protectionSeed ^ var3) & 0xFF) << 2) ^ var3) - (((protectionSeed ^ var3) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var3) & 0xFF)) {
            int var11 = ((-1213151145 + (protectionSeed - var3) >>> 6 | -1213151145 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3;
            if (var2 >= (Integer.reverseBytes(var11) ^ protectionSeed)) {
               int var13 = var2
                  - (((-1954695240 + (protectionSeed ^ var3) ^ 20) >>> 10 | (-1954695240 + (protectionSeed ^ var3) ^ 20) << 22) - (var3 << 18) ^ 829794087);
               int var12 = var1;
               MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12, var13);
               return;
            }
         }

         if (var1 >= ((-29508782 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3))) {
            int var15 = var1 - ((713726253 ^ var3 >>> 4) - -391803508 ^ protectionSeed & var3);
            int var14 = var2;
            MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14, var15);
         } else if (var2 >= ((-29508782 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3))) {
            int var17 = var2 - (-1102163930 - (975790947 | var3) ^ var3 >>> 1);
            int var16 = var1;
            MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var16, var17);
         } else {
            int var10001 = (1192088455 - (protectionSeed & ~var3) ^ ~var3) - (protectionSeed & var3);
            int var20 = ((-1862639739 + (protectionSeed ^ var3) ^ 33) >>> 10 | (-1862639739 + (protectionSeed ^ var3) ^ 33) << 22) - (var3 << 18) ^ 101293;
            int var19 = var10001;
            MioType0948 var18 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
            if (!var18.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var19, var20)) {
               int var21 = ((982980543 + (protectionSeed - var3) >>> 6 | 982980543 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3;
               int var24 = Integer.reverseBytes(var21) ^ protectionSeed;
               int var23 = var2;
               int var22 = var1;
               MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var22, var23, var24);
            }
         }
      }
   }

   private IntStream m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0952 var1, MioEnum1404 var2) {
      if (var1 == MioEnum0952.BOTH && var2 != MioEnum1404.KIT) {
         MioEnum0952 var3 = var1;
         int var23 = var3.m$$nKQdEsoEo5JOKmmJW1OREGGK7IBX6SeasJu8KINBx2xaXTLGBBYI94EDwwOJNw47y2vBl7gW82AYAFWIJsE2fbA9RLZCkTdzM();
         MioEnum0952 var4 = var1;
         int var6 = var4.m$$bDsZ1L2IOIXQf17uUwc9CyQgSG6OXcDQN79wkLwIVuyCPFWb2Hs7mZiriw8PdcWb8gydtR2jpuU9K1CKrzxLKYqeRvujKdjrt();
         int var5 = var23;
         IntStream var24 = IntStream.range(var5, var6);
         long var8 = 9L;
         IntStream var7 = var24;
         IntStream var25 = var7.skip(var8);
         MioEnum0952 var10 = var1;
         int var10001 = var10.m$$nKQdEsoEo5JOKmmJW1OREGGK7IBX6SeasJu8KINBx2xaXTLGBBYI94EDwwOJNw47y2vBl7gW82AYAFWIJsE2fbA9RLZCkTdzM();
         MioEnum0952 var11 = var1;
         int var13 = var11.m$$bDsZ1L2IOIXQf17uUwc9CyQgSG6OXcDQN79wkLwIVuyCPFWb2Hs7mZiriw8PdcWb8gydtR2jpuU9K1CKrzxLKYqeRvujKdjrt();
         int var12 = var10001;
         IntStream var26 = IntStream.range(var12, var13);
         long var15 = 9L;
         IntStream var14 = var26;
         IntStream var18 = var14.limit(var15);
         IntStream var17 = var25;
         return IntStream.concat(var17, var18);
      } else {
         MioEnum0952 var19 = var1;
         int var10000 = var19.m$$nKQdEsoEo5JOKmmJW1OREGGK7IBX6SeasJu8KINBx2xaXTLGBBYI94EDwwOJNw47y2vBl7gW82AYAFWIJsE2fbA9RLZCkTdzM();
         MioEnum0952 var20 = var1;
         int var22 = var20.m$$bDsZ1L2IOIXQf17uUwc9CyQgSG6OXcDQN79wkLwIVuyCPFWb2Hs7mZiriw8PdcWb8gydtR2jpuU9K1CKrzxLKYqeRvujKdjrt();
         int var21 = var10000;
         return IntStream.range(var21, var22);
      }
   }

   private ItemStack m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(int var1, int var2) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var10000 = ((PlayerEntity)var3).getInventory();
      int var5 = var1;
      PlayerInventory var4 = var10000;
      return var4.getStack(var5);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\"*\u000f\u00b3\u00ae\u00ac\u00a1\u00c5\u0015/\u0018\u0005w\u00ea\u008a\u0087\u001a\u00d3\u00b3\u0081#zV\u0089\u001c\u008cO\u0019\u00121",
         "\u00bb\u00f8a\u00d9\u00fa\u0086\u0093X\u0089d\b\u00c7\u00f7\u00a1v"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -8592573067703510118L,
         1507540491375027711L,
         6886913229975789508L,
         -112291346412013807L,
         -6017629624778726728L,
         2979495462645245585L,
         4761270978017236084L,
         -8499202458910614154L,
         8770367182140603359L,
         -662728714896981917L,
         -2469151707895458061L,
         -2125404424710130035L,
         -5497806070374209043L,
         4601338670431074780L,
         2526182474411470942L,
         6199009181391987673L,
         1186035365688815258L,
         6768594647409894000L,
         -872880406583946544L,
         -8566157612013420420L,
         3654835510059155680L,
         8885569204952940415L,
         9110342447877202707L,
         1856639647136614269L,
         5008318731210371608L,
         -640168729822637195L,
         -6473510441354432614L,
         -6427325278809732806L,
         136789359401295056L,
         -7950808085893323460L,
         8904046946528763538L,
         -3811417768737752132L,
         -3579141193370935072L,
         -3455533914017901787L,
         8657165976324463867L,
         4530642298068657472L,
         -180335117390726328L,
         7176646421736282503L,
         6289725365119719004L,
         2425189622403598986L,
         -7977800180213005935L,
         -3028464414362654187L,
         6570771203340702681L,
         -8556053866502987126L,
         -4056811781071492728L,
         2457923286152862398L,
         -3428698900237655089L,
         -6622966263706583885L,
         6248049813715027592L,
         2525357883812149417L,
         5526886880840780468L,
         -7830300751955151294L,
         1126654817437368528L,
         3045790569936593009L,
         -2372159621217715307L,
         4396113261185159200L,
         3574653922413188949L,
         -5540713929264038452L,
         7577926294001767561L,
         1483778522868653406L,
         3353036490098021023L,
         -7888672934522023386L,
         -4387633736457981911L,
         3077092845801773235L,
         2112915642721593965L,
         -5424809306511249100L,
         1674445305218891845L,
         9215501808673189068L,
         -3463593379594969037L,
         4679858453868237306L,
         -2721808826896261778L
      };
      g = var2;
      Integer[] var3 = new Integer[71];
      h = var3;
      long[] var4 = new long[]{
         3582021310731043684L,
         1995681484488390538L,
         8200833862946303497L,
         -8798548364361588515L,
         3960779978347869858L,
         569287579509415510L,
         1123508042373459277L,
         3859517455996306262L,
         8694838657183174897L
      };
      i = var4;
      Long[] var5 = new Long[9];
      j = var5;
      Object[] var6 = new Object[]{
         "yB\u0017\u007f!dwKPw&\u007f:J\u001d6!A'L\\[\u0002[Rjje\u0019R'Iq|,nAI_y:I$K@\\ys\u007fvzh\u000e9'D}}:<CqXh*np_lv\u00189r\u0017sQ\u0006Mn\u0011{{=]qu\u007fX29QjhGy;YBja{JEQKz\u001c<|\u0017Kg\u0010",
         int.class,
         void.class,
         "j\u001bsK$*d\u00124C#1)\u0013y\u0002\u0015\u0006j1\u0016\u007f\u001d\u0000l:)t}\u000epJkc=4n\u0007\u0010\u0016\u001dsi,:n\u0000\u00013\u000b0\u001fu?h<\u0005S*\u0004E\u0006\u0014\u0017\u007f(^(\u000fN\u001c02\u00185l\u000e\u0004f40\u0010\u0002tp0>\u0017=\u0001K-3\u0011yq5Fna,}W(ia5\u0010E86o\u0003",
         boolean.class,
         "U*~(()^%ogO+K.o,t",
         "\u001fJO+,\u0011\u0011C\b#+\n\\BEb\u000f&?h3\u0002\u00113\u0013f\u0005\u0011q\t\u0004{\u0014\u001c\u001f\rF~\u0004\u0011}/&H+1\u000e\u000b\u0010_\u0016w\u001d\b\u0011\\\u0016\u001fw=\u001a\u001d'\u00003?\u0014W&\u00076\u00183XWp\u0007<+f\u00154vF\u0006e8/$79z4\u0002\u000716v (\u0010\u00148K\u0016\u0013s=6\u001dS6\u000b",
         "8\u0006#\u007f\u0005#6\u000fdw\u00028{\u000e)64\u00063\u00065h\r?\u0005\u0011H'^\u001b\u0010-[b<\t`3t#5!\"(ne\u0005\u0007\u001a\f:%==a\u00075z\u001b\u0005:PFcY\n\u0011\"8|\u0014 e1gD&<-$Lh%z<S=K)z\u000f3uJ\u0016\u0016!Qg!\u001d\u001c\u001a(YY/\u001b\u001e\u001a]V\n",
         "Sh\u0003O_)M`\u0019\u0000\u0002(Kl\u0014C_\u0015W}&Z\u00039Xd",
         long.class,
         "oW@!-qa^\u0007)*j,_Jh\u0001]uw\u000b \u000f(M_+\u007f(YmV?*\n&4u\n'=Op\u0005\u00198qp`A\u0006\u001a\r[LT\b\u000b\u0006Q@\u0005\u001b&\u0006QZv\t&%MqS:\u000b\u0005IGE\u0007t\tWSP\u0005\r\u000e)0U\u0006\u001arGvb$ #x6gY\u0001\b{V\u000b+\u0001\u0005",
         ",\u0018`\u000f$8,\u0018wS(76SwM(\"1\"%\u0016ph",
         "4(gzz4?'v5\u001671%tz:",
         "kxqgX`eq6o_{(p{.sbVp/^\u0007MO(\u0010Gug6G\nNpZjZ1NryQs2BeGjE3~TY@\\lDWmAD\u0018D@WpY\u000e[uV\u007fg\u0015Fba^Yn=\t>\\N1K@V?K:\u007fXXLv;2_bV(1otgc[7m{",
         "4P@\t_\u0003:Y\u0007\u0001X\u0018wXJ@S*3C\t\u0016]?3E:R\u0005\u000e.D9\u001c\u0000+\u0013BY,\u0003\u001a#@\u0019\rs\u0005\u000fQ\u0014=d'\u000eD\u0007%_\u001c!e\u0016\u001e{*=d&<Z\u000b`d\u0001#n\u001f\u0015s+\u001cz\u0007+T\"\u001d\u007f62z\t,d\u001d\fRV0d!na\fPs\u0002j~\r-\u0003",
         "<R\u001b`2\u001c2[\\h5\u0007\u007fZ\u0011)k$\u001fmAWh\u0012\u0014]\fzhJc\u0005]f\u0017\t;GaC\r\u001cbr}J\u0013\u0003#PFC(\u001a(zyn2>\u000bG^x\u0001\u001di_\u0005~o\u001b\u0015[\u0007\\:&%cs9\u001a\u0018\u001eTQ}\u001dA\u000bdmH\u0003#\u0018o\fK\u00128\u001e\u000f\u0003j*\u000b<XRD?",
         "\u0004LYD1\u0012\u000fCH\u000bP\u001c\u0004HLQ",
         "O(7hX}A!p`_f\f =!aQP;SQTQjxzk\\!l\u001er4p@u>ZvxsW;_oGKi\u001drLX}X>soxFp\bwuAaJ\u001d)U]AX\u001dALGXF\u0005@\\~f[\u0005.Fv_T!|FgK\u0011~pN~{e\u001b.2aau\u0003Vn\u0007",
         "G\u0017t$\u007f<I\u001e3,x'\u0004\u001f~mW\u0003\u0019C\u0018\u000f~1xJ\u0014\f&0D%#!x`_K.\u0005A0f\u001e8\u001br?\u001f\u001a\u0011\u007fl\u001dD\u001e>1\"\u0007i\u001d8;#ea\u001d\"-x8b?\u0014\u001bx&\u0012G+.\\fI9m\u0019#c[!m\u0003U#\u001235\bD r\u00067\nsg\u001d\u001eb\u001fN",
         "\u001aK\u00163\u0012\u001e\u0014BQ;\u0015\u0005YC\u001czB\u0006$Y\\'/\u0017$h\u000f/806Zl\f-\u0000@\u001du;#\u00163d\u00019J\u00172O\u00007\u001f\u00071|k41\u0013\u0006\u001elj4\u001eNyH\f.\u0016\ryL\u00194E5W\n9\u001e>\u0002wb\u0019\tC\u0003\u001dt'\u001f\u0015\u0011\u001dPo97\u0000zZ&#)0[Z\u0016\u001e",
         ")jGMFr'c\u0000EAijbM\u0004Al\b}-\u0015e[0eYtG+\u0014?ZV\u001eI3}\rHYq7^+Dem\tD\"eAy5|\u001cd\u007f[4V\fBEl*Y\u001fQB.,h'D`V5H\u001a\u0013hy-w\u0006\u0015]Rr<#dCJ/x>\u0015Ix\tw\bgli\u001d9\u0005p\u0017",
         "+2\"\"f\t%;e*a\u0012h:(k]$5\u000fz\nl\u0010\r1_\u0001d\u001f>\u0018~|<S/'k\rI<\u001e\rC%D\u0013\u0012\u0004v>{5\u0014#OxYW/<E\u0007j\fq\u001e?\r952-z\u0015[P,4=>~S)ny\nI?)nz\fy\u0000\u000bf=\u001ag\u00055e4\u001fZ\n*9k;B",
         "8$",
         "\u0000S,Ta\u001f\u000eZk\\f\u0004C[&\u001df\u001f\u001dOvqn\u0006(\u0005Mi?=\u001anLJ1)\u0005za@xE9gmr^(=ZC}m\"_Rw\u000e1\u001d4rtIL\u00008]4\tg1\n}q^F\u0004<bjzX\"\u0018qan<1\u001fEm\bIA%BhKc\u0017\tzlwj\u0014\tlwV^",
         "z\u001b\u0002\u001b\u001fo\u000f;\t\u0014\u000e h9\u001c\u001f\u000ekSl",
         "Dh=m>OOg,\"]BZa",
         "\u0015Z0\u0019cq\u0015Z'Eo~\u000f\u0011'[ok\b`u\u00018)",
         "1\u0014;)\u000eM1\u0014,u\u0002B+_,k\u0002W,.x3U",
         "X((\u0012x\u0011\u001ct|\u0003\u0007O\u00056\u001c\u0018cS\u000eJ{@{\u0014\u0013u;\u001d{Sc",
         "\u001fy~\u0015iY\u0000{!j~\u001f^o\u0005\u0011 n/g\u000b#ix\r{'Z^R\rZ\u0015\u0010PL,z!\u000e|\u0002?D\u001c\u0010^TL7z+~n\u0015d\u0002Q@k/{!UJW\u000ff7%c\u000eBB\u007f\u0015RO\t|\u0005!T\u000f)~:$c]\u0018c'$Yw1J\u0019\bU\u0002\u000e^u\tib(6ES*OHvz\u0013wO\u000f\u0006|[g\t\u00029<\u0006gNr?t\u0016!CM\u007f)\u0016f3H?{\u0005rK\u0003\u007f$Q\u001b",
         "\u001ah\u0013\u0015U\u000f\u0005jLjBI[Yl\u0012u\u001d\u0005'j.A\\GNZ\u001bg,.MX6l\u0000\rQB\fC\u0005\u0015mO*Z\u001e-kl,W8\u0014HD\u0005B;F[r)i>%E\u0013\u000eh\u00176iTU\u001a\u0004'ro\u0016j\u000b\u001eMV#X%0/cU\u0017;7If\b]9*wb4|>\u001bO(S\u0016\u0019Mg\u0017\u0013K\u0019\n\u0017\u0018R\u001c\u0004KfU\u0007F\tw",
         ";_Gs[31\f@}2j&\u0019}nQKOdSO{IwLss|Bn\u0004[ji0Qt\u0019g^01[@gmc[kQ{\rTZHapT@nX\u0013z\fpC^\u0013MhiLNI~\nfhVsfi7ntoePuSER(HhhnGM^~h\u000e\u001b{\n_WHD\u0017\u000b>v\u000fS(KcvH#&Ka5E@tUc{5",
         "n\u0000a\b\u0010bl\u001bdU|3~$iX\u00136h\u0014\u000e\fFme\u0003t\n\u0003bax",
         "oY`\u0003it>Pm\u0004Tp~\u001fu./Gkw%#\u0013T\u0002jq[kh\u000fLtS\u001fd\u000b\\D-jR\u0002XS;\u0012*cL|&+T\fNn)\f[\rY%\"/*7a~\u00185jbks\t\u000b\u007fb\\n\u000e(OhQg\u001f\t$\u0011\nT!.g\"w\\3-x\bMb\u0000\u0017y0Icbm$.\to]-y.N\u001f",
         "8\u000bjI+k{\f~ERHCIWi3qhR;bo#yqY|mC^VbC7\":qaJ#\"^q<X\u001bAvoV\u0005-CN|oS/~E\u000fl\u0004\u001cwIVIB\u001e`^^[d\naXa7r\u0016\u007fG\u000edB t;rae\u0002\\i\bWc\u0012qMvv\u0001\u0012jg}F8lp\u007f\u000ecG;!=C\u0006\u0001cf=A9A>fz1",
         "['d\u00164g\u000757\u001fZe\u0001<d\u000f&\u000e['d\u00164g\u000757\u001fZ3\u001b1\u007f\b3o\tbvfgs\r*a\u000f;a^#\u000f",
         ".\b\u0013*\u001bkjTG;d.x\u0014\u00143\u001f9\u0015SH5^$*\u0013\u00155\u0019T,[\u0005s\u0014kl\u0006\u00054d",
         "+{\t7\u0007Me`\\ihNzf\r.h\r&aZ\"WM{a\u001dRR\r)r\t*\u0019Mv&`",
         "?1Ao\u0005\nrd\u001bb9\u001ebu\u001aiU,08D69@56\u001auCFp9\u001e\u000e",
         "Zfk|C\u0004\u0006t8u-\u0011\u0000RzvD\u001cguc}K\u0015\u001br~j\u0015m",
         "38q\u0003-\u0015?.#\u001aC\u0012qe\n\u0015<F\u000f\u0003\u000f?\n\u000b\u0005\f\u0014F=36\u0011\u0004F\u001d0%+2A\b:%\u0014\u00041z\u0014\u0017y,\"\u0004\u000e>$u@\u0002\u0011 1\u001f\u001a&\u000e\u001ds1\u0003}\u0019;\u0016?\u0016\u0005=\u0001\u0011\u0010\u001c}> )\u000f\u000f\u001d\b!\b\u007f\u001e\u0003\f&0\r\u0016\u007f8\u0006\u0000\u001d8y8;-\u0003\u007fzF!s?@:\u001b!4OFr\u000bg9p\u0006/\u000b I",
         "RmT\u0013?H\u0003dY\u0014\u0002LC+M1[E\"|L?e\u0014-@h\u0017gk0>l(Of D\u00143HyQ\\F\u001byk\u00127h3Dc\u001f=[\u001bRu+Ha8Sh^;f>}V(Em\r>\u0016\u001e=U8f\u0016\u0000X\u001bHKx&It3@R\"=E\u0018K\u00185Cy9au\u0003unr;\u0018\u0013=[M{E\u0013z+",
         "\u001f(\n*Gd\t~\u0005;&e_i\t?@mN~e\u0017\u001ad\u001f\u001ct0{@:\u0014w5bL\u0012\u001f\u007f\u0016H9\u001au\u0004cFo7zzbv@2\"i;WF!\u007fx\u000b]Z\u00195n3Wa<\u0006\u000f=x_H&p\u0010lY6\u0017Pbyr3\u000bE\u0002\u001ed8%\u000f\u001aOyC\u001aJ\u0014LK\u000e\bJZ\u001f1\u000f\u007fEe_l\u000f85c\u0017|I5\n#J|\u000eE\u0005b\u001daO4H7Gls",
         "!jY\u00103\":vF\u0011Kx-fV\u0006'J{#\u000b]{\u001d!{_X,bx!W\u0005K",
         "\u0010NMG\u0007I^U\u0018\u0019hU\u0000\u0004Mb\u0013\u000bquEl!BgWY@XuMWxr\u0012{SvXF\fW\u001def{\u0012uK\u0016\u0015\u001d)UqOFeSktuYFWaHUDP'H\u0011\u0018`\u0018\u0017yPS^b#\u007f\u0010s\\]&HBBA@&rhkh~\n~\u001dT|\u0012\u000bB}r\u0014\"VZT\u0017A]\u0001\u000b\u0016Z$\u001bYL\u0016X\u001b[\u0004LQ(\u001f\u0018WPWR\u0019]XT,",
         "9\u0003G:\"4?_R9\u001cj=\u001b~/xx=gJ/ftn\u0017_}z|P",
         "r1\u007fU\u001a\t|w'\u0007j\u001c5'+l$%ug\r\r\u0005&Pk\r\u0007Z;\\R\u0019j(0~n$N\u000e\bvBt\u007f\u0015!!{\u001ai\r:~QxGS\u0003c5\u000e\\0\u0006Z`?K\fC}T:HS\u001bKZ|WS\bSs\u000f}(Byp\u000bM*2Ds\tj5:)0\u001c\r\u0001\u0004#F\r6\u0001\u0001v4(\u0006\u0003\u001asiD\rPFyp>\u000b\u0015I}\u000b",
         "x:*Sk=<f~B\u0014x.&-Joo\t)<]o\u0002zi<\nd=:4<M\u0014;r$z@+{/$=0",
         "T^\u001c+T\u0012LQ\\,+\u0014UF&*\u001a\r\u000eP\u0019jG\rI \u001f\"WKD\u001f_\u007fW\f4\u0019\u0017o\u0011\u0001\u000bYJoVq",
         "n>(|3_>l.lOCx\">Y\bt\u0010Q\u0013j4ij1yv%\u0019/S\u0002vs\u007f44:g\u000fo\r0)u\u0005E+o9H\u000eO:W\u001cO\u0014y,5\u0004Q,o\rj\u0002$\rw\u0019e\u0004z\fy\fn\fR\u000bVkn\u001d~\u0013o(b\r$\u001f\u001c\u0006W:k\fm>e\r$2\u001b\u0006_\u001d\u0015v\u0017(43*6J(sC,~Zn~|l#Z)\u000ex/pF/t~j\u007fBT",
         "t\u000fCFj;bYLW\u000b:4N vZ4J_\u001ajm>x\u0001\u0015Vj\"V3%SG%D\f@[veT)%JG9`\u000b\u0004IB\u0014w'\u0005\rj#e0DK2 s0Min\u001aS3>\u000eP#'\u001f\u001dia2_9\ro[\u0006B\u0007:]h\rc'\u001bow\u0004v\u001c\u0007\t4\u0019R\u00039665g\u0003AWg<j\u0004|[1'}\u000b@Wv;(bAK`/v\u000b\u001dY3&\u0018",
         "eY_-qc3_Ny\u000ec2^W.go\u000bPW>c\tn\u0003\f#ushF\u0003'\u000e",
         "\u007fC\u00177 +i\u0015\u0018&A*?\u0002c\u000e\u001b-}VD\u0018 #mjR\u001a\u0004\u0000tkT./\"-Abxp,\u007fCZ\u0018*6*^\u00167+&h\u0015E7\u001e-P|E\u00190\u000b(u\u0012?\r\r}@Px\u0011\rU\u0016h\f\u0010vWiG\u001a\u0000\b)bQ\u0015=/*HL%\u001c\btE\u0014\u0001\b#uM\u0015Gx~o\u0014Xx8#oS(~p3)^\u0017>-3n.\u0011v=uc\u0011Q+=2\u0013\u0014\u0011y.&k_Q&zO",
         "VhQ(\u0012dZ/M}{=\u0017~`5\u0015=\u00008l\u0015\u001c\u0013\u000b1\u0018\u0015'\u0019u\np6\u0002=~\u000e@\u0001\u0018#~\u0015tp;ha\u0003D\t<2\u0002\u000f\u0019\u0004\u001b\u0007K\u0002I\u00005\u0015\u0005\u0002R1\u0015\u001a\u0002kT)2 }\u0000U\u000b1'\u00042\u0017\u000e\t\u0017`\u0017Gs\"\u0003\u0001cir)7~\u0003\u0013#\u0004\u001a{\u001bwM\u0015bP+Q#\u0001#@#)",
         "5:!r`Fl`)/\u0007\\9'(,knigs{\u0007\u0000e'r;8@8'5K7\u0001o:t:zT57H",
         "9sU<xZ&q\nCo\u001cxl\n\u0004{V8`>\u0011I\r\t^\tx7rm}\u0015&u\t.<\u001e\u001dE\u00001a0~ONnR4\u0001@b\u0018L){Na\nGR-0Nm<\u0007\u001ad]k7\u0004\u0011lYlAU\fMW,s\"zXi,Q\u0017(G}iB\u00032hP0p\u001f\u0003qu\u00132nz;Ln|Q:fL)\fWrv\n$3\u0017/vMT5_?0@ku\u0002?w0",
         "VW\u001a'D}\u0015P\u000e+=j\u0012\b++bJ\u0014Q.\u001caU*\u0004\u0011\u001bSP8\u0010\u0018/a@51\u0017\nOU\u0000*,\u000e~TP\"\u0013gQo$\u0007\u000f\b_lV\nM\u0017bSQ*I\u001c`o\rU\u001d\u0010S\\2\u0001J\u000e\u0000w#\u0013\b$\u00040'\u00062\u001bYC\u0013\u0010)$Qf(68\u001bGv\u0012\t\u0004VWe\u0013\u001cH&B7\u000f\u0014vl\u00042\u0006\u0004\u000e'DmRm",
         "\u0005\u0005fT-\u001c\u0013SiEL\u001dED`T\u00144U\u0004\bm}\u001e\u0018,\"Zt2*0by4*\u0010!&x\u0012 S\f)I\u000e\u00159(\u0002v\u0011 Y0gg-\u0003Y!\u0015x)?\u0004\n\u0010Y\u000f5-Y\u0003h2\"+:&i\tB\u001b\u0005\u0006o\u0012\u001b4#bhq*\u0007Q&^=$-\u00157_\u0005\u001cS#b$uI\u0015R)\u001b5\u0014\u0015\u0015Y\u001fvG\t\u0013#\u00193H\rh",
         "i\u001b1u$Z5\tb|JI=\u00005hJ\ne\u001a`uuJ8\u001a'\u0005s\u0002(\\*:3_(\u001bZ87X$\b3d%\u000b-f",
         "c\u00024,I{?\u0010g%'i=\u001e'\\\u0019x&@:#N)d\r_aZy.\u00116=H*'\u007f",
         " %zO\u0001\u0014mp B=\u0000}a!IQ2/,q\u0012=U(& \u0012L\u0018}|-.\r]+|}_@\bqqA\u0015\u0007Zpf;\u0013BUt\u001d",
         "]#\"\u0014$\u0010\u00011q\u001dJ\u001d\u0001;(\u0018JG\n&v\u00015\u0010[d;dw\u0004\u000b.'\r+\u0016X'I",
         "-x\"OO\u001c2z}0XZl}hWA:\u0018Bkre\f\u001dAG\n\u0000/\u001axpnL/,xXoR\u001c,[[N\u0001\u001a\nfPzm\r <HHV\u0019\u000eh}LC4 b`\rG0<:\"M\u0007\n\u0018=FHp\u000e;=VtF\u001c<bt^w2)Z#ulK\u007fjb]S\u0007\rU\u0019\t\f\nzw&IQ\n=\u0007 \u0001AL08`\\A\u000b@= \u000eR\u001f8v`Q\u0006v",
         "\fiJT\u001ce\u000erO\tp9\u0006jL\u0001\u00148g+\u001cU\u001f<\u001f`\\\nKU",
         "!\u0019d3y#5Xt;\u0001(c\u000fS\nP&\u001d\u001ei\u0016g,/@f*`0\u0001rV/M7\u0013M3'|w\u0003hV6M+7Jw5H\u0006 fvq`12q7782$q>\u0015d\b\u0004rMrZ1p^n\u0015k \bx~\u0013Q\u0014\u0015FI!b\u001f4fh\u0013}\u0016!]tu>\u000b\u0005BJJ<'0B2+m.=E\u000f%g'$Z4&s&t#"
      };
      m = var6;
      String[] var7 = new String[65];
      var7[1] = "java/lang/Integer";
      var7[2] = "java/lang/Void";
      var7[4] = "java/lang/Boolean";
      var7[9] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "InventorySorter";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Sorts items in your inventory.";
   }
}
