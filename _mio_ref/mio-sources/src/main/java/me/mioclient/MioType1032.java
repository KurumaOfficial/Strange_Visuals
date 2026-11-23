package me.mioclient;

import me.mioclient.mixin.MioContract1924;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public class MioType1032 extends MioType0207 {
   private static ObstaclePasserModule m$$meIvH5Z7DKK5DLV5bP6lAO4CzWTUY0b2iUo3tsp6IjcwAy60Uc7DSE2wrE3zuid71WECWLcDMZ7Kcp9lLldtyaEX6fdgtqG5x;
   private static FireworksModule m$$FCpfWjZyWbQAgBmz7PpAeQGcp8ZKQSxf4RJDsVVTlT8lisTryxcFmzAAKglaqmrBs8N0yEozn7o5BonzhBS3lanUceQuH8KRZ;
   private static AutoMaceModule m$$NttYmg1BXI3wVVVGSwLXA5dZcnap0R48S2RcZYwMAansyrG9gG5bf8nF3TunswHPpNaPZ6uTQKwri9XaIrUuNJCc5FoDSMJrZ;
   private Vec3d m$$EPmkaSn8SjYwdRjMxuqpkKod8fPnKVedAyTMv0MhSBQIEHOtpdKhK1Epg5Df3kBEaQLZ9lcmosXT5CRscDcfUVq6BkPDosQPL = Vec3d.ZERO;
   private int m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK;
   private double m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
   private long m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i;
   private long m$$X2i0DAexMNI2Xu7in0bEme4qeFLuXxSdJ5XO0uWUo9kwk3uwvgEchrabm2qo9vsQywDuGDzUzljeM7tSivM5YPIQJC4EVVeew;
   private boolean m$$URfOzdSpEp5Rs42l9iLXvYOFWuPKYtjSmgT86YhSA6R6QXxpzfPzlDtwDriYYtDlA2O7jWmj4ISeKrDUuocxwgSi7LASb5fIX;
   private boolean m$$UkmpfB7avhgxMFfdzQysPij3tIvk3t1zRcjtJHBqM4Hep0fQNpHnNG34O9jtgk9rFU3CgqhB4Zu4KZlzE1PcqvMuOgxK91sx7;
   private int m$$MwJhulP0mdgWPQG8jy46RD0MDPiicSaZkLnvSQsRUzQ43IOOylxQFr0gM1fTqbcipiwCL4XHuWyfQPuPf3kIQTRhe3ZECfQe6;
   private static int protectionSeed = -273618678;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType1032(ElytraFlyModule var1) {
      super(var1);
   }

   @Override
   public void onEnable() {
      this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = 0.0;
      this.m$$X2i0DAexMNI2Xu7in0bEme4qeFLuXxSdJ5XO0uWUo9kwk3uwvgEchrabm2qo9vsQywDuGDzUzljeM7tSivM5YPIQJC4EVVeew = this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var4 = -1689524032;
      ElytraFlyModule var3 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
      if (!var3.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var4)) {
         this.m$$X2i0DAexMNI2Xu7in0bEme4qeFLuXxSdJ5XO0uWUo9kwk3uwvgEchrabm2qo9vsQywDuGDzUzljeM7tSivM5YPIQJC4EVVeew = System.currentTimeMillis();
      }

      PlayerInput var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
      if (!var5.jump()) {
         PlayerInput var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
         if (!var6.sneak()) {
            this.m$$X2i0DAexMNI2Xu7in0bEme4qeFLuXxSdJ5XO0uWUo9kwk3uwvgEchrabm2qo9vsQywDuGDzUzljeM7tSivM5YPIQJC4EVVeew = System.currentTimeMillis();
         }
      }

      PlayerInput var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
      if (var7.jump()) {
         int var9 = -1689524032;
         ElytraFlyModule var8 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         if (var8.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var9)) {
            if (!this.m$$URfOzdSpEp5Rs42l9iLXvYOFWuPKYtjSmgT86YhSA6R6QXxpzfPzlDtwDriYYtDlA2O7jWmj4ISeKrDUuocxwgSi7LASb5fIX) {
               MioType0042 var10 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
               if (var10.getValue() == ElytraFlyModule.MioEnum0820.MANUAL) {
                  ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var10000 = ((Entity)var11).getYaw();
                  int var12 = 1188683144;
                  Input var10001 = MioType0172.m$$OAJeKimWntwdeHKCMkJRhNlDq3bhz0P8PPjtKdgUhZokmwQSp1xSM5Sq72dODEerIWrsSccbuhsOvao2ZUU0LGuz90pc9HAZm(var12);
                  double var15 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
                  Input var14 = var10001;
                  float var13 = var10000;
                  double[] var2 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var13, var14, var15
                  );
                  double var24 = var2[0];
                  double var22 = var2[1];
                  double var20 = 0.0;
                  double var18 = var24;
                  ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ((Entity)var17).addVelocity(var18, var20, var22);
               }
            }

            this.m$$URfOzdSpEp5Rs42l9iLXvYOFWuPKYtjSmgT86YhSA6R6QXxpzfPzlDtwDriYYtDlA2O7jWmj4ISeKrDUuocxwgSi7LASb5fIX = true;
            return;
         }
      }

      this.m$$URfOzdSpEp5Rs42l9iLXvYOFWuPKYtjSmgT86YhSA6R6QXxpzfPzlDtwDriYYtDlA2O7jWmj4ISeKrDUuocxwgSi7LASb5fIX = false;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      int var9 = -1689524032;
      ElytraFlyModule var8 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
      if (var8.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var9)) {
         int var11 = -1927470270;
         ElytraFlyModule var10 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         if (!var10.m$$F51AJnME1j7QWO4sXApfPknVqY2Hrr6h8wBa9cgxi4oYcheQEFlNzWqvkXY6ifz1KmcVmylZ78K2KooyZLTb3gXIGZMaUqSeN(var11)) {
            int var13 = 568348518;
            MioType1032 var12 = this;
            if (var12.m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb(var13)) {
               int var15 = -196660666;
               MioType1032 var14 = this;
               if (!var14.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var15)) {
                  int var16 = -1661869041;
                  if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var16)) {
                     this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
                  }

                  MioType0042 var17 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$FvPkjm2EbWQ975kMBTXzyyboBcWwsdzNTTiPjrUns5oAkf9Tu1KswsaGpw4v1myhwzHm99B1c4oRccvwHYEShG8JstkcVaBEB;
                  Float var18 = (Float)var17.getValue();
                  float var2 = var18;
                  MioType0042 var19 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$poxdbws0ki83SglPwbR1Uhg69TWSwCRvkqJ6PcEBUsvTn4BjAvwQogw38F2dNKjdKx4NIHxinlSPYo86ajFnRMKySHuTTuW6y;
                  Boolean var20 = (Boolean)var19.getValue();
                  if (var20) {
                     MioType0042 var21 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$UIKb97YpDuDAqF4SOyMGvuExhMPt1LBjdSJM4Pm8EVxhZGSvH91K2wNkXGMdK2joyHdzzDYFRWb9CDFUljT46Qtrkfv4OETOK;
                     Float var22 = (Float)var21.getValue();
                     double var10001 = var22.floatValue();
                     MioType0042 var23 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$teQuzGrXPCKk22yXY1E0o4osgGKzmsJpEr3fVKGMhMs8SaWEYz55p9HtUkA2KAxXqEkFpM8u0fGI9OET8KdXJ0nhU4yrZbadw;
                     Float var24 = (Float)var23.getValue();
                     double var10002 = var24.floatValue();
                     MioType0042 var25 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$yRgXZh9At5i6bM4zVS8CvkXtMSlg1b3VSatVo4LjTxDTbFOTJ3vXrBGvGAH6GKpfaNi9PipHF9d2Gide2fcQGz4rohOyk1ito;
                     Float var26 = (Float)var25.getValue();
                     double var10003 = var26.floatValue();
                     long var33 = this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i;
                     double var31 = var10003;
                     double var29 = var10002;
                     double var27 = var10001;
                     this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = (float)MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var27, var29, var31, var33
                     );
                     double var10000 = var2;
                     MioType0042 var35 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$rsx1Ff96icUaZGoLtnRmZbvoTeIpqKyITABILLzOqfkV4MCXOnELl1wmMJ9OOibG0nGKRWN3EjBx9PJr6HRkYESeI1Vckmud9;
                     Float var36 = (Float)var35.getValue();
                     var10001 = var36.floatValue();
                     MioType0042 var37 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$yRgXZh9At5i6bM4zVS8CvkXtMSlg1b3VSatVo4LjTxDTbFOTJ3vXrBGvGAH6GKpfaNi9PipHF9d2Gide2fcQGz4rohOyk1ito;
                     Float var38 = (Float)var37.getValue();
                     var10002 = var38.floatValue();
                     long var45 = this.m$$X2i0DAexMNI2Xu7in0bEme4qeFLuXxSdJ5XO0uWUo9kwk3uwvgEchrabm2qo9vsQywDuGDzUzljeM7tSivM5YPIQJC4EVVeew;
                     double var43 = var10002;
                     double var41 = var10001;
                     double var39 = var10000;
                     var2 = (float)MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var39, var41, var43, var45
                     );
                  } else {
                     MioType0042 var47 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$UIKb97YpDuDAqF4SOyMGvuExhMPt1LBjdSJM4Pm8EVxhZGSvH91K2wNkXGMdK2joyHdzzDYFRWb9CDFUljT46Qtrkfv4OETOK;
                     Float var48 = (Float)var47.getValue();
                     this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = var48.floatValue();
                  }

                  double var196 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
                  FireworksModule var209 = (FireworksModule)NativeBridge.module(FireworksModule.class);
                  int var51 = 1518433247;
                  boolean var50 = false;
                  FireworksModule var49 = var209;
                  this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = var196
                     + var49.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var50, var51);
                  if (this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK == 0) {
                     PlayerInput var52 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
                     if (var52.jump()) {
                        MioType0042 var53 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
                        if (var53.getValue() == ElytraFlyModule.MioEnum0820.STRICT) {
                           long var54 = 4611686018427387904L;
                           if (this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR >= 2.0) {
                              long var56 = 4611686018427387904L;
                              this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = 2.0;
                           }
                        }
                     }

                     double var59 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
                     MioType1362 var58 = var1;
                     double[] var3 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var58, var59
                     );
                     AutoMaceModule var61 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
                     if (var61.isToggled()) {
                        AutoMaceModule var181 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
                        int var63 = -630469948;
                        AutoMaceModule var62 = var181;
                        if (var62.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ(var63)) {
                           var181 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
                           int var65 = -1765296755;
                           AutoMaceModule var64 = var181;
                           float[] var4 = var64.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q(var65);
                           var181 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
                           int var67 = 843163845;
                           AutoMaceModule var66 = var181;
                           Entity var5 = var66.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(var67);
                           var181 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
                           int var69 = -1312794582;
                           AutoMaceModule var68 = var181;
                           float var6;
                           if (var68.m$$RwiKpY35cv4d6LGi7wQQsf3AxBQRU1b6msKsBsy32jJn3uKiC82aQDXnpwXxUGLhH93pcTN3xQmLNLsi5okKK1jkXYsedbDAS(var69)) {
                              Entity var70 = var5;
                              Vec3d var185 = var70.getEntityPos();
                              ClientPlayerEntity var71 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              Vec3d var197 = ((Entity)var71).getEntityPos();
                              int var74 = -701744804;
                              Vec3d var73 = var197;
                              Vec3d var72 = var185;
                              float var186 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                                 var72, var73, var74
                              );
                              int var75 = 1065353216;
                              float var77 = 1.0F;
                              float var76 = var186;
                              var6 = Math.min(var76, var77);
                           } else {
                              int var78 = 1065353216;
                              var6 = 1.0F;
                           }

                           float var187;
                           if (var4[1] >= 0.0F) {
                              int var79 = 1065353216;
                              var187 = 1.0F;
                           } else {
                              int var80 = 1065353216;
                              float var198 = -var4[1];
                              int var81 = 1119092736;
                              var187 = 1.0F - var198 / 90.0F;
                           }

                           float var7 = var187;
                           float var188 = var4[0];
                           int var82 = 1188683144;
                           Input var199 = MioType0172.m$$OAJeKimWntwdeHKCMkJRhNlDq3bhz0P8PPjtKdgUhZokmwQSp1xSM5Sq72dODEerIWrsSccbuhsOvao2ZUU0LGuz90pc9HAZm(
                              var82
                           );
                           double var210 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR * var7;
                           double var85 = var6;
                           double var83 = var210;
                           double var89 = Math.min(var83, var85);
                           Input var88 = var199;
                           float var87 = var188;
                           var3 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                              var87, var88, var89
                           );
                           var196 = var3[0];
                           double var94 = var3[1];
                           double var92 = var196;
                           MioType1362 var91 = var1;
                           var91.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var92, var94);
                        }
                     }

                     ClientPlayerEntity var189 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     var196 = var3[0];
                     ClientPlayerEntity var96 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     double var102 = var3[1];
                     double var100 = ((Entity)var96).getVelocity().y;
                     double var98 = var196;
                     ClientPlayerEntity var97 = var189;
                     ((Entity)var97).setVelocity(var98, var100, var102);
                     ClientPlayerEntity var104 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     this.m$$EPmkaSn8SjYwdRjMxuqpkKod8fPnKVedAyTMv0MhSBQIEHOtpdKhK1Epg5Df3kBEaQLZ9lcmosXT5CRscDcfUVq6BkPDosQPL = ((Entity)var104).getVelocity();
                     if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 4 == 0) {
                        MioType1362 var105 = var1;
                        var196 = var105.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb();
                        long var106 = 4547007122018943789L;
                        double var109 = var196 - 1.0E-4;
                        MioType1362 var108 = var1;
                        var108.setY(var109);
                        ClientPlayerEntity var111;
                        var189 = var111 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        Vec3d var203 = ((Entity)var111).getVelocity();
                        long var112 = -4676364914835832019L;
                        double var119 = 0.0;
                        double var117 = -1.0E-4;
                        double var115 = 0.0;
                        Vec3d var114 = var203;
                        Vec3d var122 = var114.add(var115, var117, var119);
                        ClientPlayerEntity var121 = var189;
                        ((Entity)var121).setVelocity(var122);
                     }
                  }

                  PlayerInput var123 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
                  boolean var179 = var123.jump();
                  PlayerInput var124 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
                  boolean var180 = var124.sneak();
                  if (this.m$$UkmpfB7avhgxMFfdzQysPij3tIvk3t1zRcjtJHBqM4Hep0fQNpHnNG34O9jtgk9rFU3CgqhB4Zu4KZlzE1PcqvMuOgxK91sx7) {
                     var179 = this.m$$MwJhulP0mdgWPQG8jy46RD0MDPiicSaZkLnvSQsRUzQ43IOOylxQFr0gM1fTqbcipiwCL4XHuWyfQPuPf3kIQTRhe3ZECfQe6 > 0;
                     var180 = this.m$$MwJhulP0mdgWPQG8jy46RD0MDPiicSaZkLnvSQsRUzQ43IOOylxQFr0gM1fTqbcipiwCL4XHuWyfQPuPf3kIQTRhe3ZECfQe6 < 0;
                     this.m$$UkmpfB7avhgxMFfdzQysPij3tIvk3t1zRcjtJHBqM4Hep0fQNpHnNG34O9jtgk9rFU3CgqhB4Zu4KZlzE1PcqvMuOgxK91sx7 = false;
                  }

                  if (var179) {
                     MioType0042 var125 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
                     if (var125.getValue() == ElytraFlyModule.MioEnum0820.STRICT) {
                        this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK++;
                     }

                     MioType0042 var126 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
                     if (var126.getValue() == ElytraFlyModule.MioEnum0820.PLAIN) {
                        double var128 = var2;
                        MioType1362 var127 = var1;
                        var127.setY(var128);
                        ClientPlayerEntity var130;
                        ClientPlayerEntity var191 = var130 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        Vec3d var204 = ((Entity)var130).getVelocity();
                        double var133 = var2;
                        Axis var132 = Axis.Y;
                        Vec3d var131 = var204;
                        Vec3d var136 = var131.withAxis(var132, var133);
                        ClientPlayerEntity var135 = var191;
                        ((Entity)var135).setVelocity(var136);
                     } else {
                        MioType0042 var137 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
                        if (var137.getValue() == ElytraFlyModule.MioEnum0820.STRICT) {
                           int var138 = -1661869041;
                           if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var138)) {
                              int var140 = -1998403098;
                              MioType1032 var139 = this;
                              var139.m$$vbEnaBNHzM9C79PWV3HKSGDHgeUNuYbNkPqB7F16Swuoh31eJgNkGA9bRn4IREjSD81SxHGuCYQrdk4toSqoaVok5A1RZSeCg(var140);
                           }
                        }
                     }
                  } else if (var180) {
                     this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = 0;
                     double var142 = -var2;
                     MioType1362 var141 = var1;
                     var141.setY(var142);
                     ClientPlayerEntity var144;
                     ClientPlayerEntity var192 = var144 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     Vec3d var205 = ((Entity)var144).getVelocity();
                     double var147 = -var2;
                     Axis var146 = Axis.Y;
                     Vec3d var145 = var205;
                     Vec3d var150 = var145.withAxis(var146, var147);
                     ClientPlayerEntity var149 = var192;
                     ((Entity)var149).setVelocity(var150);
                  } else {
                     this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = 0;
                     double var152 = 0.0;
                     MioType1362 var151 = var1;
                     var151.setY(var152);
                     ClientPlayerEntity var154;
                     ClientPlayerEntity var193 = var154 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     Vec3d var206 = ((Entity)var154).getVelocity();
                     double var157 = 0.0;
                     Axis var156 = Axis.Y;
                     Vec3d var155 = var206;
                     Vec3d var160 = var155.withAxis(var156, var157);
                     ClientPlayerEntity var159 = var193;
                     ((Entity)var159).setVelocity(var160);
                     if (!m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.verticalCollision) {
                        MioType0042 var161 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$7AXwnVx2RBFlEq1jOm2tEyhJYeOXzPIZG15yiVEzteGNVpCP0wqbNhM3y3g21THCkNA0mjKPSbQnbwMac5SQOI1JzQRlNIFF2;
                        Float var162 = (Float)var161.getValue();
                        if (var162 != 0.0F) {
                           ClientPlayerEntity var163;
                           var193 = var163 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           Vec3d var207 = ((Entity)var163).getVelocity();
                           MioType0042 var164 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$7AXwnVx2RBFlEq1jOm2tEyhJYeOXzPIZG15yiVEzteGNVpCP0wqbNhM3y3g21THCkNA0mjKPSbQnbwMac5SQOI1JzQRlNIFF2;
                           Float var165 = (Float)var164.getValue();
                           double var211 = -var165;
                           double var171 = 0.0;
                           double var169 = var211;
                           double var167 = 0.0;
                           Vec3d var166 = var207;
                           Vec3d var174 = var166.add(var167, var169, var171);
                           ClientPlayerEntity var173 = var193;
                           ((Entity)var173).setVelocity(var174);
                           ClientPlayerEntity var175 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           double var177 = ((Entity)var175).getVelocity().y;
                           MioType1362 var176 = var1;
                           var176.setY(var177);
                        }
                     }
                  }

                  return;
               }
            }

            return;
         }
      }

      this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      int var5 = -196660666;
      MioType1032 var4 = this;
      if (!var4.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var5)) {
         MioType1552.MioType1555 var6 = var1;
         if (var6.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var2) {
            int var8 = -1689524032;
            ElytraFlyModule var7 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
            if (var7.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var8)) {
               int var10 = -1927470270;
               ElytraFlyModule var9 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
               if (var9.m$$F51AJnME1j7QWO4sXApfPknVqY2Hrr6h8wBa9cgxi4oYcheQEFlNzWqvkXY6ifz1KmcVmylZ78K2KooyZLTb3gXIGZMaUqSeN(var10)) {
                  return;
               }

               int var12 = 568348518;
               MioType1032 var11 = this;
               if (!var11.m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb(var12)) {
                  return;
               }

               int var14 = -35457123;
               MioType1032 var13 = this;
               if (var13.m$$CtQsc8s1BFe8kaaNNebJJ7gvNRcnxIjBqF0jgIdmCnltrzlGDXOADnL2P7VI9nd5lKwEvj5tgqzIEhf9ED710UOS3yoWYAJsz(var14)) {
                  MioContract1924 var25 = (MioContract1924)var2;
                  int var16 = 1338608398;
                  MioType1032 var15 = this;
                  var25.setPitch(var15.m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi(var16));
                  return;
               }

               int var17 = -1661869041;
               if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var17)) {
                  return;
               }

               MioType0042 var18 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$4ZuJB8fOwSwg66ayd3tWbpPgEQb1K87ZvdZOzZwVs2dD2GgzwD9TyxN9YuHk4loaO21SlUjFUxWiadRKBcIBKlgUkhsF09utu;
               Boolean var19 = (Boolean)var18.getValue();
               if (var19) {
                  MioContract1924 var10000 = (MioContract1924)var2;
                  MioType0042 var20 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$5jRuOyCZ7HaMwb1cdbvs5dB3uCsbv6wL6Fs09JFxhAIA7MoI2XKIShZA23H2qDeRUqpaSJTERkg4TjdpRqAvqy1IUBYgTKsn8;
                  Float var21 = (Float)var20.getValue();
                  var10000.setPitch(var21);
               }

               if (this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK > 0) {
                  MioContract1924 var24 = (MioContract1924)var2;
                  MioType0042 var22 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$sEVOnZnrtMqeEJr3lHF168B5fYoxGP3JVc6uVqxtfyRTcdoUS73ABDstc3CSQGBcHS6lYo6PtrkvO0VyN7FJsaTGeCSmLn6yq;
                  Float var23 = (Float)var22.getValue();
                  var24.setPitch(-var23);
               }
            }
         }
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      int var3 = -1689524032;
      ElytraFlyModule var2 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
      if (var2.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var3)) {
         int var5 = -1927470270;
         ElytraFlyModule var4 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         if (!var4.m$$F51AJnME1j7QWO4sXApfPknVqY2Hrr6h8wBa9cgxi4oYcheQEFlNzWqvkXY6ifz1KmcVmylZ78K2KooyZLTb3gXIGZMaUqSeN(var5)) {
            int var7 = 568348518;
            MioType1032 var6 = this;
            if (var6.m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb(var7)) {
               MioType0515 var8 = var1;
               if (var8.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
                  int var10 = -196660666;
                  MioType1032 var9 = this;
                  if (var9.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var10)) {
                     return;
                  }

                  int var12 = -35457123;
                  MioType1032 var11 = this;
                  if (var11.m$$CtQsc8s1BFe8kaaNNebJJ7gvNRcnxIjBqF0jgIdmCnltrzlGDXOADnL2P7VI9nd5lKwEvj5tgqzIEhf9ED710UOS3yoWYAJsz(var12)) {
                     int var14 = 1338608398;
                     MioType1032 var13 = this;
                     float var16 = var13.m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi(var14);
                     MioType0515 var15 = var1;
                     var15.setPitch(var16);
                     return;
                  }

                  int var17 = -1661869041;
                  if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var17)) {
                     return;
                  }

                  int var19 = 1551370719;
                  MioType1032 var18 = this;
                  float var21 = var18.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(var19);
                  MioType0515 var20 = var1;
                  var20.setYaw(var21);
                  MioType0042 var22 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$4ZuJB8fOwSwg66ayd3tWbpPgEQb1K87ZvdZOzZwVs2dD2GgzwD9TyxN9YuHk4loaO21SlUjFUxWiadRKBcIBKlgUkhsF09utu;
                  Boolean var23 = (Boolean)var22.getValue();
                  if (var23) {
                     MioType0042 var24 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$5jRuOyCZ7HaMwb1cdbvs5dB3uCsbv6wL6Fs09JFxhAIA7MoI2XKIShZA23H2qDeRUqpaSJTERkg4TjdpRqAvqy1IUBYgTKsn8;
                     Float var25 = (Float)var24.getValue();
                     float var27 = var25;
                     MioType0515 var26 = var1;
                     var26.setPitch(var27);
                  }

                  if (this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK > 0) {
                     MioType0042 var28 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$sEVOnZnrtMqeEJr3lHF168B5fYoxGP3JVc6uVqxtfyRTcdoUS73ABDstc3CSQGBcHS6lYo6PtrkvO0VyN7FJsaTGeCSmLn6yq;
                     Float var29 = (Float)var28.getValue();
                     float var31 = -var29;
                     MioType0515 var30 = var1;
                     var30.setPitch(var31);
                  }

                  return;
               }
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      int var3 = -196660666;
      MioType1032 var2 = this;
      if (!var2.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var3)) {
         int var5 = -1927470270;
         ElytraFlyModule var4 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         if (var4.m$$F51AJnME1j7QWO4sXApfPknVqY2Hrr6h8wBa9cgxi4oYcheQEFlNzWqvkXY6ifz1KmcVmylZ78K2KooyZLTb3gXIGZMaUqSeN(var5)) {
            int var8 = -2001240675;
            boolean var7 = true;
            MioType1739 var6 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
            var6.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var7, var8);
            int var11 = 2142634138;
            boolean var10 = true;
            MioType1739 var9 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
            var9.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var10, var11);
            int var12 = 1065353216;
            int var15 = -412451317;
            float var14 = 1.0F;
            MioType1739 var13 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
            var13.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(var14, var15);
            return;
         }
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1407 var1) {
      int var3 = -1689524032;
      ElytraFlyModule var2 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
      if (var2.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var3)) {
         int var5 = -1927470270;
         ElytraFlyModule var4 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         if (!var4.m$$F51AJnME1j7QWO4sXApfPknVqY2Hrr6h8wBa9cgxi4oYcheQEFlNzWqvkXY6ifz1KmcVmylZ78K2KooyZLTb3gXIGZMaUqSeN(var5)) {
            int var7 = 568348518;
            MioType1032 var6 = this;
            if (var6.m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb(var7)) {
               int var9 = -196660666;
               MioType1032 var8 = this;
               if (var8.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(var9)) {
                  return;
               }

               int var11 = -35457123;
               MioType1032 var10 = this;
               if (var10.m$$CtQsc8s1BFe8kaaNNebJJ7gvNRcnxIjBqF0jgIdmCnltrzlGDXOADnL2P7VI9nd5lKwEvj5tgqzIEhf9ED710UOS3yoWYAJsz(var11)) {
                  int var13 = 1338608398;
                  MioType1032 var12 = this;
                  float var15 = var12.m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi(var13);
                  MioType1407 var14 = var1;
                  var14.setPitch(var15);
               }

               int var16 = -1661869041;
               if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var16)) {
                  return;
               }

               int var18 = 1551370719;
               MioType1032 var17 = this;
               float var20 = var17.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(var18);
               MioType1407 var19 = var1;
               var19.setYaw(var20);
               return;
            }
         }
      }
   }

   private void m$$vbEnaBNHzM9C79PWV3HKSGDHgeUNuYbNkPqB7F16Swuoh31eJgNkGA9bRn4IREjSD81SxHGuCYQrdk4toSqoaVok5A1RZSeCg(int var1) {
      MioType0042 var16 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$sEVOnZnrtMqeEJr3lHF168B5fYoxGP3JVc6uVqxtfyRTcdoUS73ABDstc3CSQGBcHS6lYo6PtrkvO0VyN7FJsaTGeCSmLn6yq;
      Float var17 = (Float)var16.getValue();
      float var10000 = -var17;
      int var18 = (-267302499 ^ var1 << 3) + 15708393 ^ var1;
      int var20 = Integer.reverse(var18) - protectionSeed;
      float var19 = var10000;
      double var2 = MioType1663.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var19, var20);
      Vec3d var4 = this.m$$EPmkaSn8SjYwdRjMxuqpkKod8fPnKVedAyTMv0MhSBQIEHOtpdKhK1Epg5Df3kBEaQLZ9lcmosXT5CRscDcfUVq6BkPDosQPL;
      MioType0042 var21 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$sEVOnZnrtMqeEJr3lHF168B5fYoxGP3JVc6uVqxtfyRTcdoUS73ABDstc3CSQGBcHS6lYo6PtrkvO0VyN7FJsaTGeCSmLn6yq;
      Float var22 = (Float)var21.getValue();
      var10000 = -var22;
      ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var25 = ((Entity)var23).getYaw();
      float var24 = var10000;
      Vec3d var5 = MioType1663.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var24, var25);
      Vec3d var26 = var4;
      double var6 = var26.horizontalLength();
      Vec3d var27 = var5;
      double var8 = var27.horizontalLength();
      Vec3d var28 = var5;
      double var10 = var28.length();
      double var29 = var2;
      double var12 = Math.cos(var29);
      double var84 = var12 * var12;
      long var31 = 4607182418800017408L;
      long var33 = 4600877379321698714L;
      double var37 = var10 / 0.4;
      double var35 = 1.0;
      var12 = var84 * Math.min(var35, var37);
      long var39 = 4590429028186199163L;
      long var41 = -4616189618054758400L;
      long var43 = 4604930618986332160L;
      double var10002 = 0.08 * (-1.0 + var12 * 0.75);
      double var50 = 0.0;
      double var48 = var10002;
      double var46 = 0.0;
      Vec3d var45 = var4;
      var4 = var45.add(var46, var48, var50);
      if (var2 < 0.0 && var8 > 0.0) {
         double var52 = var2;
         double var85 = var6 * -Math.sin(var52);
         long var54 = 4585925428558828667L;
         double var14 = var85 * 0.04;
         double var10001 = -var5.x * var14 / var8;
         long var56 = 4614388178203810202L;
         var10002 = var14 * 3.2;
         double var63 = -var5.z * var14 / var8;
         double var61 = var10002;
         double var59 = var10001;
         Vec3d var58 = var4;
         var4 = var58.add(var59, var61, var63);
      }

      ClientPlayerEntity var86 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      long var65 = 4607092346807469998L;
      long var67 = 4607002274814922588L;
      long var69 = 4607092346807469998L;
      double var76 = 0.99;
      double var74 = 0.98;
      double var72 = 0.99;
      Vec3d var71 = var4;
      Vec3d var79 = var71.multiply(var72, var74, var76);
      ClientPlayerEntity var78 = var86;
      ((Entity)var78).setVelocity(var79);
      ClientPlayerEntity var80 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      this.m$$EPmkaSn8SjYwdRjMxuqpkKod8fPnKVedAyTMv0MhSBQIEHOtpdKhK1Epg5Df3kBEaQLZ9lcmosXT5CRscDcfUVq6BkPDosQPL = ((Entity)var80).getVelocity();
   }

   private float m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10000 = ((Entity)var3).getYaw();
      long var4 = 4607182418800017408L;
      double var8 = 1.0;
      Input var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
      float var6 = var10000;
      double[] var2 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7, var8);
      double var16 = var2[1];
      double var12 = var2[0];
      double var10 = var16;
      double var14 = Math.atan2(var10, var12);
      return (float)(Math.toDegrees(var14) - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl);
   }

   private float m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var2 = ((Entity)var3).getPitch();
      int var5 = ((1816291753 + var1 >>> 15 | 1816291753 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      MioType1032 var4 = this;
      if (var4.m$$CtQsc8s1BFe8kaaNNebJJ7gvNRcnxIjBqF0jgIdmCnltrzlGDXOADnL2P7VI9nd5lKwEvj5tgqzIEhf9ED710UOS3yoWYAJsz(var5)) {
         var2 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
         int var6 = ((249849673 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (249849673 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -273618661;
         if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var6)) {
            var2 = MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
         }

         PlayerInput var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
         if (var7.jump()) {
            var2 = -var2;
         }
      }

      return var2;
   }

   private boolean m$$CtQsc8s1BFe8kaaNNebJJ7gvNRcnxIjBqF0jgIdmCnltrzlGDXOADnL2P7VI9nd5lKwEvj5tgqzIEhf9ED710UOS3yoWYAJsz(int var1) {
      PlayerInput var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
      if (!var2.jump()) {
         PlayerInput var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
         if (var3.sneak()) {
            MioType0042 var4 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$pzl11RoTC7p23CQPBP1aXJkaQzvtLWNqKgeyz0nqI7Nhbhlm7wDFiPVEp8sW3zJcu6iGLERLjxzyg6iDy1IF8CEEXF2Hgxws9;
            if (var4.getValue() == ElytraFlyModule.MioEnum0820.PLAIN) {
               int var5 = -1836116794;
               int var10000 = (Integer.reverseBytes(var5) ^ var1 - 37) + 43 << 16;
               int var6 = -1836116794;
               int var7 = (var10000 | (Integer.reverseBytes(var6) ^ var1 - 37) + 43 >>> 16) ^ -273618637;
               int var8 = Integer.reverse(var7) - 37;
               if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var8)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private boolean m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb(int var1) {
      int var3 = (-29755040 ^ var1 >>> 4) - 1094474708 ^ protectionSeed & var1;
      ElytraFlyModule var2 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
      if (var2.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var3)) {
         MioType0042 var4 = ((FireworksModule)NativeBridge.module(FireworksModule.class)).m$$cwch99rf0mEHocq0sWHPpLhcHbC2CavcSgFs1Uj8nE0MCyembJLq647wPLBQXFJdAB7hnZACBNZfJUL7DxItXO5sG5i91RPfY;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            FireworksModule var6 = (FireworksModule)NativeBridge.module(FireworksModule.class);
            if (var6.isToggled()) {
               int var10 = (-1965996598 + (~var1 & protectionSeed) ^ var1 >>> 3) - -1094474712;
               long var8 = 500L;
               MioType0557 var7 = ((FireworksModule)NativeBridge.module(FireworksModule.class)).m$$45XeVLptNkMM6RUnkueqPeLmoSxN9dEagecPP9Ws9Rfj5eVYrqQKmpRzsWTDNMLzHhtB6SAu1YA6Kxs7vZzHUtZnZa9AT5Eq0;
               if (!var7.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var8, var10)) {
                  return true;
               }

               FireworksModule var10000 = (FireworksModule)NativeBridge.module(FireworksModule.class);
               int var12 = (-1363062090 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
               FireworksModule var11 = var10000;
               return var11.m$$X6Y68dlIHOak4Xnp3yPJAh6RQlvGb13UMfTCqOzImAwqCLGbjXGerpEKyZod3tUmJZ3J3cFpTncmnVO6D04YuvtD94WT4LL7i(var12);
            }
         }
      }

      return true;
   }

   private boolean m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc(int var1) {
      if ((ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class) == null) {
         return false;
      }

      ObstaclePasserModule var10000 = (ObstaclePasserModule)NativeBridge.module(ObstaclePasserModule.class);
      int var3 = (1212041237 ^ var1 >>> 4) - 1094474708 ^ protectionSeed & var1;
      ObstaclePasserModule var2 = var10000;
      return var2.m$$CZthN0o0Bd30yTCaw0pJ36WrQMVMGyyzNWSrw1ircAebhA6H9Bj7KEYui0FD9WsIKX5wVlxL1C22rbFYBQ1HzqcRW1nce2hUJ(var3);
   }

   public void m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(int var1, int var2) {
      this.m$$UkmpfB7avhgxMFfdzQysPij3tIvk3t1zRcjtJHBqM4Hep0fQNpHnNG34O9jtgk9rFU3CgqhB4Zu4KZlzE1PcqvMuOgxK91sx7 = true;
      this.m$$MwJhulP0mdgWPQG8jy46RD0MDPiicSaZkLnvSQsRUzQ43IOOylxQFr0gM1fTqbcipiwCL4XHuWyfQPuPf3kIQTRhe3ZECfQe6 = var1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         4823446097041115169L,
         4945056295390566387L,
         -223705592841180199L,
         -1582246954459678848L,
         -696306094026815009L,
         5332902085634885580L,
         4552754771175395553L,
         -7394633046534868179L,
         -5081987883424394125L,
         6017392401420269297L,
         -7445723754025466130L,
         4486808124273013302L,
         -5839579397946578632L,
         -2790225217266906295L,
         -193531145563114019L,
         -8619469303131431721L,
         3892556117509015377L,
         -8609502817299948949L,
         -6016886143331490674L,
         5198439410124429228L,
         -2550501339052782480L,
         870450674431232659L,
         -3886986176192183335L,
         7111839531333982851L,
         -1698018639154339798L,
         -8255154237759103590L,
         4306230528487093893L,
         828788546476415938L,
         -3790940423923266139L,
         -2617491063440992063L,
         8800603574604909299L,
         -1066910236065549025L,
         1586334909387249219L,
         3701242979355570525L,
         4485420437628335216L,
         -4191758118127078500L,
         4973519136170749976L,
         -6050549796212329335L,
         -8492051979387211651L,
         -8297939321478038032L,
         -4901627841162955323L,
         3250943354284321433L,
         -1994842349004336366L,
         -7351403432944103759L,
         5391942314457270084L,
         -8516989275922996039L,
         -7402318329245365662L,
         -2626140490632802118L,
         -1100203197993424457L,
         -1807567181527730534L,
         -9024096796388169874L,
         -5082613767766637711L,
         -5203696505464006708L,
         2656358940600080775L,
         6782203028482214759L,
         6272456609084659760L,
         -7013049838058836526L,
         8665615929248219920L,
         7648600058312449833L,
         1226611660530075825L,
         -4704069919274818117L,
         -7907084352833727459L,
         9206642138969117101L,
         -6495952283445748783L,
         -4410366831654151836L,
         -3643750808702872795L,
         -2234431864428491979L,
         7027242513092909017L,
         4116498886341087004L,
         -1710527892023828528L,
         -1634449563905266889L,
         4472457784476673922L,
         -7503234768049081770L,
         8996638472768899861L,
         7610366998905514904L,
         5009444099050094959L,
         -3331663956786517838L,
         -5445002187421401263L,
         -7272736317283988336L,
         -8574383270709215905L,
         -780019671956756328L,
         2252918728772979917L,
         8294258531970091855L,
         3586928836263066178L,
         5404813924718967451L,
         6421008860921105077L,
         4024590981542542608L,
         4211676689671333779L,
         3766698784174095709L,
         8076092542002737665L,
         -7635369553667365629L,
         9161833795385091186L,
         -8127106374010622403L,
         3432404659637367507L,
         2560608232424553462L,
         -4256999480732423299L,
         -6633023320611250089L,
         -3666301791912603862L,
         -6658651453711404370L,
         -8690431156904039549L,
         -4730540800559932081L,
         5651773780695684277L,
         6397972884582454331L,
         7293549276137210080L,
         -154655887717410731L,
         -5476709927179530712L,
         8307757891743256166L,
         8756423171273975674L,
         -98104038580322538L,
         4578807755669390322L,
         -5705340964111613343L,
         9050085634236468793L,
         -374699538151114887L,
         -7030388043423020608L,
         -6775697581324386074L,
         6555855939612712794L,
         -6874218442671907109L,
         -3121725850723513534L,
         -6365999012299151271L,
         5839949780380281832L,
         -6159277175673042398L,
         -864271679295334242L,
         -6317547573040034515L,
         9100559059868745939L,
         -410336044745043435L,
         -6737860587122294944L,
         -3788333918263894233L,
         -8193522989980687507L,
         -7232827456084907505L,
         2236309655476544870L
      };
      c = var0;
      Integer[] var1 = new Integer[130];
      d = var1;
      long[] var2 = new long[]{
         3642893023696487598L,
         1103986840830716126L,
         7322848167077487123L,
         8759711596422255648L,
         4552844811335579691L,
         -7545607049955194409L,
         705932781117904858L,
         6658948113335337180L,
         3026470386194466163L,
         4677314446567308334L,
         981103762578318939L,
         8427429799897181862L,
         7879234674236962197L,
         7579054987183532946L,
         5861164929974508287L,
         4371284653759923349L,
         167100248066908790L,
         8764142488911338516L,
         3053645795710887091L,
         1019506939715194070L,
         4464650271736024705L,
         7153669403945029282L,
         7623010070418899475L,
         5981005765823174747L,
         3920754729315765479L,
         2816146337543902213L,
         -3168336613200616165L,
         3885056095975253819L,
         4613032051574465264L
      };
      e = var2;
      Long[] var3 = new Long[29];
      f = var3;
      Object[] var4 = new Object[]{
         "c#\u0007\u0005slm*@\rtw +\rL{mZ,a\u0011m0g1y\u001blMw2\u001f&~:g\u001cQ\u0001bpM(o8M4`\u0003m)KYX2\u0011\tkRc\"H\u0000j2\u007f2\\\\K6F,Y2|g\\\u0010a=X[yw[_tqBvC>\"j@\u000fF\u0003\\5L\u0013p\u001eq@z1\u001b<\u007f",
         int.class,
         float.class,
         boolean.class,
         "NJM\u0002I_@C\n\nND\rBGKhJsg\n\u001bTqRD$'YXtD\u000b\u0007L\\\u0010IP,b\u0004q\u007f+_dy\u0011C\n\u0006Hxd}\"\u0007\u0019WH\u001eW\u0002uTK_\u0002\t\u0015eYuR)PGNh\u000f!f\u0000[A\u0001&jYUa.YE@D\u0018\u001b=QbQF\tWsztj\u0002\u0016r",
         void.class,
         "P(\u001b\u0013@ ^!\\\u001bG;\u0013 \u0011Zz<L\u0014P;`%R ~Ns\u001bn\u0000YF\u0018z\b\u0000\u0007\n\u0010\u0015^5\u0001\u0007x\u001cO\nVLO\u007fY\bb9z\u0015^<T4[&r LHe<g~s4D=M(oJ\u00119Q)\u0004\u0006p8\u0004\u0015\r\b\u001c\nr(bH\u001d\n\n\u0019c\u0007d\u007ft}\u00006q",
         " ?XV ?+0I\u0019L<%2KV`",
         "y\u001fn\u001ctUr\u0010\u007fS\u001cU|\u001fl",
         "6ZSb\u001808S\u0014j\u001f+uRY+$82\r-Y\u0016\t\fZ088g\u001e\n\u0005~ 6o\b\u0015z\u0004+#\u000b2Y;\u001d,GN|3\u0014=Q4H\"\r2O>=4\u001a2k%a!\u001e!l\u000bg(,jg\u0005y\u00005hH%M\u0004%\u001eiNn\u0012n!t\u000by8&-KJFB<\u0012n(dD",
         "\u001dS3W(T\u0013Zt_/O^[9\u001e\u001bsB\u0006zm+_\bC\u007fy\u000eMD\u007f,\u000e\u0010p)\u0004NO&~\u001c\u0002\u007fWq\b\u0000z%j#V\u001axKP\u0000C\u001eWLq\u0005AFQv[\u0010p\"pH\u0002*O>|\\\t\rI\u001err]\u000b|(pdq)\u007f\u0003\\SK9y\u0005yrQ\tx\u0014\u007f$\u000f\u0012",
         "?#g{l[1* sk@|+m25c\u001c\u001c=L6U\u0017,pa6\r`t!}IN86\u001dXS[a\u0003\u0001QMD !:Xv]+\u000b\u0005uly\b6\"c_Zj.ye1\\\u0016*{Gda&\u0012\u000f\"D_\u001d%-fC\u0006\b\u0015\u0011S]d\u001b\u001epPL\u007f\u001d~\u007fqtL?)._a",
         "\u001cG5\u0001\r3\u0017H$Nl=\u001cC \u0014",
         ".`9ajX i~imCmh3(zs'=yje\u0000\u001b3\"[m\u007f\u0007NZJm~;sC<6b{St=j[\u0016D'nET3d]HgN\u0002I^M@CwObkqU!0d@Bmq\u007fvdL_\u0017sP^RO\"mEd5_)f.NU\u0002!IDGsY\"=AbG",
         "\nO.&ec\u0001@?i\u0018v\u0013Z=*",
         long.class,
         "]\u0017\nP?[]\u0017\u001d\f3TG\\\u001d\u00123A@-IJd",
         double.class,
         "1;^-\u0015\u00121;Iq\u0019\u001d+pIo\u0019\b,\u0001\u001b3ICj",
         "PYsb\u000fn^P4j\bu\u0013Qy+SKID-~5lzj8]*kId\u001cm+Lqk\u001f}V5\u0004\u000f\u000bF o_q3W\"5uW1zSf\\VdaRh~z\bmPHK],N\"Xs^\u0005x\u001fx~r\u00107\u0003sMR\u0011]W@Z\n\u0005mV7{Eh|.fSRh:\n",
         "x\u0000,b\u0002px\u0000;>\u000e\u007fbK; \u000eje:ox[",
         "%8",
         "`\u000f\u0017((Ln\u0006P /W#\u0007\u001da2LZ\u000bN \"\u001b<\u0002O\u0012\u0017\u0014c:m14bOZ]<6o5\u0018J3-Fd\"\b5(\u0010A(n'\bM<S_vpid\u0019i\u0004\u0016O^\u0013c61qc\bt\",BT[\n}\u0019\u0014;$\u007ft\u0019\u0012T\u001bl\t;Qe'L14w9\b\u000b#y",
         "b\u001a\"o\u007f^b\u001a53sQxQ5-sD\u007f dt+\u0001",
         "li\u0002,\r\u0013gf\u0013cn\u001er`",
         "(x\u0005hy\u0018#w\u0014'\u0013\u001b7{\u001fl",
         "+@\u001c\u0003<(+@\u000b_0'1\u000b\u000bA026zZ\u0019b",
         "{\u001d0\u0003d\u0007u\u0014w\u000bc\u001c8\u0015:JzY^=p\u0001[\u000fp!J,<\u0001n\u0011D\rF8x/')eZQ\u0011W&5\tF0UVa>Q\u001bW\u0019a\u0004l\u0015H'B\u0005d@o\\nQD\u0000r4k;n\u0019} >\u0000!AO\f]\u0000Q)\u007f8w\u001e_ f'o8]2r\u0014N*`0,\u0016j",
         "RO\fx|ZY@\u001d7\u001bXLK\u001d| ",
         "\u007f\u001fh}`Pq\u0016/ugK<\u0017b4XQy\t2 o^s\"\u0007eJeTK.jA\fS2\nR`GH.5wYod\t\baMW%K,)FVa+2}\\suI\nfbN&\u0002uz8W\u007f.~$Q\np8'y^\u000eH\u0017%c;iu+3SO\bY\"\u0012Z@R[\u0010\u0000@a",
         "T]Lb2xZT\u000bj5c\u0017UF+5c]\t\b?+]^S\u0017;\u001fYHnT}/Mz\bUF/\"kO\u0013=\u0003tX\u000b3D,vlP\f>2~L~\u0010B\"Rap\bMc!PJ:7\u0013_oa:9\u000fcxsR_3}\u000f\u0001 :lxKU\u0011h6QN\u000b\u0017KbXxv)u:",
         "\u000bPP@<\u0005\u0005Y\u0017H;\u001eHXZ\t\u0018_\u001cs6ze81z\tK\u0011&\b\u0000GD\u001a-)\u0001<t-?%\u0002\u0010I\u001aY\u001e\u0000\u000eJ1\r_X:e\u0018.\u000eV<\\\u0005X.[\r\\/\f\u0003`JEb $B)K=0UT1\u001f\u0001)SV\u001fn\u0010\u0007+@:n\u001bS\f[6A##7}(F\u0010",
         "wV:n*\u001dy_}f-\u00064^0'\u0002\")\u0002VE+\u0010H\u000bZFs\u0011tdmk-Ao\n`O\u0014\u0011V_vQ'\u001e/[_59<t_p{w&Y\\vqvDQ\\lg-\u0019R~ZQ-\u0007\"\u0006ed\tGyx#SvBk`#I\u0000\u0002\"r{B\u0011\u0001BGy@&F-_,U\u001b",
         "3i'E\n1=``M\r*pa-\fRo-J8{\u000b'*<;\u0010\u0002j?^{N\u001b\u000e=zJe(,5=a{\u000e\r0i]D\b:\bU[Z\f.$\u007f}])j\u001fd1A\u0000\u0012$G8q1\u000f&JdB0\u0010\u000f:xd\u0000;\u0006oJ\u0019S3)aM\u001f1f\tYHmR&j@mNP",
         "B]\fg_\u007fLTKoXd\u0001U\u0006.|Hb\u007fpNb]NqF]\u0002gYlWPlc\u001biG]\u000eA{_h}}eMHU;nfLKUS\u0004SG\ndL@QI@eKEvnO\u0014<tRvqVx\u0005([r{cWYdmwNt_kacdcze\\U_\u0000Sk\n\u0010zx",
         "E~5o,@Kwrg+[\u0006v?&t\u001clJZO2wZkvnt\u001dImzF\u0004\u001bpMQRu|\\^Bf&L\u007f+YP7Dqz/c\u000f^JXCc<nZxnl\"dk+ZU\u0000@NRHl=zG\\yK*WeMn:\u0017gnZQl\u001d\u0016rRvH6m}y/E(",
         "xA",
         "cGUV/YmN\u0012^(B O_\u001f+q@g\u0019m\u001cr<g\u0012\u000e\u0000wjj#\f\u0004BBC,}pEFX.K'\u0004?ZMy3\u0002B[\u0011x~zIhNh\f\u000eLA7Y\u0000No\u0012L\u000b'g}d6V yv\u0017J])\u0002J\u0010\bM-Rc\u0013>A\u0000F>\u0013\b}\bAae0\u000f\u0001",
         "0V",
         "]DB2aN]DUnmAG\u000fUpmT@~\u0007.5\u0010",
         "Y}Fl';Wt\u0001d  \u001auL%\u0007\r\rR#s/bF_[u\u001d5g!\nY#\u0007WZ\u000e[)\u0001\fI>v\u0002\u001cw.\u001cJ\u001c\u0017CO$q(eeI'4\u0000\u0019`.'K\u001a,QH\u00118\b\u001aA*9mx\u0001\u0001Z[K?\u0015Lk+G$2b~\u001aH 5pR\u0005Y{\u0018dK\u001cL6",
         "!\u0003X\n<\b!\u0003OV0\u0007;HOH0\u0012<9\u001e\u0017dQk\u0005@E\"\u0012\u0010T\u001f\u0011`",
         "\";Co-h,2\u0004g*sa3I&\u0001D8\u001b\bn\u000f1\u00003(1(@ :<d\n?y\u0019\ti=V=i\u001avqi--\u0005T\rB\u00018\u000bE\u0006H\ri\u0018h\u0006H\u0017\u001a\nh%T<?9E\u0005P\n)\u0004:\tN\u001e<\u0006C\u000e0}9\u0005Tr^;\u000e'n#a{\u000bZO\bb\u001bg(O\u0005",
         "-#E55-t<\u0014:Jkz/v66{wS\u00178(`e>\u001f>5\u007f\u0017o\u0015l((e5\u0015h1\u0010",
         "c%\u001f\u0001\u0001d2!\u0007\u0012f=d6\u0000\u0019\n\u000f6qYNWXh \u000e\f\u001a(m0\u0012\u0000f",
         "mpG*HL<t_9/\u0015jcX2C': \u0006o/\u001aw#S8D\u0000`xZUE\u0000;tU>_\u0017`}8?_LlrS%H\u0017e\u001f\u0004n\u0014\u0012?m^n\u0010\u000b\u0007",
         ".\u000beu\u001f\u0016x\u000fq\u007f#\u001d:He\"E\n\u001bSz\"f\u0017#V~4#\u001f&\u000bssFJ.UuO",
         "qoh$,:|8a4Hga.<,8Hv`b,\u0001_rFy<$Ctlq/1H0?S*/ovOj6\nc,k`1.h,aAm\u000eX\u0000bMg2Aqk{9\u0006H-xD\u0013\u0016d\u001cBc,33?iG148\u0017Pj\u000e\u0013`2En\n\u0001Z\u001czH\u0012#>,dBVq>s|}7sy32\u0001lto?|pgu~5\u0002",
         "'{SB}1|`Mx{g0}|'^4\u007fu^$u$sHN=f2l}WF^vR_P\u0007&\u001baKmEr\u0005^^r\u0016C\f&\u007f\u00158D\u0011w.E\u0007}\u0016%mV\"[%DHh<C6Nh\u001e\u001cc:Ws\\7/\u001afvi<C3g!uCq4N`b\u001aO2vm.A\"ublOCe5,\u0010\u0017\u0017|;n}\u001f\u0011a$\u001c",
         "pI\u0010<l}!M\b/\u000b$wZ\u000f$g\u0016#\u0016Pr:A{L\u00011w1~\\\u001d=\u000b}!\u001d\r{y'!\u0019\u0014C",
         "+\t\u0011*qjq\fV.N2p\t!72(J\u0012%2):juRjp-j\u0014P-0c\u0016L\u00044>!{D\u0002)!S",
         "\r{\\q\u001d\u0011\u0001'_g\u007f\u0011\u0010:m\\=MZ}\nr=\u0013F|\u000fE\u0002\u0006GgLy\u0015\u0010\u0006(\u0004E0)pWhY%;pWuJEN\u0005TdYD\u001f\f&kk\u0003\u001dmsKL\u001e)\u0003Z\f;2\u001aB*t<N\u0012V'K14IqnyRCHqGh]\u000e6g,t\\A*Lio\u0000F\u001b^fGmN\u001dCy59CJBjT;\u0004\n\f\u0016\t;D\u0016\u0004dS;@\u000f<",
         "5\u001aY-C jV@'(%|Dn\u0013x \u000e\u0006\u001c#E\r\u0014:ssr*\u0014$g\u0016Z.\"7n\u000em\u0007)&k\r\u0010p 5K\u0016z8`1\u0011tW:\u000e.B\u0017n1o4x\u0007Y\u001e.!\u0011\u000fK-\u001f\u0004l\u0011S\u00180\u0013d5B\u00104#h0k</V\u001d\u000fe\n\u001a%@-R-\u000e\u0019BI\u0012|=\u001a_8\u0019},\u0010!p\u0014~.\u0014@rS>`h\u0018&J0\"\u0005\u0010 W/P",
         "q\n5}\tHt\u001a)qu]}\u001c;h\u0019o)X`6uR`\\0b\u001eHw\u00079\u000f\u001fH,\u000b6d\u0005_w\u0002[e\u0005\u0004{\r0\u007f\u0012_r`:e\u001bJl\u0010?u\u0007F\u0010",
         "{sV/Xoy*Z!7BCnn\fV{hu\u0002\u0007\n)yV`\u0019\bI^q[&R(:VX/F(^V\u0005=~KvHo`HIN[V6JtE(Uay}Iqp'{j^yb\u0001okXF\u000e\u0017suG)]'E~;UX\u0000gVi/n\u0006w{MQOdw`gZ\u007f]^q>z\u00038\u000by`|?d\u000b.yj^fLn7\u0016",
         "DQ8?\u0002V\u001b\u001d!5iS\r\u000f\u0010e8\b\u0011O$\u001a)qH@|\u000b\u000fN\u001aR\u0018\u0019 V\u001fy\u0019?\u0017yK\u001a{\u0006,X}h9\u001c\u001bwDj?\"\"rnI\"\u000b&[[[\r\u0018\u0018dFO{'4Scq{\u0019R]o[\u001c=\u0002SG}\u0007e%\u000e\u001dr=%\u0015z\u0010\u001f\u001f\u0007Ure\u001c![P\n\u001f]<:RM_\u0013@aU[S]1jTJY#",
         "LNz\\\tH\u001dJbOn\u0011K]eD\u0002#\u001d\u001f9\u001eRt\u001fNgS\u001c\u0019\u0017HzLn",
         "nz\u0003\bV`hy\r\u0012lc lH\u001d\u000bz@\u0018w\u001e.^v\u001dt2V;U\u001aM\u00052wU,M-3if,n.\u0012:`\nS%&Vw \t=\u0014mc\u000e]\b\u0010xN W\u0015Q|J<\u000fW\u0011<p\u0018\b3\u0014Kt;\b#(}f<W\u0001\u0002LH)oV)W1\u007f_\u0017\u0001h}\r`lUin0@\u0001]os/2U\u0003d|2_]\u0005yc@S\u0006\u0002tp0V\u0016\u001ex\f",
         "&]L\u001c_$#MP\u0010#1*KB\tO\u0003|\b\u0018P\u001cT-G\u001e\u0005N?7PE\f#",
         "H \u001e\n^fB,\u0002\\5s\u0000k8q\bD|#\u0012l\tHJ\u0017\u0001e\u0005l\u001d\"2]\tKE\u0015\u000fQyLv7\u000fMypn\u001d'H[m\u0013*\u000fqLxH\u0016]OSM\u0012\u0017\u0003iolC{=HgXB'.\nm+@y)U\bH|\r\u001aXU]j*\u001axORw  y\\&F\u0017\u00027\f*\u00129\u001eV\u000emRwb\r\t{^9\u0013\u0006\bjTG",
         "_^(]\u0016ALD(Vi\u0014\u001d\f\u0004G7JX@%\u0002PL^G-]&0KC\bO;\u0015mb+s7\u0012iJ+aX\tCQ(o3H\t^\u000b@YKXd#}0\u001a\t\u001dsP.5hc {\u0015(Xz\u0003AX)z\u0018(x\u00136RC5U\u000f<iJ\u0002\u0005\u0011?CE\u0013[\bHCq\u0005?\u0006\u0010KEpTP\u000f\f\u0010I",
         "U\u0001\u0000Ox\u001d\u0000\t\u0001L\u0005\u001b^]H&>I\u0007\u00040K9\u001dKFA@8\fA8",
         "OPy\u0005'\\[[%\u0002DH\u000f\u0018\u0005s\u0006@`U'e\"Q\\X/z\u0007ffW\u0000`$kGx;\u0001.MQ\f\u001a\n\u001cuAH\u0001V+pCf%Y!Rzo:\u00034vf\t\u0019C{\u0017Os\u000ew)Wbk8A\u001fFH^?Z?j]]%\u0000\u0016p~\f\u0006u9_\u0012\f:Qumjf':}\u0011\u001dJ>[\u007fV]\u0004BWtF\u001a\u000f/\u0003+Q\u001b4",
         "Y\n>\\ogUV=J\rgDK4Skb\u000e+7M]Z+'6UT87&>\u001dC]X\u001b:W_fW')gBC\u0017$\u000bqJN1\r:JqG9>9}<y8#\u001ahGD\f.\fUJB5%6ol=\u0012\u0007\bu43\t;\u0011odp\u00168\u000egND\n^\u0019\u0012\\{X;+-7>\u0005\u0015)\\<?\u0014\u001fW\u00141<\u0016\u001b6\u0016v|Xgk\u00166`P\u00151\u00162yh",
         "g^W\u0001f(:]C\u0012W0t\u001fz\"\u0006>\n\u000e@>148PO\u00026(\u0016b\u007f\u0007\u001b/\u0004]\u001a\u000f*o\u0014x\u007f\u001e\u001b3 Z^\u001d\u001e\u001e7v_Y6)%a\u001e\u001fn*3a\u0017=2\u0010\u0013bdZ\f)gNG==8\u001fhW;\u0007\f\u0002V`\t4\u0007#vA;+\u000e6M]]h\u0013\u0012Rcb=%dXK\t'2?Q&\b'i3^M\u001202:3L\u0012k>5XV\u000507XZG[;i=\u000fO\u0005=U2C\u001a\t:>(TA\u0000W",
         "p?=(\u0007\u000bl&9,c\u0012:n-V\u0018LK\u001f%X*\u0005]=9tS2w=\u0018F\u0019<i\u001c8r\u0007\u0010'\u000f\u0006O\u00192q|u)\"\u0012K%&QX,N\u001f9r\\&r?$d,\u000f+r\u0000,\u001c>j9>V(8*\u0019<i-\u000fx(!t-5R\u0001\bJ\u00019'>\u001c&\u0000\u0005G\u0018t\u0016\n\u0016/.xs_\u001eq(D/_Ih>%-\u0018\t&B~*\u000e\u0005h3u+\u001f\u000f\u0016",
         "!\u0011d,\u0001N Cf2y\\|\\^<\u001dN| 09AXc\u001cfo\u0014I\u0011",
         "-M6x\u0012M~\u000e/}{Y#N\b%\u0007I.2i+\u0019R<_a-\u0004MN\u000ek\u007f\u0019\u001a<Tk{\u0000\"",
         "\rT\r6#\u0011VO\u0013\f%G\u001aA\u001aA&\u0002|y0~\u0005Z}\u0000AT\u001f5\r\u007f3W\u000f'vP\u001dQ\u0006\u0016gU6o\u0018\u0012|\u0000>5~0IB\u0017l{R[}\u001fJ#$\u007f\u000e\u001aV&Wwe=n\u001b'\u0006\u0006+|\u0000$Kt!U:\u0007U\u0003\fk\u001b\u0012QV.k#V\u007f\u0006*^\u001b\u0006}Pp5|UHC\u00117;\u0015\u0006?L7{\t\u000eM\u00167\u007f\u00106",
         "\u000b*E(M,Z.];*u\f9Z0FGXu\u0005f\u001a\u0010\u0000/T%V`\u0005?H)*",
         "&\u0007# 2\nuB7r\u000e\t.31!t\u0018$\u0004\\$~I\"\u00127>i\u0012+\u007f6>2\u001e$\u0014,)i\u0017I",
         "U\u007fT\u000e\u001frPoH\u0002cgYiZ\u001b\u000fU\r-\u0001GchD)Q\u0011\brSrX|",
         "\u007f>1q5\u0004q#>%NQ0u\u0017\u00192TZa;s\u0004X'a-\u0017\u0005]ca$\tu\nC#\u0005\u000e\u0010qS(-9\bkG##r/Nw\u00101!.}\"\u0019m\u0001,\u000b_\u0014\r6/\fR\u0015m\u00145u_\ta4\u0010Pl\u001de\u0000t\u000ef3\u0012\u001a\u0004m%\u0019.2%nC`: #\u000e|\u0004\u001eKw\b\"' *uObi\\qrYn'-zsHdY",
         "l\ruvn=i\u001diz\u0012(`\u001b{c~\u001a4W+</Mg\u0017'o\u007f&}\u0000|f\u0012'}[piy=j\u0000y\u0004x=1\fvob*j\u0005\u001bex#\u007f\u001bk`h?sg",
         "1r\u00117\u0012Bpq\u0000:\u007fV$h:G\u0015]u\u007f\u0006,\u000fJ.vk{D\u0016+,\u0019!D\u00122\u0014",
         "_\u0018\u001f\u0005%.\f]\u000bW\u0019*Q\u0006`\u0001im[\r\u000b\u001b~6R`\n\u001b%:]\u000b\u0010\f~30",
         "~<\u001dP\u001dP$9ZT\"\u0007''\u000eP|\u0000'=\n,\u001b\u0006!0\u0015A\u0013\u0000</g",
         "n\"F)@E=gR{|Qf!9-\f\u0006j7R7\u001b]cZS7@Ql1I \u001bX\u0001",
         "\u0006\u0018W@Or\u000eSO\bw)PEG0\fw!4O>>>7\u0016S\u0012G\t\u001d\u0016r \r\u0007\u00037R\u0014\u0013+M$l)\r\t\u001bW\u001fO6)!\u000eL7L\u0017$4S\u0014H\u001d\u0018\u0014N\u000284AYjJ\b\u0005\u0000\u0012T0<\u0003@2V\u000f94\u0012\u0003K\u00129\u000e8*b,\u0015\u0002M\u0015v@\u0014>-3\u001ep\u0016&\u0012\u001bR\u0000\u00136\u000e\u0017.\u0011\u001d\"\u000e\u0015^\u0014\r>\u0002i\u0017LI2\u0000\b\u0015\u000b\t||PA\u0012\u0007>\u0011XG\u000f\u0018L",
         "9P9\rl$hT!\u001e\u000b}>C&\u0015gOh\u0001zO6\u0018jP$\u0002yubV9\u001d\u000b",
         "3\u0011\t\u0012@w?M\n\u0004\"w.P\u001d/e@F#0\u001cY]<CZ\u0000H-y!!\u0000\u001eKbF\u0019\u0011b[[B\n\u0003hq}\u001d\u001a>c{l%?9yMzG''A[[\u0018!R`CO\u0017'\faMZ\u001c/$fb=\u001c>\b~[~\u0010.Rr(P%\u0019\u001daYh\u0017.R_/P->c\u0018.o\u000e\u001e\u0012\u0013/~\u0004`Z\u001e,|\u0000\u0001XYl2|\\X\u0019p:\u000e\u0006X\u001di\u0002",
         "a!\u0010=\u0007V::\u000e\u0007\u0001\u0000v\u0001\u0011^\u001fGj1TM*Aj)\u0004n\"j7 /E[C$\f7l\u0002\\\u001b('~*\u00148%,k\u0001g<.\u0011}\u0016H\u0015\u0006=@-`<\u000eW_[r\u001b{\u000bkYH\u00195 y\u0006\u0011&%\u0014u%a:$\\J(\u0013cr0@?\u0017+-2V-n!8m>X\u0012$6\f<\u001fRjJW;\t^$;\\:\u0018TZ",
         "-\t*'+jzE#>\u0016hf\u0014\u00168wN2iwz}svTr\u0003YluG\u0015\u001emcqq<\rOW\u0017\u0001&ysv\tC\u0006<g6pZ\u000e!-p\tY\u0007w,d\u0013t\u001c!nr\u001aH\u0011\bRm\n\tw?}Q\f\u0003<\u001esI\f|7&+j){\u000f~tn\u001ai7*zg\u0006q\u0017G/1tF0&-v4\bL}*`8F=v+q28",
         "\"Aod\u0007:cB~ij0v\u000byV.\u0005\u000bYjD\r\u001b!\u0017$~)$\u0007XWU\u0011\u0015\u001dMo(\u0005\u0011\u0015`o/#\u001c<dv\u007f\u0018\u0004f\u001b\\\u007f3\f*Aov\b\u0010\"nwd'$3ljh+kbx)iR\u001bge,.\u0013\u001e4|\u007f} 0!ZNl\u0011)ky(o(\u001a?H\u007f\u0014\u0000%fLx\u007f\u001a2=E\u0015",
         "\u001c\u001c,!\u001fOA\u001f82.W\u000f]\u0001\u0002\u007fYqL;\u001eHSC\u00124\"OOm \u0004'bH\u007f\u001fa/S\bo:\u0004>bT[\u0018%=gyL4$yON^#e?\u0017MH#l\u001dKwh \u001fzuN\u001c\f<\u001dD_d*,\u001b~ky\u0014\u001b)M`X4:\u001bRiM\u000f&}\u0011ti\u0010\u0018B\u0017]A\u0001//\u001f[\\\u001e]/\u001eY\u001aJ0{AN\u001bq72\u0012YN\u001a-%IP#\b9x\u0016MM\u001f10O2",
         " }\u000f\u0017M\b}l\u0007Z!\u001c'{\u0018b@\u0004;A\u0010dF\u0005*y\u001a(H\u0019yqKM\u001d\u0011'wwBQD+p\u001cXF\u001f\"\u001d",
         "|(YaX\t}j\u000bta\rkj\u0007z\r?9-^-Phg|\to\u001d\u0018bl\u0015ca",
         "=Xm\u0004\">fCs>$h*Qqc\u0001x]Ylc\u0013\u0018?no}q}B\u007fJo\u0019}a\tI\\\n4i\fj^\u001c~BWly9\nb\rtz,\u0016Z\n)O!:<ZK\u0006\u00194{aO{+&j\rpC\u001a\u0006C\u000bs\u000f:\u0006}X-u\b{TVUE\r\u001eFju\u0005\u0003\u0000wR\u0010\u0007}zxOq\u0005::63)Q#4t^!W>+\u0006",
         "\u00001\u001f=\u0017\u007f[*\u0001\u0007\u0011)\u0017'Re*Jj\u0010_e6Z\u0001(2eLu\u000b\u0019>7>~~\u0016\u0007D\u001d5ykSD+c@=+_&I\\g\\W\u001aBTe\u0019y\t<G\u0017\u0006i&@T63c6=k(<L.o\u0001!\u0003b\u001bEt\u0006\u0004{IZ\na!i\u000e]K\u0000RAI8B1b>H;E&\u0003<\u000f{\u000bZX;\u0019wE+S:\b};",
         "\u0017\u001eqJuc@RxSHa\\\u0003{guN0QS\u0010\n\\4\u007f}Vr;;C[{3>3oLD\u0007:\npzn\u0001[\u001cto\u0012!]5a~t\u0010\u007f\u0002\u0017)CuXIBK\u0011\u0011x\u001ba}\u0014\u0003c)F~N\u0001j\u0000DN\u00119^IWpm-u\nW.j+G2D|\u0012\"jK\u0014n*q8NQkKs\u007f\u000e\u001f\u0017Rsf\u0010L}\u0010/uL/",
         "\ra)l^JPb=\u007foR\u001e \u0004O>\\`1>S\tVRo1o\u000eJ|]\u0001j#Mnbdb\u0012\r~G\u0001s#QJe p&|]I!4\u000eKO^`rVHY^iP\nry]\u001a74K\rq9P\u0005ZuW)V?nhi\u001ed\feII?V\u0013l\\r#0Pqxm\u001d\u000f\u0017QH|5`VRYqXe\u001f\u000bYa3\u007f\bPP\f!kU\u000fMb6c\u001dV2",
         "\u001f\u0015&^_4FA:_en\u0001,%\r\nk\u0017\u001cBXYb\b\u000e3SXs\u0002p",
         "KH0Ti\u0017\u0012Wa[\u0016O]\u0014\u0011SNO\tde|W\u00176}\u0017V.x,t\u0012kre\u0017t\u0010HIL\u0014x\u0007vrz\u0015D6hXcJ~5\\Y{>~\"fhf(a\u0017ggX3|\u0000PFfH\u0007k\u000fDq\u0017q\"g't\u001cE:iTI\u001d\b=SN\u0017\u0017U\u0016V{d\u0011W\u00196(EI\u00031[h\u0015H_[",
         "1W|Zp\u007f<\u0000uJ\u0014\"!\u0016[\u0015-\u000eO\\Pe-%2cJo(<]smFL$kdly.\u0007w@+H$8GS$C{7l\u0006ry\u007f'`cXfp\u0001\u007felVw\u0017\\\u0004tFf~N_~vq6ih*\u0018W}N]rYF\u0003QP.GD\u0006BhPAI>VWS(-{3DiI/<s\n\u0015\u0012(*\u007fDd\u0019);u:",
         "\rm^\u001ek-Z!W\u0007V/Fp`\u001f\f\u000b[<\\\u0014\u00134/g\b\u0014\f\u000360h>\u0004+! b1\u001a'\u000bf\u0001\u001e1\u0000U7H7\u0013\t'6\u0007\u000f7\u0005ZgX#k:Z`V\u00073u\u00166B\u00108\u000e/9d\u0015\u0019q4\u0004W\"9'6\u0000U\u0003\u001f&2l\t2)\u0006\u0012f`\u0003);%%a~ovT\"D\u001fm1\u0014l8Dj'\u0018\"IOk6\u0012\\",
         "\u0005CJ+D\u0005V\u0006^yx\u0013\u0016RS\u007fx\u0010\u001a\u0007^(\u0013\n\r\\WE\u0012\nVPX.\b\u001d\rY5/\bF\u0001V^5\u001f\u001d\b;",
         "xOig\u0001\u0004z\u001fm3q\fv\n9y\n\u001b\u001bMh=\u000f\nzO/}Av\"Hj}\r\u0017 \u000f*3q",
         "\u001e(q)<\nE3o\u0013:\\\t\u0006IW\u0001\u0001TygX:\u001ab w\"/Okrqb\u001a\u0011\\\u001c\\P\u0015+g\fc~\u000f>BrSj\u0019\u0013\\|\\j\u0006Oz\u001eoK3\u000b]\u001fbW\r/~\b2t\"0z\u0000jP\u001eAy.wR\u001b!u\u0005Jb:.i~Lnd5b1Q,\u0015\u001f[)\f*cN[?m($\u000e\u0015C6/2\u0002[2=.#\b%",
         "+txSz~|8qJG|`i{\n%B+,FM,f+/#~)K1y\"M|W\u000f5X\u0003.z\f\u0014Bt(\\\u0012\u0005l\u000fzw(}^\u007f\u0007~\u0002\u007fSt*T&?$p5K%\u001d\\} {\n\u0001\u007fa\u001bk)\u0018{o\tD\u0003~yU|~<#UY}@}\u0002e~~h!;O3~%r;bR|b2u\u001eIy'0|\u007fH;u%E",
         "\u00113'JO$H,vE0bF?\u001dAO\u0019\u0012,.XBt\u001a*3G0%\u0010x.\u0010B\u007f\u0010|7(",
         "fA\u0017'E<;B\u00034t$u\u0000\u001d\u000f\u0005x\u000bW?~Eq<|%=\u0010\u0013\u0002P].J#\u0016LW/(%4J_9(;\u0017i\u0002)D\u000e\u0007w\f?\r\u000b\u0002}\u0017\u0000\u0006\u0000(b\u0003t$0\u000bT\b\u0007\u0016\u001a9G\r'\u0013\u0001\u0007T\u0003>5\u000f\u001cU\u0004+\u001ayar\u0016>.\u0018)NV\u007f\u001d\u0010\u0014H DM}gR\u001a%O:'\u001cf~H,+R\u0017uI=!,",
         "Y4\u001f9O [d\u001bm?(WqO'D?p~^0DR\u00033\u001c#C3\u0001t\\m?k\u00061\\!^iAq\u0012]",
         "cGs@>\u001c2CkSYEdTlX5w0\u0018<\u0007a cX0T4KyOk]YJy\u0014gR2PnOn?3P5CaT)GnJ\f\u0003b\u001bk\u0010~Yb\u001fr(",
         "c5\u0006c-_0p\u00121\u0011Em+y4~B|?\u0014<x_cM@bsP~ HdnO\ft\u0016oaRa|\u0010r~ ",
         "&,Nj!\u000euiZ8\u001d\u0014(21nmM\"9Ztz\u0016+T[t!\u001a$?Acz\u0013I>A8v\u001c\"$Vc\u007fq",
         "OG\u0012-\u0010|\u0015\u0019\u00101rd\u0015@\u000f.\u001bh,N\u000f>\u001f\u000eH\u001b\u00061\f\u007fC\u001a\u0017;r",
         "_QFRs\u0006\nYGQ\u000e\u0000T\r\u000e;5R\rSvV2\u0006A\u0016\u0007]3\u0017Kh",
         "\u0019dgc\neXgvngoM.m.>J]F&s\u0001g\u00103d~>e=x\u007fL {\r@[P\u0018I*Z_R\bW\u00102ER!J-z\u007f*6NYX\"J\u0016P\u0000~PA\u000e00{XHVH=9-w_k\u0004~!m\u001do[8Qw `=s,u.V<;\u007fh\n6-Mf\u0013\rz]ipx\u0017m\u0006`\u001dy\u00176\novc\u0000m\u0003\u0002!(\\hYp{(Xqa",
         "`'\fu=?3d\u0015pT+n$; +P:7\b9&=21\u0015&Tl8c\bq&68g\u0011I",
         "S}.6nBVm2:\u0012W_k #~e\t'|u#2Il-5.C^)#t\u0012XB++)yBUp\"DsX\\e<4vH@i@",
         ")oufgS/l{|]Pgy&\u007fep\u0001\u001c Z$e\u0006\u0011\u001bm\u001a\n\u000f/;|ej\u0011*um>\rr\u001b\u001f;\u0013O\"'\u0019=\u0006E\u0000\u000b\u000fH\u0003ip,+kdo\u0000\n6\u007f=T4\n|[2\f\u0015\u0011\"m\u001b\u000b\"*8olj\u0012)5`:d%.:K\r\t\u001b.*N:\u000b\u0017,\"\u0002dZ)%6ol\\4:D;a\u000b5)%9&K{U}m?E98uk\"ZK"
      };
      i = var4;
      String[] var5 = new String[111];
      var5[1] = "java/lang/Integer";
      var5[2] = "java/lang/Float";
      var5[3] = "java/lang/Boolean";
      var5[5] = "java/lang/Void";
      var5[15] = "java/lang/Long";
      var5[17] = "java/lang/Double";
      j = var5;
   }
}
