package me.mioclient;

import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.world.CollisionView;

public final class MioType0958 extends MioType1580 {
   private static int protectionSeed = -797425389;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public MioType0958(SpeedModule var1) {
      super(var1);
      this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = 2;
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1362 var1) {
      int var4 = 572928492;
      MioType0958 var3 = this;
      if (var3.m$$XJfe8zasPrE52WENVpPE5Py1YmwKcwiKOo77Qq4d8hwIo3Kq5FDA5nxl0RjVJpxGAzI6i00YE6ZPxXzZt2j3qPOKTKCWKyPDf(var4)) {
         int var6 = 149013416;
         SpeedModule var5 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI;
         var5.reset(var6);
         int var8 = -389614214;
         boolean var7 = true;
         double var10 = MioType0993.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var7, var8);
         MioType1362 var9 = var1;
         MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
      } else {
         if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 4) {
            int var13 = 149013416;
            SpeedModule var12 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI;
            var12.reset(var13);
         }

         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var14).isOnGround() || this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 3) {
            if (!m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.horizontalCollision
                  && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.forwardSpeed != 0.0F
               || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.sidewaysSpeed != 0.0F) {
               if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 2) {
                  long var15 = 4612021536599627006L;
                  this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR *= 2.149;
                  this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = 3;
               } else if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 3) {
                  this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = 2;
                  long var17 = 4604119971053405471L;
                  int var20 = -389614214;
                  boolean var19 = true;
                  this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96
                     - 0.66
                        * (
                           this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96
                              - MioType0993.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var19, var20)
                        );
               }
            }

            double var10001 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
            MioType0042 var21 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI.m$$jV714ye1Fr0qepd9326DVneVwHtQVL4gi40ypHjNEArZbTTWj7DIg9qzrl2nJJxPX0NsZ6afJMibpfvScCgC92zSqQNU7CN75;
            Float var22 = (Float)var21.getValue();
            double var25 = var22.floatValue();
            double var23 = var10001;
            this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = Math.min(var23, var25);
            var10001 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
            int var28 = -389614214;
            boolean var27 = true;
            double var31 = MioType0993.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var27, var28);
            double var29 = var10001;
            this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = Math.max(var29, var31);
            ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var34 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
            ClientPlayerEntity var33 = var10000;
            float var56 = var33.getYaw(var34);
            double var37 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
            Input var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
            float var35 = var56;
            double[] var2 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var35, var36, var37
            );
            ClientWorld var57 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            ClientPlayerEntity var39 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var59 = ((Entity)var39).getBoundingBox();
            double var10002 = var2[0];
            double var45 = var2[1];
            double var43 = 0.0;
            double var41 = var10002;
            Box var40 = var59;
            Box var48 = var40.stretch(var41, var43, var45);
            ClientWorld var47 = var57;
            if (!((CollisionView)var47).isSpaceEmpty(var48)) {
               int var50 = 149013416;
               SpeedModule var49 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI;
               var49.reset(var50);
               int var52 = -389614214;
               boolean var51 = true;
               this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = MioType0993.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                  var51, var52
               );
            }

            double var54 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
            MioType1362 var53 = var1;
            MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53, var54);
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0515 var1) {
      MioType0515 var2 = var1;
      if (var2.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         int var4 = 572928492;
         MioType0958 var3 = this;
         if (!var3.m$$XJfe8zasPrE52WENVpPE5Py1YmwKcwiKOo77Qq4d8hwIo3Kq5FDA5nxl0RjVJpxGAzI6i00YE6ZPxXzZt2j3qPOKTKCWKyPDf(var4)) {
            super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
            if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 3) {
               MioType0515 var5 = var1;
               double var10001 = var5.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb();
               int var7 = -136572715;
               MioType0958 var6 = this;
               double var10002;
               if (var6.m$$IuGBuOKX9BZdL9s8jmkVwZ08401x7WN0QRRN9AoWKMChjqmeOLe6kStJ0w58bejY5FW7GMcNjmcsuttcuNN7k6AEa74JoEaaq(var7)) {
                  long var8 = 4596373779694328218L;
                  var10002 = 0.2;
               } else {
                  long var10 = 4600877379321698714L;
                  var10002 = 0.4;
               }

               var10001 += var10002;
               int var12 = 1243302162;
               double var14 = var10001
                  + MioType0993.m$$zJJdFPBpmI4VpZGxITQrWecyhZsAB41H4Z8Cq3lBhNdM4rYQirXx4zPaTuDwgQqlninbMiT7W00eULg17FvnENIvBomg8g6TB(var12);
               MioType0515 var13 = var1;
               var13.setY(var14);
            }
         }
      }
   }

   private boolean m$$XJfe8zasPrE52WENVpPE5Py1YmwKcwiKOo77Qq4d8hwIo3Kq5FDA5nxl0RjVJpxGAzI6i00YE6ZPxXzZt2j3qPOKTKCWKyPDf(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientPlayerEntity var9 = var2;
      double var3 = ((Entity)var9).getX() - var2.lastX;
      ClientPlayerEntity var10 = var2;
      double var5 = ((Entity)var10).getY() - var2.lastY;
      ClientPlayerEntity var11 = var2;
      double var7 = ((Entity)var11).getZ() - var2.lastZ;
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var10001 = ((Entity)var12).getBoundingBox();
      double var18 = var7;
      double var16 = var5;
      double var14 = var3;
      Box var13 = var10001;
      Box var21 = var13.offset(var14, var16, var18);
      ClientWorld var20 = var10000;
      if (!((CollisionView)var20).isSpaceEmpty(var21)) {
         return true;
      }

      var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var10001 = ((Entity)var22).getBoundingBox();
      long var23 = -4616189618054758400L;
      double var30 = 0.0;
      double var28 = -1.0;
      double var26 = 0.0;
      Box var25 = var10001;
      Box var33 = var25.stretch(var26, var28, var30);
      ClientWorld var32 = var10000;
      if (((CollisionView)var32).isSpaceEmpty(var33)) {
         return true;
      }

      if (!m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.horizontalCollision) {
         ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var46 = ((Entity)var34).getY();
         ClientPlayerEntity var35 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var36 = ((Entity)var35).getY();
         if (!(var46 > Math.floor(var36))) {
            int var39 = (int)(-51034710L ^ var1 >>> 8);
            MioType0958 var38 = this;
            if (var38.m$$QIY1qfiA1yuIjUJ6by8WwXflq0E53wi3XNnKsr66Y5RiRrbA02WJm8sgvPKiUrQ5HILOP7gaAQcVE02L0jdXFJ3hOJfYGHsfV(var39)) {
               MioType0332 var47 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
               ClientPlayerEntity var50 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               int var40 = (1491220678 ^ var1 << 3) + 13662273 ^ var1;
               int var43 = Integer.reverse(var40) - protectionSeed;
               ClientPlayerEntity var42 = var50;
               MioType0332 var41 = var47;
               ClientPlayerEntity var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!(
                  var41.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((PlayerEntity)var42, var43).minY
                     < ((Entity)var44).getY()
               )) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private boolean m$$QIY1qfiA1yuIjUJ6by8WwXflq0E53wi3XNnKsr66Y5RiRrbA02WJm8sgvPKiUrQ5HILOP7gaAQcVE02L0jdXFJ3hOJfYGHsfV(int var1) {
      int var3 = (-1512171391 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      MioType0431 var2 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      MioType0557 var10000 = var2.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var3);
      int var7 = ((-1296733402 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      long var5 = 500L;
      MioType0557 var4 = var10000;
      return var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var7);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -1388512734706339753L,
         1567871620960165198L,
         -2626341388538797614L,
         312442437775679000L,
         6769547928536585769L,
         871943311565788516L,
         689562198550911065L,
         -6528362938497882500L,
         -7422948576783048150L,
         -6448884932676400037L,
         6897740324073184931L,
         1189888928484383329L,
         -5221774255192235277L,
         -7809612949842726275L,
         9092392241191001394L,
         2591271439415760062L,
         5091245083336821856L,
         -8197890569383967494L,
         -9222611633845655335L,
         -8738254462447140670L,
         -4246415772913537052L,
         -6779356080958359754L,
         -2406730757045459198L,
         3296119479318209572L,
         -6573108851816028045L,
         416539744245999712L,
         -5380997922398158695L,
         -1064141594483218696L,
         -4607989339576898139L,
         -1915065749620439143L,
         -4726805463722351650L,
         -6073938761694108073L,
         1676140919087304616L,
         2482270274748786271L,
         2646715280105377567L,
         4186034668302943312L,
         1775262975049642343L,
         917575573216782768L,
         -428905168948148144L,
         -3574630263810841660L,
         -1030882303395071978L,
         -5675227760068470949L,
         4523991211943860328L,
         -2895582074493482846L,
         3923852828631383698L,
         376184418704778740L,
         -751266314470531857L,
         -2668368737380917599L,
         279220002177761046L,
         -5134222036776410351L,
         -5488924007394738533L,
         7696010409992252180L,
         7554792950284647736L,
         -6270119786518573841L
      };
      e = var0;
      Integer[] var1 = new Integer[54];
      f = var1;
      long[] var2 = new long[]{
         5749824953850641104L,
         5390980015902190241L,
         1185555787595071300L,
         1097409695062751089L,
         1661785720787787692L,
         2516515075207049201L,
         2776816362135476933L,
         5652154518841866699L,
         -2118741276411621089L,
         2029899380999977713L,
         891863643461853430L,
         5014779584851454054L,
         7519175138296899625L,
         -6724144819948985178L
      };
      i = var2;
      Long[] var3 = new Long[14];
      j = var3;
      Object[] var4 = new Object[]{
         "!3E9+\u001e/:\u00021,\u0005b;Op\u00072;\u0013\u000e8\tG\u0003;.g.6#2:2\fIz\u0011\u000f?; >a\u001c w\u001f.%\u0003\u0002\u000b4\u00020\r\u0013\u0000>\u000ea\u001e>\u0000>\u0014\u0012\f>#\"?7?\u0013\u0003&\t!\u0002l\u000f8\u001d4\u0000\u0015\bF~1\u0003\u0002t(8\u0006!8%\u0017x\u0003\\\u0019\u000e\u0014\u0018o.\u0019\u0003",
         long.class,
         int.class,
         "-x\bYu\n#qOQr\u0011np\u0002\u0010V=\rZtpH(!TBc(\u00126ISnF\u0016tLCc$4\u0014zlCW\u0010\"mQ\u0005D\u0013#nQm.&(/`rj$&eauo\u0003\u0001j\u0010\u0002^'\u0019TRF/]4W\u007f]},\u000bHsp^*\u0004DgZI\u000f\nyQa*&\u0004/\u0014DR",
         boolean.class,
         ".\u0002H\t\b\u001f \u000b\u000f\u0001\u000f\u0004m\nB@'\u0018\u0006\u0010*\u0002(=.\u0004\u0003V\fE+Q4\u00147?5_W-\u0000<+,\u0004\u000e%?\"\u001eTTX2&P7&63,U\u0012\\7\u0004-4\u00052,\u001b64,)\u0012(-1\r\u0010\u0011>\u0012\t>)\u0019\bs\"4\u0015R2{\u001d\r\"4A\u00060R\u001c+@p\u001e\u0011\u0013\u0016",
         "\u0005F\u007fM9q\u0005Fh\u00115~\u001f\rh\u000f5k\u0018|:Qm/",
         double.class,
         "R\u0006TUGL\\\u000f\u0013]@W\u0011\u000e^\u001cvzj:7[cW\bZ=W}m\fZ\u0013q\u001eqe\u000b-\rdbJ0-\u000f\u001bu{\u000e\u0014v~UGP\u0014AxeG\u0000)WVff++B[{O\u00001\byfZ(3\bDvL\u001b\nqT\u0013fV0\u000eOfO\u00007mD\u001aq$5Rm\u001ao\u000e\u0013Ze",
         "Sy6x*-Sy!$&\"I2!:&7NCpe\u007f",
         ".OEu\t\u0010 F\u0002}\u000e\u000bmGO<#O\u0005GSs$:q_&}\b*'D&T\u000747p\u001eu:9sS\u0001,/F0\u0018\f+\u00178{c</0,2\u001b\u0001a\u000eK\u0004E<)\u0003''n\u0003}Y9qB&q'6-R\u0012{UG5eX\\)7\b]\u0007L\u0016:\u000f{\u0002tT)\u0010a8Z\u000e",
         "3\u001e`Q\u001c+3\u001ew\r\u0010$)Uw\u0013\u00101.$%IDu",
         "\rl?}0\u0002\rl(!<\r\u0017'(?<\u0018\u0010V|gk",
         "\u00032\u0003byo\b=\u0012-\u001em\u001d6\u0012f%",
         "$<(<\u0014Y/39s~Z;?28",
         " BzzD^ Bm&HQ:\tm8HD=x8g\u0011",
         "M\f{W}\u0019F\u0003j\u0018\u001e\u0014S\u0005",
         "8\u0016\n9%%6\u001fM1\">{\u001e\u0000p\u0016\u0002gCC\u0003&.-\u0006F\u0017\u0003<a:\u0015`\u001d\u0001\fAw!+\u000f9GF9|y%?\u001c\u0004.'?=r>\r2;\u0012u\u001f\b0c\u0014O5\u001d\u0001\u00075ql'>\u001b9eg\u00008;7K3\u0006\r\r5]\u001f$\u000e&\u0019j%4\b <K?\u0004\t1:\u001da\u001f",
         "RIOQQ\f\\@\bYV\u0017\u0011AE\u0018U$qi\u0003jb'\ri\b\t~\"[d9\u000bz\u0017sM6z\u000e\u0010wV4LYQ\u000eTW~MWsU\u000b\u007f\u0000/xfTor[}O-^~\u001b^\u001cV\fY2Lj,Q^,G\u0019PZWW{\u001e\u0012JS\u0007R\u001d$F~\u0013\u000f\u001d\u0012zv\u0014Pk*\b\u007f",
         "9B",
         "!6JWl\n*9[\u0018\u0004\n$6H",
         float.class,
         "=\rM\u001b\\$3\u0004\n\u0013[?~\u0005GRyx&8Z@F\n\u001a\u001e$5|#\u0003$;?\u0000\rf;\u0006Nx\u0018\u001d2\u0004:z\r\u0002\f9\u0002L\u000f\u0002\t\u0000%\u0000 \u0013:/F\u0005\u0002\nY\n!\u0007\u0011f?\b8]\b\u0007:5\u0011\r\u001f\u0016\u001b\u0019#E-\u0014\u001a\u0017#l'\u001d'1=\f1'[\u0013 _=\"\u000f\u0007;[",
         void.class,
         "w^U\u007fOXw^B#CWm\u0015B=CBjd\u0016e\u0016",
         "-\u001b",
         "U)e\u001b\u001e\b[ \"\u0013\u0019\u0013\u0016!oRG0v\u0016?,D\u0006}&r\u0001D^\n~#\u001d;\u001dR<\u001f8!\b\u000b\t\u00031?\u0017J+88\u0004\u000eA\u0001\u0007\u0015\u001e*b< \u0003-\t\u0000${\u0005C\u000f| y'\u00162L\u0018\rB6\fw//\u00061Ub\u001f\u00133/7q\u0014r0>,wt}\u0011\u0006\u001fU#,?\u0013",
         "x{-K3\u000est<\u0004R\u0000x\u007f8^",
         "@>\u001b|.[N7\\t)@\u00036\u00115\u000fN}\u0013\\e3u\\0rY>\\z0]y+X\u001e=\u0006R\u0005\u0000\u007f\u000b}!\u0003}\u001f7\\x/|j\tty~SFj\u0001|\u0012PE+TwraW\u0001\u0004W7C@\u001cY_\u0001\u0004U5WX\r][\u0015x'\"DJlMC6f_2_)\u0014~z\u001eTh\u0015",
         "NuEN\u000ec@|\u0002F\tx\r}O\u0007\u0013bk\u007f\u001e{^XFA8\u0017TilR\u0004ZRTh`\rb\u0010=Ld[q\u0011A`~\"\u0017#CVX\u0011N\u0003v`(\fA+vBJ%V\u0000xQJ8IU5nJ'\u001b,Oyw\u001a{\u0001>Ju\u001bn\b=t$]W\u001e{\u0012~\u0003O.aZ|\u001ff\u0001",
         "\u0013:!hj\u000b\u001d3f`m\u0010P2+!V\u0003\u0017m_Sd2):B2J\\;jwtR\rJhgpv\u0010\u0006k@SI&\t'<vA/\u00181FBP6\u0017/L7F!\u0017\u000bWkS%\u0004\fymZ\u0017O\u0007wsr\u000eM(WGv\u001e;\t<d`U\u0004\u0014ysJ\u001d\b+8L0\u00077\u000eZn6",
         ")n@xVw-wE+7qxuC#[C/2\u0018~\u000e\u0014(5\u001du\rvnu_%7",
         "\u0018Mp\u0015\b%\u001b\u0005/Hu\u007fV\u0018}21J+Jn \u0012T\u0001\u0004 \u001a6k'KS1\u000eZ=^kL\u001a^5skK<S\u001cwr\u001b\u0007KF\bX\u001b,C\nRk\u0012\u0017_\u0002}s\u00008k\u0013\u007fn\f4$Bk-\rMTGv(J\fQ\u0014o{\u0019?\u007f\u0001IJ\b\u000efKj,\u000b7U\u001f[{pH&D\u0005+\u0012\u000ef\u0006U\u0011",
         "mf\u001ef\u001d+?<\u0007`f6~r)M78\u0000c\u0013Q\u000022=\u001cm\u0007.\u001c\u000f,h*)\u000e0I`\u001bi\u001e\u0015,q*5*7\rr/\u0018=\u001b\f6\u0007//\fMp_,9\fDR\u0003\u0016\u0019\u000f75=/m#\u0014R\f>\u0015\u0005\u0004T6\n\b;3f\u0005\u0001)\u001b\u0012T\u001a\b< \u000e2Y\u0015\u0018?0\rVc00\u000bw\r?+nu4\u0000cm Ew\u001b#o^Kr\u000098a\u00047\u0003>R",
         "\f\u0017\u0010\r0xX\u0005W\u0011\\sQ\u0017\n\u00180A\u0001[PN\\(C\r\u0000\u0015cg\u0006\u000e\u0007\u007f",
         "\u0007eZ$1a\u0016k\u001c&Ox@yy\u001f\u001ev>hC\u0003)|\f6L?.`\"\u0004|:\u0003g0;\u001922' \u001e|#\u0003{\u0014<] \u0006V\u0003\u0010\\d.a\u0011\u0007\u001d\"vb\u0007\u0007\u0014\u0000*X'\u0004gg\u0014aS(D\u0000%p+\u000eT\u0006\u001fD60c4,O\u0017\u0010B\u00063F\u0002+^`p[&4`_# \u0006,L=4w\u0003o%bs#]oG$3a\rUE21x\b$\u0014`#pl",
         "]\u0017HN\u001e Y\u000eM\u001d\u007f&\f\fK\u0015\u0013\u0014[K\u0010K@C\\L\u0015CE!\u001a\fW\u0013\u007f",
         "T?m\\(q\u0000-*@Dz\t?wI(HY|/\u0013Dr\u001b2sW+$\u0014)x.)`\u0015'nA\u007fo\u000e,\u0017",
         "O\u001cKf\u0013?LT\u0014;ne\u0001I`f6eU9\u0014I/=j fcVRp)c^\nOK)a}1fH%vC\nPI\u0019G] I\u0016#Di!Qb#SS\u0010Lt<fR\u001fro!qe>L\u0014Z\u001a:<[K,SR_^@\u0018K\\,cAULf6=K\bgc\u0003NM\nh\u0003\n:\u0015YPy\u0017yN\u0005*",
         "Gv\u00006:KIk\u001d\u000b\u0016j\u0000[#j/A\u001b7(6}P8U64\u001dw\u001fn\tn|\u00138m\u0000z|w80\u0012B\u001f_&ZOt\u001dg5c\u0019v lF`NE)`\u001fE\bG>w\u0017W.S?q(;8O!nGh\by*\u0012;m/[\u0002@A[)K/d?zKK4N4Jr2}\u0010\u00047H05\\E\nKmt\u0011\u0006:\bv4\u0013x",
         "Z@_MX{LHQT2:YQNQ2yR\u001a\u001cS\u0002:IZ\u001e-]~KPJKU<O\u0013#",
         "w\f\u001eKaas\u0015\u001b\u0018\u0000g&\u0017\u001d\u0010lUqPFN0\u0002vWCF:`0\u0017\u0001\u0016\u0000",
         "%\u000f_#qxl\nNu\u000bny\u0011Idpy\u0014VB.4j$\u0015Yn6\u0014-\t\u0014!u$n\u0012T#\u000b",
         "G&8$Nx\u0006t=c$ Q78Z_~ F0Tm76d,x\u0014\u0000\u001cd\rJ^\u000e\u0002E-~@\"LV\u0013C^\u0000\u001a%`%e  |3]\u001f\u001e%F,~\u001b\u0014\u0019f1hk=@+\u0015 [\f\u0001`+Zo\nA@)ej=\u0013q4xj\u00079X\u001dFF\u000bLg\t*G7,Aa\u001a\u001d|Cgl \u001f4\u000f&Q#BuBea`Y5@\u001bj ^!\u0007d7\"T%}",
         "\u0012\t2tE\u0007\n\u0007?(x\u0016\u001c\f81xEDUnq\u001a\u0003\u0004\u0017>KEDFZe)\u0003\u0004\u0004\n_",
         "\u0016i\u0014aj\u0017\t2\u0010f\u0004D\u001a+sq`V\u001aWO\":N\u0013oMz:Qw",
         "SR\\\u00128\rV\u001c\f\u0017_VD\u000e\\Don\u0004Zj3\u0010o-ot5\rpTir5gj7rw(\"i7ys88\u007f%o]\u0004/Q\u001ar{2\u0006\b\u0001]|H\u000eiY`P%\"v\n\u001bB\u0012&c&fk\u0017ou\u000bD\b\u0014\u001bQ%x\u000f3\u0000\r:]\u0000L%b\fesM1K)KitfUX\u001dND%N\u0018\u001f0NbZVH\r\u000f0_\u0011\"",
         "\u0019H`j\b?C\rb4s=\b\u001aG\u0017\"a]X\u007f\u001fJ)Yw|\u000b1fNG.\t\f\bJRgn>e\u001fI\u007fm#\u001eBue,Mfu\u000bD7)\"N\u007f&l,\u001aA\u0006e9\r\u0000gWC,*edwZ\u0011+gK_W\u000f\u0018\u0006i\u000e$\u0012K:HfP\u0014H8ctp\u0007<\u0018_X@VJ>\u0014\t`f\t%T\u000b\u001emI\"@La0K(D6",
         "WU+#+P\u0018\u0010($A\n\u0004V-.-8P\u0012tsARU\u0014|s#\u0014\u0015V,I|SW\u001bw+:\u0013\u0015KMt}QX\u0010/2=\u0013\b*s6'\u0005\u0003\u0015<s$\u0002i",
         "\u0003ti/#\u0010\u001bzds\u001e\n\bp\u0004-\"QX,fkb\u0013\b\u00169, ^St\u007flb\u000ei+8./U\u000bmxl\u007fo",
         "ZR@[\u0003i\bSCPa~\u0015B=V.QD)?{PQk\u00028\u001a\u001a+[\u000b\u001fu\u001eI\u0001^@\u0013Xk\u00061:\u00138Ac(Mb\u0006Dz+7K\u0003b\\\u0003;o\f%Z5\u0000iYd\u0004^\u0016F\u0003J\u0004 #\u0014.^R(\u001eN\n`D\u0012\u0000@\u001c]\u007fQ\u001f\u0015(VPQ@i\u0006VP\u0007\u0005+X}\tQ\u0002\u001b\u001bfIS|\u0010[a]\u0014\u0003MYkYn",
         "I\nqne*X\u00047l\u001b3\u000e\u0016|WY:lbDm~\u0017\u001edvGT&cfWoD;IKnG`\u001fh\u00067U'\u0004\u0012qw.\u007f\u001cB|bP',scooK&\u001eHV|G+nEaLb2D[h\u007f^7~\u0005Q-#;\u007f~a,$\u0018\\\\CSZ(h]kz+9\u001cfD\u0015\"0\u0012\u0005p%a+R\u0007\u000e('h\u0013\u0000lng*C:",
         "\u000b>S\u0018\u0018mY5G\u0012bm\u00024A\u0003<j\u0002.E\u007f\u000f|\u00177Q\u0010Ys\f<(",
         "T<L\u0013QGWt\u0013N,\u0003[9|v\u0011D\bt\u0017\u0014W\u0004J$-\u0019\u0012\u0007L,K\u0011P\u0003\u000fE",
         "D^^\u0000RA\u0010L\u0019\u001c>J\u0019^D\u0015RxN\u0019\u001fK\u000e/I\u001e\u001aC\u0004M\u000f^X\u0013>",
         "O&4\u001c\u001f@^(r\u001eaY\b:\u001b\u00179UiX\u000b&^XJr\u0011\u001c#QHoz\u0019$zbJ;\u0001#Rau(&\u0004\u0001AU-^^\u0003`P\u0007X;\rk'\u000e>;zy+;\n8\u0005gK4\b-\u0000~j\t8-MDN5'XV~Ir,\"Gopu\u0018\bLDu \u0015\u0006ubt1gZ\u0006^r1\u0018\u0007\u0004TvK^\u0007\f\u001bh{\u001d\u001cL\u0019\u0016v[_\r\u001et0\u001b\u001d]$",
         "\u001c\u0013J`;iSVIgQ3O\u0010Lm=\u0001\u0013\\\u001d\nlj\u001c]\u0016h**^\r,7mh\u0013VNq-*Cl\u00116og\u0018\u000eWv-7\"RSl;<\u001d\u001d\u0016o<V",
         "\fP2<\u0019\u0003V\u00150bb\u0001\u001d\u0002\u001cB\f\t\u0001\\%{:\u001e|\u0013v_/\"oV\u0014M_<@\u0017\u001de\u001d'ZQ-C%\u0003\u000e\u0011\u0015y^\b\u0001N3A\u0005_rWqN.-\fH<dZ>Sp\u000ex\u0012+x\\\r>\u0003\\\t\u007f\u0001>0<A~>R\u001e^S\u00155X%'mm\u0007_!\u0015ib\"\u0000[\u0002\u0001\u001120\u0018\u0019A\u0013L;X\u001eUT3fZ\u0014Q.",
         "\u001bu0i(\u000f\u0003~*7\u0015\f\u0015\"5\u0019t\u0014\t\u0018=\u001fr\u0015\u0018 7S,QL8gi.\u0019\u0000yZn)VC~8(i\u0014\u0013D",
         ",g.DG\f=ihF9\u0015k{\r\u007fh\u001b\u0015j7c_\u0011'48_X\r\t\u0006\bZu\n\u001b9mRDJ\u000b\u001c\bCu\u0016?>)@p;(\u0012(\u0004X\f:\u0005iB\u0000\u000f,\u0005``\\5\f\u0006\u0013\u0007b\fx*0`S\u001d\u0000\f fi)\u001d2\u0017TZ\"<\u00126fE+))*\u0000\u00066\r6\u0014?T\u000f63(P\u0002\u0000-8QPG\u001e*om\u0002^I{Wl\u0003\u0007A}5*CE\u0011G7<A\\\u00146fnSTp",
         "dA0BH\u000e|O=\u001eu\u0014gS]@IO?\u0019?\u0006\t\ro#`AK@4A&\u0001\t\u0010\u000e\u001eaCDKlX!\u0001\u0014q",
         "\u0004^M\u000eRv\u0014YOCht\u0000L\u0010Y\u0004FT\u0000H\u0004V\u0011SO\u0016T\u0002.\u001c\n\u0015Sh*WJ\u0014D\u0017wU@\u0010>",
         "\u0015s2rFgAaun*lHs(gF^\u001f3x:\u001a\t\u001e52dPvC78`*"
      };
      m = var4;
      String[] var5 = new String[63];
      var5[1] = "java/lang/Long";
      var5[2] = "java/lang/Integer";
      var5[4] = "java/lang/Boolean";
      var5[7] = "java/lang/Double";
      var5[21] = "java/lang/Float";
      var5[23] = "java/lang/Void";
      n = var5;
   }
}
