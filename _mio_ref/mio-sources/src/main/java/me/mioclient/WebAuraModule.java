package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;

public class WebAuraModule extends MioType0259 {
   private static MultiTaskModule m$$IqdLke88wLSvWjCMU0YeAdSMvYQgvuz2PsbzIqP8IUO63ahEcmA95Q5aikGGx9JaXyIwmGP7Nh0Rq3hXAeTvtZTZ1oDtLZ5nf;
   private static SpeedMineModule m$$UDg7wzRfcRLAn8PX2BKZoDqvFXKL60IE7ZiCLKcDN7xZ7yGm5lxxDYNIqMZleFjkPpZOlzSNEXhDnS6Z17De3ri8vF0AyOitA;
   private MioType0042 m$$Abvt2sqDlv1QfuxFDBXl9j3EzuecIVhugoO0xweK7mGTFQgVsz8Q4gEEwFD4x1ImLVvHHTWzQRx6rbndehca9Qnk0QELRODln;
   private MioType0042 m$$aiI5QWV9CnCBjyYaeyt8frtFZb6t9r2K7KcuFw2lJLgsORx3x7b4Mx4csVHtyV3i4qhl2w3S1TkwMlSYJy3KO31aCra1HcBaF;
   private MioType0042 m$$tXpvJmenI7MBC5Kl10CSCDPVgRTTuoSZp0jf2zKgc6ElsAmzeurDBdGnguqpanmjIjhWxOr0Icx4zOH5E4BWNdp7E1TZ3yhWY;
   private MioType0042 m$$11FHzituFLMOGyd9qNUFJ0A4qFEM2do4xPMmQyz3kU7P7TaZeVN0A2Ccv5BH0zDWuQ7OYTnv0stQ6T8j81NmBhg4TRFgo7PZV;
   private MioType0042 m$$HWRbZLlE6IuKcJc5ILmvEb9mXivEm3ghQejnaS6y11DyvuxjnULVzROMycDn7NS71rNXT9DnyAd9TyKO0JsFkpFO0ZgeCRuSo;
   private MioType0042 m$$hzSopvlpTomv6NCxLqrpLXNU5MMhGvDTiaUBlFY12sBSXijPInZk5ySOE90fYRUPf43R5xcgObduBiU6B2PcN3q1wyvHf8yDE;
   private MioType0042 m$$VnWUHQxNIplrHxEgM4jsCTKU6xMe7aVvFG9Xyy9IiayyJQRreejdmyY1Yv1x4An5pJ7CncEQa89Rgb3CbMQcZargg2Ph1EHpX;
   private MioType0042 m$$gesMPDhRHie3QGWb9BRSto0RM5vffg6ZjjqjVSdIPmRmd89N4UYodyTvwNgDnCTHkqgVyGsBdyTz0FyWDom6AM1JcXuPV0V8F;
   private MioType0042 m$$jhlyPMP8L9uItE86XfYTT7VC55YFCP28N2Beof8sZfL8Ze4oR3bywy7dCtMOJvTL80F9H0V3ckh0bmkFakP3cRhTHbF2chYKm;
   private MioType0042 m$$n3eri9toBSQsPHvRqYJDWXjLefoMoU94JodTHPLYTI7X5mDbpgPO7vPpn8e6jwIiA02KkzjLNecBF9MV4ECEsCx0E9ftvLeR3;
   private MioType0042 m$$KTOi4S4xLk7eN0XlPdB23mUj3xcScZjAl9ZGh8sn3jo8XkCoquxrS5GxGHB8nbtV7RKyEsTnv2zgSVT2CGVthjXG6rBF5NTqo;
   private PlayerEntity m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;

   public WebAuraModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT, recoveredText$2());
      WebAuraModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI;
      boolean var2 = false;
      Boolean var4 = var2;
      MioType0042 var3 = var10000;
      var3.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var4);
      var10000 = this.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz;
      boolean var5 = false;
      Boolean var7 = var5;
      MioType0042 var6 = var10000;
      var6.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var7);
      int var10 = -450665252;
      MioType0042 var9 = this.m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg;
      WebAuraModule var8 = this;
      var8.unregister(var9, var10);
      int var13 = -450665252;
      MioType0042 var12 = this.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI;
      WebAuraModule var11 = this;
      var11.unregister(var12, var13);
      int var16 = -450665252;
      MioType0042 var15 = this.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi;
      WebAuraModule var14 = this;
      var14.unregister(var15, var16);
      int var19 = -450665252;
      MioType0042 var18 = this.m$$1TKlmMIEI4yOIKGB0OSwpo9TbQS8LmXToVpsRrS3zO1xzSuIVntGw1q27XQ1S4DEfzCeKS0XVVcd33gNT2evnldK9e3N0U2SW;
      WebAuraModule var17 = this;
      var17.unregister(var18, var19);
      int var22 = -450665252;
      MioType0042 var21 = this.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz;
      WebAuraModule var20 = this;
      var20.unregister(var21, var22);
   }

   @Override
   protected boolean m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o() {
      return false;
   }

   @Override
   public String getInfo() {
      if (this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D != null) {
         PlayerEntity var1 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
         GameProfile var2 = var1.getGameProfile();
         return var2.name();
      } else {
         return null;
      }
   }

   @Override
   public List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba() {
      int var5 = -1055695894;
      WebAuraModule var4 = this;
      this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D = var4.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr(
         var5
      );
      if (this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D != null) {
         MultiTaskModule var10000 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
         WebAuraModule var7 = this;
         MultiTaskModule var6 = var10000;
         if (!var6.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var7)) {
            ArrayList var1 = new ArrayList();
            PlayerEntity var8 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
            Box var2 = ((Entity)var8).getBoundingBox();
            MioType0042 var9 = this.m$$VnWUHQxNIplrHxEgM4jsCTKU6xMe7aVvFG9Xyy9IiayyJQRreejdmyY1Yv1x4An5pJ7CncEQa89Rgb3CbMQcZargg2Ph1EHpX;
            Boolean var10 = (Boolean)var9.getValue();
            if (var10) {
               MioType0332 var33 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
               PlayerEntity var10001 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
               MioType0042 var12 = this.m$$gesMPDhRHie3QGWb9BRSto0RM5vffg6ZjjqjVSdIPmRmd89N4UYodyTvwNgDnCTHkqgVyGsBdyTz0FyWDom6AM1JcXuPV0V8F;
               PlayerEntity var11 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
               int var15 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12);
               PlayerEntity var14 = var10001;
               MioType0332 var13 = var33;
               var2 = var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15);
            }

            Box var16 = var2;
            Vec3d var17 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16);
            BlockPos var3 = BlockPos.ofFloored((Position)var17);
            MioType0042 var18 = this.m$$KTOi4S4xLk7eN0XlPdB23mUj3xcScZjAl9ZGh8sn3jo8XkCoquxrS5GxGHB8nbtV7RKyEsTnv2zgSVT2CGVthjXG6rBF5NTqo;
            Boolean var19 = (Boolean)var18.getValue();
            if (var19) {
               BlockPos var20 = var3;
               if (var2.minY - ((Vec3i)var20).getY()
                  <= MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2) {
                  BlockPos var21 = var3;
                  BlockPos var23 = var21.down();
                  ArrayList var22 = var1;
                  var22.add(var23);
                  BlockPos var25 = var3;
                  ArrayList var24 = var1;
                  var24.add(var25);
               }
            }

            MioType0042 var26 = this.m$$n3eri9toBSQsPHvRqYJDWXjLefoMoU94JodTHPLYTI7X5mDbpgPO7vPpn8e6jwIiA02KkzjLNecBF9MV4ECEsCx0E9ftvLeR3;
            Boolean var27 = (Boolean)var26.getValue();
            if (var27) {
               BlockPos var28 = var3;
               BlockPos var30 = var28.up();
               ArrayList var29 = var1;
               var29.add(var30);
            }

            Predicate<BlockPos> lambdaLocal32 = var1x -> {
               BlockPos var2x = var1x;
               if (!MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2x)) {
                  BlockPos var4x = var1x;
                  ClientWorld var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  FluidState var5x = ((World)var3x).getFluidState(var4x);
                  if (var5x.isEmpty()) {
                     int var8x = 1178119932;
                     BlockPos var7x = var1x;
                     WebAuraModule var6x = this;
                     if (var6x.m$$fDJmDuLXjPwsZGbo5in30HHVgRdJRiWJIkpEwG00Ub9oVSqer9PPgV8Se717OEFGhEbN33HvG9QJlMDb0TRM6zs2tpT4yWjQ2(var7x, var8x)) {
                        return false;
                     }
                  }
               }

               return true;
            };
            ArrayList var31 = var1;
            var31.removeIf(lambdaLocal32);
            return var1;
         }
      }

      return Collections.emptyList();
   }

   @Override
   public MioType1253.MioType1254 m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN() {
      Item var10000 = Items.COBWEB;
      MioType0042 var1 = this.m$$aiI5QWV9CnCBjyYaeyt8frtFZb6t9r2K7KcuFw2lJLgsORx3x7b4Mx4csVHtyV3i4qhl2w3S1TkwMlSYJy3KO31aCra1HcBaF;
      Boolean var2 = (Boolean)var1.getValue();
      boolean var4 = var2;
      Item var3 = var10000;
      return MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4);
   }

   @Override
   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, boolean var2) {
      SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var4 = -170049134;
      SpeedMineModule var3 = var10001;
      if (var1.equals(var3.m$$EYqaHxD2cVxaJKtYjW0A5SaIvUIMiFyVYl5WbxMRgDKWxKn4nroK0uDgrzoWRANqRjcN3GrK2tWsgFmEUyQk39moHG1C6gz5r(var4))) {
         SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var6 = -665387203;
         SpeedMineModule var5 = var10000;
         var5.m$$HSuwQTzbZwaakePhnbbl39rICjhIREXVfnkFEGBpcfgafguZBDlXLigp1463932UUv4rYDERoLaB9Sirvbrub2tTBBqchbfgD(var6);
      }
   }

   private boolean m$$fDJmDuLXjPwsZGbo5in30HHVgRdJRiWJIkpEwG00Ub9oVSqer9PPgV8Se717OEFGhEbN33HvG9QJlMDb0TRM6zs2tpT4yWjQ2(BlockPos var1, int var2) {
      MioType0042 var6 = this.m$$hzSopvlpTomv6NCxLqrpLXNU5MMhGvDTiaUBlFY12sBSXijPInZk5ySOE90fYRUPf43R5xcgObduBiU6B2PcN3q1wyvHf8yDE;
      Boolean var7 = (Boolean)var6.getValue();
      if (!var7) {
         return true;
      }

      Box var3 = new Box(var1);
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var10000 = ((Entity)var8).getBoundingBox();
      Box var10 = var3;
      Box var9 = var10000;
      boolean var4 = var9.intersects(var10);
      MioType0042 var11 = this.m$$VnWUHQxNIplrHxEgM4jsCTKU6xMe7aVvFG9Xyy9IiayyJQRreejdmyY1Yv1x4An5pJ7CncEQa89Rgb3CbMQcZargg2Ph1EHpX;
      Boolean var12 = (Boolean)var11.getValue();
      if (var12) {
         MioType0042 var13 = this.m$$gesMPDhRHie3QGWb9BRSto0RM5vffg6ZjjqjVSdIPmRmd89N4UYodyTvwNgDnCTHkqgVyGsBdyTz0FyWDom6AM1JcXuPV0V8F;
         Integer var14 = (Integer)var13.getValue();

         for (int var5 = var14; var5 >= 0; var5--) {
            MioType0332 var22 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
            ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            MioType0042 var16 = this.m$$gesMPDhRHie3QGWb9BRSto0RM5vffg6ZjjqjVSdIPmRmd89N4UYodyTvwNgDnCTHkqgVyGsBdyTz0FyWDom6AM1JcXuPV0V8F;
            ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            int var19 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               (PlayerEntity)var15, var16
            );
            ClientPlayerEntity var18 = var10001;
            MioType0332 var17 = var22;
            var10000 = var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((PlayerEntity)var18, var19);
            Box var21 = var3;
            Box var20 = var10000;
            if (var20.intersects(var21)) {
               var4 = true;
               break;
            }
         }
      }

      return !var4;
   }

   protected PlayerEntity m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr(int var1) {
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var3 = var2.getPlayers();
      Stream var10000 = var3.stream();
      Predicate<AbstractClientPlayerEntity> lambdaLocal5 = var1x -> {
         MioType0042 var3x = this.m$$11FHzituFLMOGyd9qNUFJ0A4qFEM2do4xPMmQyz3kU7P7TaZeVN0A2Ccv5BH0zDWuQ7OYTnv0stQ6T8j81NmBhg4TRFgo7PZV;
         Boolean var4x = (Boolean)var3x.getValue();
         if (var4x) {
            MioType1494 var10000x = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
            int var6x = 524634962;
            AbstractClientPlayerEntity var5x = var1x;
            BlockPos var10001 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
               (LivingEntity)var5x, var6x
            );
            int var9x = 28274283;
            BlockPos var8x = var10001;
            MioType1494 var7x = var10000x;
            if (var7x.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var8x, var9x)) {
               return false;
            }
         }

         boolean var36;
         label52: {
            MioType0042 var10x = this.m$$HWRbZLlE6IuKcJc5ILmvEb9mXivEm3ghQejnaS6y11DyvuxjnULVzROMycDn7NS71rNXT9DnyAd9TyKO0JsFkpFO0ZgeCRuSo;
            Boolean var11x = (Boolean)var10x.getValue();
            if (var11x) {
               AbstractClientPlayerEntity var12x = var1x;
               if (!((LivingEntity)var12x).isInSwimmingPose()) {
                  var36 = false;
                  break label52;
               }
            }

            var36 = true;
         }

         boolean var2x = var36;
         if (var2x && var1x != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            AbstractClientPlayerEntity var13 = var1x;
            Text var14 = ((PlayerEntity)var13).getName();
            String var37 = var14.getString();
            ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            GameProfile var16 = ((PlayerEntity)var15).getGameProfile();
            if (!Objects.equals(var37, var16.name())) {
               MioType0973 var38 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               AbstractClientPlayerEntity var17 = var1x;
               Text var18 = ((PlayerEntity)var17).getName();
               String var42 = var18.getString();
               int var21 = -1278762885;
               String var20 = var42;
               MioType0973 var19 = var38;
               if (!var19.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var20, var21)) {
                  AbstractClientPlayerEntity var22 = var1x;
                  if (((LivingEntity)var22).isAlive()) {
                     AbstractClientPlayerEntity var23 = var1x;
                     if (!((LivingEntity)var23).isDead()) {
                        MioType0042 var24 = this.m$$tXpvJmenI7MBC5Kl10CSCDPVgRTTuoSZp0jf2zKgc6ElsAmzeurDBdGnguqpanmjIjhWxOr0Icx4zOH5E4BWNdp7E1TZ3yhWY;
                        Boolean var25 = (Boolean)var24.getValue();
                        if (var25) {
                           int var27 = 369094740;
                           AbstractClientPlayerEntity var26 = var1x;
                           if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                              (LivingEntity)var26, var27
                           )) {
                              return false;
                           }
                        }

                        int var30 = -1417485482;
                        AbstractClientPlayerEntity var29 = var1x;
                        WebAuraModule var28 = this;
                        Vec3d var39 = var28.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
                           (PlayerEntity)var29, var30
                        );
                        ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        Vec3d var33 = ((Entity)var31).getEyePos();
                        Vec3d var32 = var39;
                        double var40 = var32.distanceTo(var33);
                        MioType0042 var34 = this.m$$Abvt2sqDlv1QfuxFDBXl9j3EzuecIVhugoO0xweK7mGTFQgVsz8Q4gEEwFD4x1ImLVvHHTWzQRx6rbndehca9Qnk0QELRODln;
                        Float var35 = (Float)var34.getValue();
                        if (var40 <= var35.floatValue()) {
                           return true;
                        }
                     }
                  }
               }
            }
         }

         return false;
      };
      Stream var4 = var10000;
      var10000 = var4.filter(lambdaLocal5);
      Function<AbstractClientPlayerEntity, Double> lambdaLocal6 = var0 -> {
         ClientPlayerEntity var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         AbstractClientPlayerEntity var1x = var0;
         double var3x = ((Entity)var1x).squaredDistanceTo((Entity)var2x);
         return var3x;
      };
      Comparator var8 = Comparator.comparing(lambdaLocal6);
      Stream var7 = var10000;
      Optional var12 = var7.min(var8);
      Object var10 = null;
      Optional var9 = var12;
      return (PlayerEntity)var9.orElse(var10);
   }

   private Vec3d m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(PlayerEntity var1, int var2) {
      PlayerEntity var4 = var1;
      Box var3 = ((Entity)var4).getBoundingBox();
      MioType0042 var5 = this.m$$VnWUHQxNIplrHxEgM4jsCTKU6xMe7aVvFG9Xyy9IiayyJQRreejdmyY1Yv1x4An5pJ7CncEQa89Rgb3CbMQcZargg2Ph1EHpX;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         MioType0332 var10000 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
         MioType0042 var8 = this.m$$gesMPDhRHie3QGWb9BRSto0RM5vffg6ZjjqjVSdIPmRmd89N4UYodyTvwNgDnCTHkqgVyGsBdyTz0FyWDom6AM1JcXuPV0V8F;
         PlayerEntity var7 = var1;
         int var11 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
         PlayerEntity var10 = var1;
         MioType0332 var9 = var10000;
         var3 = var9.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11);
      }

      Box var12 = var3;
      return MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12);
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "WebAura";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Traps your enemies with cobwebs.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "autoweb";
   }
}
