package me.mioclient;

import java.util.function.Consumer;
import java.util.stream.Stream;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public final class MioType1101 extends MioType1523 {
   public MioType1101(AutoMineModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0206 var1) {
      int var7 = -1536874292;
      MioType1784 var6 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$mTj1yXzDfempgMy0fQQsR7WgAJHuCqMgN91KAxBfalgXf9eFeeTR8UYVWyMwvmWaJgGfN8H8fWOrbz5OiWZ8VZQMihKUAPnOh;
      PlayerEntity var2 = var6.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr(var7);
      if (var2 != null) {
         int var10 = -1223688983;
         PlayerEntity var9 = var2;
         MioType1784 var8 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$mTj1yXzDfempgMy0fQQsR7WgAJHuCqMgN91KAxBfalgXf9eFeeTR8UYVWyMwvmWaJgGfN8H8fWOrbz5OiWZ8VZQMihKUAPnOh;
         Box var11 = var8.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var9, var10);
         Stream var12 = BlockPos.stream(var11);
         long var3 = var12.count();
         if (var3 == 1L) {
            int var14 = 524634962;
            PlayerEntity var13 = var2;
            BlockPos var5 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
               (LivingEntity)var13, var14
            );
            BlockPos var15 = var5;
            if (!MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var15)) {
               BlockPos var16 = var5;
               if (!MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var16)) {
                  BlockPos var17 = var5;
                  BlockPos var18 = var17.down();
                  if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var18)) {
                     Consumer<MioType0206> lambdaLocal21 = var2x -> {
                        int var4 = -80891341;
                        AutoMineModule var3x = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq;
                        if (var3x.m$$WcBldmjNCYbDfl3vvS6hSzl9IqdMJcn28QHrjsW3aBjZGS5M41t9isVImuJcSJiAhqW4rpjeGAgBlGqUrntsso3e9SukN0cjw(var4)) {
                           BlockPos var5x = var5;
                           BlockPos var10001 = var5x.down();
                           int var8x = 1160696203;
                           BlockPos var7x = var10001;
                           MioType0206 var6x = var2x;
                           var6x.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var7x, var8x);
                        } else {
                           BlockPos var9x = var5;
                           BlockPos var13x = var9x.down();
                           int var12x = -1681455399;
                           BlockPos var11x = var13x;
                           MioType0206 var10x = var2x;
                           var10x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var11x, var12x);
                        }
                     };
                     short var20 = 400;
                     MioType0206 var19 = var1;
                     var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, lambdaLocal21);
                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      MioType0042 var1 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$Bj4yYvH2d6cKlxiaNBtDEN8sNOmbxYqCNoXkclzhLtY1ygHbIiDuVjzvhXMVqSavAp4H2ICnwkBdkEvadWlDq5CKYHSlUYZgk;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
