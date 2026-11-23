package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public class IndicatorModule extends MioType1768 {
   private static WarpModule m$$UfFHKKiqyEzfWFLxwkH3PdUU6Zd9i1p1q9G8NxnnD1rsQ13VTsfWgwl9NfEPV9eaSIQI2gMVSMBkPIqOw0PQNBQP5ub9k7zVT;
   private static final float m$$5bv2ILy3Y70RYNPkHiGbvYnY02aqFF9RKDALDDPGw2hArXlQBrsMPP64uUdNwn9oLiTMsHzFlYFd7sEYd2jqW4PBko5PJNetY = (float)(
      1.0 / MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2
   );
   private static final float m$$7YDuDXamKv3gsyJPtgos141hKyAcQ2MnyPlUeYgsW88xi82uXI2srHBJySTNRfjYitgZkCzx6yRl9W9W3nUdq9l2XrFq9N3M8 = 1.0F;
   private static final float m$$nLAoeU4ZuMEgTgkwaz4N6XfmwzSNttHKZsoUrhTzqCDZrT7kGSPgWoZyzcoP3LiXA2BJPOKdJnjUu5d5bDES7nj2TauraQL6U = 4.0F;
   private static final float m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ = (float)MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
   private final MioType1456 m$$WbXlf0MM2BDbcpaaE5xc9tU50u1wtXL7W4SKCml3LhdWxdAFcLuTpatyJdm8ZeygYVGzvkSw2W26ahjlPiQOtjZVka2kA51vd = new MioType1456();
   private final IndicatorModule.MioType1232 m$$uv52pEgRliwcoueDKwfVKfv0YXuje4JbBvWGL8utCNotkdtujssh0YUiHSUYAt4IKqfQlvuux7JxaOHfo1nIam4vpz77lnupr = new IndicatorModule.MioType1232(
      recoveredText$1(), StatusEffects.RESISTANCE, 2
   );
   private final IndicatorModule.MioType1232 m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG = new IndicatorModule.MioType1232(
      recoveredText$2(), StatusEffects.STRENGTH, 0
   );
   private final MioType0042 m$$svhUZdoRkVXfKn18q54KwPQgHOCuW2kR0UdvIh9ugJ6SNC3SNqQy78qCiXnb6nnQQtsOrc6Yu2o6PP0Bet3kVlwPmPWNriI2K;
   private final MioType0042 m$$EwwRyk42zC2dIOWIVeJuYoiN2YWbY1KXbeiqpXdNJ7uEGb27M7limy5WHtOtY7syzzq6XVm6DwuIjTXHq1d5xtoFRH3DxnORb;
   private final MioType0042 m$$mJZI4sawFKyAsOGiviaiu9ZfVTYR8GIXZbTreTFheVhODJrLojdjvJbSg98FTeb0o9aNrnF0n98AD0phkS8m86wN90B6WjyN7;
   private final MioType0042 m$$CkNG4TvziiWIYk6CB4oU4388FsfSnxTJQnMzvIYi1eeFkwQ4NHXElRloHOXVvxxkZq0GO7A20RgifnDSPuUr3Lzh10IBnyeLi;
   public final MioType0042 m$$BlxXz8qI2ZrLBOQbYWHUJ5A11MPjHAuXO1zBur7U69kgPGpjPaLHdqLYB76xAwWIkfPtDhjTXLv6VZs0lxcoSbWemSGxHrZk7;
   private final MioType0042 m$$iE4yhOPHXArMbJWiH4K2iwREuSNm97lMHr1OYoXsVxLekNnp4igfkwip1PeJ5zYBzVkolAqXDxPKSm5WC9m8tT2aZ4QKaLfR6;
   private final MioType0042 m$$BandGHRmHo1mhnvoOvLg2VKZDFZXHfMUVBhUONefhtvjNLbK6gngLIvkH9UYILLbr11v5bnFhRZhtsCgveRg3C6dv0h8g5rgu;
   private final MioType0042 m$$DIhj4xEbNMydmF2z0JHJPZz3vi07dgvXz1MHfvXOmFYqoUzvMiA7V9iAiouWThsYU2IENgBI4Y63xcUEM7MJ5QuBWJXBIO1wi;
   private final MioType0042 m$$0ojlME1CGFntEbj52ZKjIGxm1QCQ9rSuSWDM9XKsJ1NbeW57R92erNjPdfPkXVlOT5NWeI33mu9eMNV8r8zvIsqCvGQjVbzxF;
   private final MioType0042 m$$oBn8p69wHXLwOmACH8DzcgcGrmOdy4JloQFYRIgjgwy9lAkzMrxhHSi94Q8xn5hKWBULolOnRglVMGI2MG18RMrhbyfbxBIq8;
   private final List m$$afnHVKYeojhb9Z5afokJCCcs86hpV1N8Qh66fxNFLcUWew1j2hv7ExkwZLuJWL0jZKumzTOVZKsQH6r0GsjXF7bFSrNKnCSZS;
   private static int protectionSeed = -502213199;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final long[] q;
   private static final Long[] r;
   private static final Object[] w;
   private static final String[] x;

   public IndicatorModule() {
      super(recoveredText$0());
      MioType0394 var2 = new MioType0394(recoveredText$3(), IndicatorModule.MioEnum1233.VERTICAL);
      IndicatorModule var1 = this;
      this.m$$svhUZdoRkVXfKn18q54KwPQgHOCuW2kR0UdvIh9ugJ6SNC3SNqQy78qCiXnb6nnQQtsOrc6Yu2o6PP0Bet3kVlwPmPWNriI2K = var1.add(var2);
      MioType0394 var4 = new MioType0394(recoveredText$4(), IndicatorModule.MioEnum1230.PROGRESSBAR);
      IndicatorModule var3 = this;
      this.m$$EwwRyk42zC2dIOWIVeJuYoiN2YWbY1KXbeiqpXdNJ7uEGb27M7limy5WHtOtY7syzzq6XVm6DwuIjTXHq1d5xtoFRH3DxnORb = var3.add(var4);
      String var10004 = recoveredText$5();
      int var5 = 1107296256;
      float var6 = 32.0F;
      Float var10005 = var6;
      int var7 = 1098907648;
      float var8 = 16.0F;
      Float var10006 = var8;
      int var9 = 1111490560;
      float var10 = 48.0F;
      MioType0535 var12 = new MioType0535(var10004, var10005, var10006, var10);
      IndicatorModule var11 = this;
      this.m$$mJZI4sawFKyAsOGiviaiu9ZfVTYR8GIXZbTreTFheVhODJrLojdjvJbSg98FTeb0o9aNrnF0n98AD0phkS8m86wN90B6WjyN7 = var11.add(var12);
      var10004 = recoveredText$6();
      boolean var13 = true;
      MioType1316 var15 = new MioType1316(var10004, var13);
      IndicatorModule var14 = this;
      this.m$$CkNG4TvziiWIYk6CB4oU4388FsfSnxTJQnMzvIYi1eeFkwQ4NHXElRloHOXVvxxkZq0GO7A20RgifnDSPuUr3Lzh10IBnyeLi = var14.add(var15);
      var10004 = recoveredText$7();
      boolean var16 = false;
      MioType1316 var18 = new MioType1316(var10004, var16);
      IndicatorModule var17 = this;
      this.m$$BlxXz8qI2ZrLBOQbYWHUJ5A11MPjHAuXO1zBur7U69kgPGpjPaLHdqLYB76xAwWIkfPtDhjTXLv6VZs0lxcoSbWemSGxHrZk7 = var17.add(var18);
      var10004 = recoveredText$8();
      boolean var19 = false;
      MioType1316 var21 = new MioType1316(var10004, var19);
      IndicatorModule var20 = this;
      this.m$$iE4yhOPHXArMbJWiH4K2iwREuSNm97lMHr1OYoXsVxLekNnp4igfkwip1PeJ5zYBzVkolAqXDxPKSm5WC9m8tT2aZ4QKaLfR6 = var20.add(var21);
      var10004 = recoveredText$9();
      boolean var22 = false;
      MioType1316 var23 = new MioType1316(var10004, var22);
      MioType0042 var25 = var23.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI();
      IndicatorModule var24 = this;
      this.m$$BandGHRmHo1mhnvoOvLg2VKZDFZXHfMUVBhUONefhtvjNLbK6gngLIvkH9UYILLbr11v5bnFhRZhtsCgveRg3C6dv0h8g5rgu = var24.add(var25);
      var10004 = recoveredText$10();
      boolean var26 = true;
      MioType1316 var10002 = new MioType1316(var10004, var26);
      MioType0042[] var28 = new MioType0042[]{this.m$$BandGHRmHo1mhnvoOvLg2VKZDFZXHfMUVBhUONefhtvjNLbK6gngLIvkH9UYILLbr11v5bnFhRZhtsCgveRg3C6dv0h8g5rgu};
      MioType1316 var27 = var10002;
      MioType0042 var30 = var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28);
      IndicatorModule var29 = this;
      this.m$$DIhj4xEbNMydmF2z0JHJPZz3vi07dgvXz1MHfvXOmFYqoUzvMiA7V9iAiouWThsYU2IENgBI4Y63xcUEM7MJ5QuBWJXBIO1wi = var29.add(var30);
      var10004 = recoveredText$1();
      boolean var31 = false;
      var10002 = new MioType1316(var10004, var31);
      MioType0042[] var33 = new MioType0042[]{this.m$$BandGHRmHo1mhnvoOvLg2VKZDFZXHfMUVBhUONefhtvjNLbK6gngLIvkH9UYILLbr11v5bnFhRZhtsCgveRg3C6dv0h8g5rgu};
      MioType1316 var32 = var10002;
      MioType0042 var35 = var32.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33);
      IndicatorModule var34 = this;
      this.m$$0ojlME1CGFntEbj52ZKjIGxm1QCQ9rSuSWDM9XKsJ1NbeW57R92erNjPdfPkXVlOT5NWeI33mu9eMNV8r8zvIsqCvGQjVbzxF = var34.add(var35);
      var10004 = recoveredText$2();
      boolean var36 = false;
      var10002 = new MioType1316(var10004, var36);
      MioType0042[] var38 = new MioType0042[]{this.m$$BandGHRmHo1mhnvoOvLg2VKZDFZXHfMUVBhUONefhtvjNLbK6gngLIvkH9UYILLbr11v5bnFhRZhtsCgveRg3C6dv0h8g5rgu};
      MioType1316 var37 = var10002;
      MioType0042 var40 = var37.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var38);
      IndicatorModule var39 = this;
      this.m$$oBn8p69wHXLwOmACH8DzcgcGrmOdy4JloQFYRIgjgwy9lAkzMrxhHSi94Q8xn5hKWBULolOnRglVMGI2MG18RMrhbyfbxBIq8 = var39.add(var40);
      IndicatorModule.MioType1234 var10001 = new IndicatorModule.MioType1234(
         this.m$$DIhj4xEbNMydmF2z0JHJPZz3vi07dgvXz1MHfvXOmFYqoUzvMiA7V9iAiouWThsYU2IENgBI4Y63xcUEM7MJ5QuBWJXBIO1wi,
         this::m$$ZczGfWU0n4IalU9BQRNfxb9zJfOPHM2kFg0UXxfVZkT0bE3uLWfhRCHnJF0gteP7bvInxQKUWniaa1PxmFwlmO96bnGVvua65,
         true
      );
      MioType0042 var60 = this.m$$0ojlME1CGFntEbj52ZKjIGxm1QCQ9rSuSWDM9XKsJ1NbeW57R92erNjPdfPkXVlOT5NWeI33mu9eMNV8r8zvIsqCvGQjVbzxF;
      IndicatorModule.MioType1232 var41;
      IndicatorModule.MioType1232 var61 = var41 = this.m$$uv52pEgRliwcoueDKwfVKfv0YXuje4JbBvWGL8utCNotkdtujssh0YUiHSUYAt4IKqfQlvuux7JxaOHfo1nIam4vpz77lnupr;
      Objects.requireNonNull(var41);
      IndicatorModule.MioType1234 var52 = new IndicatorModule.MioType1234(
         var60, var61::m$$tSToYevuR6FlDuwrlwJTNbDbqBjoUQJj3gDJSvfAcIAYefXbt24NnVMxYwncXNMIa6PNb7bBRZ5dShGB8wV1gRA8ioivbVrhh, false
      );
      MioType0042 var62 = this.m$$oBn8p69wHXLwOmACH8DzcgcGrmOdy4JloQFYRIgjgwy9lAkzMrxhHSi94Q8xn5hKWBULolOnRglVMGI2MG18RMrhbyfbxBIq8;
      IndicatorModule.MioType1232 var42;
      IndicatorModule.MioType1232 var63 = var42 = this.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG;
      Objects.requireNonNull(var42);
      IndicatorModule.MioType1234 var45 = new IndicatorModule.MioType1234(
         var62, var63::m$$tSToYevuR6FlDuwrlwJTNbDbqBjoUQJj3gDJSvfAcIAYefXbt24NnVMxYwncXNMIa6PNb7bBRZ5dShGB8wV1gRA8ioivbVrhh, false
      );
      IndicatorModule.MioType1234 var44 = var52;
      IndicatorModule.MioType1234 var43 = var10001;
      this.m$$afnHVKYeojhb9Z5afokJCCcs86hpV1N8Qh66fxNFLcUWew1j2hv7ExkwZLuJWL0jZKumzTOVZKsQH6r0GsjXF7bFSrNKnCSZS = List.of(var43, var44, var45);
      MioType0042 var10000 = this.m$$mJZI4sawFKyAsOGiviaiu9ZfVTYR8GIXZbTreTFheVhODJrLojdjvJbSg98FTeb0o9aNrnF0n98AD0phkS8m86wN90B6WjyN7;
      Predicate<Float> var49 = var1x -> {
         MioType0042 var2x = this.m$$EwwRyk42zC2dIOWIVeJuYoiN2YWbY1KXbeiqpXdNJ7uEGb27M7limy5WHtOtY7syzzq6XVm6DwuIjTXHq1d5xtoFRH3DxnORb;
         return var2x.getValue() == IndicatorModule.MioEnum1230.PROGRESSBAR;
      };
      int var48 = 462569197;
      Predicate<Float> lambdaLocal47 = var49;
      MioType0042 var46 = var10000;
      var46.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal47, var48);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(new MioType1372(this));
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      MioType1456 var10000 = this.m$$WbXlf0MM2BDbcpaaE5xc9tU50u1wtXL7W4SKCml3LhdWxdAFcLuTpatyJdm8ZeygYVGzvkSw2W26ahjlPiQOtjZVka2kA51vd;
      WarpModule var10001 = (WarpModule)NativeBridge.module(WarpModule.class);
      int var4 = -146605430;
      WarpModule var3 = var10001;
      float var30 = var3.m$$gIQxzYnCyl2GBsGPB4NS7YtvHgdFH9ex8aEluumZXgYpf0nCTe4qllCmB1xHr1V8EcD9WfN1xacIfOIbWKEIZUujoQvbsDudA(var4);
      long var7 = 100L;
      float var6 = var30;
      MioType1456 var5 = var10000;
      var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
      int var10 = -1880542677;
      IndicatorModule var9 = this;
      List var2 = var9.m$$TPlL4gNlbv1FXbkSu5I95rxinSH6vv6S71k30A7EHUoZkwZ4CybyiDNWaEd9JgT8DBOIcoFJ3RFDADlRD3fL3Zor24KmySIlV(var10);
      List var11 = var2;
      if (!var11.isEmpty()) {
         MatrixStack var12 = var1;
         var12.push();
         int var14 = 2046736569;
         HUDModule var13 = hud;
         float var31 = var13.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var14);
         int var16 = 2046736569;
         HUDModule var15 = hud;
         float var10002 = var15.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var16);
         int var17 = 1065353216;
         float var21 = 1.0F;
         float var20 = var10002;
         float var19 = var31;
         MatrixStack var18 = var1;
         var18.scale(var19, var20, var21);
         MioType0042 var22 = this.m$$EwwRyk42zC2dIOWIVeJuYoiN2YWbY1KXbeiqpXdNJ7uEGb27M7limy5WHtOtY7syzzq6XVm6DwuIjTXHq1d5xtoFRH3DxnORb;
         if (var22.getValue() == IndicatorModule.MioEnum1230.TEXT) {
            List var25 = var2;
            MatrixStack var24 = var1;
            IndicatorModule var23 = this;
            var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
         } else {
            List var28 = var2;
            MatrixStack var27 = var1;
            IndicatorModule var26 = this;
            var26.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var27, var28);
         }

         MatrixStack var29 = var1;
         var29.pop();
      }
   }

   private List m$$TPlL4gNlbv1FXbkSu5I95rxinSH6vv6S71k30A7EHUoZkwZ4CybyiDNWaEd9JgT8DBOIcoFJ3RFDADlRD3fL3Zor24KmySIlV(int var1) {
      MioType0042 var14 = this.m$$EwwRyk42zC2dIOWIVeJuYoiN2YWbY1KXbeiqpXdNJ7uEGb27M7limy5WHtOtY7syzzq6XVm6DwuIjTXHq1d5xtoFRH3DxnORb;
      boolean var2 = var14.getValue() == IndicatorModule.MioEnum1230.TEXT;
      MioType0042 var15 = this.m$$svhUZdoRkVXfKn18q54KwPQgHOCuW2kR0UdvIh9ugJ6SNC3SNqQy78qCiXnb6nnQQtsOrc6Yu2o6PP0Bet3kVlwPmPWNriI2K;
      boolean var3 = var15.getValue() == IndicatorModule.MioEnum1233.VERTICAL;
      float var45;
      if (var2) {
         var45 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
         int var16 = ((55267730 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (55267730 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -502213182;
         var45 += Float.intBitsToFloat(var16);
      } else {
         var45 = m$$5bv2ILy3Y70RYNPkHiGbvYnY02aqFF9RKDALDDPGw2hArXlQBrsMPP64uUdNwn9oLiTMsHzFlYFd7sEYd2jqW4PBko5PJNetY
            + m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ;
      }

      float var4 = var45;
      float var5 = 0.0F;
      float var6 = 0.0F;
      ArrayList var7 = new ArrayList();
      List var17 = this.m$$afnHVKYeojhb9Z5afokJCCcs86hpV1N8Qh66fxNFLcUWew1j2hv7ExkwZLuJWL0jZKumzTOVZKsQH6r0GsjXF7bFSrNKnCSZS;
      Iterator var8 = var17.iterator();

      while (true) {
         Iterator var18 = var8;
         if (!var18.hasNext()) {
            return var7;
         }

         Iterator var19 = var8;
         IndicatorModule.MioType1234 var9 = (IndicatorModule.MioType1234)var19.next();
         boolean var10 = false;
         MioType0042 var20 = var9.m$$bF60OK4CQZXb5gJ8hG4J1IFScbZ3rWOTx32Vw4Dqp5qoMYQrFKvot9690COYdLNF4J9e7DLxp0h6Ugjds0TDGIKoVHwC43Mig;
         Boolean var21 = (Boolean)var20.getValue();
         if (var21) {
            Supplier var22 = var9.m$$scM4Ch8NDb5QDB8zblSZfw2JZsaIyeSHv5lC3a1DHJBUlKsDur06sy0h9776HaYTPrE6etQVLGyXRVXoso5887y4CuYHRonbx;
            var9.m$$RCMlPKFqRiF7rkvgiK8xLQsx9mUIQw8QAbmZUSGqPUHyi3caI1YrhtgshPqQGXmLlzjzNPpNhBj9DcDmfrIkd01FuxctqpR2o = (IndicatorModule.MioType1235)var22.get();
            IndicatorModule.MioType1235 var25 = var9.m$$RCMlPKFqRiF7rkvgiK8xLQsx9mUIQw8QAbmZUSGqPUHyi3caI1YrhtgshPqQGXmLlzjzNPpNhBj9DcDmfrIkd01FuxctqpR2o;
            IndicatorModule.MioType1234 var24 = var9;
            IndicatorModule var23 = this;
            var10 = !var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
         }

         float var10001;
         if (var10) {
            int var26 = (1065418749 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
            var10001 = Float.intBitsToFloat(var26);
         } else {
            var10001 = 0.0F;
         }

         long var29 = var10 ? 250L : 500L;
         float var28 = var10001;
         MioType1456 var27 = var9.m$$T1B8GjCG3vi5nid4WzppnQ8BH37rtuxfGxKVSPkNZNhYgGQ49TjX3zsbwv0d19g1FO5o50Z9bcKZz1P34lSY6ewBEdkj95aYW;
         var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29);
         int var32 = ((1834555626 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1834555626 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -502213182;
         MioType1456 var31 = var9.m$$T1B8GjCG3vi5nid4WzppnQ8BH37rtuxfGxKVSPkNZNhYgGQ49TjX3zsbwv0d19g1FO5o50Z9bcKZz1P34lSY6ewBEdkj95aYW;
         float var11 = var31.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var32);
         if (!(var11 <= 0.0F) && var9.m$$RCMlPKFqRiF7rkvgiK8xLQsx9mUIQw8QAbmZUSGqPUHyi3caI1YrhtgshPqQGXmLlzjzNPpNhBj9DcDmfrIkd01FuxctqpR2o != null) {
            IndicatorModule.MioType1231 var34 = new IndicatorModule.MioType1231(
               var9.m$$RCMlPKFqRiF7rkvgiK8xLQsx9mUIQw8QAbmZUSGqPUHyi3caI1YrhtgshPqQGXmLlzjzNPpNhBj9DcDmfrIkd01FuxctqpR2o, var11, var5, var6
            );
            ArrayList var33 = var7;
            var33.add(var34);
            int var35 = ((-2058981271 + (protectionSeed - var1) >>> 6 | -2058981271 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
            int var37 = Integer.reverseBytes(var35) ^ protectionSeed;
            float var36 = var11;
            float var12 = MioType1663.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var36, var37);
            if (var3) {
               var6 += var4 * var12;
            } else {
               if (var2) {
                  MioType0674 var46 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
                  IndicatorModule.MioType1235 var49 = var9.m$$RCMlPKFqRiF7rkvgiK8xLQsx9mUIQw8QAbmZUSGqPUHyi3caI1YrhtgshPqQGXmLlzjzNPpNhBj9DcDmfrIkd01FuxctqpR2o;
                  MioType0042 var38 = this.m$$CkNG4TvziiWIYk6CB4oU4388FsfSnxTJQnMzvIYi1eeFkwQ4NHXElRloHOXVvxxkZq0GO7A20RgifnDSPuUr3Lzh10IBnyeLi;
                  Boolean var39 = (Boolean)var38.getValue();
                  boolean var41 = var39;
                  IndicatorModule.MioType1235 var40 = var49;
                  var45 = var46.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                     var40.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(var41)
                  );
                  int var42 = (312976261 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
                  var45 += Float.intBitsToFloat(var42);
               } else {
                  MioType0042 var43 = this.m$$mJZI4sawFKyAsOGiviaiu9ZfVTYR8GIXZbTreTFheVhODJrLojdjvJbSg98FTeb0o9aNrnF0n98AD0phkS8m86wN90B6WjyN7;
                  Float var44 = (Float)var43.getValue();
                  var45 = var44;
               }

               float var13 = var45;
               var5 += var13 * var12;
            }
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, List var2) {
      float var3 = this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
         .m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(
            this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
               .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
         );
      List var9 = var2;
      Iterator var4 = var9.iterator();

      while (true) {
         Iterator var10 = var4;
         if (!var10.hasNext()) {
            return;
         }

         Iterator var11 = var4;
         IndicatorModule.MioType1231 var5 = (IndicatorModule.MioType1231)var11.next();
         IndicatorModule.MioType1231 var12 = var5;
         IndicatorModule.MioType1235 var10000 = var12.a();
         MioType0042 var13 = this.m$$CkNG4TvziiWIYk6CB4oU4388FsfSnxTJQnMzvIYi1eeFkwQ4NHXElRloHOXVvxxkZq0GO7A20RgifnDSPuUr3Lzh10IBnyeLi;
         Boolean var14 = (Boolean)var13.getValue();
         boolean var16 = var14;
         IndicatorModule.MioType1235 var15 = var10000;
         String var6 = var15.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(var16);
         IndicatorModule.MioType1231 var17 = var5;
         float var7 = var17.c();
         MioType0042 var18 = this.m$$svhUZdoRkVXfKn18q54KwPQgHOCuW2kR0UdvIh9ugJ6SNC3SNqQy78qCiXnb6nnQQtsOrc6Yu2o6PP0Bet3kVlwPmPWNriI2K;
         if (var18.getValue() == IndicatorModule.MioEnum1233.VERTICAL) {
            int var20 = 2046736569;
            HUDModule var19 = hud;
            float var8 = var19.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var20);
            if (this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                  .m$$CTDchprrFZIYG0tTvGJSMerKQf2ww5nVmG8e8Deg6DoKz66owa7e5zJ83OiBamjAtnGXTJwz1CHHPtZD0rXPZWhpxDESJE5y9()
               == MioEnum0112.CENTER) {
               float var31 = this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                        .m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo()[0]
                     / var8
                  - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var6);
               int var21 = 1073741824;
               var7 = var31 / 2.0F;
            } else {
               var7 = (
                     this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                           .m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(
                              MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                                    .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var6)
                                 * var8
                           )
                        - this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                           .m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
                  )
                  / var8;
            }
         }

         IndicatorModule.MioType1231 var22 = var5;
         var10000 = var22.a();
         IndicatorModule.MioType1231 var23 = var5;
         float var10003 = var23.d();
         int var25 = 2046736569;
         HUDModule var24 = hud;
         Color var27 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var3 + var10003 * var24.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var25)
         );
         IndicatorModule.MioType1235 var26 = var10000;
         Color var33 = var26.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var27);
         IndicatorModule.MioType1231 var28 = var5;
         Color var30 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33, var28.b());
         IndicatorModule.MioType1231 var29 = var5;
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var6, var7, var29.d(), var30);
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MatrixStack var1, List var2) {
      MioType0042 var13 = this.m$$mJZI4sawFKyAsOGiviaiu9ZfVTYR8GIXZbTreTFheVhODJrLojdjvJbSg98FTeb0o9aNrnF0n98AD0phkS8m86wN90B6WjyN7;
      Float var14 = (Float)var13.getValue();
      float var3 = var14;
      float var4 = 0.0F;
      List var15 = var2;
      Iterator var5 = var15.iterator();

      while (true) {
         Iterator var16 = var5;
         if (!var16.hasNext()) {
            byte var48 = 63;
            int var21 = 1091567616;
            Color var49 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(9.0F), var4
            );
            Color var22 = var49;
            Color var7 = new Color(
               MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  var22.hashCode(), var48, var48, var48
               )
            );
            int var25 = 622631488;
            List var24 = var2;
            IndicatorModule var23 = this;
            float[] var8 = var23.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var24, var25);
            float var10003 = var8[0];
            float var10004 = var8[1];
            int var26 = 1060320051;
            MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
               var1,
               0.0F,
               0.0F,
               var10003,
               var10004,
               MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, 0.7F * var4)
            );
            List var27 = var2;
            Iterator var9 = var27.iterator();

            while (true) {
               Iterator var28 = var9;
               if (!var28.hasNext()) {
                  return;
               }

               Iterator var29 = var9;
               IndicatorModule.MioType1231 var10 = (IndicatorModule.MioType1231)var29.next();
               IndicatorModule.MioType1231 var30 = var10;
               IndicatorModule.MioType1235 var31 = var30.a();
               float var11 = var31.c() * var3;
               double var10000 = var11;
               long var32 = 4591870180066957722L;
               if (var10000 <= 0.1) {
                  var11 = 0.0F;
               }

               IndicatorModule.MioType1231 var34 = var10;
               IndicatorModule.MioType1235 var50 = var34.a();
               int var35 = 1091567616;
               IndicatorModule.MioType1231 var36 = var10;
               Color var38 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(9.0F + var36.d());
               IndicatorModule.MioType1235 var37 = var50;
               Color var51 = var37.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var38);
               int var39 = 1060320051;
               IndicatorModule.MioType1231 var40 = var10;
               Color var12 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var51, 0.7F * var40.b()
               );
               IndicatorModule.MioType1231 var41 = var10;
               float var10001 = var41.c() + m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ;
               IndicatorModule.MioType1231 var42 = var10;
               float var10002 = var42.d() + m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ;
               var10003 = var11 - m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ;
               float var44 = 0.0F;
               float var43 = var10003;
               var10003 = Math.max(var43, var44);
               var10004 = m$$5bv2ILy3Y70RYNPkHiGbvYnY02aqFF9RKDALDDPGw2hArXlQBrsMPP64uUdNwn9oLiTMsHzFlYFd7sEYd2jqW4PBko5PJNetY;
               int var45 = 1062501089;
               Color var46 = MioType1030.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, 0.83F);
               int var10005 = var46.hashCode();
               Color var47 = var12;
               MioType0235.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  var1, var10001, var10002, var10003, var10004, var10005, var47.hashCode()
               );
            }
         }

         Iterator var17 = var5;
         IndicatorModule.MioType1231 var6 = (IndicatorModule.MioType1231)var17.next();
         IndicatorModule.MioType1231 var18 = var6;
         float var20 = var18.b();
         float var19 = var4;
         var4 = Math.max(var19, var20);
      }
   }

   private float[] m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(List var1, int var2) {
      List var11 = var1;
      if (var11.isEmpty()) {
         float[] var42 = new float[(
               (((-902397845 ^ protectionSeed + var2) >>> 7 | (-902397845 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((-902397845 ^ protectionSeed + var2) >>> 7 | (-902397845 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed];
         var42[0] = 0.0F;
         var42[1] = 0.0F;
         return var42;
      }

      MioType0042 var12 = this.m$$EwwRyk42zC2dIOWIVeJuYoiN2YWbY1KXbeiqpXdNJ7uEGb27M7limy5WHtOtY7syzzq6XVm6DwuIjTXHq1d5xtoFRH3DxnORb;
      boolean var3 = var12.getValue() == IndicatorModule.MioEnum1230.TEXT;
      MioType0042 var13 = this.m$$svhUZdoRkVXfKn18q54KwPQgHOCuW2kR0UdvIh9ugJ6SNC3SNqQy78qCiXnb6nnQQtsOrc6Yu2o6PP0Bet3kVlwPmPWNriI2K;
      boolean var4 = var13.getValue() == IndicatorModule.MioEnum1233.VERTICAL;
      List var14 = var1;
      IndicatorModule.MioType1231 var5 = (IndicatorModule.MioType1231)var14.getLast();
      IndicatorModule.MioType1231 var15 = var5;
      float var10000 = var15.b();
      int var17 = (
            (((-1080510911 ^ protectionSeed + var2) >>> 7 | (-1080510911 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
               | (((-1080510911 ^ protectionSeed + var2) >>> 7 | (-1080510911 ^ protectionSeed + var2) << 25) ^ var2) << 29
         )
         ^ protectionSeed;
      float var16 = var10000;
      float var6 = MioType1663.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var16, var17);
      if (!var3) {
         if (var4) {
            float[] var41 = new float[(-1908817948 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2)];
            MioType0042 var18 = this.m$$mJZI4sawFKyAsOGiviaiu9ZfVTYR8GIXZbTreTFheVhODJrLojdjvJbSg98FTeb0o9aNrnF0n98AD0phkS8m86wN90B6WjyN7;
            Float var19 = (Float)var18.getValue();
            var41[0] = var19 + m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ;
            IndicatorModule.MioType1231 var20 = var5;
            var41[1] = var20.d()
               + (
                     m$$5bv2ILy3Y70RYNPkHiGbvYnY02aqFF9RKDALDDPGw2hArXlQBrsMPP64uUdNwn9oLiTMsHzFlYFd7sEYd2jqW4PBko5PJNetY
                        + m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ
                  )
                  * var6
               + m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ;
            return var41;
         } else {
            float[] var40 = new float[(-891256867 + (~var2 & protectionSeed) ^ var2 >>> 3) - -2008852796];
            IndicatorModule.MioType1231 var21 = var5;
            float var10003 = var21.c();
            MioType0042 var22 = this.m$$mJZI4sawFKyAsOGiviaiu9ZfVTYR8GIXZbTreTFheVhODJrLojdjvJbSg98FTeb0o9aNrnF0n98AD0phkS8m86wN90B6WjyN7;
            Float var23 = (Float)var22.getValue();
            var40[0] = var10003 + var23 * var6 + m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ;
            var40[1] = m$$5bv2ILy3Y70RYNPkHiGbvYnY02aqFF9RKDALDDPGw2hArXlQBrsMPP64uUdNwn9oLiTMsHzFlYFd7sEYd2jqW4PBko5PJNetY
               + m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ
               + m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ;
            return var40;
         }
      } else {
         float var7 = 0.0F;
         List var24 = var1;
         Iterator var8 = var24.iterator();

         while (true) {
            Iterator var25 = var8;
            if (!var25.hasNext()) {
               if (var4) {
                  IndicatorModule.MioType1231 var35 = var5;
                  var10000 = var35.d()
                     + MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                           .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                        * var6;
               } else {
                  var10000 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
               }

               float var36 = var10000;
               float[] var39 = new float[((1520376467 + (protectionSeed ^ var2) ^ 18) >>> 10 | (1520376467 + (protectionSeed ^ var2) ^ 18) << 22)
                     - (var2 << 17)
                  ^ 1896377048];
               var39[0] = var7;
               var39[1] = var36;
               return var39;
            }

            Iterator var26 = var8;
            IndicatorModule.MioType1231 var9 = (IndicatorModule.MioType1231)var26.next();
            MioType0674 var37 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
            IndicatorModule.MioType1231 var27 = var9;
            IndicatorModule.MioType1235 var10001 = var27.a();
            MioType0042 var28 = this.m$$CkNG4TvziiWIYk6CB4oU4388FsfSnxTJQnMzvIYi1eeFkwQ4NHXElRloHOXVvxxkZq0GO7A20RgifnDSPuUr3Lzh10IBnyeLi;
            Boolean var29 = (Boolean)var28.getValue();
            boolean var31 = var29;
            IndicatorModule.MioType1235 var30 = var10001;
            float var10 = var37.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
               var30.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(var31)
            );
            float var43;
            if (var4) {
               var43 = var10;
            } else {
               IndicatorModule.MioType1231 var32 = var9;
               var43 = var32.c() + var10 * var6;
            }

            float var34 = var43;
            float var33 = var7;
            var7 = Math.max(var33, var34);
         }
      }
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      int var4 = -1880542677;
      IndicatorModule var3 = this;
      List var10001 = var3.m$$TPlL4gNlbv1FXbkSu5I95rxinSH6vv6S71k30A7EHUoZkwZ4CybyiDNWaEd9JgT8DBOIcoFJ3RFDADlRD3fL3Zor24KmySIlV(var4);
      int var7 = 622631488;
      List var6 = var10001;
      IndicatorModule var5 = this;
      float[] var1 = var5.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var6, var7);
      MioType0042 var8 = this.m$$EwwRyk42zC2dIOWIVeJuYoiN2YWbY1KXbeiqpXdNJ7uEGb27M7limy5WHtOtY7syzzq6XVm6DwuIjTXHq1d5xtoFRH3DxnORb;
      if (var8.getValue() == IndicatorModule.MioEnum1230.PROGRESSBAR) {
         return var1;
      }

      int var10 = 2046736569;
      HUDModule var9 = hud;
      float var2 = var9.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var10);
      return new float[]{var1[0] * var2, var1[1] * var2};
   }

   @MioContract0703
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0300 var1) {
      IndicatorModule.MioType1232 var10000 = this.m$$uv52pEgRliwcoueDKwfVKfv0YXuje4JbBvWGL8utCNotkdtujssh0YUiHSUYAt4IKqfQlvuux7JxaOHfo1nIam4vpz77lnupr;
      MioType0300 var2 = var1;
      StatusEffectInstance var4 = var2.m$$6Uz0dzU2XeHcpCDTH3twHdBlnDVlaLujZ0IvoU7IaacaRjThdWEtytbtYWmGCzwM6zd8Ad5g89n8B19omiGnihdwkO6HnNEOR();
      IndicatorModule.MioType1232 var3 = var10000;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      var10000 = this.m$$lMAKf6U4quIn7SA98DENjG2QTpswXkQZkN7nxyqd5K97SJvbgESxDxK0OsdfB3NQWixdV96M0GWmtDjv33gfxwRSoXB0aF5YG;
      MioType0300 var5 = var1;
      StatusEffectInstance var7 = var5.m$$6Uz0dzU2XeHcpCDTH3twHdBlnDVlaLujZ0IvoU7IaacaRjThdWEtytbtYWmGCzwM6zd8Ad5g89n8B19omiGnihdwkO6HnNEOR();
      IndicatorModule.MioType1232 var6 = var10000;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      IndicatorModule.MioType1234 var1, IndicatorModule.MioType1235 var2
   ) {
      MioType0042 var3 = this.m$$BlxXz8qI2ZrLBOQbYWHUJ5A11MPjHAuXO1zBur7U69kgPGpjPaLHdqLYB76xAwWIkfPtDhjTXLv6VZs0lxcoSbWemSGxHrZk7;
      Boolean var4 = (Boolean)var3.getValue();
      if (!var4) {
         return false;
      } else if (var1.m$$GEczzSd0efxe5Jp6gX1Q7UdnT9Ur4MaPhryxL0a7a1EvYk24wfnZgGokkhOxCRONnvqbaMXsYm3aCcdXDP9h8yheN3UuSEDxV) {
         IndicatorModule.MioType1235 var5 = var2;
         float var10000 = var5.c();
         int var6 = 1065353216;
         return var10000 >= 1.0F;
      } else {
         IndicatorModule.MioType1235 var7 = var2;
         return var7.c() <= 0.0F;
      }
   }

   private IndicatorModule.MioType1235 m$$ZczGfWU0n4IalU9BQRNfxb9zJfOPHM2kFg0UXxfVZkT0bE3uLWfhRCHnJF0gteP7bvInxQKUWniaa1PxmFwlmO96bnGVvua65() {
      int var3 = -87863182;
      MioType1456 var2 = this.m$$WbXlf0MM2BDbcpaaE5xc9tU50u1wtXL7W4SKCml3LhdWxdAFcLuTpatyJdm8ZeygYVGzvkSw2W26ahjlPiQOtjZVka2kA51vd;
      float var10000 = var2.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var3);
      MioType0042 var4 = ((WarpModule)NativeBridge.module(WarpModule.class)).m$$QmTUkfDJJjIKwyG6uMYrD2m8Xp2KGkjSouGhtdSSIFaHc8tGFW5WZ4UBdElomCcA8lV5qF8zxtd9btYJqtzIHcDeWIH1OGr14;
      Integer var5 = (Integer)var4.getValue();
      float var1 = var10000 / var5.intValue();
      if (var1 < MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2) {
         int var6 = 1073741824;
         var10000 = 2.0F * var1 * var1;
      } else {
         long var7 = 4607182418800017408L;
         int var9 = -1073741824;
         float var10001 = -2.0F * var1;
         int var10 = 1073741824;
         double var24 = var10001 + 2.0F;
         long var11 = 4611686018427387904L;
         double var15 = 2.0;
         double var13 = var24;
         double var25 = Math.pow(var13, var15);
         long var17 = 4611686018427387904L;
         var10000 = (float)(1.0 - var25 / 2.0);
      }

      var1 = var10000;
      String var10002 = recoveredText$10();
      WarpModule var10003 = (WarpModule)NativeBridge.module(WarpModule.class);
      int var20 = -146605430;
      WarpModule var19 = var10003;
      int var21 = var19.m$$gIQxzYnCyl2GBsGPB4NS7YtvHgdFH9ex8aEluumZXgYpf0nCTe4qllCmB1xHr1V8EcD9WfN1xacIfOIbWKEIZUujoQvbsDudA(var20);
      return new IndicatorModule.MioType1235(var10002, String.valueOf(var21), var1, null);
   }

   private static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      StatusEffectInstance var0, StatusEffectInstance var1
   ) {
      StatusEffectInstance var2 = var0;
      if (!var2.isInfinite()) {
         StatusEffectInstance var3 = var0;
         int var10000 = var3.getDuration();
         StatusEffectInstance var4 = var1;
         if (var10000 < var4.getDuration()) {
            return true;
         }

         StatusEffectInstance var5 = var1;
         if (var5.isInfinite()) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void g() {
      w[0] = "NT p'\u0004NT7,+\u000bT\u001f72+\u001eSnels^";
      w[1] = int.class;
      x[1] = "java/lang/Integer";
      w[2] = boolean.class;
      x[2] = "java/lang/Boolean";
      w[3] = ",nhc\u0015I\"g/k\u0012Rofb*\fT\u0011btz4eqN\u001f_\u0010L\u0007Aw82\u0013+?\u0003x(k;Gu`8P\u0016z\u007f:\u001bG;|\"{L@'O\t~\u000b@sI\u0016k\u0019\\&q>J\rP\u0004;-L+\u001f\u0006_\u007f=H\u0014\u0002Yth\u0012\u0015$g\u0005E8\u00126]tH\u0012P\u0002msDO";
      w[4] = float.class;
      x[4] = "java/lang/Float";
      w[5] = long.class;
      x[5] = "java/lang/Long";
      w[6] = void.class;
      x[6] = "java/lang/Void";
      w[7] = "2}n\u0013yA9r\u007f\\\u0011A7}l";
      w[8] = "R)+\r(~L!1BJbK<";
      w[9] = ",[n\u0012\u0002\u0018\"R)\u001a\u0005\u0003oSd[-EyH(\r(Ntd\u00181\f\u001dv\n\r6\u000e\u0016\u0004].\n>\u0011+\\3\u0019\u0001\u0006\u0017\u000e/\u0006\u001dEt{\u0015\u0015 &\u001b\t\u000b+\\\u00065r.GXF\u000e]03'F\u0015V\u000e+;\u00185]\u0007\u0017\u00048\u0018_#\u0014<\u0016\u0007]\u001a%\u0007.\u0014i\u0007\b9F\u000b|\u0013'8";
      w[10] = "uub<9X{|%4>C6}hu8ZJ%xhi|uQ5\b\u0013ZA ;b9Cy`\u001b\u001c?\u000fRq\u0015\u0019\tgru\u0019\u0015\"Y]I\u0001\u0002\u001fN[C\u000fa&ShV>\u0003\"zkV9'\u001a_V['9\u001bX_I$\u0015\nF,%'a$fkz93bAJ|\u001b94\u007fnF?\u00074";
      w[11] = "rZ\u0003|%HrZ\u0014 )Gh\u0011\u0014>)Ro`Cgp\u0016";
      w[12] = "Nh\u0013HR1@aT@U*\r`\u0019\u0001z\fO]wvml\u0014LvwO,kXT\u0014\u0002\t\u0010`psqhnYLNn\tetsuH\u0018PwxVk:\u0012Z\nS\u000e;MeXV\n6B=hIm\u001bJcUi\u000b\u0018Q<O\u0013w\u0017G=VN\f\u000eKLOMX/qT\\@q4MO\bKj";
      w[13] = "MR\u001b6\u0006hC[\\>\u0001s\u000eZ\u0011\u007f_PnmA\u0001\\fe]\f,\\>\u0012\u0005]0#}JGa\u00159h\u0013r}\u001c'wRPF\u0015\u001cnYzy8\u0006JzG^.5i\u0018_\u0005([od[\u0007\n\u000eRTcso.loTQ+)5zdm\u001e7Wio\f\u001d&Lo\u000f\u0003<\u001e\u007fMXR\u0012\u000b";
      w[14] = "\f{\u001a-G&\u0007t\u000bb&(\f\u007f\u000f8";
      w[15] = "LV1J\bkR^+\u0005ojCE&_Il";
      w[16] = "\\\t\u001bzXUW\u0006\n54VY\u0004\bz\u0018";
      w[17] = "<5NO\u001d\u00192<\tG\u001a\u0002\u007f=D\u0006\u001c\u001b\u0003eT\u001bM=<\u0011\u0019{7\u001b\b`\u0017\u0011\u001d\u00020 7o\u001bN\u001b19j-&;55f\u0006\u0018\u0014\t-q;\u000f\u0012\u0003#\u0012\u0002\u0012!\u0016\u0012p\u0006;\"\u0016\u0015T>\u001e\u001f\u001b\u000bJ?\u0019\u0016\t\bf.\u0007ee\u000b\u0012\u0000'\":\u0015@F\u0000\u0003<7J\u0010>'\u0006\u0013t\u0010R<tDP\r\u0019%\u00140o\u000e<\u0001\"5l\"Dd\u00012U\u0015 (\u0001\u0004U=!62\u0004v>\u0000e4\"K54\t#\b\u0011-\u000627&E\u0018\u0002'\u001a\bO\u0005C#\u001e\u0014\u0017G\u0003c$0\u0010#\u0006\u0014 \u0013\u00103:\"2\u0014O\u0011\u0010\u0013\u001c\u0001wF;\beWG\u0007\u00137)%x";
      w[18] = "\u0007\u0018bw4k\t\u0011%\u007f3pD\u0010h>5i8Hx#dO\u0007<5C\u001ei3M;)4p\u000b\r\u001bW2< \u001c\u0015R\u0004T\u0000\u0018\u0019^/j/$\u0001I\u0012}).\u000f*+`\u001a;>H/I\u0019;9l\u0017l$6'r\u0016k-$$^\u0007u^H'*)U\u0019\u00179xor8\u0011\u001br9L\u001c+?L9 \u0007YhbhU\"I\u0000)5j\u000f\u0004uk8U\r)>p\nK\u0013\u0019\u0006T\u0016s!>\u001cP\u0014c?\u0004tJ\u0014J\"9<pl]&M\u001e-\f}8\u00148_\u0007eX$=W\u000e= )\u007f\"14\u0003\u00108.+v\u0007O~^1K\b)5#3E>(}p.a^9\u000bi";
      w[19] = "\u0014\\O 6|\u001aU\b(1gWTEi(\"1|\u000f\"\tt\u001f`5\u000fnz\u0001P;.\u0014C\u0017nX\n7!>P(\u0005gr)q*u3E>Z(:3\u007f\u0003T7\u0004\u0010~\u000b\u0001\u0010\u007f<*+A\r\u00179@\u0001X\u0002\u0003l{N\u00000/\u000f{>h\u0000\u001b%e0a\u0019\u0004=C2s\r7\u001cQ\u000fqS58";
      w[20] = ":X0\f`0$P*C(0>Z2\u0004!+~j3\u001d>)9\\4";
      w[21] = "t1#1Cf\u007f>2~>~l9;7";
      w[22] = "c\u0017L\fF\nh\u0018]C!\b}\u0013]\b\u001a";
      w[23] = "\u0016a";
      w[24] = "V\u0015D\u0013R\u001fX\u001c\u0003\u001bU\u0004\u0015\u001dNZS\u001diE^G\u0002;V1\u0013'x\u001db@\u001dMR\u0004Z\u0000=3THq\u001136b Q\u0015?:I\u001e~)'-t\tx#)NM\u0014K6\u0018,I=H6\u001f\bq\u0018u;\u0001\u0016p\u001f|)\u0002:a\u0001\u000fE\u0001NO!H\u001a\u001f\u001c\t\u0006i\u001c=\u0016_8M&\u0019(_TVTN/S3Q=?<l\u0018n\u001b?\u001fM\u0003tF>Fw\u001bV\u00198\u0006P?AA</\u007fH}8\u001c+W\u001bY92-QGZ5&\u001ax7\u000e5XM_\u001ez\u001c\u0013\u0010H\u001d}7%N\u0003\u0013m\u001c\u0005\u0007\nDc\u0011\u00192\u000b)r4=$t'C'_/wBt%\u0003F";
      w[25] = "\fN\u001e3\u0013\u0014\u0007A\u000f|p\u0019\u0012G";
      w[26] = "(\"I#\u0014 &+\u000e+\u0013;k*Cj<\u001fvv%\b\u0015-\u0017\u007f)\u000bM,+\u0010\u001e&\u0013|0~\u0013\u0002*,\t+\u0005\u001c\u0019#p/,x\u0007\u0001++\u00036I\u001b\u0006(\u0005<Hy\u000e(\u001f*\u0013$\r\n)\u001c\u0013:}r\u0016)7z&\fP\u001eH\u007f4\u0014P\u0004>?}\u0006\b\u000f/<\u001d3\n\r\u0018{r+_\u0018%";
      w[27] = "V\u00152']4H\u001d(h\u00154R\u00170/\u001c/\u0012$6#\u0017(_\u00150#";
      w[28] = "1\u001c/QXp\u0003?!X\u001fx\u0004$lYR9Z\u0007\fn\u0002GY1\u0007^OjYip\u0006\u001ev&*(D\"S<?qq>Z\" 0S\u0005S\u00199;y:~\u0003\u001d\u0018D\u001dh0>z\\Fn^8\u0006XDL\u000b\u00056`0)+;\rW\u0012m,b\u0018g.X2\u0000\u000blO[#\u001b\r\f@z\u001b(/[\u0011T\u000ek";
      w[29] = "LBX#\u001b\u000fRJBlz\u0018LFM6F";
      w[30] = "\u0011[A<\u0010V\u001fR\u00064\u0017MRSKu<z\u000b{\n=2\u000f3S*b\u0015~\u0013Z>77\u0001Jy\u000b:\u0000h\u000e\t\u0018%LW\u001eM\u0007\u00070|2X\t\u0016;v>\t\u001a;;v$z\b;\u0018j\u000f_;\u00168n9I\u0006i4p-\\\u0004\u00103\u000eNY\u0007\u0007O`\bn%=\u001e_HkX\u001c5\\(\u0007*\u001c8";
      w[31] = "TXx \u001c(_Wiov+K[b$";
      w[32] = double.class;
      x[32] = "java/lang/Double";
      w[33] = "~O|PJxcZ$r\u000bu{\\";
      w[34] = "\u0018M/c\u0015>\u0016Dhk\u0012%[E%*\u0014<'\u001d57E\u001a\u0018ixW?<,\u0018v=\u0015%\u0014XVC\u0013i?IXF%\u0001\u001fMTJ\u000e?0qL]3(6{B>\n5\u0005ns\\\u000e\u001c\u0006ntx69;cjf7>2qiJ& A\u001dj>\b\u0000\u0006BtlN''DVf\u0018\u0019\u0003~rX\u0018u\u0018\f%Z4\b\u0016r4`(?\u001c@jo\u00148\u0000nX_\u0011\u0015\u0007|g:\u0019$GlB_\b\u0015\u001bX`~\u000b\u00106OL\u007fO8\u0001][>\t`\u0002K[7+<8kXDL\u0002\u0001\u001ftg+3\u0010gRw-\t$zl@\u001f:/[La-%&Nw}Kf;jhC";
      w[35] = "HJv)@UFC1!GN\u000bB|`h^NL))LmA@atNNI\u001fa}GWAv/*ETQB-\u0012\u001dbHM\u0002*ZhWu<\u0005[rql\u000f\u0007@c\u0012x,\u0000oIVxm1STNK\b}LBix\"\rDy\u0016L3%YXbKl\u0010\u001e\n@z\u0011!Axvi\u000e\u0003n";
      w[36] = "'rB\u001bR\u00068~FJ)\n/aaHM\u0016$\u001d\u0006\u001eSS4|\u0006\\N\u0001I";
      w[37] = ">\u000f8\\\u001f+2\u0006?[`<3\rY\u0011Z>3\u001f?A\u001ao'ah\u001a\u000b9!\u00078ZZ-_";
      w[38] = "6m\u0007\u0004 q37_]N/1'Fg'yf5E\u001e7.0,:";
      w[39] = "\u0012itH/\u001fJwjH\u0014GCf\u001aG$\u0014MucWsBT\n#H*@\u00160sN/I/";
      w[40] = ">%U6({`6\u001dkL&e7m:0<_,i?+.\u007fK\u001ed6\u007f~*\u001e&+-\u0003qV)17rz\u00169,G";
      w[41] = "*f\u0003\b!b5'\u0003TOW\rnm>.n&u\u00015r<7Vc+p\\\u0010qX\u0014*=tV[\u001d>=\u0010V\u0006\u000f\u0006^8HlR0\\\u0000[U\u00042a\u000b(VS\u0001h\u0007qs\u0015\u0003\u007f\u0010ya3\u0017~\u0016F\r%\u000b`\t)^\u0015=kuU[2\u001fC'/m4\u000fn\u0003QLV\u000fu)Z|ot{1u\u0002_49+r<Vp\u007fqk]V2b#\u0016";
      w[42] = "<,zKY\u001a8+b\u001e3\u001a2<fAI\r\u0019\"}fN\u0004;Er\u0010\t\u0002 <bG_\u001b_,+\u001aQ\u001f&<|LH`";
      w[43] = "9D\u000eY{AcQIU\u0005R>Qp\fyI$_\u001d\u0011lXc.\u0015\u0015fW(C\b\u0000w\u0010YK\f\nx[4V\u0019\u001b?*";
      w[44] = "T\b\u001ap|,S\r\u0018+F'G\u0018'O\"\u0006W[=s,<Rz+}%\u0019\u0016\t:&{8\u001bU\u001dL\u0006|\u0015JELy{\b\u000fC^y\u000f+i\u001cE%=9\b0f,3\nx=H/\u000f\u0007\u00059x\u001ar'~<V-%%v@M\b\u000e\"x\u001fM\ny\u0005p@E!8Q\b8r7\u0019*P%\u0017\u007f}\u0011\f\u0006v\u007f?\f^{*%,\r\u000fJr;2\r4";
      w[45] = "@1\u0010\u000fxk\u0018/\u000e\u000fC;\u0001?\u0004\u0000?=\u0007R\u0014S~9\u0013j\u0011\t&`}";
      w[46] = "_8\u0016d\u0015J\u001d7\t<g\u0011\r6\u000e2\u000b#Zp_mVt\\zWj\r\u0014\u0003(\rjg";
      w[47] = "2w7\u0007o\u0001b7f\u0013\u0011\bn1\u0002\u0002u\u001anM5[+\u0005|4%\f}\u001c\u0003";
      w[48] = ".&6jRz,'!#1qin\"ECp|2\u0004VN{y$cqw*}?\bJOmy%\u0011#\n$=\u0000\u0017buj\tzgDN]\b&!Z{Vt8'vPD5$\u001byPmu\u001b\u0004 Toz/\u001a\u007ft(*\u001d;|SN)-&w\bw\u001c\u000f\u0000A\u000f.\tz\t*NS$\u001c$\u001b\br{,a!Xt~%Xu\u000f-+,&j[.&B";
      w[49] = "[&I.9>\u00038W.\u0002`\u000b9c!ysf,\u0017r`p\u001f<@$y\u000f";
      w[50] = "\u001ds3\bi\u001c\u000fj*\u0002R\u0016^'\u0001\u001f\u0013K*0\u0017]*/(hn\">(7g\u0015]nJ\u0011Q\u0011\u000f?\r)m6>-9BI?),\t\u0017k \u001b\"B\u0000J)>8.\u0015R\n$(B*Z3%\u001b\u00130G\u0000$\f<NH\u0013\\m\u0014/j\u0013&(3\u00124\u001d\t\r\"Hq)-\u0015I7v5ch\u0002\u0000v!\u0012cB\u0010kQ";
      w[51] = " g:1@<'b8jz73w;2=#y77\u0006(\u0011\"\u0006\t1Ao]b*-\u001f-&!k&$\u001d/>6\bG\u0017aa\u0005\f8\u0018M\u0017\u001b\u0011B\u0016N\u0005\u0010j\u0014habk?#<rd`<(4vc\u0016m5\u0015x#$\u001aC\u0000F#\u0006/\u0011\u001fRf\u0015;\u000b0\u007f?'':)Z\u001ceVG1q=`g\u001f/o=[oE('&:o\u00075u[5$K(|e22\u0014-\u001f";
      w[52] = ">\u001b{=\n\u00012\u0019dxh\u0005=\u0005f+/\u0015TX}x\u0006Bn\b{}\u000f{>\u001b{=\n\u00012\u0019dxh";
      w[53] = "a|]\u0017\u0004Na}Z\u0004<\u0016+,{9m\u0018U=A%Z\u0012gcN\u0019]\u000eIQ~\u001cp\t[n\u001b\u0014AIKK~\u0005p\u0015\u007fi_\u0006u8hE^B]\u000fzR\u001f\u0004\u0005\flR\u0016&Y6LQeAg\u000f8}F&V\u001e@[V l*]ea\u0012_!|E@ @(i~\\F\u00035Maby\u0003I:{\u0018G\u0005\u0001d\u0000\u001bI\u0005Lm`D\u001b_L\u0007";
      w[54] = "\u0011H\u0010I?%O[X\u0014[wHA\u000bX\u0005pH[\u000f$ah^[\u0012Uj(NFb";
      w[55] = "h6|\u000b~Wo3~PD\\{&A,\u0015R\u00057{0\"X7it\f%D\u0019[D\t\bC\u000bd!\u00019\u0003\u001bAD\u0010\b_/ce\u0013\rr8OdW%E*X%\u0011}F<X,3!|\u001c[_T\u001fEhw|3.T\u0010Ql5\u0014`\ro[\u0007'k,Oz58b9tfS{\u007f\u001dkXl/\u0003'j-Vx\u0000ok\u001d\u0007 W&is\u0005!@o\n$\nzWn0t\f\u007f^W";
      w[56] = "\u0005&ZoiI\u0000|\u00026\u0007\u0011\u0006g!aw\ro%\u00012iHUu\u00077`q";
      w[57] = "\b\bS.=\b\n\tDg^\u0003O@\f?\u0007\u0017\"\t[\u0000`_\u0018\u0003s!:(X1Z\u0019\u0012Z\u0007\u001cDn2\u0001<VY\u00191\u0018Z\u0001c</\b?\u001dA=\f\b +\u0002\u0005\u0013\u0005\u0002\u0016b=b\u001c\n-W32X?\u001e\u0004\r?\u001a\u001d+F0\u00038\u001d\u0006[`\u0011>S\u0001e\u0002$7<\u000ea'\u0005\u0007-\\^_8^_\u000eD35YS\u0001=9fZ\u0001\u0015Q4aV\u000el";
      w[58] = "V-;xO\u000eQ(9#u\u0005E= n\u0012\u001c%I\u001fm78\u0013L\u001cAO]0K%v+\u00110}%^*\u000f\u0003}\u0006]\u000b\\\u0005[;V?0\u0012qaN\r\u000b\u0006_5{\t\u001e+q?fH\u001a/mg$\bZ\u0015I`@\r-\u0011j`P1\u001b\u0003m?r\u001b*-x\u0007%01T.7d\u0018\u000e\u0018\\\b\u001fJ\u0012\u0011 (!\b\u001d\u000exZ\"\u0016\u000e\u000f*kz\b\u0010\u000f\u0011f/L_\u0003q9}\u0016_i";
      w[59] = "\u0002?\u0011$ZP\u0010&\b.aZAk\u000f\u0000.X'x47-D\n\u0019\u0016\u0010 V\u0010v7\u0012!X=>L\n=T-'?$\u001f\u0006\u001c&\u0003u\\\u0007\n\n\u0016u[\u0004\u0010\u0003\u0016~\u0011\u0004\\\"\u000b\t^])94-\u0013m15\t!\u0010a\u0007\u007fO&[Q!>\u0011\u001f\u0018\\7\"2\n\u000fC6+Nr\"@=\n\u0012O[N\u001f:\u0003>P\u000e\u000f's";
      w[60] = "C\u001aOR3F\u001f\u0014Q\\X\u001d_YEc\u0001\b\u0001$Li)\u001cI:`Y\u0017 9Ilyg)\u000f\u000bjM463DGRh\u0011>\u0011W_=*#\u001a{Z6@\u0015>vOd\u0001\u0017\u0011aG\u0012A\u00035P\u001b\u0006H>\u001ef\u0013\u0007\u00165LZK39\u001d2kH\u0007;>4x\u007f%\u001a\u0014,TH#4\u000e\u0019c\"aG\tMWCa\u0005\u0014\u001f*\u001bg\u0002K\bK\u001b%\u001f\u0019u";
      w[61] = "\u0007\u001f-YJ+\u0001\ro\u0001&.\u0004\u0006:+G6\u0018<2-A7\t\u00048a\u001d4\u001b\u0003kQ]v\u0001\u0004U\u0004Z)\u001e\u00118\u0019O8Y`";
      w[62] = "%B\u0005 \u0018\u0010<W\u0006\"%\u0013n\u0000I@WN.^*'u\u001b\u0002G\u000fVi*\u0002\u0017\u000bbe\u001a\bH\u0011Q{\u0012+h\n\u007fwN\u0003R\u0010@\u001a7+E\u001ct\u007f\u0014\u001eL\u001bBh\n3P\u001dat)'c<oZ3|^\u001b-l\u001a\u007fCG,CF\b\u0015Fz@\u0017\rJ\u0016}I\t!kI]C0\u000fk-\u001d\u001aL\u007fWH#\u001c\u0004!,";
      w[63] = "+xXp\u001d\"pv\\/|<=08\u000e-2C!\u0002\u0012\u001a8q\u007f\r.\u001d$_M=+0#MrX#\u0001c]W=20?iu\u001c15\u0012~Y\u001du\u001d%lN\\3E&zNU\u0011\u0019\u001cZM&v'%.a\u0005\u0011\u00164VG\u0015\u0017,\u0000Ky\"%\u001f\u000bjY\u0003\u0017\u0000\u0002\u007fb\u001fqC\u001f[}!NF(ca\u0014?Mhs|du\u0002!r\"T5@;u\u001cX~Ef{|\u0007,\u001ff\u0011";
      w[64] = "\b\u0010m-0\u0019XP<9N\u001a\u0015\u0006Z\u0001\u001f\u0014k\u0017`\u001d(\u001eYIo!/\u0002w{_$\u0002\u0005eD:,3Eua_=\u0002\u0019AC~>\u00074Vo\u007fz/\u0003Dx><w\u0000Rx7\u001e+:r{Dy\u0015\u0003\u0006Wg\u001e$\u0012~qw\u0018\u001e&cO@*--Boa\u00182$WT}~q9sKCA,\u001a\bZ9.!\u0012\bH\u0006pt\u0014UT` 4EA*";
      w[65] = "w<JZZ4qt\u0014!\u0000g4f\u0010M26x;J\u0010e3.8\u0019\u0018_c(=\u0010!";
      w[66] = "e$i(\u0012\u0002>*mws\u001csl(*\bF?\n/i59'y5H2>\u0005\u0006\u0005p.4\u0001|?+(\u0001\u0006:2S(\u0019\u0004\f\u0011l\u0013\u001f/\u0010\u0019y\"F4\u0005\nJK\u00064\u0003nK7!\u0016'-P\u000e\u0006#;6N*4\u0015\u001f\r}?\bf9\u0013t\u001f\u0018.#$r\r\u000b\u0010\n1TB\u001b\r\u001ao\u0016JF%x(wJ\u00048*U,\u0002\u000b\"0$'B\u001b?@";
      w[67] = "/3\u001bMK\u001c=*\u0002Gp\u0016lg\u0005},\u0014\u0011&\u0007[*M\u000e/5[\u000f\t$4;z6\u0019\f!\u0000l\u0012\u0014\u001d\u0012;DK\u001c\f\t\"X\u001e:+\n0w\u001d\u001d\u0010!\u0005\u001cL5&\u0015<V!\f& )`52)u!`\u001aL*\u0001#tM\u001f\u001b+6l@\f\u001er\u0016|9C!,\u0018X\u001a-:+\u0019&\u001b\u0017.:\u001aH\u0019\u00169sy";
      w[68] = " r\u0014:||xl\n:G*s\u0011\u0013l}/bh\u0003;+6\u001dxJf%2dh\u001d0<Mt!@>84dv\u0016'Gp~\u007f\u001cgv(`a\u001c\\";
      w[69] = "JMHB\u000b\u0001GJDMr\rE\u000e\u0014k\u0015\u0001AuM\u001f\bUQ\u0014M]\u0015\u0007,";
      w[70] = "Y\u0010T\u00112+[\f\bKM,K^;N\u0006(V#\b\u0006\r\r\u000656J=\u000b&2 \u0005w\u0019\u0003\u000f6\u0019r\f\u000eK\n9r\u0004\r.;I\u0013\u0011=\u0010'\u001d7))\u0010\u0016\u0004\u0001\u000eXB+\u0018<4\f\u000f\u000e),\r9\u00021$\u0011\u0019\u001710\u0011\u0000\u001b' \u0012)\ry\u000b6$E \u0012\u000b\u0002*\u001d$\u000f\u000b,Rttv\u001dJ\u0017\u0015t4\u0000\u0018jN<;\u001a\u0002\u001bE|+\u0007r";
      w[71] = "eK\u0012\t%nwR\u000b\u0003\u001ed&\u001f3][jfJ\u001a\u000f\u007fp`wO\tq0Kx\u001c\u0012u`u\tK aP[}K\u001cG\\DP\u0010>$yzp1+@]:s+=UNTpJ8y\\[r\u000b\u001aDD6T7\u0007qoFM\u000b!^:EM\u001d=yJtI\u001c)/ltu\u001c\u001c{Lww\u0013b$pxN\u0000\u0013/0hSp";
      w[72] = "\u000f8\u0011\u0018k?Q+YE\u000f}[2\u001e\u0018Hm2l\u0012\u0007rsCgR\u0017o\u0003\u000f8\u0011\u0018k?Q+YE\u000f";
      w[73] = "HWZ\\\u0001\u0019\nXE\u0004sB\u001aYB\n\u001fpM\u001f\u0013UN'MTP\u0010\u0003VF\u0014@\rs\u001d\u0006W_\u001d\u0002\u0016FGBmIV\u0005XR\u001cB\u0016\u0015E\"QC\u001eHOB\u000e\u0011DH%";
      w[74] = "CkY\u0015FS\u0013+\b\u00018P^}{\u0015DGK\u0013\u000bC\u0005m>\u001dV\u0007qk6\u0011R4\u007fU\u0010a\r#U~\u0016\u0016[\u0003}\u000b\fj\u000b5i{\b(\b2xY3\u001a~\"hL\u0014ic\u001ehk0\u0000{:Jx\f*\u000f0vuB+q\u001eFh1\u0015t\u0015Zy\t\u0015`(R\f\t,{&vLB<sy\t\u000f\u0019=L\u001fYOH)2";
      w[75] = "c\u0013\\>\u0019x|\u001fXobo`\u0002L~\u0019xG\r]i\u0019\u00154C[<\u001ft4\u0001Fnb,2\u0006\u0019y\u0003,p\u001bK\u0004";
      w[76] = "CBZbkH\u0019W\u001dn\u0015FJX$hdQ^XUc$AC(\u001e#g^SY\u0015cwC#\u0012U hSR\u0019\u00150u#";
      w[77] = "VL\u00036{dZN\u001cs\u0019t[Q\u0007 pxb_\u00070t\u001e\u0005P]# $UVX*\u0019";
      w[78] = "k&\u0015u9@;fDaGCv0\u000e$\u001effXEy!K+-\u0007t\u001eI\u0006f\u001cF\u0000W6^8Z8e\u0011D<X({+,&X\u0001f\u0016d\u001c \u0016bbFA@6|;`3K.\u001c\u000be;Bvd\u0006'N}\u007fG?`Bg=C`&2}\u0000L\u0006mO\u007f\u000ez\u0007%\u001cb*\u001a\u0016S\u0005\u0019%\u0018av\u001ab7_!-~ x\\ba\u001f :A0\u001cB)~\u00190|\u001d{$\u0019Z";
      w[79] = "\u0013,Vei&\u0015d\b\u001e3uPv\fr\u0001%\u0011&W\u001eo'V.\u0016\u007foeK|k";
      w[80] = "f\u0002#1\fYeIf6w\u0006&\u001f4j7\u001d{og(5\rj\n+6+*sZ#\u0011G\u001eO\u007f1/. D_\u0016j(]HN1*L/Z\fd.I8qn8\u00111\u0001Vp\u001066;1S?\u0019M\"Ph#kO(2s\u00018(\u0002Fo>):]JY\u0005,\u0015\u0000rM8\u0015)\b;Q;WM\u0012xN*&FRhSZnH\u00192N;n\n\u0004`3`&\u0005\u001ezBkf\u0015\u0003\n";
      w[81] = "D\u0005\u000fx\u0007\u0004\u001c\u001b\u0011x<T\u0002+\u0004f@Dy_\u0007 R\fC\u000f\u0001%[5";
      w[82] = "59>\f9A2<<W\u0003J&)\u0003+RDX897eNjf6\u000bbRDT\u0006\u000eOUVkc\u0006~\u0015FN\u0006\u0017OIrl'\u0014Jde@&PbSwWg\u0016:PaWn4fjAT\u001dSXS5x>4iBM^.2SvP`\u0019\u0000`}q@82\u007ftd{$T<i@d\u001ak<]r4-U~Rml_V`Al>n\u000e~_l\u0005c[:\u0010`e<\t`\u0010\n";
      w[83] = "J,./1\u001bJ<d<\r\nJ1\u0014%=_E2m5j\t\\M";
      w[84] = "\u007f@\bU9.=O\u0017\rKu-N\u0010\u0003'Gz\bA\\p\u0010|\u0002I[!p#P\u0013[K";
      w[85] = "I\u0016O\n;EK\u0017XCXN\u000e^N9gt^\f^B&\u0012^\n@'aD[?yD6Ii\u001dF\u0017\u0015f\u001c-E\u001c<K\u001f\u001dM %eZM{K>PnN\u001c\u00117RK\u000f\u0018\u0014\u001cq^.`\u001d<Qg1n;9YG(\u001c94z\u001b\u0010|;ejK+o%bB\u0013\u000eb\u001c!dO\u0018\u001c{bZP\u000fQ\ni\u001a@\u0012!";
      w[86] = "u\"hbW\u0005jvko9\u0005rx,a~\u0015\u001b%nv\u0001\u0006z%,kS{u\"hbW\u0005jvko9";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Indicator";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Resistance";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Strength";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Layout";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Render";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Width";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Prefix";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Hide";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Vanilla";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "Indicators";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "Warp";
   }

   static {
      String[] var29 = new String[]{
         "\u00d8j$\u0017$0",
         "\u000bS\u00b8Z\u0097",
         "\u00a1\u00a3\u0011U",
         "w\u0010\u0098\u00af\u00d5o",
         "\u00bf\u00b1\u00f3\u00fc\u00f5\u00ba\u00c5u0",
         "c\u00b7\u00a3\u00cb",
         "\u0010\u00dc\u00be\u00b9\u00f4\u00c1",
         "\u00fd\u00f5\u00f4!\u00cc\u008aN\u00b2",
         "]\u00b2dk",
         "\u009e5!\u0082\u00ebx\u00fd",
         ":\u008b\f\u00ee\u00d3s\u00ad\u008d",
         "\u0090\u008ay\u00f1A\u000eTU\u00a4l",
         "\u008b\u00c0\u001a\u00b8-'\u00d9p\u0015\u00c8",
         "9\u00d5#p\u00ef+\u0086GX\u0019"
      };
      g = var29;
      String[] var30 = new String[14];
      h = var30;
      long[] var31 = new long[]{
         -3685667386321983942L,
         4645132426265046939L,
         8451908649898344069L,
         -1725096948010539145L,
         -6635955442479135844L,
         -619688933443512123L,
         5980450886726740519L,
         5227390427088362155L,
         -5888396105754650602L,
         -1708689349017383974L,
         644859587931388119L,
         1100023164452706844L,
         5496881015186118481L,
         6691638099314787150L,
         -3490367655688585254L,
         124646878686716930L,
         4190201643545699260L,
         -2539835048823066879L,
         6210774471672226039L,
         1812684573962682558L,
         -6269849615081801983L,
         -5595455263654669378L,
         8354999075705195723L,
         9195618920583542948L,
         5707175895449875650L,
         6322897910981588609L,
         -4328482916091306777L,
         1841832421063758602L,
         690776273617522566L,
         5750337017155273449L,
         -3894434377281835402L,
         -3929012786264102123L,
         -2648016548306670110L,
         -7592087648319455479L,
         8102467335842276451L,
         -6601621848714278027L,
         -3969391186763571979L,
         -1161470455920258978L,
         6732560554441139875L,
         1044110392585243452L,
         8075527018909283496L,
         6574680547959764859L,
         8489348272784226674L,
         -7980044578543493701L,
         -3350467911166969762L,
         -3768150895656428834L,
         -6995015084686712281L,
         6225701333375651585L,
         -4652655532198432039L,
         5291139844301341673L,
         -3845694678556748146L,
         3067701131587934809L,
         3032340039290651331L,
         4930324756722203651L,
         -4163976126858842387L,
         7276225130170059538L,
         -936036290638033514L,
         9067525786153084401L,
         2599444700463840570L,
         -8116586333845549474L,
         285901660405240321L,
         -618606768087771306L,
         5676412401178329171L,
         5314342018495358974L,
         -8678409333160128296L,
         4511649054737244770L,
         -5875679021417576131L,
         -2170726811643560178L,
         -5779998606252196790L,
         338700387645490818L,
         -2468116504745433669L,
         -8922280787484108321L,
         2357461836043423014L,
         5570872335116367535L,
         6240540428508102654L,
         -8728629673881618711L,
         -526849782428599887L,
         -8636865029291492725L,
         6368551893177225470L,
         -6431304621611269210L,
         3454760854590377325L,
         5446870523330393002L,
         -7523076172906716007L,
         2513990816397419560L,
         1790806538396682763L,
         -5865851733909467790L,
         -6737264696117552495L,
         8004791459119856841L,
         -3758199175737921305L,
         -4905064276270850488L,
         -3825529696058139213L,
         3396149114136862586L,
         5033477061516941472L,
         3012250884947654120L,
         296627628043912032L,
         4086208053949827414L,
         4146959115724522845L,
         1607252049705312381L,
         -2762821568153068670L,
         6946579394622389276L,
         -5369097897605156904L,
         2020863637557858452L,
         4161321003003152139L,
         3398129793762513666L,
         6683542327239701024L
      };
      m = var31;
      Integer[] var32 = new Integer[105];
      n = var32;
      long[] var33 = new long[]{
         1884247821781757103L,
         4807262669124056929L,
         9114909985288075676L,
         513459029395184296L,
         5585930957153979898L,
         6762236711493344747L,
         571696611408935353L,
         239818064305020794L,
         8239273934229333340L,
         1988076724836742183L,
         2266538495349871730L,
         4909633986548408777L,
         8528027623342955842L,
         374819065086136412L,
         1290243677908323688L,
         6927304997920353356L,
         6156274641538910201L,
         8786563039286293198L,
         2014880122026364320L,
         5297148352347287099L,
         6266633495730507965L
      };
      q = var33;
      Long[] var34 = new Long[21];
      r = var34;
      Object[] var35 = new Object[]{
         "NT p'\u0004NT7,+\u000bT\u001f72+\u001eSnels^",
         int.class,
         boolean.class,
         ",nhc\u0015I\"g/k\u0012Rofb*\fT\u0011btz4eqN\u001f_\u0010L\u0007Aw82\u0013+?\u0003x(k;Gu`8P\u0016z\u007f:\u001bG;|\"{L@'O\t~\u000b@sI\u0016k\u0019\\&q>J\rP\u0004;-L+\u001f\u0006_\u007f=H\u0014\u0002Yth\u0012\u0015$g\u0005E8\u00126]tH\u0012P\u0002msDO",
         float.class,
         long.class,
         void.class,
         "2}n\u0013yA9r\u007f\\\u0011A7}l",
         "R)+\r(~L!1BJbK<",
         ",[n\u0012\u0002\u0018\"R)\u001a\u0005\u0003oSd[-EyH(\r(Ntd\u00181\f\u001dv\n\r6\u000e\u0016\u0004].\n>\u0011+\\3\u0019\u0001\u0006\u0017\u000e/\u0006\u001dEt{\u0015\u0015 &\u001b\t\u000b+\\\u00065r.GXF\u000e]03'F\u0015V\u000e+;\u00185]\u0007\u0017\u00048\u0018_#\u0014<\u0016\u0007]\u001a%\u0007.\u0014i\u0007\b9F\u000b|\u0013'8",
         "uub<9X{|%4>C6}hu8ZJ%xhi|uQ5\b\u0013ZA ;b9Cy`\u001b\u001c?\u000fRq\u0015\u0019\tgru\u0019\u0015\"Y]I\u0001\u0002\u001fN[C\u000fa&ShV>\u0003\"zkV9'\u001a_V['9\u001bX_I$\u0015\nF,%'a$fkz93bAJ|\u001b94\u007fnF?\u00074",
         "rZ\u0003|%HrZ\u0014 )Gh\u0011\u0014>)Ro`Cgp\u0016",
         "Nh\u0013HR1@aT@U*\r`\u0019\u0001z\fO]wvml\u0014LvwO,kXT\u0014\u0002\t\u0010`psqhnYLNn\tetsuH\u0018PwxVk:\u0012Z\nS\u000e;MeXV\n6B=hIm\u001bJcUi\u000b\u0018Q<O\u0013w\u0017G=VN\f\u000eKLOMX/qT\\@q4MO\bKj",
         "MR\u001b6\u0006hC[\\>\u0001s\u000eZ\u0011\u007f_PnmA\u0001\\fe]\f,\\>\u0012\u0005]0#}JGa\u00159h\u0013r}\u001c'wRPF\u0015\u001cnYzy8\u0006JzG^.5i\u0018_\u0005([od[\u0007\n\u000eRTcso.loTQ+)5zdm\u001e7Wio\f\u001d&Lo\u000f\u0003<\u001e\u007fMXR\u0012\u000b",
         "\f{\u001a-G&\u0007t\u000bb&(\f\u007f\u000f8",
         "LV1J\bkR^+\u0005ojCE&_Il",
         "\\\t\u001bzXUW\u0006\n54VY\u0004\bz\u0018",
         "<5NO\u001d\u00192<\tG\u001a\u0002\u007f=D\u0006\u001c\u001b\u0003eT\u001bM=<\u0011\u0019{7\u001b\b`\u0017\u0011\u001d\u00020 7o\u001bN\u001b19j-&;55f\u0006\u0018\u0014\t-q;\u000f\u0012\u0003#\u0012\u0002\u0012!\u0016\u0012p\u0006;\"\u0016\u0015T>\u001e\u001f\u001b\u000bJ?\u0019\u0016\t\bf.\u0007ee\u000b\u0012\u0000'\":\u0015@F\u0000\u0003<7J\u0010>'\u0006\u0013t\u0010R<tDP\r\u0019%\u00140o\u000e<\u0001\"5l\"Dd\u00012U\u0015 (\u0001\u0004U=!62\u0004v>\u0000e4\"K54\t#\b\u0011-\u000627&E\u0018\u0002'\u001a\bO\u0005C#\u001e\u0014\u0017G\u0003c$0\u0010#\u0006\u0014 \u0013\u00103:\"2\u0014O\u0011\u0010\u0013\u001c\u0001wF;\beWG\u0007\u00137)%x",
         "\u0007\u0018bw4k\t\u0011%\u007f3pD\u0010h>5i8Hx#dO\u0007<5C\u001ei3M;)4p\u000b\r\u001bW2< \u001c\u0015R\u0004T\u0000\u0018\u0019^/j/$\u0001I\u0012}).\u000f*+`\u001a;>H/I\u0019;9l\u0017l$6'r\u0016k-$$^\u0007u^H'*)U\u0019\u00179xor8\u0011\u001br9L\u001c+?L9 \u0007YhbhU\"I\u0000)5j\u000f\u0004uk8U\r)>p\nK\u0013\u0019\u0006T\u0016s!>\u001cP\u0014c?\u0004tJ\u0014J\"9<pl]&M\u001e-\f}8\u00148_\u0007eX$=W\u000e= )\u007f\"14\u0003\u00108.+v\u0007O~^1K\b)5#3E>(}p.a^9\u000bi",
         "\u0014\\O 6|\u001aU\b(1gWTEi(\"1|\u000f\"\tt\u001f`5\u000fnz\u0001P;.\u0014C\u0017nX\n7!>P(\u0005gr)q*u3E>Z(:3\u007f\u0003T7\u0004\u0010~\u000b\u0001\u0010\u007f<*+A\r\u00179@\u0001X\u0002\u0003l{N\u00000/\u000f{>h\u0000\u001b%e0a\u0019\u0004=C2s\r7\u001cQ\u000fqS58",
         ":X0\f`0$P*C(0>Z2\u0004!+~j3\u001d>)9\\4",
         "t1#1Cf\u007f>2~>~l9;7",
         "c\u0017L\fF\nh\u0018]C!\b}\u0013]\b\u001a",
         "\u0016a",
         "V\u0015D\u0013R\u001fX\u001c\u0003\u001bU\u0004\u0015\u001dNZS\u001diE^G\u0002;V1\u0013'x\u001db@\u001dMR\u0004Z\u0000=3THq\u001136b Q\u0015?:I\u001e~)'-t\tx#)NM\u0014K6\u0018,I=H6\u001f\bq\u0018u;\u0001\u0016p\u001f|)\u0002:a\u0001\u000fE\u0001NO!H\u001a\u001f\u001c\t\u0006i\u001c=\u0016_8M&\u0019(_TVTN/S3Q=?<l\u0018n\u001b?\u001fM\u0003tF>Fw\u001bV\u00198\u0006P?AA</\u007fH}8\u001c+W\u001bY92-QGZ5&\u001ax7\u000e5XM_\u001ez\u001c\u0013\u0010H\u001d}7%N\u0003\u0013m\u001c\u0005\u0007\nDc\u0011\u00192\u000b)r4=$t'C'_/wBt%\u0003F",
         "\fN\u001e3\u0013\u0014\u0007A\u000f|p\u0019\u0012G",
         "(\"I#\u0014 &+\u000e+\u0013;k*Cj<\u001fvv%\b\u0015-\u0017\u007f)\u000bM,+\u0010\u001e&\u0013|0~\u0013\u0002*,\t+\u0005\u001c\u0019#p/,x\u0007\u0001++\u00036I\u001b\u0006(\u0005<Hy\u000e(\u001f*\u0013$\r\n)\u001c\u0013:}r\u0016)7z&\fP\u001eH\u007f4\u0014P\u0004>?}\u0006\b\u000f/<\u001d3\n\r\u0018{r+_\u0018%",
         "V\u00152']4H\u001d(h\u00154R\u00170/\u001c/\u0012$6#\u0017(_\u00150#",
         "1\u001c/QXp\u0003?!X\u001fx\u0004$lYR9Z\u0007\fn\u0002GY1\u0007^OjYip\u0006\u001ev&*(D\"S<?qq>Z\" 0S\u0005S\u00199;y:~\u0003\u001d\u0018D\u001dh0>z\\Fn^8\u0006XDL\u000b\u00056`0)+;\rW\u0012m,b\u0018g.X2\u0000\u000blO[#\u001b\r\f@z\u001b(/[\u0011T\u000ek",
         "LBX#\u001b\u000fRJBlz\u0018LFM6F",
         "\u0011[A<\u0010V\u001fR\u00064\u0017MRSKu<z\u000b{\n=2\u000f3S*b\u0015~\u0013Z>77\u0001Jy\u000b:\u0000h\u000e\t\u0018%LW\u001eM\u0007\u00070|2X\t\u0016;v>\t\u001a;;v$z\b;\u0018j\u000f_;\u00168n9I\u0006i4p-\\\u0004\u00103\u000eNY\u0007\u0007O`\bn%=\u001e_HkX\u001c5\\(\u0007*\u001c8",
         "TXx \u001c(_Wiov+K[b$",
         double.class,
         "~O|PJxcZ$r\u000bu{\\",
         "\u0018M/c\u0015>\u0016Dhk\u0012%[E%*\u0014<'\u001d57E\u001a\u0018ixW?<,\u0018v=\u0015%\u0014XVC\u0013i?IXF%\u0001\u001fMTJ\u000e?0qL]3(6{B>\n5\u0005ns\\\u000e\u001c\u0006ntx69;cjf7>2qiJ& A\u001dj>\b\u0000\u0006BtlN''DVf\u0018\u0019\u0003~rX\u0018u\u0018\f%Z4\b\u0016r4`(?\u001c@jo\u00148\u0000nX_\u0011\u0015\u0007|g:\u0019$GlB_\b\u0015\u001bX`~\u000b\u00106OL\u007fO8\u0001][>\t`\u0002K[7+<8kXDL\u0002\u0001\u001ftg+3\u0010gRw-\t$zl@\u001f:/[La-%&Nw}Kf;jhC",
         "HJv)@UFC1!GN\u000bB|`h^NL))LmA@atNNI\u001fa}GWAv/*ETQB-\u0012\u001dbHM\u0002*ZhWu<\u0005[rql\u000f\u0007@c\u0012x,\u0000oIVxm1STNK\b}LBix\"\rDy\u0016L3%YXbKl\u0010\u001e\n@z\u0011!Axvi\u000e\u0003n",
         "'rB\u001bR\u00068~FJ)\n/aaHM\u0016$\u001d\u0006\u001eSS4|\u0006\\N\u0001I",
         ">\u000f8\\\u001f+2\u0006?[`<3\rY\u0011Z>3\u001f?A\u001ao'ah\u001a\u000b9!\u00078ZZ-_",
         "6m\u0007\u0004 q37_]N/1'Fg'yf5E\u001e7.0,:",
         "\u0012itH/\u001fJwjH\u0014GCf\u001aG$\u0014MucWsBT\n#H*@\u00160sN/I/",
         ">%U6({`6\u001dkL&e7m:0<_,i?+.\u007fK\u001ed6\u007f~*\u001e&+-\u0003qV)17rz\u00169,G",
         "*f\u0003\b!b5'\u0003TOW\rnm>.n&u\u00015r<7Vc+p\\\u0010qX\u0014*=tV[\u001d>=\u0010V\u0006\u000f\u0006^8HlR0\\\u0000[U\u00042a\u000b(VS\u0001h\u0007qs\u0015\u0003\u007f\u0010ya3\u0017~\u0016F\r%\u000b`\t)^\u0015=kuU[2\u001fC'/m4\u000fn\u0003QLV\u000fu)Z|ot{1u\u0002_49+r<Vp\u007fqk]V2b#\u0016",
         "<,zKY\u001a8+b\u001e3\u001a2<fAI\r\u0019\"}fN\u0004;Er\u0010\t\u0002 <bG_\u001b_,+\u001aQ\u001f&<|LH`",
         "9D\u000eY{AcQIU\u0005R>Qp\fyI$_\u001d\u0011lXc.\u0015\u0015fW(C\b\u0000w\u0010YK\f\nx[4V\u0019\u001b?*",
         "T\b\u001ap|,S\r\u0018+F'G\u0018'O\"\u0006W[=s,<Rz+}%\u0019\u0016\t:&{8\u001bU\u001dL\u0006|\u0015JELy{\b\u000fC^y\u000f+i\u001cE%=9\b0f,3\nx=H/\u000f\u0007\u00059x\u001ar'~<V-%%v@M\b\u000e\"x\u001fM\ny\u0005p@E!8Q\b8r7\u0019*P%\u0017\u007f}\u0011\f\u0006v\u007f?\f^{*%,\r\u000fJr;2\r4",
         "@1\u0010\u000fxk\u0018/\u000e\u000fC;\u0001?\u0004\u0000?=\u0007R\u0014S~9\u0013j\u0011\t&`}",
         "_8\u0016d\u0015J\u001d7\t<g\u0011\r6\u000e2\u000b#Zp_mVt\\zWj\r\u0014\u0003(\rjg",
         "2w7\u0007o\u0001b7f\u0013\u0011\bn1\u0002\u0002u\u001anM5[+\u0005|4%\f}\u001c\u0003",
         ".&6jRz,'!#1qin\"ECp|2\u0004VN{y$cqw*}?\bJOmy%\u0011#\n$=\u0000\u0017buj\tzgDN]\b&!Z{Vt8'vPD5$\u001byPmu\u001b\u0004 Toz/\u001a\u007ft(*\u001d;|SN)-&w\bw\u001c\u000f\u0000A\u000f.\tz\t*NS$\u001c$\u001b\br{,a!Xt~%Xu\u000f-+,&j[.&B",
         "[&I.9>\u00038W.\u0002`\u000b9c!ysf,\u0017r`p\u001f<@$y\u000f",
         "\u001ds3\bi\u001c\u000fj*\u0002R\u0016^'\u0001\u001f\u0013K*0\u0017]*/(hn\">(7g\u0015]nJ\u0011Q\u0011\u000f?\r)m6>-9BI?),\t\u0017k \u001b\"B\u0000J)>8.\u0015R\n$(B*Z3%\u001b\u00130G\u0000$\f<NH\u0013\\m\u0014/j\u0013&(3\u00124\u001d\t\r\"Hq)-\u0015I7v5ch\u0002\u0000v!\u0012cB\u0010kQ",
         " g:1@<'b8jz73w;2=#y77\u0006(\u0011\"\u0006\t1Ao]b*-\u001f-&!k&$\u001d/>6\bG\u0017aa\u0005\f8\u0018M\u0017\u001b\u0011B\u0016N\u0005\u0010j\u0014habk?#<rd`<(4vc\u0016m5\u0015x#$\u001aC\u0000F#\u0006/\u0011\u001fRf\u0015;\u000b0\u007f?'':)Z\u001ceVG1q=`g\u001f/o=[oE('&:o\u00075u[5$K(|e22\u0014-\u001f",
         ">\u001b{=\n\u00012\u0019dxh\u0005=\u0005f+/\u0015TX}x\u0006Bn\b{}\u000f{>\u001b{=\n\u00012\u0019dxh",
         "a|]\u0017\u0004Na}Z\u0004<\u0016+,{9m\u0018U=A%Z\u0012gcN\u0019]\u000eIQ~\u001cp\t[n\u001b\u0014AIKK~\u0005p\u0015\u007fi_\u0006u8hE^B]\u000fzR\u001f\u0004\u0005\flR\u0016&Y6LQeAg\u000f8}F&V\u001e@[V l*]ea\u0012_!|E@ @(i~\\F\u00035Maby\u0003I:{\u0018G\u0005\u0001d\u0000\u001bI\u0005Lm`D\u001b_L\u0007",
         "\u0011H\u0010I?%O[X\u0014[wHA\u000bX\u0005pH[\u000f$ah^[\u0012Uj(NFb",
         "h6|\u000b~Wo3~PD\\{&A,\u0015R\u00057{0\"X7it\f%D\u0019[D\t\bC\u000bd!\u00019\u0003\u001bAD\u0010\b_/ce\u0013\rr8OdW%E*X%\u0011}F<X,3!|\u001c[_T\u001fEhw|3.T\u0010Ql5\u0014`\ro[\u0007'k,Oz58b9tfS{\u007f\u001dkXl/\u0003'j-Vx\u0000ok\u001d\u0007 W&is\u0005!@o\n$\nzWn0t\f\u007f^W",
         "\u0005&ZoiI\u0000|\u00026\u0007\u0011\u0006g!aw\ro%\u00012iHUu\u00077`q",
         "\b\bS.=\b\n\tDg^\u0003O@\f?\u0007\u0017\"\t[\u0000`_\u0018\u0003s!:(X1Z\u0019\u0012Z\u0007\u001cDn2\u0001<VY\u00191\u0018Z\u0001c</\b?\u001dA=\f\b +\u0002\u0005\u0013\u0005\u0002\u0016b=b\u001c\n-W32X?\u001e\u0004\r?\u001a\u001d+F0\u00038\u001d\u0006[`\u0011>S\u0001e\u0002$7<\u000ea'\u0005\u0007-\\^_8^_\u000eD35YS\u0001=9fZ\u0001\u0015Q4aV\u000el",
         "V-;xO\u000eQ(9#u\u0005E= n\u0012\u001c%I\u001fm78\u0013L\u001cAO]0K%v+\u00110}%^*\u000f\u0003}\u0006]\u000b\\\u0005[;V?0\u0012qaN\r\u000b\u0006_5{\t\u001e+q?fH\u001a/mg$\bZ\u0015I`@\r-\u0011j`P1\u001b\u0003m?r\u001b*-x\u0007%01T.7d\u0018\u000e\u0018\\\b\u001fJ\u0012\u0011 (!\b\u001d\u000exZ\"\u0016\u000e\u000f*kz\b\u0010\u000f\u0011f/L_\u0003q9}\u0016_i",
         "\u0002?\u0011$ZP\u0010&\b.aZAk\u000f\u0000.X'x47-D\n\u0019\u0016\u0010 V\u0010v7\u0012!X=>L\n=T-'?$\u001f\u0006\u001c&\u0003u\\\u0007\n\n\u0016u[\u0004\u0010\u0003\u0016~\u0011\u0004\\\"\u000b\t^])94-\u0013m15\t!\u0010a\u0007\u007fO&[Q!>\u0011\u001f\u0018\\7\"2\n\u000fC6+Nr\"@=\n\u0012O[N\u001f:\u0003>P\u000e\u000f's",
         "C\u001aOR3F\u001f\u0014Q\\X\u001d_YEc\u0001\b\u0001$Li)\u001cI:`Y\u0017 9Ilyg)\u000f\u000bjM463DGRh\u0011>\u0011W_=*#\u001a{Z6@\u0015>vOd\u0001\u0017\u0011aG\u0012A\u00035P\u001b\u0006H>\u001ef\u0013\u0007\u00165LZK39\u001d2kH\u0007;>4x\u007f%\u001a\u0014,TH#4\u000e\u0019c\"aG\tMWCa\u0005\u0014\u001f*\u001bg\u0002K\bK\u001b%\u001f\u0019u",
         "\u0007\u001f-YJ+\u0001\ro\u0001&.\u0004\u0006:+G6\u0018<2-A7\t\u00048a\u001d4\u001b\u0003kQ]v\u0001\u0004U\u0004Z)\u001e\u00118\u0019O8Y`",
         "%B\u0005 \u0018\u0010<W\u0006\"%\u0013n\u0000I@WN.^*'u\u001b\u0002G\u000fVi*\u0002\u0017\u000bbe\u001a\bH\u0011Q{\u0012+h\n\u007fwN\u0003R\u0010@\u001a7+E\u001ct\u007f\u0014\u001eL\u001bBh\n3P\u001dat)'c<oZ3|^\u001b-l\u001a\u007fCG,CF\b\u0015Fz@\u0017\rJ\u0016}I\t!kI]C0\u000fk-\u001d\u001aL\u007fWH#\u001c\u0004!,",
         "+xXp\u001d\"pv\\/|<=08\u000e-2C!\u0002\u0012\u001a8q\u007f\r.\u001d$_M=+0#MrX#\u0001c]W=20?iu\u001c15\u0012~Y\u001du\u001d%lN\\3E&zNU\u0011\u0019\u001cZM&v'%.a\u0005\u0011\u00164VG\u0015\u0017,\u0000Ky\"%\u001f\u000bjY\u0003\u0017\u0000\u0002\u007fb\u001fqC\u001f[}!NF(ca\u0014?Mhs|du\u0002!r\"T5@;u\u001cX~Ef{|\u0007,\u001ff\u0011",
         "\b\u0010m-0\u0019XP<9N\u001a\u0015\u0006Z\u0001\u001f\u0014k\u0017`\u001d(\u001eYIo!/\u0002w{_$\u0002\u0005eD:,3Eua_=\u0002\u0019AC~>\u00074Vo\u007fz/\u0003Dx><w\u0000Rx7\u001e+:r{Dy\u0015\u0003\u0006Wg\u001e$\u0012~qw\u0018\u001e&cO@*--Boa\u00182$WT}~q9sKCA,\u001a\bZ9.!\u0012\bH\u0006pt\u0014UT` 4EA*",
         "w<JZZ4qt\u0014!\u0000g4f\u0010M26x;J\u0010e3.8\u0019\u0018_c(=\u0010!",
         "e$i(\u0012\u0002>*mws\u001csl(*\bF?\n/i59'y5H2>\u0005\u0006\u0005p.4\u0001|?+(\u0001\u0006:2S(\u0019\u0004\f\u0011l\u0013\u001f/\u0010\u0019y\"F4\u0005\nJK\u00064\u0003nK7!\u0016'-P\u000e\u0006#;6N*4\u0015\u001f\r}?\bf9\u0013t\u001f\u0018.#$r\r\u000b\u0010\n1TB\u001b\r\u001ao\u0016JF%x(wJ\u00048*U,\u0002\u000b\"0$'B\u001b?@",
         "/3\u001bMK\u001c=*\u0002Gp\u0016lg\u0005},\u0014\u0011&\u0007[*M\u000e/5[\u000f\t$4;z6\u0019\f!\u0000l\u0012\u0014\u001d\u0012;DK\u001c\f\t\"X\u001e:+\n0w\u001d\u001d\u0010!\u0005\u001cL5&\u0015<V!\f& )`52)u!`\u001aL*\u0001#tM\u001f\u001b+6l@\f\u001er\u0016|9C!,\u0018X\u001a-:+\u0019&\u001b\u0017.:\u001aH\u0019\u00169sy",
         " r\u0014:||xl\n:G*s\u0011\u0013l}/bh\u0003;+6\u001dxJf%2dh\u001d0<Mt!@>84dv\u0016'Gp~\u007f\u001cgv(`a\u001c\\",
         "JMHB\u000b\u0001GJDMr\rE\u000e\u0014k\u0015\u0001AuM\u001f\bUQ\u0014M]\u0015\u0007,",
         "Y\u0010T\u00112+[\f\bKM,K^;N\u0006(V#\b\u0006\r\r\u000656J=\u000b&2 \u0005w\u0019\u0003\u000f6\u0019r\f\u000eK\n9r\u0004\r.;I\u0013\u0011=\u0010'\u001d7))\u0010\u0016\u0004\u0001\u000eXB+\u0018<4\f\u000f\u000e),\r9\u00021$\u0011\u0019\u001710\u0011\u0000\u001b' \u0012)\ry\u000b6$E \u0012\u000b\u0002*\u001d$\u000f\u000b,Rttv\u001dJ\u0017\u0015t4\u0000\u0018jN<;\u001a\u0002\u001bE|+\u0007r",
         "eK\u0012\t%nwR\u000b\u0003\u001ed&\u001f3][jfJ\u001a\u000f\u007fp`wO\tq0Kx\u001c\u0012u`u\tK aP[}K\u001cG\\DP\u0010>$yzp1+@]:s+=UNTpJ8y\\[r\u000b\u001aDD6T7\u0007qoFM\u000b!^:EM\u001d=yJtI\u001c)/ltu\u001c\u001c{Lww\u0013b$pxN\u0000\u0013/0hSp",
         "\u000f8\u0011\u0018k?Q+YE\u000f}[2\u001e\u0018Hm2l\u0012\u0007rsCgR\u0017o\u0003\u000f8\u0011\u0018k?Q+YE\u000f",
         "HWZ\\\u0001\u0019\nXE\u0004sB\u001aYB\n\u001fpM\u001f\u0013UN'MTP\u0010\u0003VF\u0014@\rs\u001d\u0006W_\u001d\u0002\u0016FGBmIV\u0005XR\u001cB\u0016\u0015E\"QC\u001eHOB\u000e\u0011DH%",
         "CkY\u0015FS\u0013+\b\u00018P^}{\u0015DGK\u0013\u000bC\u0005m>\u001dV\u0007qk6\u0011R4\u007fU\u0010a\r#U~\u0016\u0016[\u0003}\u000b\fj\u000b5i{\b(\b2xY3\u001a~\"hL\u0014ic\u001ehk0\u0000{:Jx\f*\u000f0vuB+q\u001eFh1\u0015t\u0015Zy\t\u0015`(R\f\t,{&vLB<sy\t\u000f\u0019=L\u001fYOH)2",
         "c\u0013\\>\u0019x|\u001fXobo`\u0002L~\u0019xG\r]i\u0019\u00154C[<\u001ft4\u0001Fnb,2\u0006\u0019y\u0003,p\u001bK\u0004",
         "CBZbkH\u0019W\u001dn\u0015FJX$hdQ^XUc$AC(\u001e#g^SY\u0015cwC#\u0012U hSR\u0019\u00150u#",
         "VL\u00036{dZN\u001cs\u0019t[Q\u0007 pxb_\u00070t\u001e\u0005P]# $UVX*\u0019",
         "k&\u0015u9@;fDaGCv0\u000e$\u001effXEy!K+-\u0007t\u001eI\u0006f\u001cF\u0000W6^8Z8e\u0011D<X({+,&X\u0001f\u0016d\u001c \u0016bbFA@6|;`3K.\u001c\u000be;Bvd\u0006'N}\u007fG?`Bg=C`&2}\u0000L\u0006mO\u007f\u000ez\u0007%\u001cb*\u001a\u0016S\u0005\u0019%\u0018av\u001ab7_!-~ x\\ba\u001f :A0\u001cB)~\u00190|\u001d{$\u0019Z",
         "\u0013,Vei&\u0015d\b\u001e3uPv\fr\u0001%\u0011&W\u001eo'V.\u0016\u007foeK|k",
         "f\u0002#1\fYeIf6w\u0006&\u001f4j7\u001d{og(5\rj\n+6+*sZ#\u0011G\u001eO\u007f1/. D_\u0016j(]HN1*L/Z\fd.I8qn8\u00111\u0001Vp\u001066;1S?\u0019M\"Ph#kO(2s\u00018(\u0002Fo>):]JY\u0005,\u0015\u0000rM8\u0015)\b;Q;WM\u0012xN*&FRhSZnH\u00192N;n\n\u0004`3`&\u0005\u001ezBkf\u0015\u0003\n",
         "D\u0005\u000fx\u0007\u0004\u001c\u001b\u0011x<T\u0002+\u0004f@Dy_\u0007 R\fC\u000f\u0001%[5",
         "59>\f9A2<<W\u0003J&)\u0003+RDX897eNjf6\u000bbRDT\u0006\u000eOUVkc\u0006~\u0015FN\u0006\u0017OIrl'\u0014Jde@&PbSwWg\u0016:PaWn4fjAT\u001dSXS5x>4iBM^.2SvP`\u0019\u0000`}q@82\u007ftd{$T<i@d\u001ak<]r4-U~Rml_V`Al>n\u000e~_l\u0005c[:\u0010`e<\t`\u0010\n",
         "J,./1\u001bJ<d<\r\nJ1\u0014%=_E2m5j\t\\M",
         "\u007f@\bU9.=O\u0017\rKu-N\u0010\u0003'Gz\bA\\p\u0010|\u0002I[!p#P\u0013[K",
         "I\u0016O\n;EK\u0017XCXN\u000e^N9gt^\f^B&\u0012^\n@'aD[?yD6Ii\u001dF\u0017\u0015f\u001c-E\u001c<K\u001f\u001dM %eZM{K>PnN\u001c\u00117RK\u000f\u0018\u0014\u001cq^.`\u001d<Qg1n;9YG(\u001c94z\u001b\u0010|;ejK+o%bB\u0013\u000eb\u001c!dO\u0018\u001c{bZP\u000fQ\ni\u001a@\u0012!",
         "u\"hbW\u0005jvko9\u0005rx,a~\u0015\u001b%nv\u0001\u0006z%,kS{u\"hbW\u0005jvko9"
      };
      w = var35;
      String[] var36 = new String[87];
      var36[1] = "java/lang/Integer";
      var36[2] = "java/lang/Boolean";
      var36[4] = "java/lang/Float";
      var36[5] = "java/lang/Long";
      var36[6] = "java/lang/Void";
      var36[32] = "java/lang/Double";
      x = var36;
   }

   public enum MioEnum1230 implements MioContract1193 {
      TEXT("Text"),
      PROGRESSBAR("ProgressBar");

      private final String m$$uFPSzP2VcCuRH7sTKNedgipnk5tnV5xEu3EniLitep0cNeDJCVdyPcvCNUTbe1ZzQtnHLWDqwTAvumSbxhXOWjlmsu7U3885D;

      MioEnum1230(String var3) {
         this.m$$uFPSzP2VcCuRH7sTKNedgipnk5tnV5xEu3EniLitep0cNeDJCVdyPcvCNUTbe1ZzQtnHLWDqwTAvumSbxhXOWjlmsu7U3885D = var3;
      }

      @Override
      public String getName() {
         return this.m$$uFPSzP2VcCuRH7sTKNedgipnk5tnV5xEu3EniLitep0cNeDJCVdyPcvCNUTbe1ZzQtnHLWDqwTAvumSbxhXOWjlmsu7U3885D;
      }

      // $VF: synthetic method
      private static IndicatorModule.MioEnum1230[] m$$XHFxFAw4tBMEuQi2zqtbmvSoGpibNr5bzG7GYldHYRiiO4wCF8xtHugGNFOSart093v2s5Wyxy14hj4yLVgnXLYiT9FhIefvf() {
         return new IndicatorModule.MioEnum1230[]{TEXT, PROGRESSBAR};
      }
   }

   public enum MioEnum1233 implements MioContract1193 {
      VERTICAL("Vertical"),
      HORIZONTAL("Horizontal");

      private final String m$$8yCLplto5APnZIxSuTEwMv132V4L1JXMbd6z9nHZ1LFyc5igWeQN3J7fw4ZvHEOpGIlBGoHM3nmuPxoRb0IkR8TymjAs3lTTp;

      MioEnum1233(String var3) {
         this.m$$8yCLplto5APnZIxSuTEwMv132V4L1JXMbd6z9nHZ1LFyc5igWeQN3J7fw4ZvHEOpGIlBGoHM3nmuPxoRb0IkR8TymjAs3lTTp = var3;
      }

      @Override
      public String getName() {
         return this.m$$8yCLplto5APnZIxSuTEwMv132V4L1JXMbd6z9nHZ1LFyc5igWeQN3J7fw4ZvHEOpGIlBGoHM3nmuPxoRb0IkR8TymjAs3lTTp;
      }

      // $VF: synthetic method
      private static IndicatorModule.MioEnum1233[] m$$3WpRbRS1dTcGPZFckTeHtgCMtZhEetOnHl0sR2XHtQz6tzU9XljbmgDUacapQzxXqq0s5DVquV0j9mOX9BvjBBGPTUgGpiX07() {
         return new IndicatorModule.MioEnum1233[]{VERTICAL, HORIZONTAL};
      }
   }

   record MioType1231(IndicatorModule.MioType1235 a, float b, float c, float d) {
   }

   private class MioType1232 {
      private final String m$$wjNCEuGsrqMCfWu9bsBBfUkLT1I1REw0EwjsUr5ZQt3YTqYdjSdRBloBlwOtZJpRgkOI8wU0KuWhXivVf5dTC7haoDLKPdZEg;
      private final RegistryEntry m$$5mVHGkLSdP6YZI69T7GRHYMKjs9wxTYpGmQtdOVYimjQljlLCbItlnrPOJIgbNsTaUvK7NYaUtes7V5RQYgSICJGuSWZETxiV;
      private final int m$$ljJWjHyAz4vQawTZrghmJYn50w8KEqmYLcR9Unr7sTyklCBfWAypJigC0w2XpnM6raEekanG3eCBhQsUARTXLEgik4v3wHRST;
      private final MioType1456 m$$xetmCnDaBnkVix7HAOntuGp15WDlE70JFANjv27SrTrwAIJ3KqXv43kdKUOaEzvxGYbIQ6aeEXSOTjfpSmLNvpjiwDngyoyYu = new MioType1456();
      private int m$$V5LeTvQofjki2LxYOvcc21se4LmVcZ78BbQpuThE0sfUSflxdwDnHiTuOBWACWTSK3qfVWN5iLxgBcmUtyviTTUoNj5uMlvvc;

      MioType1232(String var2, RegistryEntry var3, int var4) {
         this.m$$wjNCEuGsrqMCfWu9bsBBfUkLT1I1REw0EwjsUr5ZQt3YTqYdjSdRBloBlwOtZJpRgkOI8wU0KuWhXivVf5dTC7haoDLKPdZEg = var2;
         this.m$$5mVHGkLSdP6YZI69T7GRHYMKjs9wxTYpGmQtdOVYimjQljlLCbItlnrPOJIgbNsTaUvK7NYaUtes7V5RQYgSICJGuSWZETxiV = var3;
         this.m$$ljJWjHyAz4vQawTZrghmJYn50w8KEqmYLcR9Unr7sTyklCBfWAypJigC0w2XpnM6raEekanG3eCBhQsUARTXLEgik4v3wHRST = var4;
      }

      void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(StatusEffectInstance var1) {
         StatusEffectInstance var6 = var1;
         if (var6.getEffectType() == this.m$$5mVHGkLSdP6YZI69T7GRHYMKjs9wxTYpGmQtdOVYimjQljlLCbItlnrPOJIgbNsTaUvK7NYaUtes7V5RQYgSICJGuSWZETxiV) {
            StatusEffectInstance var7 = var1;
            if (var7.getAmplifier() >= this.m$$ljJWjHyAz4vQawTZrghmJYn50w8KEqmYLcR9Unr7sTyklCBfWAypJigC0w2XpnM6raEekanG3eCBhQsUARTXLEgik4v3wHRST) {
               StatusEffectInstance var2;
               boolean var10000;
               label52: {
                  RegistryEntry var9 = this.m$$5mVHGkLSdP6YZI69T7GRHYMKjs9wxTYpGmQtdOVYimjQljlLCbItlnrPOJIgbNsTaUvK7NYaUtes7V5RQYgSICJGuSWZETxiV;
                  ClientPlayerEntity var8 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                     .player;
                  var2 = ((LivingEntity)var8).getStatusEffect(var9);
                  if (var2 != null) {
                     StatusEffectInstance var10 = var2;
                     if (var10.getAmplifier() >= this.m$$ljJWjHyAz4vQawTZrghmJYn50w8KEqmYLcR9Unr7sTyklCBfWAypJigC0w2XpnM6raEekanG3eCBhQsUARTXLEgik4v3wHRST) {
                        var10000 = false;
                        break label52;
                     }
                  }

                  var10000 = true;
               }

               boolean var3;
               label47: {
                  var3 = (boolean)var10000;
                  if (var2 != null) {
                     StatusEffectInstance var11 = var1;
                     int var10000Comparison11 = var11.getAmplifier();
                     StatusEffectInstance var12 = var2;
                     if (var10000Comparison11 > var12.getAmplifier()) {
                        var10000 = true;
                        break label47;
                     }
                  }

                  var10000 = false;
               }

               boolean var4;
               boolean var25;
label42: {
                  var4 = var10000;
                  if (var2 != null) {
                     StatusEffectInstance var13 = var1;
                     int var10000Comparison13 = var13.getAmplifier();
                     StatusEffectInstance var14 = var2;
                     if (var10000Comparison13 == var14.getAmplifier()) {
                        StatusEffectInstance var16 = var1;
                        StatusEffectInstance var15 = var2;
                        if (IndicatorModule.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16)) {
                           var25 = true;
                           break label42;
                        }
                     }
                  }

                  var25 = false;
               }

               boolean var5 = var25;
               if (var3 || var4 || var5) {
                  StatusEffectInstance var17 = var1;
                  this.m$$V5LeTvQofjki2LxYOvcc21se4LmVcZ78BbQpuThE0sfUSflxdwDnHiTuOBWACWTSK3qfVWN5iLxgBcmUtyviTTUoNj5uMlvvc = var17.getDuration();
                  int var18 = 1065353216;
                  int var21 = 237143255;
                  float var20 = 1.0F;
                  MioType1456 var19 = this.m$$xetmCnDaBnkVix7HAOntuGp15WDlE70JFANjv27SrTrwAIJ3KqXv43kdKUOaEzvxGYbIQ6aeEXSOTjfpSmLNvpjiwDngyoyYu;
                  var19.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var20, var21);
               }

               return;
            }
         }
      }

      private Color color() {
         MioType0042 var1 = IndicatorModule.this.m$$iE4yhOPHXArMbJWiH4K2iwREuSNm97lMHr1OYoXsVxLekNnp4igfkwip1PeJ5zYBzVkolAqXDxPKSm5WC9m8tT2aZ4QKaLfR6;
         Boolean var2 = (Boolean)var1.getValue();
         Color var10000;
         if (var2) {
            RegistryEntry var3 = this.m$$5mVHGkLSdP6YZI69T7GRHYMKjs9wxTYpGmQtdOVYimjQljlLCbItlnrPOJIgbNsTaUvK7NYaUtes7V5RQYgSICJGuSWZETxiV;
            StatusEffect var4 = (StatusEffect)var3.value();
            var10000 = new Color(var4.getColor(), false);
         } else {
            var10000 = null;
         }

         return var10000;
      }

      IndicatorModule.MioType1235 m$$tSToYevuR6FlDuwrlwJTNbDbqBjoUQJj3gDJSvfAcIAYefXbt24NnVMxYwncXNMIa6PNb7bBRZ5dShGB8wV1gRA8ioivbVrhh() {
         int var1 = 0;
         RegistryEntry var5 = this.m$$5mVHGkLSdP6YZI69T7GRHYMKjs9wxTYpGmQtdOVYimjQljlLCbItlnrPOJIgbNsTaUvK7NYaUtes7V5RQYgSICJGuSWZETxiV;
         ClientPlayerEntity var4 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         StatusEffectInstance var2 = ((LivingEntity)var4).getStatusEffect(var5);
         if (var2 != null) {
            StatusEffectInstance var6 = var2;
            if (var6.getAmplifier() >= this.m$$ljJWjHyAz4vQawTZrghmJYn50w8KEqmYLcR9Unr7sTyklCBfWAypJigC0w2XpnM6raEekanG3eCBhQsUARTXLEgik4v3wHRST) {
               StatusEffectInstance var7 = var2;
               if (var7.isInfinite()) {
                  int var8 = 1065353216;
                  long var11 = 500L;
                  float var10 = 1.0F;
                  MioType1456 var9 = this.m$$xetmCnDaBnkVix7HAOntuGp15WDlE70JFANjv27SrTrwAIJ3KqXv43kdKUOaEzvxGYbIQ6aeEXSOTjfpSmLNvpjiwDngyoyYu;
                  var9.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11);
                  String var28 = this.m$$wjNCEuGsrqMCfWu9bsBBfUkLT1I1REw0EwjsUr5ZQt3YTqYdjSdRBloBlwOtZJpRgkOI8wU0KuWhXivVf5dTC7haoDLKPdZEg;
                  MioType1456 var31 = this.m$$xetmCnDaBnkVix7HAOntuGp15WDlE70JFANjv27SrTrwAIJ3KqXv43kdKUOaEzvxGYbIQ6aeEXSOTjfpSmLNvpjiwDngyoyYu;
                  Function<Float, Float> lambdaLocal14 = MioType1663::m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5;
                  MioType1456 var13 = var31;
                  float var32 = var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal14);
                  IndicatorModule.MioType1232 var15 = this;
                  return new IndicatorModule.MioType1235(var28, "\u221e", var32, var15.color());
               }

               StatusEffectInstance var16 = var2;
               var1 = var16.getDuration();
            }
         }

         float var10000 = var1;
         int var17 = 1101004800;
         float var3 = (int)(var10000 / 20.0F) * 20;
         float var10001 = this.m$$V5LeTvQofjki2LxYOvcc21se4LmVcZ78BbQpuThE0sfUSflxdwDnHiTuOBWACWTSK3qfVWN5iLxgBcmUtyviTTUoNj5uMlvvc <= 0
            ? 0.0F
            : var3 / this.m$$V5LeTvQofjki2LxYOvcc21se4LmVcZ78BbQpuThE0sfUSflxdwDnHiTuOBWACWTSK3qfVWN5iLxgBcmUtyviTTUoNj5uMlvvc;
         long var20 = 500L;
         float var19 = var10001;
         MioType1456 var18 = this.m$$xetmCnDaBnkVix7HAOntuGp15WDlE70JFANjv27SrTrwAIJ3KqXv43kdKUOaEzvxGYbIQ6aeEXSOTjfpSmLNvpjiwDngyoyYu;
         var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20);
         String var10002 = this.m$$wjNCEuGsrqMCfWu9bsBBfUkLT1I1REw0EwjsUr5ZQt3YTqYdjSdRBloBlwOtZJpRgkOI8wU0KuWhXivVf5dTC7haoDLKPdZEg;
         float var10003 = var1;
         int var22 = 1101004800;
         double var23 = var10003 / 20.0F;
         String var29 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((int)Math.ceil(var23))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001");
         MioType1456 var10004 = this.m$$xetmCnDaBnkVix7HAOntuGp15WDlE70JFANjv27SrTrwAIJ3KqXv43kdKUOaEzvxGYbIQ6aeEXSOTjfpSmLNvpjiwDngyoyYu;
         Function<Float, Float> lambdaLocal26 = MioType1663::m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5;
         MioType1456 var25 = var10004;
         float var30 = var25.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal26);
         IndicatorModule.MioType1232 var27 = this;
         return new IndicatorModule.MioType1235(var10002, var29, var30, var27.color());
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   private static class MioType1234 {
      private final MioType0042 m$$bF60OK4CQZXb5gJ8hG4J1IFScbZ3rWOTx32Vw4Dqp5qoMYQrFKvot9690COYdLNF4J9e7DLxp0h6Ugjds0TDGIKoVHwC43Mig;
      private final Supplier<IndicatorModule.MioType1235> m$$scM4Ch8NDb5QDB8zblSZfw2JZsaIyeSHv5lC3a1DHJBUlKsDur06sy0h9776HaYTPrE6etQVLGyXRVXoso5887y4CuYHRonbx;
      private final boolean m$$GEczzSd0efxe5Jp6gX1Q7UdnT9Ur4MaPhryxL0a7a1EvYk24wfnZgGokkhOxCRONnvqbaMXsYm3aCcdXDP9h8yheN3UuSEDxV;
      private final MioType1456 m$$T1B8GjCG3vi5nid4WzppnQ8BH37rtuxfGxKVSPkNZNhYgGQ49TjX3zsbwv0d19g1FO5o50Z9bcKZz1P34lSY6ewBEdkj95aYW = new MioType1456();
      private IndicatorModule.MioType1235 m$$RCMlPKFqRiF7rkvgiK8xLQsx9mUIQw8QAbmZUSGqPUHyi3caI1YrhtgshPqQGXmLlzjzNPpNhBj9DcDmfrIkd01FuxctqpR2o;

      MioType1234(MioType0042 var1, Supplier<IndicatorModule.MioType1235> var2, boolean var3) {
         this.m$$bF60OK4CQZXb5gJ8hG4J1IFScbZ3rWOTx32Vw4Dqp5qoMYQrFKvot9690COYdLNF4J9e7DLxp0h6Ugjds0TDGIKoVHwC43Mig = var1;
         this.m$$scM4Ch8NDb5QDB8zblSZfw2JZsaIyeSHv5lC3a1DHJBUlKsDur06sy0h9776HaYTPrE6etQVLGyXRVXoso5887y4CuYHRonbx = var2;
         this.m$$GEczzSd0efxe5Jp6gX1Q7UdnT9Ur4MaPhryxL0a7a1EvYk24wfnZgGokkhOxCRONnvqbaMXsYm3aCcdXDP9h8yheN3UuSEDxV = var3;
      }
   }

   record MioType1235(String a, String b, float c, Color d) {
      private static final String recordAuxiliary_a = "\u0001\u0001 \u0001";

      public Color m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(Color var1) {
         return this.d == null ? var1 : this.d;
      }

      public String m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(boolean var1) {
         if (var1) {
            IndicatorModule.MioType1235 var2 = this;
            String var10000 = var2.a();
            Formatting var3 = Formatting.WHITE;
            String var10001 = String.valueOf(var3);
            String var10002 = this.b;
            return new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recordAuxiliary_a);
         } else {
            return this.b;
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
