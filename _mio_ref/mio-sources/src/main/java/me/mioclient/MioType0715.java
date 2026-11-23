package me.mioclient;

import me.mioclient.mixin.MioContract1924;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.util.crash.CrashException;

public class MioType0715 extends MioType1692 {
   private static MultiTaskModule m$$blo7n3ydUO37HdLTC0vG1UNu9mpOJCdFIXiLaKJwcgtTsjhiUQwDbEdpZFdmKrV0p3PZXJmSXOrnQjWD2SH8brmIm9EfmPQ6W;
   private final MioType0557 m$$0Ced0Z7LV3UaVCN5hggHP22rjVINhDoyJWrY9c2qq5rYhMURE9BCk89ZIUFNWjUPtb8RDycVlbbQrL9ElmSLuBcToDBkIvubT = new MioType0557();
   private boolean m$$1kMBuZGsPNtP7LpKZ3HuXkbQMUcb5tfxLwgADj4HJI0jAt3qO2cW9RZTlryOuxk5w7A8ONKrgnAhP1s5mHNxqV0KaC2wGMgwM;
   private boolean m$$pKAHdOsnQI9C5xYZh1uwAc97KUKULpQ9wL3vzIE4Y2kpOQMUybYlYnCi3xu4bMUomacKaQIg2kK4HrI60v8uv5Bcg9D82Zbio;

   public MioType0715(NoSlowModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var2) {
         MioContract1924 var14 = (MioContract1924)var2;
         MioType0042 var5 = this.m$$3w4PpqlDM6SZnBMMIapgozZfw1QeAvAkTQlD2fRIpfKiZRf9ZREpMzkcVAbdEfnWJ2M8OGPq9hnfy6yHAG0PobQFsfXB22s7g.m$$WHeXZVoX8MkiISlICYvhhVwUliQWkFTSeC7VZ0fdnX9hvImXzQqCBkiwSLpon0Vd9fYR2zLS17laM4zDPjgJYKv5RaAGouhFC;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6 && this.m$$1kMBuZGsPNtP7LpKZ3HuXkbQMUcb5tfxLwgADj4HJI0jAt3qO2cW9RZTlryOuxk5w7A8ONKrgnAhP1s5mHNxqV0KaC2wGMgwM) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!var7.isRiding()) {
               ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (((Entity)var8).isOnGround()) {
                  int var12 = -1642444778;
                  long var10 = 200L;
                  MioType0557 var9 = this.m$$0Ced0Z7LV3UaVCN5hggHP22rjVINhDoyJWrY9c2qq5rYhMURE9BCk89ZIUFNWjUPtb8RDycVlbbQrL9ElmSLuBcToDBkIvubT;
                  if (var9.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var10, var12)) {
                     ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (!((LivingEntity)var13).isGliding()) {
                        var14.setOnGround(false);
                        this.m$$1kMBuZGsPNtP7LpKZ3HuXkbQMUcb5tfxLwgADj4HJI0jAt3qO2cW9RZTlryOuxk5w7A8ONKrgnAhP1s5mHNxqV0KaC2wGMgwM = false;
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1025 var1) {
      MioType0042 var2 = this.m$$3w4PpqlDM6SZnBMMIapgozZfw1QeAvAkTQlD2fRIpfKiZRf9ZREpMzkcVAbdEfnWJ2M8OGPq9hnfy6yHAG0PobQFsfXB22s7g.m$$WHeXZVoX8MkiISlICYvhhVwUliQWkFTSeC7VZ0fdnX9hvImXzQqCBkiwSLpon0Vd9fYR2zLS17laM4zDPjgJYKv5RaAGouhFC;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var5 = 320289442;
         NoSlowModule var4 = this.m$$3w4PpqlDM6SZnBMMIapgozZfw1QeAvAkTQlD2fRIpfKiZRf9ZREpMzkcVAbdEfnWJ2M8OGPq9hnfy6yHAG0PobQFsfXB22s7g;
         if (var4.m$$4BkkbPPYkeZr0XrbUy5DFHDduD754L7YtqZuBriSzSeauiMwow58lQbj0T72ltAPacQXjUaDndM0SOydbKF1mcoSxwg469cWS(var5)) {
            MioType1025 var6 = var1;
            if (var6.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
               label52: {
                  MultiTaskModule var10000 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
                  int var8 = -1869438666;
                  MultiTaskModule var7 = var10000;
                  if (var7.m$$G78Zzzg9tv1h2O6wNDNVRtHBVXfhDUa1cEYDI4vcRtMe69uWKFTfR4z8AT3ILQi7FE2CC9nBqTH9miQ4EgebfFYoBABspBePv(var8) == MioEnum1268.ALL) {
                     MioType0042 var9 = this.m$$3w4PpqlDM6SZnBMMIapgozZfw1QeAvAkTQlD2fRIpfKiZRf9ZREpMzkcVAbdEfnWJ2M8OGPq9hnfy6yHAG0PobQFsfXB22s7g.m$$teCjykID8t45cSVvLH2XMV1MOad6aYMyN4Gn42wzljun8SA6zvnuyRMMSoPtgU9Vjjq9eJg62Et0GkfSTFbmuJ4h6w8jrKyok;
                     if (var9.getValue() != MioEnum1083.CONSTANTIAM) {
                        break label52;
                     }
                  }

                  if (!this.m$$3w4PpqlDM6SZnBMMIapgozZfw1QeAvAkTQlD2fRIpfKiZRf9ZREpMzkcVAbdEfnWJ2M8OGPq9hnfy6yHAG0PobQFsfXB22s7g.m$$VatZ3GwZfWgcPl7HHZW33ngASaKAPxp2kjpiPJYD7mMsEFp2h4bdVd6AV7WSYsUc6xfhMWsd2RhVaZvdUGQHIPkbZqRKDK6pJ
                     )
                   {
                     ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ClientPlayerInteractionManager var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                     var10.stopUsingItem((PlayerEntity)var11);
                     this.m$$3w4PpqlDM6SZnBMMIapgozZfw1QeAvAkTQlD2fRIpfKiZRf9ZREpMzkcVAbdEfnWJ2M8OGPq9hnfy6yHAG0PobQFsfXB22s7g.m$$VatZ3GwZfWgcPl7HHZW33ngASaKAPxp2kjpiPJYD7mMsEFp2h4bdVd6AV7WSYsUc6xfhMWsd2RhVaZvdUGQHIPkbZqRKDK6pJ = true;
                  }
               }

               int var12 = -1661869041;
               if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var12)) {
                  return;
               }

               int var14 = -983183308;
               MioType1463 var13 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
               if (var13.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(var14) > 1
                  && !this.m$$pKAHdOsnQI9C5xYZh1uwAc97KUKULpQ9wL3vzIE4Y2kpOQMUybYlYnCi3xu4bMUomacKaQIg2kK4HrI60v8uv5Bcg9D82Zbio) {
                  ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var41 = ((Entity)var15).getX();
                  ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var10001 = ((Entity)var16).getY();
                  long var17 = 4589175226049939217L;
                  var10001 += 0.0626;
                  ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var10002 = ((Entity)var19).getZ();
                  boolean var26 = false;
                  double var24 = var10002;
                  double var22 = var10001;
                  double var20 = var41;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var22, var24, var26);
                  this.m$$pKAHdOsnQI9C5xYZh1uwAc97KUKULpQ9wL3vzIE4Y2kpOQMUybYlYnCi3xu4bMUomacKaQIg2kK4HrI60v8uv5Bcg9D82Zbio = true;
                  this.m$$1kMBuZGsPNtP7LpKZ3HuXkbQMUcb5tfxLwgADj4HJI0jAt3qO2cW9RZTlryOuxk5w7A8ONKrgnAhP1s5mHNxqV0KaC2wGMgwM = true;
               }

               ClientPlayerEntity var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (((Entity)var27).isSprinting()) {
                  ClientCommandC2SPacket var28 = new ClientCommandC2SPacket(
                     m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player, Mode.STOP_SPRINTING
                  );
                  MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var28);
               }

               ClientPlayerEntity var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (var29.isSneaking()) {
                  int var32 = 1283725381;
                  boolean var31 = false;
                  MioType1463 var30 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
                  var30.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var31, var32);
               }
            } else {
               MioType1025 var33 = var1;
               if (var33.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Post) {
                  int var34 = -1661869041;
                  if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var34)) {
                     ClientPlayerEntity var35 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (((Entity)var35).isSprinting()) {
                        ClientCommandC2SPacket var36 = new ClientCommandC2SPacket(
                           m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player, Mode.START_SPRINTING
                        );
                        MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var36);
                     }

                     ClientPlayerEntity var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (var37.isSneaking()) {
                        int var40 = 1283725381;
                        boolean var39 = true;
                        MioType1463 var38 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
                        var38.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var39, var40);
                     }
                  }
               }
            }

            return;
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var2).isOnGround()) {
         int var4 = -1036018400;
         MioType0557 var3 = this.m$$0Ced0Z7LV3UaVCN5hggHP22rjVINhDoyJWrY9c2qq5rYhMURE9BCk89ZIUFNWjUPtb8RDycVlbbQrL9ElmSLuBcToDBkIvubT;
         var3.reset(var4);
      }

      this.m$$pKAHdOsnQI9C5xYZh1uwAc97KUKULpQ9wL3vzIE4Y2kpOQMUybYlYnCi3xu4bMUomacKaQIg2kK4HrI60v8uv5Bcg9D82Zbio = false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
