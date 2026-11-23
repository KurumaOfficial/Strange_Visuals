package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class MioType0360 extends MioType1523 {
   public MioType0360(AutoMineModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0206 var1) {
      BlockPos var2 = null;
      int var6 = -1464033906;
      MioType0406 var5 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      List var7 = var5.m$$4ABRMzXKitflrqG0VngWmqpA4tDvIUy7It76vOabngpShTSTU67u0xFDfMCHtq5DMX6Pwi1KJoc98fYPfDJGq4uuboAyJwkFE(var6);
      Iterator var3 = var7.iterator();

      while (true) {
         Iterator var8 = var3;
         if (!var8.hasNext()) {
            BlockPos var28 = var2;
            if (var28 == null) {
               return;
            }

            Consumer<MioType0206> lambdaLocal27 = var1x -> {
               int var4x = -1681455399;
               BlockPos var3x = var28;
               MioType0206 var2x = var1x;
               var2x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var3x, var4x);
            };
            byte var26 = 5;
            MioType0206 var25 = var1;
            var25.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, lambdaLocal27);
            return;
         }

         Iterator var9 = var3;
         BlockEntity var4 = (BlockEntity)var9.next();
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000 = ((Entity)var10).getEyePos();
         BlockEntity var11 = var4;
         BlockPos var12 = var11.getPos();
         Vec3d var14 = var12.toCenterPos();
         Vec3d var13 = var10000;
         double var29 = var13.distanceTo(var14);
         MioType0042 var15 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$wOc7TF3f6g3KubaPQZlRJreVZfi42HTYt60Novvjc2VLACQKkVnNm302bOUEvu6tVbjiCWcQ0sM7dC5lRvW6V3ra87kxKf9N7;
         Float var16 = (Float)var15.getValue();
         if (!(var29 > var16.floatValue()) && var4 instanceof EnderChestBlockEntity) {
            BlockEntity var17 = var4;
            BlockPos var19 = var17.getPos();
            MioType0360 var18 = this;
            if (var18.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var19)) {
               if (var2 != null) {
                  BlockEntity var20 = var4;
                  BlockPos var10001 = var20.getPos();
                  int var23 = 977366956;
                  BlockPos var22 = var10001;
                  MioType0360 var21 = this;
                  if (!var21.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var22, var23)) {
                     continue;
                  }
               }

               BlockEntity var24 = var4;
               var2 = var24.getPos();
            }
         }
      }
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      MioType0042 var1 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$xZZRRPdZYPvTxEBdJeIaPXEb50DslEcufIQsW4WeiuhQxlETvp7XHhbiA3rzRqjhJRUpLKISOEy38jJYEpLw7DMwNXZIh5CB2;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
