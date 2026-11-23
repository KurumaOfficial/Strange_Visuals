package me.mioclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;

public class StepModule extends Module {
   private static HoleSnapModule m$$VtPNFwER5NlgRPk0s9Y11MVu2LJ8ER4KtCohkitnoqJWCphguVGV3M24c8dz2ANIXH6wRELS0XmaoqlFc8LbzTgW56ttC24xS;
   private MioType0042 m$$yfLC0oJQIH8psNzWOv7iCZF7fguBO0tdKBJ70G9hwLhkI8xzQUlObe7DKVbccGSyPLwmg9jWP0fgVO9OpHw9yoIVehO3M7rlL;
   private MioType0042 m$$0dOIyNCnKamDMutMiaNTuW5SZY2YbcoVqEoIhHqVjmGfO5T8C0pNWsvD5U2drPAYCW8EMZ9a0qs59nuWJS3Iy2wIhIx0OTlf2;
   private MioType0042 m$$yZrK7gwuSkG9FJk6OiKxNooGR919bm5tTRir77otp94bIi4P44K4HEUnp1jn33nYHsRiIsaOxq78SxEei6dw1MksMvp4RLQZj;
   private MioType0042 m$$c7Nr4CgflrOdAzDRpjc8mikDcUNf7wR9mJ3NVckgkJw23ScBaVipIB6H1jSM6MhxykagqXZhEVehSyrre9lGuAqJRhx8aNFYS;
   private MioType0042 m$$DIl7Q3CWTaxVNxrRKMUpguqf4tEAMn9ulHwggYo1TsCOixHJN9ugdvkQK4sBBleEkq0kb0WC51Zd0rXRbUnHvLO8POoFDE8Bf;
   private boolean m$$KPbn86OzQo4LoOeLlV38cwhmEnYrgHN9Zuacg3ZmVemng9f7bESPjlL5RGaucXX5sqVmc9u0G1xrf64Q3Jwpa5caob80msRZi;
   private int m$$H7klonq3Kjzc3VfzZICLbiE2Vjw2xSzF4cj4vPhqIaHCYSEfnASaPxrnzbwU0mQ6S3B9dbLSMGnQqDjQi7BQhwJyQa2RYoqwV;

   public StepModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      StepModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$H7klonq3Kjzc3VfzZICLbiE2Vjw2xSzF4cj4vPhqIaHCYSEfnASaPxrnzbwU0mQ6S3B9dbLSMGnQqDjQi7BQhwJyQa2RYoqwV = 0;
   }

   @Override
   public void onDisable() {
      this.m$$KPbn86OzQo4LoOeLlV38cwhmEnYrgHN9Zuacg3ZmVemng9f7bESPjlL5RGaucXX5sqVmc9u0G1xrf64Q3Jwpa5caob80msRZi = false;
      this.m$$H7klonq3Kjzc3VfzZICLbiE2Vjw2xSzF4cj4vPhqIaHCYSEfnASaPxrnzbwU0mQ6S3B9dbLSMGnQqDjQi7BQhwJyQa2RYoqwV = 0;
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$yfLC0oJQIH8psNzWOv7iCZF7fguBO0tdKBJ70G9hwLhkI8xzQUlObe7DKVbccGSyPLwmg9jWP0fgVO9OpHw9yoIVehO3M7rlL;
      return MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var1.getValue());
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      if (this.m$$H7klonq3Kjzc3VfzZICLbiE2Vjw2xSzF4cj4vPhqIaHCYSEfnASaPxrnzbwU0mQ6S3B9dbLSMGnQqDjQi7BQhwJyQa2RYoqwV > 0) {
         MioType1494 var10000 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
         int var2 = 1396976350;
         BlockPos var10001 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var2);
         int var5 = 28274283;
         BlockPos var4 = var10001;
         MioType1494 var3 = var10000;
         if (var3.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var4, var5)) {
            MioType0042 var6 = this.m$$yZrK7gwuSkG9FJk6OiKxNooGR919bm5tTRir77otp94bIi4P44K4HEUnp1jn33nYHsRiIsaOxq78SxEei6dw1MksMvp4RLQZj;
            Boolean var7 = (Boolean)var6.getValue();
            if (var7) {
               StepModule var8 = this;
               var8.disable();
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      this.m$$KPbn86OzQo4LoOeLlV38cwhmEnYrgHN9Zuacg3ZmVemng9f7bESPjlL5RGaucXX5sqVmc9u0G1xrf64Q3Jwpa5caob80msRZi = false;
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0215 var1) {
      HoleSnapModule var10000 = (HoleSnapModule)NativeBridge.module(HoleSnapModule.class);
      int var6 = 1253958019;
      HoleSnapModule var5 = var10000;
      if (!var5.m$$ImOhXPgB2rloETeFR5Pb3Y5o7UTcJF94iNAnLWdZlIDObCHSYd6pl9OHe6DpuWTIv7k10V9ivRc6hTns4Y2sfviqCHqKI2uue(var6)) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var7).isOnGround()) {
            int var8 = -414119848;
            if (!(MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var8) > 0.0F)
               && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.verticalCollision) {
               MioType0215 var11 = var1;
               if (var11.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
                  MioType0042 var12 = this.m$$0dOIyNCnKamDMutMiaNTuW5SZY2YbcoVqEoIhHqVjmGfO5T8C0pNWsvD5U2drPAYCW8EMZ9a0qs59nuWJS3Iy2wIhIx0OTlf2;
                  Float var13 = (Float)var12.getValue();
                  float var15 = var13;
                  MioType0215 var14 = var1;
                  var14.m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(var15);
               }

               MioType0215 var16 = var1;
               if (var16.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Post) {
                  MioType0215 var17 = var1;
                  double var144 = var17.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK();
                  long var18 = 4603579539098121011L;
                  if (var144 <= 0.6) {
                     StepModule var21 = this;
                     MioType1530 var20 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
                     var20.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var21);
                     return;
                  }

                  MioType0042 var22 = this.m$$yfLC0oJQIH8psNzWOv7iCZF7fguBO0tdKBJ70G9hwLhkI8xzQUlObe7DKVbccGSyPLwmg9jWP0fgVO9OpHw9yoIVehO3M7rlL;
                  if (var22.getValue() == StepModule.MioEnum1371.VANILLA) {
                     this.m$$H7klonq3Kjzc3VfzZICLbiE2Vjw2xSzF4cj4vPhqIaHCYSEfnASaPxrnzbwU0mQ6S3B9dbLSMGnQqDjQi7BQhwJyQa2RYoqwV++;
                     return;
                  }

                  ArrayList var2 = new ArrayList();
                  MioType0042 var23 = this.m$$c7Nr4CgflrOdAzDRpjc8mikDcUNf7wR9mJ3NVckgkJw23ScBaVipIB6H1jSM6MhxykagqXZhEVehSyrre9lGuAqJRhx8aNFYS;
                  Boolean var24 = (Boolean)var23.getValue();
                  if (var24) {
                     int var26 = -1080472425;
                     ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (!MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                        (PlayerEntity)var25, var26
                     )) {
                        MioType1530 var145 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
                        MioType0042 var27 = this.m$$DIl7Q3CWTaxVNxrRKMUpguqf4tEAMn9ulHwggYo1TsCOixHJN9ugdvkQK4sBBleEkq0kb0WC51Zd0rXRbUnHvLO8POoFDE8Bf;
                        Float var28 = (Float)var27.getValue();
                        float var31 = var28;
                        StepModule var30 = this;
                        MioType1530 var29 = var145;
                        var29.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30, var31);
                        this.m$$KPbn86OzQo4LoOeLlV38cwhmEnYrgHN9Zuacg3ZmVemng9f7bESPjlL5RGaucXX5sqVmc9u0G1xrf64Q3Jwpa5caob80msRZi = true;
                     }
                  }

                  this.m$$H7klonq3Kjzc3VfzZICLbiE2Vjw2xSzF4cj4vPhqIaHCYSEfnASaPxrnzbwU0mQ6S3B9dbLSMGnQqDjQi7BQhwJyQa2RYoqwV++;
                  MioType0215 var32 = var1;
                  float var146 = var32.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK();
                  int var33 = 1065353216;
                  if (var146 <= 1.0F) {
                     long var34 = 4601237667291888353L;
                     MioType0215 var36 = var1;
                     double var37 = 0.42 * var36.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK();
                     Double var10001 = var37;
                     long var39 = 4604930618986332160L;
                     MioType0215 var41 = var1;
                     double var42 = 0.75 * var41.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK();
                     Double var45 = var42;
                     Double var44 = var10001;
                     List var47 = List.of(var44, var45);
                     ArrayList var46 = var2;
                     var46.addAll(var47);
                  } else {
                     MioType0215 var48 = var1;
                     double var147 = var48.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK();
                     long var49 = 4609434218613702656L;
                     if (var147 <= 1.5) {
                        long var51 = 4601237667291888353L;
                        double var53 = 0.42;
                        Double var150 = var53;
                        long var55 = 4604930618986332160L;
                        double var57 = 0.75;
                        Double var10002 = var57;
                        long var59 = 4607182418800017408L;
                        double var61 = 1.0;
                        Double var10003 = var61;
                        long var63 = 4607902994740396687L;
                        double var65 = 1.16;
                        Double var10004 = var65;
                        long var67 = 4608218246714312622L;
                        double var69 = 1.23;
                        Double var10005 = var69;
                        long var71 = 4608083138725491507L;
                        double var73 = 1.2;
                        Double var80 = var73;
                        Double var79 = var10005;
                        Double var78 = var10004;
                        Double var77 = var10003;
                        Double var76 = var10002;
                        Double var75 = var150;
                        List var82 = List.of(var75, var76, var77, var78, var79, var80);
                        ArrayList var81 = var2;
                        var81.addAll(var82);
                     } else {
                        MioType0215 var83 = var1;
                        float var148 = var83.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK();
                        MioType0042 var84 = this.m$$0dOIyNCnKamDMutMiaNTuW5SZY2YbcoVqEoIhHqVjmGfO5T8C0pNWsvD5U2drPAYCW8EMZ9a0qs59nuWJS3Iy2wIhIx0OTlf2;
                        Float var85 = (Float)var84.getValue();
                        if (var148 <= var85) {
                           long var86 = 4601237667291888353L;
                           double var88 = 0.42;
                           Double var151 = var88;
                           long var90 = 4605200834963974390L;
                           double var92 = 0.78;
                           Double var154 = var92;
                           long var94 = 4603849755075763241L;
                           double var96 = 0.63;
                           Double var156 = var96;
                           long var98 = 4602768891165194322L;
                           double var100 = 0.51;
                           Double var157 = var100;
                           long var102 = 4606281698874543309L;
                           double var104 = 0.9;
                           Double var158 = var104;
                           long var106 = 4608128174721765212L;
                           double var108 = 1.21;
                           Double var10006 = var108;
                           long var110 = 4609209038632334131L;
                           double var112 = 1.45;
                           Double var10007 = var112;
                           long var114 = 4609118966639786721L;
                           double var116 = 1.43;
                           Double var125 = var116;
                           Double var124 = var10007;
                           Double var123 = var10006;
                           Double var122 = var158;
                           Double var121 = var157;
                           Double var120 = var156;
                           Double var119 = var154;
                           Double var118 = var151;
                           List var127 = List.of(var118, var119, var120, var121, var122, var123, var124, var125);
                           ArrayList var126 = var2;
                           var126.addAll(var127);
                        }
                     }
                  }

                  ArrayList var128 = var2;
                  if (!var128.isEmpty()) {
                     ArrayList var129 = var2;
                     Iterator var3 = var129.iterator();

                     while (true) {
                        Iterator var130 = var3;
                        if (!var130.hasNext()) {
                           break;
                        }

                        Iterator var131 = var3;
                        Double var4 = (Double)var131.next();
                        ClientPlayerEntity var132 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        double var149 = ((Entity)var132).getX();
                        ClientPlayerEntity var133 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        double var152 = ((Entity)var133).getY();
                        Double var134 = var4;
                        var152 += var134;
                        ClientPlayerEntity var135 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        double var155 = ((Entity)var135).getZ();
                        ClientPlayerEntity var136 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        boolean var143 = ((Entity)var136).isOnGround();
                        double var141 = var155;
                        double var139 = var152;
                        double var137 = var149;
                        MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var137, var139, var141, var143
                        );
                     }
                  }
               }

               return;
            }
         }

         StepModule var10 = this;
         MioType1530 var9 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
         var9.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var10);
      }
   }

   public boolean m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj(int var1) {
      return this.m$$KPbn86OzQo4LoOeLlV38cwhmEnYrgHN9Zuacg3ZmVemng9f7bESPjlL5RGaucXX5sqVmc9u0G1xrf64Q3Jwpa5caob80msRZi;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Step";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to step up blocks without jumping.";
   }

   public enum MioEnum1371 implements MioContract1193 {
      VANILLA("Vanilla"),
      NORMAL("Normal");

      private final String m$$22lOyXZLVNy2crBeTljdGBAPr5oqqKge6HpP20OI0xEwQVdvzeFVO3TCHLOn1u4JloSx9rWuRrEykUufZsMV2n3H2Kv56KOuV;

      MioEnum1371(String var3) {
         this.m$$22lOyXZLVNy2crBeTljdGBAPr5oqqKge6HpP20OI0xEwQVdvzeFVO3TCHLOn1u4JloSx9rWuRrEykUufZsMV2n3H2Kv56KOuV = var3;
      }

      @Override
      public String getName() {
         return this.m$$22lOyXZLVNy2crBeTljdGBAPr5oqqKge6HpP20OI0xEwQVdvzeFVO3TCHLOn1u4JloSx9rWuRrEykUufZsMV2n3H2Kv56KOuV;
      }

      // $VF: synthetic method
      private static StepModule.MioEnum1371[] m$$NiXmTdW1arZLFwps8wwzKZSdhDxlc6mkY8Q6U7kfgTxNvPoXRnQC4ugzI7kkENFgH8x6e7fuWhK5J3gEnUrUm5qz5eTbXdZTM() {
         return new StepModule.MioEnum1371[]{VANILLA, NORMAL};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private StepModule m$$w4Tan4o4qsw3GHwh9WMeAVKWgKIkpNR6CZkP9HGFJhAfpga95cJtOCLlSyHDoqv1KM6sIHGv9LaLUoTlg9jcE3oo398bpjFT1;

      public VisibilityRule01(StepModule var1) {
         this.m$$w4Tan4o4qsw3GHwh9WMeAVKWgKIkpNR6CZkP9HGFJhAfpga95cJtOCLlSyHDoqv1KM6sIHGv9LaLUoTlg9jcE3oo398bpjFT1 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$w4Tan4o4qsw3GHwh9WMeAVKWgKIkpNR6CZkP9HGFJhAfpga95cJtOCLlSyHDoqv1KM6sIHGv9LaLUoTlg9jcE3oo398bpjFT1.m$$yfLC0oJQIH8psNzWOv7iCZF7fguBO0tdKBJ70G9hwLhkI8xzQUlObe7DKVbccGSyPLwmg9jWP0fgVO9OpHw9yoIVehO3M7rlL;
         return var2.getValue() == StepModule.MioEnum1371.NORMAL;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private StepModule m$$iSwZkdHWT7WGQ7QpD8OX0YMbB9cL3htUaNkqiBONE3JFBtJQRNTk3f5BLwBGTCi84KxsGDgUvV42XAPfddbJ0IziC2nlyQgBY;

      public VisibilityRule02(StepModule var1) {
         this.m$$iSwZkdHWT7WGQ7QpD8OX0YMbB9cL3htUaNkqiBONE3JFBtJQRNTk3f5BLwBGTCi84KxsGDgUvV42XAPfddbJ0IziC2nlyQgBY = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$iSwZkdHWT7WGQ7QpD8OX0YMbB9cL3htUaNkqiBONE3JFBtJQRNTk3f5BLwBGTCi84KxsGDgUvV42XAPfddbJ0IziC2nlyQgBY.m$$yfLC0oJQIH8psNzWOv7iCZF7fguBO0tdKBJ70G9hwLhkI8xzQUlObe7DKVbccGSyPLwmg9jWP0fgVO9OpHw9yoIVehO3M7rlL;
         if (var2.getValue() == StepModule.MioEnum1371.NORMAL) {
            int var4 = 298435390;
            MioType0042 var3 = this.m$$iSwZkdHWT7WGQ7QpD8OX0YMbB9cL3htUaNkqiBONE3JFBtJQRNTk3f5BLwBGTCi84KxsGDgUvV42XAPfddbJ0IziC2nlyQgBY.m$$c7Nr4CgflrOdAzDRpjc8mikDcUNf7wR9mJ3NVckgkJw23ScBaVipIB6H1jSM6MhxykagqXZhEVehSyrre9lGuAqJRhx8aNFYS;
            if (var3.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
