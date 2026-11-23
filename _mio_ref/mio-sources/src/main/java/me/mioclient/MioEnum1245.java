package me.mioclient;

import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public enum MioEnum1245 implements MioContract1193 {
   PLAIN("Plain") {
      @Override
      public Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         SpeedMineModule var1, Box var2, float var3
      ) {
         return var2;
      }
   },
   IN("In") {
      @Override
      public Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         SpeedMineModule var1, Box var2, float var3
      ) {
         float var4 = 1.0F - var3;
         Box var12 = var2;
         double var13 = var12.getLengthX();
         double var5 = Math.abs(var13);
         Box var15 = var2;
         double var16 = var15.getLengthY();
         double var7 = Math.abs(var16);
         Box var18 = var2;
         double var19 = var18.getLengthZ();
         double var9 = Math.abs(var19);
         Box var21 = var2;
         Vec3d var11 = var21.getCenter();
         double var10003 = var4 * var5 / 2.0;
         double var10004 = var4 * var7 / 2.0;
         double var27 = var4 * var9 / 2.0;
         double var25 = var10004;
         double var23 = var10003;
         Vec3d var22 = var11;
         Vec3d var10002 = var22.subtract(var23, var25, var27);
         var10004 = var4 * var5 / 2.0;
         double var10005 = var4 * var7 / 2.0;
         double var34 = var4 * var9 / 2.0;
         double var32 = var10005;
         double var30 = var10004;
         Vec3d var29 = var11;
         return new Box(var10002, var29.add(var30, var32, var34));
      }
   },
   OUT("Out") {
      @Override
      public Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         SpeedMineModule var1, Box var2, float var3
      ) {
         Box var11 = var2;
         double var12 = var11.getLengthX();
         double var4 = Math.abs(var12);
         Box var14 = var2;
         double var15 = var14.getLengthY();
         double var6 = Math.abs(var15);
         Box var17 = var2;
         double var18 = var17.getLengthZ();
         double var8 = Math.abs(var18);
         Box var20 = var2;
         Vec3d var10 = var20.getCenter();
         double var10003 = var3 * var4 / 2.0;
         double var10004 = var3 * var6 / 2.0;
         double var26 = var3 * var8 / 2.0;
         double var24 = var10004;
         double var22 = var10003;
         Vec3d var21 = var10;
         Vec3d var10002 = var21.subtract(var22, var24, var26);
         var10004 = var3 * var4 / 2.0;
         double var10005 = var3 * var6 / 2.0;
         double var33 = var3 * var8 / 2.0;
         double var31 = var10005;
         double var29 = var10004;
         Vec3d var28 = var10;
         return new Box(var10002, var28.add(var29, var31, var33));
      }
   },
   INOUT("InOut") {
      @Override
      public Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         SpeedMineModule var1, Box var2, float var3
      ) {
         if (var3 <= MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2) {
            float var7 = var3 * 2.0F;
            Box var6 = var2;
            SpeedMineModule var5 = var1;
            MioEnum1245 var4 = MioEnum1245.IN;
            return var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7);
         } else {
            float var11 = 1.0F - (var3 - 0.5F) * 2.0F;
            Box var10 = var2;
            SpeedMineModule var9 = var1;
            MioEnum1245 var8 = MioEnum1245.IN;
            return var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10, var11);
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   };

   private final String m$$PbIU3br35jFLtI9p2QOE1pf3RIB0xMplZl2OnRZ0NEiQQgknOTuuAsbd3SWflg4kv2ZE4Nd1cswEoRr02elmeAOUbclb7vWBe;

   MioEnum1245(String var3) {
      this.m$$PbIU3br35jFLtI9p2QOE1pf3RIB0xMplZl2OnRZ0NEiQQgknOTuuAsbd3SWflg4kv2ZE4Nd1cswEoRr02elmeAOUbclb7vWBe = var3;
   }

   @Override
   public String getName() {
      return this.m$$PbIU3br35jFLtI9p2QOE1pf3RIB0xMplZl2OnRZ0NEiQQgknOTuuAsbd3SWflg4kv2ZE4Nd1cswEoRr02elmeAOUbclb7vWBe;
   }

   public Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(SpeedMineModule var1, Box var2, float var3) {
      return null;
   }

   // $VF: synthetic method
   private static MioEnum1245[] m$$DBjKTpDxKujtHr3WXzUhpUcreUpQSjuEh6aheQpjkmpsyT9IGDJKn7CBie5xBiPbiQf3mUlLUSSF1Hp3DSnzF7jPSXPh609iu() {
      return new MioEnum1245[]{PLAIN, IN, OUT, INOUT};
   }
}
