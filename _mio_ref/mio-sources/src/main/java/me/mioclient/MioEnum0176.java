package me.mioclient;

import java.awt.Color;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.util.math.ColorHelper;

public enum MioEnum0176 {
   PLAYERS,
   FRIEND,
   ENEMY,
   HOSTILES,
   ANIMALS,
   EXP,
   ITEMS;

   public static MioEnum0176 m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(Entity var0) {
      if (var0 instanceof PlayerEntity) {
         int var3 = -586100929;
         Entity var2 = var0;
         MioType0973 var1 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         if (var1.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var2, var3)) {
            return FRIEND;
         }

         int var6 = -1603707580;
         Entity var5 = var0;
         MioType0973 var4 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         return var4.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var5, var6) ? ENEMY : PLAYERS;
      } else {
         if (var0 instanceof ExperienceBottleEntity) {
            return EXP;
         }

         if (var0 instanceof ItemEntity) {
            return ITEMS;
         }

         int var8 = 92497460;
         Entity var7 = var0;
         if (MioType0869.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var7, var8)) {
            return HOSTILES;
         }

         int var10 = -1157208147;
         Entity var9 = var0;
         return MioType0869.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var9, var10) ? ANIMALS : null;
      }
   }

   public int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ESPModule var1) {
      MioType0042 var3 = var1.m$$AmcR3EGDiLdeq7yhMBpc0hbwkigFmcHx3bdMDz8SbURsnmcm7Kp4amlRxjY7UWpOwlQ6DvgCZDrW7BOUiHmAahli3rLWuVJiV;
      Color var4 = (Color)var3.getValue();
      int var2 = var4.hashCode();
      MioEnum0176 var5 = this;

      return switch (var5.ordinal()) {
         case 0 -> var2;
         case 1 -> {
            MioType0042 var6 = var1.m$$CSXZxRZSAkjYiuEvgkyO0gAedmBQSXBYqT1lut1jyqev2JDEfiqcLjqsdIsIWfmM57fJWCw5svp6NSseu7fiswCg3yfMJKueD;
            Boolean var7 = (Boolean)var6.getValue();
            if (var7) {
               int var9 = 657490376;
               MioType0973 var8 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               Color var10 = var8.m$$lqMQkpOJePlf0jJQeNqSsa5OjP4BOtG2kx4ah5r8OXPtZwJACdgDxWq3amagjZhomxfRMV15kEBXVazyCGCNQvziUC0pDADXi(var9);
               yield var10.hashCode();
            } else {
               yield var2;
            }
         }
         case 2 -> {
            MioType0042 var11 = var1.m$$CSXZxRZSAkjYiuEvgkyO0gAedmBQSXBYqT1lut1jyqev2JDEfiqcLjqsdIsIWfmM57fJWCw5svp6NSseu7fiswCg3yfMJKueD;
            Boolean var12 = (Boolean)var11.getValue();
            if (var12) {
               int var14 = -576214381;
               MioType0973 var13 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               Color var15 = var13.m$$hQUbYtrYprNqGLnSSrRqPTAesNrFi54zf5bD7NmzCEafolqVj0bDKV5e3ZZAPMYri5LRrUAtjvFYOMl5ZX1je7Hf1RV0PHOVJ(var14);
               yield var15.hashCode();
            } else {
               yield var2;
            }
         }
         case 3 -> {
            MioType0042 var16 = var1.m$$Sy1zxJE3xA2ExAD8N8UcNc3xtEahnN7RCFTn2hxDdxGbRITfuKy1bXFDlMePn3jDeawy1KyOU5phlTB9OITEYC4BlyjprWo6G;
            Color var17 = (Color)var16.getValue();
            yield var17.hashCode();
         }
         case 4 -> {
            MioType0042 var18 = var1.m$$aYZkhHoSFq0PTtqw0RFYGxa8YEYeKzAyv4JN42E8HWJqiV2aVlzQ57qw5ZkS6Fr8hLEvep6Blw6uPJExufqOrwXj0HOpZan5t;
            Color var19 = (Color)var18.getValue();
            yield var19.hashCode();
         }
         case 5 -> {
            MioType0042 var20 = var1.m$$pE16EXPrH2VOXx2wpgggTzPqva73kOrs4RjPynoTJaffO3wxvhi24m6uhB8rJUtZXfqRrunPBXiBmMmUkKFuG2OhI9jIJnJtO;
            Color var21 = (Color)var20.getValue();
            yield var21.hashCode();
         }
         case 6 -> {
            MioType0042 var22 = var1.m$$I25bYn9GPbIInTcSSqZXYncrci1kUtK3SDfWoFvw4QJjv9tRiQflNH59YZToqsKzN6dvRjcDQYikASUzBJx81iPI24R8hmNpQ;
            Color var23 = (Color)var22.getValue();
            yield var23.hashCode();
         }
         default -> throw new MatchException(null, null);
      };
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(ESPModule var1) {
      MioEnum0176 var2 = this;

      return switch (var2.ordinal()) {
         case 0, 1, 2 -> {
            MioType0042 var3 = var1.m$$Mt7TTgkLUCft3IeVKQ5wDT8zCDK36iGGeN4LFbbSwaisvAZXUA2QtU9B2meBkgf9SommKDJoVReCvMgw49KITZaJETQqeSjnc;
            Boolean var4 = (Boolean)var3.getValue();
            yield var4;
         }
         case 3 -> {
            MioType0042 var5 = var1.m$$TnkHkVA9WjTMp4QPBOAQCpeWr1ILxr2Oay9BVdZ2IxvCtrFd3iwYMmS1GAxEtRMIITnrUXhbJtqSYZsEY4ZKJY4YvFf3SRcE8;
            Boolean var6 = (Boolean)var5.getValue();
            yield var6;
         }
         case 4 -> {
            MioType0042 var7 = var1.m$$Jnt9cPD7I42I5PfrOE37jNfWTwFDqGl4hV0oXtDsdzyrEXb2Tq9KgEufHiBnlzHqxFiBcg87l4f9f37xDyAPbbnSjunToNAWg;
            Boolean var8 = (Boolean)var7.getValue();
            yield var8;
         }
         case 5 -> {
            MioType0042 var9 = var1.m$$WKpfFJCP0GpC231NTn21nshBYOGh5Gvp9vqf8t6zxVUGiI4yLI7n3T4yHj4tIoSD8GpvrlSRcA1kFpAeP939rjAUq3zpHaHX6;
            Boolean var10 = (Boolean)var9.getValue();
            yield var10;
         }
         case 6 -> {
            MioType0042 var11 = var1.m$$6tcNbUlrOJ332TzS003rhmgC0w21tvPADFWWn1UDSyVxNLKjUqieZASO9MvCL0uxKWy4PkU7XrQvR5bFXIjQR4xivu8cLyBqz;
            Boolean var12 = (Boolean)var11.getValue();
            if (var12) {
               MioType0042 var13 = var1.m$$oRvB1CegHiHKIacZv1khKZZpCvYa0VOe9e7zXVDiKK6FxXcATj36lc9aG57XPz6f4UI1zxxOMjLJBrTkn35Aphk4mqpnC8Fay;
               if (var13.getValue() != MioEnum1179.TEXT) {
                  yield true;
               }
            }

            yield false;
         }
         default -> throw new MatchException(null, null);
      };
   }

   public int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ESPModule var1, MioType0042 var2) {
      MioType0042 var3 = var2;
      Float var4 = (Float)var3.getValue();
      float var10000 = var4;
      ESPModule var6 = var1;
      MioEnum0176 var5 = this;
      int var8 = var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
      float var7 = var10000;
      return ColorHelper.withAlpha(var7, var8);
   }

   // $VF: synthetic method
   private static MioEnum0176[] m$$DIhj4xEbNMydmF2z0JHJPZz3vi07dgvXz1MHfvXOmFYqoUzvMiA7V9iAiouWThsYU2IENgBI4Y63xcUEM7MJ5QuBWJXBIO1wi() {
      return new MioEnum0176[]{PLAYERS, FRIEND, ENEMY, HOSTILES, ANIMALS, EXP, ITEMS};
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
