package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public final class MioType1401 extends MioType1580 {
   private static LongJumpModule m$$yZhoOiwq2srHXXjCOL0uFSYTbPFO1IL2d8ItnxS8D0awgENrhKsad6bbhLUFvl2MXHPvoi8f8Mz8coBQfStAKszU5qGo8Jmyd;

   public MioType1401(SpeedModule var1) {
      super(var1);
      this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = 4;
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1362 var1) {
      int var11 = -299903271;
      SpeedModule var10 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI;
      if (!var10.m$$INrlSwSKCnYmyvqVxNJZYowIPIYbEbMYdDPwUuXMwyQd34eKDNNafEzwJdIXVLmPrws3UwypXxg6UaQdxC7zXeXsoUl0ioBg7(var11)) {
         int var13 = -1593396402;
         SpeedModule var12 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI;
         if (!var12.m$$KOKxj6b3ft7PUEavTj9ScjJcuzJb1pUWgURF7Swy0kr3CwnwqbYrkfAdwl2NVO4dBAADFaNgrCFFm48bgemTREkpCipqgo31B(var13)) {
            int var14 = 1262329694;
            if (!MioType0342.m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH(var14)) {
               ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var15).isGliding()) {
                  ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (!((PlayerEntity)var16).isSpectator()) {
                     LongJumpModule var17 = (LongJumpModule)NativeBridge.module(LongJumpModule.class);
                     if (!var17.isToggled()) {
                        double var6;
                        label88: {
                           MioType1362 var18 = var1;
                           var6 = var18.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb();
                           MioType0042 var19 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI.m$$k9o5Nj0TIKNEndAxWwAlQkFYhrGUr5twEDnW9swzE90oKUCOD9w8Zrr0OdpNpfVoxGsXRLdgGlLqdgUjwjLonM9u8OHRlCCE6;
                           Boolean var20 = (Boolean)var19.getValue();
                           if (var20) {
                              int var22 = -1272949615;
                              MioType0431 var21 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
                              MioType0557 var10000 = var21.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(
                                 var22
                              );
                              int var26 = -1642444778;
                              long var24 = 250L;
                              MioType0557 var23 = var10000;
                              if (var23.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var24, var26)) {
                                 int var27 = 1066098124;
                                 float var30 = 1.0888F;
                                 SpeedModule var29 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI;
                                 MioType1530 var28 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
                                 var28.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, var30);
                                 break label88;
                              }
                           }

                           MioType0042 var31 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI.m$$k9o5Nj0TIKNEndAxWwAlQkFYhrGUr5twEDnW9swzE90oKUCOD9w8Zrr0OdpNpfVoxGsXRLdgGlLqdgUjwjLonM9u8OHRlCCE6;
                           Boolean var32 = (Boolean)var31.getValue();
                           if (var32) {
                              SpeedModule var34 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI;
                              MioType1530 var33 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
                              var33.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var34);
                           }
                        }

                        float var102;
                        label83: {
                           int var38 = -1642444778;
                           long var36 = 1000L;
                           MioType0557 var35 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI.m$$JXS39tVH0SrSqXk4QWMYrTFArToQl3Y2MkytVAVf6fAeNIOwXhWG8C3JfvSc5xAdEotYnItn8vO05hjIYWfEy1aLzKqiytxpV;
                           if (!var35.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var36, var38)) {
                              MioType0042 var39 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI.m$$mhEiBdLt3XQnwmbp1EfwMGkrPz6EmpUT1F4EzyC5KHmICpyozNl5Q6qPkpvW9GjuZzaflxTtBcgHQNgO5tkpDHfo0JzC1AK3N;
                              Boolean var40 = (Boolean)var39.getValue();
                              if (var40) {
                                 int var41 = 1067030938;
                                 var102 = 1.2F;
                                 break label83;
                              }
                           }

                           int var42 = 1065353216;
                           var102 = 1.0F;
                        }

                        float var8;
                        label98: {
                           var8 = var102;
                           if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 1) {
                              int var43 = -1661869041;
                              if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var43)) {
                                 long var44 = 4608758678669597082L;
                                 long var46 = 4598847156609680094L;
                                 MioType0042 var48 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI.m$$jV714ye1Fr0qepd9326DVneVwHtQVL4gi40ypHjNEArZbTTWj7DIg9qzrl2nJJxPX0NsZ6afJMibpfvScCgC92zSqQNU7CN75;
                                 Float var49 = (Float)var48.getValue();
                                 double var51 = 0.2873 * var49.floatValue() * var8;
                                 boolean var50 = false;
                                 double var106 = 1.35
                                    * MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                       var50, var51
                                    );
                                 long var53 = 4576918229304087675L;
                                 this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = var106 - 0.01;
                                 break label98;
                              }
                           }

                           if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 2) {
                              int var55 = -1661869041;
                              if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var55)
                                 && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.groundCollision
                                 )
                               {
                                 long var56 = 4601237667291888353L;
                                 int var58 = 1243302162;
                                 var6 = 0.42
                                    + MioType0993.m$$zJJdFPBpmI4VpZGxITQrWecyhZsAB41H4Z8Cq3lBhNdM4rYQirXx4zPaTuDwgQqlninbMiT7W00eULg17FvnENIvBomg8g6TB(var58);
                                 long var59 = 4609591844600660623L;
                                 this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR *= 1.535;
                                 break label98;
                              }
                           }

                           if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 3) {
                              double var10001 = this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96;
                              long var61 = 4604119971289628672L;
                              double var10003 = this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96;
                              long var63 = 4598847156609680094L;
                              MioType0042 var65 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI.m$$jV714ye1Fr0qepd9326DVneVwHtQVL4gi40ypHjNEArZbTTWj7DIg9qzrl2nJJxPX0NsZ6afJMibpfvScCgC92zSqQNU7CN75;
                              Float var66 = (Float)var65.getValue();
                              double var68 = 0.2873 * var66.floatValue() * var8;
                              boolean var67 = true;
                              this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = var10001
                                 - 0.66F
                                    * (
                                       var10003
                                          - MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                             var67, var68
                                          )
                                    );
                           } else {
                              int var71 = -136572715;
                              MioType1401 var70 = this;
                              if ((
                                    var70.m$$IuGBuOKX9BZdL9s8jmkVwZ08401x7WN0QRRN9AoWKMChjqmeOLe6kStJ0w58bejY5FW7GMcNjmcsuttcuNN7k6AEa74JoEaaq(var71)
                                       || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.verticalCollision
                                 )
                                 && this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU > 0) {
                                 int var72 = -1661869041;
                                 this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(
                                       var72
                                    )
                                    ? 1
                                    : 0;
                              }

                              long var73 = 4639798331726364672L;
                              this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96
                                 - this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 / 159.0;
                           }
                        }

                        double var107 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
                        long var75 = 4598847156609680094L;
                        MioType0042 var77 = this.m$$E5FPV1R3Zg4vBAeLFPEYzZTGkzUk2iPWiEhMzdAJqjOguERITdCI7aUCRUBAGQEHN1Tuvu4vAqi1vl7oJypOhEp1Fjk9gVPDI.m$$jV714ye1Fr0qepd9326DVneVwHtQVL4gi40ypHjNEArZbTTWj7DIg9qzrl2nJJxPX0NsZ6afJMibpfvScCgC92zSqQNU7CN75;
                        Float var78 = (Float)var77.getValue();
                        double var80 = 0.2873 * var78.floatValue() * var8;
                        boolean var79 = false;
                        double var84 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var79, var80
                        );
                        double var82 = var107;
                        this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = Math.max(var82, var84);
                        int var86 = -1661869041;
                        double var2;
                        double var4;
                        if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var86)) {
                           var2 = 0.0;
                           var4 = 0.0;
                        } else {
                           ClientPlayerEntity var103 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           float var88 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
                           ClientPlayerEntity var87 = var103;
                           var102 = var87.getYaw(var88);
                           double var91 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
                           Input var90 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
                           float var89 = var102;
                           double[] var9 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                              var89, var90, var91
                           );
                           var2 = var9[0];
                           var4 = var9[1];
                        }

                        MioType1362 var93 = var1;
                        Vec3d var105 = var93.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4();
                        double var99 = var4;
                        double var97 = var6;
                        double var95 = var2;
                        Vec3d var94 = var105;
                        MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var94, var95, var97, var99
                        );
                        int var101 = -1661869041;
                        if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var101)) {
                           this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU++;
                        }

                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
