package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public enum MioEnum1204 implements MioContract1193, MioContract1416 {
   PLACE("Place"),
   HIT("Hit");

   private final String m$$ZrAgrRDVWv9kAGyVIfmIn6dytY8zIAbgbvEQH2ToJX4IGDwbhmWdiKfZBG7hXhQsUW3kqbeYpzLPsBsc4UuBqCkWWeuokHRPm;
   private static AutoCrystalModule m$$4p2x8BC2xBg1fCGhoJ0qfHiYODzKtNaqk05oqTZBIEVONRAGt4IQ8Qk2wwWi61W3m189r5TbFtm0jXCLY6vp2HYpTyuXHqhCX;

   MioEnum1204(String var3) {
      this.m$$ZrAgrRDVWv9kAGyVIfmIn6dytY8zIAbgbvEQH2ToJX4IGDwbhmWdiKfZBG7hXhQsUW3kqbeYpzLPsBsc4UuBqCkWWeuokHRPm = var3;
   }

   public double m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(LivingEntity var1) {
      if (!((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$DVo9nPOC4DZLTZxg09Gq5ZCS7A2UPzZZy5UYthTUVOwQdPV44KrNsJGdQiu6S8Yxh2r1xJR32Wzkhl9lKxWGylD4KEujosH6F
         && !((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$qE6a6D4pRVRrB5jGqfKeY1HhQ7MZSsuc7xlHa8OtWkMNoKeNSy9PTs8s5hmdSW9sVTdqTNmFhWejXnZhhx4z8XkhW8DROSy8m
         )
       {
         AutoCrystalModule var10000 = (AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class);
         int var9 = -2121714239;
         AutoCrystalModule var8 = var10000;
         if (var8.m$$w8H9pyXPmbd3HcnFmd5CA4wpBDhGtMviqibk6S20GTlh0Q25KjOn36KezFwOvuwaxvLN8f2EWpQI175NFoFFdIUwrjfCjqd6z(var9)) {
            LivingEntity var10 = var1;
            float var48 = MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var10);
            MioType0042 var11 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$sw6KuehT087ZlGBmtcwd01UgY1XLwmNbrchuYzcBqPmH9lapKMnWPDTHrG2ltuHCRg4BsaiBa8ah7Uz5MWkOT9y8875Ve1wYZ;
            Float var12 = (Float)var11.getValue();
            if (var48 <= var12) {
               return 0.6;
            }

            if (var1 instanceof PlayerEntity var2) {
               PlayerEntity var13 = var2;
               float var49 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var13);
               MioType0042 var14 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$wM69LFsfcLiLWVpiVtmLRIACeRkXocRFqEBw53apObbksWsatf3UHtxrLYdGBHj43LtAe3ZglGxJin70zdFn803hxtoSGD9J7;
               Integer var15 = (Integer)var14.getValue();
               if (var49 <= var15.intValue()) {
                  return 0.6;
               }
            }

            LivingEntity var16 = var1;
            if (var16.isUsingItem()) {
               LivingEntity var17 = var1;
               ItemStack var50 = var17.getActiveItem();
               Item var19 = Items.SHIELD;
               ItemStack var18 = var50;
               if (var18.isOf(var19)) {
                  MioType0042 var20 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$8ZdEmGOvUDpC0hdfpns0qYh1zRKhJ1ve3cJcXabRbyprF3RMriXMF3qp4GpUDQgciFhwtY3QmDt1G3qSiIoIzbnzuX4qSud30;
                  Boolean var21 = (Boolean)var20.getValue();
                  if (var21) {
                     return 0.6;
                  }
               }
            }
         }

         ClientWorld var51 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         LivingEntity var22 = var1;
         BlockPos var24 = ((Entity)var22).getBlockPos();
         ClientWorld var23 = var51;
         BlockState var52 = ((World)var23).getBlockState(var24);
         Block var26 = Blocks.NETHER_PORTAL;
         BlockState var25 = var52;
         if (((AbstractBlockState)var25).isOf(var26)) {
            return 0.6;
         }

         MioType0042 var27 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$n4L3uLEUExvF4h0GxLpkZSar6wWae0IAul1ya5jfLfxivOSmdl4kz7aLp2KekpPK4jUWU4vIqXdSoS4RtJeR4wBWf2f9mn7PH;
         Float var28 = (Float)var27.getValue();
         double var47 = var28.floatValue();
         MioType0042 var29 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$l9KS7EtpQwHXTW76bBGH3Sq3EO2I4on2tO5nSfVkFyOTPb8mf9PbFwI1LXoTLnCdKk7bN3Lz0ZsRg3FivgrPWP1KlfTE71lED;
         Float var30 = (Float)var29.getValue();
         double var4 = var30.floatValue();
         int var32 = -984622757;
         MioType0042 var31 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$n4L3uLEUExvF4h0GxLpkZSar6wWae0IAul1ya5jfLfxivOSmdl4kz7aLp2KekpPK4jUWU4vIqXdSoS4RtJeR4wBWf2f9mn7PH;
         if (var31.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var32)) {
            LivingEntity var33 = var1;
            var47 = MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var33);
         }

         var10000 = (AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class);
         int var35 = 327123735;
         AutoCrystalModule var34 = var10000;
         if (var34.m$$kv2y40jFU7ZXMyQaN4TPUjNU62oiTWJhavKos6kydNqkottKIVR39PgK6x7XbMSDOThnnYELcF5u91zSYO7x6RcPfNKA1hwJf(var35)) {
            MioType0042 var36 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$G1cZ7JYznsxIwdThDQonbi6Nbmjb8SrJZGchFdzFz0m7F2B0TyJwHFJA2zF5231bF2OGWjgMmTzyArtRajo5JTHZv9Da4GC68;
            Boolean var37 = (Boolean)var36.getValue();
            double var6 = var37 ? 0.6 : 5.0;
            double var40 = var6;
            double var38 = var47;
            var47 = Math.min(var38, var40);
            var4 = 3.0;
         }

         double var54 = this == HIT ? var4 : var47;
         LivingEntity var42 = var1;
         double var45 = MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var42);
         double var43 = var54;
         return Math.min(var43, var45);
      } else {
         return 0.1;
      }
   }

   public double m$$0wgmZ7nkzoO1E8FDt6JmiI0hozaXNRRcinAeCwpIKyBOVY3WnpWplQkP6UTaSEdG8bOm0lhlqlp50dFD48Y0wNs0aUWC8rpZz() {
      AutoCrystalModule var10000 = (AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class);
      int var2 = -1505770150;
      AutoCrystalModule var1 = var10000;
      if (var1.m$$6OJdTFp9IQjvyFr2t2a86GWybzCCydBq3Z8YaBSLM7nZqoNqD71jaWWrC3YC8SUA69yav51InBVtWy9xbYSvXp3CroRaVyECq(var2)) {
         return 999.0;
      }

      Float var6;
      if (this == HIT) {
         MioType0042 var3 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$YrrGlZYsA0giWHIPESwQATjTCcu9BzEhrAeuax3skzOLNEbOV4xbZIr60iMVCbGjpCwd9hmCphzRAgqsHL2FaZt87B5You4lS;
         var6 = (Float)var3.getValue();
      } else {
         MioType0042 var4 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$6Xngb0jI6qL78oAw6kIqIW4SwXQZkDe5uzwOiVGTRTpY8r8T6YPfZdE5IwefccC8EsPU4VvUM11IiCrAWbqkExQsvHK5twn71;
         var6 = (Float)var4.getValue();
      }

      Float var5 = var6;
      return var5.floatValue();
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      LivingEntity var1, double var2, double var4, MioEnum0913 var6
   ) {
      Item var9 = Items.TOTEM_OF_UNDYING;
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      boolean var7 = ((LivingEntity)var8).isHolding(var9);
      AutoCrystalModule var10000 = (AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class);
      int var11 = -1505770150;
      AutoCrystalModule var10 = var10000;
      if (var10.m$$6OJdTFp9IQjvyFr2t2a86GWybzCCydBq3Z8YaBSLM7nZqoNqD71jaWWrC3YC8SUA69yav51InBVtWy9xbYSvXp3CroRaVyECq(var11)) {
         var2 = 0.0;
      }

      MioType0042 var12 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$j0MK1zHEPh7D5iyQtFLjsDi9JooiTdm3oxgrxJkNWbWUhyq394YpIr8WwLwwYwLmDizrxpV5M4oANsaBMvSjEVLJx6Yj3MhMj;
      Boolean var13 = (Boolean)var12.getValue();
      if (var13) {
         return false;
      }

      int var14 = 805030793;
      if (var2 >= MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var14)) {
         MioType0042 var15 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$07uBBHptP5k6HAjho8Ninbau47vCUNdFVqmxJLAqwBdSi6bnsmrzYiGlWr8J0IRb6v52X2QOt418E9gRzMtX9gank8ilq7wjB;
         Boolean var16 = (Boolean)var15.getValue();
         if (var16) {
            MioEnum0913 var17 = var6;
            if (!var17.m$$PlMUFEE9cdXCZYc0bztdFk2E6v5WGA8SYsmUtVM5f3blz7Dg0TFAbRyBWlK3cHtsqatFaInooRF8N0zfhPN5AZKLGimNQWs5D() || !var7) {
               return true;
            }
         }
      }

      if (this == HIT) {
         MioEnum0913 var18 = var6;
         if (var18.m$$vmbvrglC54eDaNBmpVdQABfvWj1BiX5yyQ3Itwm9ct9BPWQueiLp8YzD1DkypJ6IVpegsA6WOqoX6geOifyFDoumCw5YvBRUw()) {
            return false;
         }
      }

      MioEnum0913 var19 = var6;
      if (var19.m$$PlMUFEE9cdXCZYc0bztdFk2E6v5WGA8SYsmUtVM5f3blz7Dg0TFAbRyBWlK3cHtsqatFaInooRF8N0zfhPN5AZKLGimNQWs5D()) {
         return false;
      }

      if (this == PLACE && var2 > 0.0) {
         double var26 = var4 / var2;
         MioType0042 var20 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$OCMbHtvPGOveOaQNyblNhHt2NOoUMOHAdnUPZUJYY4Rj1nn2a9aAMtz6nFLjSmipL5XXPJnrSvFc5LiAIk2YIKAOmvtOfxScG;
         Float var21 = (Float)var20.getValue();
         if (var26 < var21.floatValue()) {
            return true;
         }
      }

      LivingEntity var22 = var1;
      if (!(var4 >= MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var22))) {
         LivingEntity var24 = var1;
         MioEnum1204 var23 = this;
         if (!(var4 >= var23.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var24))) {
            return true;
         }

         MioEnum1204 var25 = this;
         if (!(var2 <= var25.m$$0wgmZ7nkzoO1E8FDt6JmiI0hozaXNRRcinAeCwpIKyBOVY3WnpWplQkP6UTaSEdG8bOm0lhlqlp50dFD48Y0wNs0aUWC8rpZz())) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String getName() {
      return this.m$$ZrAgrRDVWv9kAGyVIfmIn6dytY8zIAbgbvEQH2ToJX4IGDwbhmWdiKfZBG7hXhQsUW3kqbeYpzLPsBsc4UuBqCkWWeuokHRPm;
   }

   // $VF: synthetic method
   private static MioEnum1204[] m$$gU6kearSkNbSwxBDpd1NzpNoJmQ5Qy8ndYga0aDwTW8EmM0TbrHSt97kJjtXfWOL0ICXGszYN3DuK4PTRP7q4s8QqdftLOQFQ() {
      return new MioEnum1204[]{PLACE, HIT};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
