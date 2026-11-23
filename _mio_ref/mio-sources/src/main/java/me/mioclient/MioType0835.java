package me.mioclient;

import java.util.Comparator;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldView;

public class MioType0835 extends MioType0134 {
   private static NoSlowModule m$$Xme9CZkoHx13u6vTWSE3saJumlDo4RJKQHHLse60veVpyKzSjBAaia9wJLwKjC25I1SB5yHI6jb1DxocMsy7UOzpXV3OpUmHI;
   private boolean m$$vdx4Fm9IHHD6vol8nMFIEjCkxG2xAQUn9M3xy7TUrSL8fL0gUGUSpJLJK7CcIyPksD3Jx3YOEO1eeGUFwDB8jTReVspGt3m9C;
   private boolean m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi;
   private float m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
   private float m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
   private static int protectionSeed = 955477489;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType0835(VelocityModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0714 var1) {
      MioType0714 var2 = var1;
      int var10000 = var2.m$$sFaMRYlKkZGspr5VX3QmLJ1iLXkFRgmIEonMRN5Vqm1AxlXbXjxUV34sni1eCQ9XE2tZXxRYNtgVhQoxxkP6DuhHlWZoLACtt();
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (var10000 == ((Entity)var3).getId()) {
         int var5 = -1925479572;
         MioType0835 var4 = this;
         if (!var4.m$$A1ZnbhHkRV9h6KSavAofWnaizh3A1jUGcOeHm6tdFO9K9XnWMT3FZ2ASbRqaOGsnOL4MwBkz00D0dvJbSPpMvxVvKph9oAKJR(var5)) {
            MioType0714 var6 = var1;
            var6.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            this.m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi = true;
            return;
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1363 var1) {
      boolean var10000;
      label26: {
         MioType1363 var3 = var1;
         if (var3.m$$pGZzznvH1gjv1fWYjqO83OlFPBbenMPyGGZz83CvmdMG86tXQgJ2A5xcR1sT8sBaVSxt8rtIEdcUerIUV4aNBeAnuZKV2IzT8() == 0.0F) {
            MioType1363 var4 = var1;
            if (var4.m$$rtGyErV56CUPsov26RDyFkas1rYYmHbiCOdLqET4kOkoeAvqP8JYRRvDHunDo1LxfDs1re16qEBV8s5FFrSfXxuMuseZ7fcA0() == 0.0F) {
               MioType1363 var5 = var1;
               if (var5.m$$Y6Y9CG66bT1B63fmJemmHSplJJKaoh9Xlga4JM0qJOblprkVRKmZptoQITtHbavJQRzcqwESiPcTHRV0j4CU53uC3zxB54EzA() == 0.0F) {
                  var10000 = false;
                  break label26;
               }
            }
         }

         var10000 = true;
      }

      boolean var2 = var10000;
      if (var2) {
         MioType0042 var6 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$jxy2qCQog7Vzo3jZf7pN8luTl6r0p2cXRYs2SK4HatNd361EHH1uqUIiTdbK082cisIBnmKDWFegAs0kd1Y2zekjkVuDRqHK1;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            int var9 = -1925479572;
            MioType0835 var8 = this;
            if (!var8.m$$A1ZnbhHkRV9h6KSavAofWnaizh3A1jUGcOeHm6tdFO9K9XnWMT3FZ2ASbRqaOGsnOL4MwBkz00D0dvJbSPpMvxVvKph9oAKJR(var9)) {
               float var11 = 0.0F;
               MioType1363 var10 = var1;
               var10.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var11);
               float var13 = 0.0F;
               MioType1363 var12 = var1;
               var12.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var13);
               float var15 = 0.0F;
               MioType1363 var14 = var1;
               var14.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var15);
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var2) {
         PlayerMoveC2SPacket var5 = var2;
         if (var5.changesLook()) {
            float var7 = 0.0F;
            PlayerMoveC2SPacket var6 = var2;
            this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q = var6.getYaw(var7);
            float var9 = 0.0F;
            PlayerMoveC2SPacket var8 = var2;
            this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = var8.getPitch(var9);
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1087 var1) {
      MioType0042 var2 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$4l65CPRpSpjkzln1fPGNGJleaNgqXFSaVbzHJPFGElLVOkC02kCjgEWsxAvjjOm9AAEFD0jegWtUFMZ0WbhNYiUeYpVxKiZGa;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType1087 var4 = var1;
         if (var4.m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl()
            == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            this.m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi = true;
         }
      }
   }

   @Override
   public void m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL() {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var2 = ((Entity)var1).getBoundingBox();
      Stream var10001 = BlockPos.stream(var2);
      Predicate<BlockPos> lambdaLocal4 = var0 -> {
         BlockPos var2x = var0;
         ClientWorld var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         return !((WorldView)var1x).isAir(var2x);
      };
      Stream var3 = var10001;
      this.m$$vdx4Fm9IHHD6vol8nMFIEjCkxG2xAQUn9M3xy7TUrSL8fL0gUGUSpJLJK7CcIyPksD3Jx3YOEO1eeGUFwDB8jTReVspGt3m9C = var3.anyMatch(lambdaLocal4);
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age > 20) {
         int var6 = -1925479572;
         MioType0835 var5 = this;
         if (!var5.m$$A1ZnbhHkRV9h6KSavAofWnaizh3A1jUGcOeHm6tdFO9K9XnWMT3FZ2ASbRqaOGsnOL4MwBkz00D0dvJbSPpMvxVvKph9oAKJR(var6)) {
            int var8 = -67464959;
            MioType0835 var7 = this;
            var7.m$$DeobfDWdXePHGx7lmZfveWeNTaRnWQWe5efdKUsx76jn8vxMyClJZlcxkoil5zck5ArFtB3zIvyhfYXeQ52Tin3jq2Yccfhpv(var8);
            return;
         }
      }
   }

   private void m$$DeobfDWdXePHGx7lmZfveWeNTaRnWQWe5efdKUsx76jn8vxMyClJZlcxkoil5zck5ArFtB3zIvyhfYXeQ52Tin3jq2Yccfhpv(int var1) {
      int var4 = (((-1909028471 ^ var1 + 10) + 16 >>> 16 | (-1909028471 ^ var1 + 10) + 16 << 16) ^ protectionSeed) - 10;
      MioType0835 var3 = this;
      BlockPos var2 = var3.m$$Lk1sqM3iYnVWGtttmI9PkWgY8xRcuw7WYHD6j8hMCGDLHJxywITOKmCHplBdjTpvbkZZqmG8Jsmscgp3J38wxrCtN6jY84h2h(var4);
      if (var2 != null) {
         if (!this.m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi) {
            MioType0042 var5 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$HFfYuVAygF7wQPFuRTvJe7DrJtxcSWcRvCWrkmQPWtYWdznEggXkcr153AZf4hKW615j12vzqNeR6uVoeOJA9C4YOlBbpJvpS;
            Boolean var6 = (Boolean)var5.getValue();
            if (var6) {
               return;
            }
         }

         this.m$$K8HzPqdZotaG9ppRrmqqtiYqkZN7DpjmlQtnvxrkvauNHcbWzCGi7MlQfDiQCfO2AovRvQdbRecW5ynyG0fzscdkRGcRR7vQi = false;
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10000 = ((Entity)var7).getX();
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10001 = ((Entity)var8).getY();
         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10002 = ((Entity)var9).getZ();
         float var10003 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
         float var10004 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         boolean var19 = ((Entity)var10).isOnGround();
         float var18 = var10004;
         float var17 = var10003;
         double var15 = var10002;
         double var13 = var10001;
         double var11 = var10000;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var11, var13, var15, var17, var18, var19
         );
         Direction var22 = Direction.DOWN;
         BlockPos var21 = var2;
         Action var20 = Action.STOP_DESTROY_BLOCK;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21, var22);
      }
   }

   private BlockPos m$$Lk1sqM3iYnVWGtttmI9PkWgY8xRcuw7WYHD6j8hMCGDLHJxywITOKmCHplBdjTpvbkZZqmG8Jsmscgp3J38wxrCtN6jY84h2h(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var3 = ((Entity)var2).getBoundingBox();
      Stream var10000 = BlockPos.stream(var3);
      Function<BlockPos, BlockPos> lambdaLocal5 = BlockPos::toImmutable;
      Stream var4 = var10000;
      var10000 = var4.map(lambdaLocal5);
      Predicate<BlockPos> lambdaLocal7 = var1x -> {
         BlockPos var2x = var1x;
         if (!MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var2x)) {
            int var4x = 2102603166;
            BlockPos var3x = var1x;
            if (MioType1312.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var3x, var4x)) {
               MioType0042 var5x = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$HFfYuVAygF7wQPFuRTvJe7DrJtxcSWcRvCWrkmQPWtYWdznEggXkcr153AZf4hKW615j12vzqNeR6uVoeOJA9C4YOlBbpJvpS;
               Boolean var6x = (Boolean)var5x.getValue();
               if (var6x) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      };
      Stream var6 = var10000;
      var10000 = var6.filter(lambdaLocal7);
      Function<BlockPos, Float> lambdaLocal8 = this::m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ;
      Comparator var10 = Comparator.comparing(lambdaLocal8);
      Stream var9 = var10000;
      Optional var15 = var9.max(var10);
      Object var12 = null;
      Optional var11 = var15;
      return (BlockPos)var11.orElse(var12);
   }

   private float m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ(BlockPos var1) {
      Box var2 = new Box(var1);
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var10000 = ((Entity)var3).getBoundingBox();
      Box var5 = var2;
      Box var4 = var10000;
      Box var6 = var4.intersection(var5);
      return (float)var6.getAverageSideLength();
   }

   private boolean m$$A1ZnbhHkRV9h6KSavAofWnaizh3A1jUGcOeHm6tdFO9K9XnWMT3FZ2ASbRqaOGsnOL4MwBkz00D0dvJbSPpMvxVvKph9oAKJR(int var1) {
      int var4 = (1532028683 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      MioType0835 var3 = this;
      boolean var2 = var3.m$$Lk1sqM3iYnVWGtttmI9PkWgY8xRcuw7WYHD6j8hMCGDLHJxywITOKmCHplBdjTpvbkZZqmG8Jsmscgp3J38wxrCtN6jY84h2h(var4) == null
         && !this.m$$vdx4Fm9IHHD6vol8nMFIEjCkxG2xAQUn9M3xy7TUrSL8fL0gUGUSpJLJK7CcIyPksD3Jx3YOEO1eeGUFwDB8jTReVspGt3m9C;
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((LivingEntity)var5).isGliding()) {
         int var7 = (-1340566681 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var6, var7)
            && !var2) {
            long var9 = 100L;
            MioType0431 var8 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            if (var8.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var9)) {
               return false;
            }
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -851130367460193656L,
         -8782818243531360656L,
         -3967033623296673339L,
         4185075648140297217L,
         8010782114912623121L,
         6182998928402792150L,
         7490938905787734470L,
         -8416384336967209421L,
         -2533243866050219434L,
         7076736471054937309L,
         8467912190295635000L,
         5127609332348703770L,
         -7377840392734268098L,
         2769439121517901681L,
         -8951131833790956718L,
         7342480276688102032L,
         3865921675642012139L,
         -5878223851671877213L,
         357750677979758674L,
         -3453109578776081315L,
         1041948026282528703L,
         5811945269114422631L,
         6389692386781522941L,
         -1905464992149213407L,
         -4047428483296817129L,
         -2088333734779815381L,
         -3316103186820509389L,
         -7785028432082770104L,
         -8644340120280362082L,
         -2537378709181125354L,
         1536404959423963994L,
         908521807062638739L,
         -7260938287179432150L,
         4857535965747467199L,
         5176149526050584869L,
         -2077984016935360734L,
         -8306713822305690211L,
         -2985041079966745065L,
         -8819294861803415763L
      };
      c = var0;
      Integer[] var1 = new Integer[39];
      d = var1;
      long[] var2 = new long[]{7113408792181866959L, 3380207992673577497L};
      e = var2;
      Long[] var3 = new Long[2];
      f = var3;
      Object[] var4 = new Object[]{
         "F\u0015,Z\\!M\u001a=\u00150\"C\u0018?Z\u001c",
         boolean.class,
         "^)TFfVP \u0013NaM\u001d!^\u000fdRt\u007fK^EV\u0001#HXFUW\u0005\u0014Ga_~#7~Gm\u000b 1c7\u007fD-+`cz\u000b<2\u001dDUI\u00050hMR~\n\t\u0012[HF?4MIPUz\u0013AXc\u0005:\u0017]xWK%;F~Wi=\u0014c\\wQx\u000bR|na$\u001bxH",
         "\u001ap/m\u0017\u0015\u001ap81\u001b\u001a\u0000;8/\u001b\u000f\u0007JipID",
         int.class,
         "^1mVubP8*^ry\u001d9g\u001f,Z}\u000e7a/lv>zL/4\u0001f+PPwY$\u0017uJb\u0000\u0011\u000b|T}A30uodJ\u0019\u000fXu@i$(NFc\u000b<sH(ew8qj}XG\u0000\u0005\u000f]f|7'KZ?i\u0007\u001b~D]z\fz}UF|lu\\mu^;$rx",
         "09M\u0019\"\u001d;6\\VC\u00130=X\f",
         "-gCAPa#n\u0004IWznoI\bZ{vk\\^nIvS\u000eX\u000e\u007f%C$\u001fh;$k?Ua{.n\u001a\u001fV^\u0016Z)MSB7Q*}\u007fL13\u0005\u001f[l\u0011f\u0006\u001e@A3R(|Nzx7=nAd00\u001fhWE\r@\u0007b\r:\bE/on>7O_Ac;\u0011j\u0001Z^",
         "\u001d]Ob\r\u0000\u001d]X>\u0001\u000f\u0007\u0016X \u0001\u001a\u0000g\n~Y^",
         "\u007ffF\u0006\r^an\\IP_gbQ\n\rxauU\u0006N",
         "Zn\u0007$O!Df\u001dk\u0007!^l\u0005,\u000e:\u001e_\u0003 \u0005=Sn\u0005 ",
         "\n@n!\u0005f\n@y}\ti\u0010\u000byc\t|\u0017z(<P",
         "\u0018<.\u000b_\u0000\u0018<9WS\u000f\u0002w9IS\u001a\u0005\u0006m\u0011\u0004",
         "n=l/\u0011U`4+'\u0016N-5ff,y5`2\u001b-~I/\u0005\u0011\u0011cL<:\u0012.qH\t(\u001a\rwl`\u0011\u0010)~V=\u0013\u0016\u0015pZ\u0001\u0007\u0012\u001a\r25.u,y;\u000e$$\tbh37\u0016!jK\u001d\u001a\u00175\fp\u001c\u0012)\u000b\u000fb\u0019\u0000p@\tS.\u0016\u000f.TRh123_07q\u0000-",
         void.class,
         "1\u0006\u0012\u0004IJ?\u000fU\fNQr\u000e\u0018Mz}\u00140i\u001aR\u0010\u0010/N_zI\r1R^ua\u0006\"JZVM\u0006\u001a}\u001a\u0010b\u0016Wx\u0010gF:\u0014{\u0010Du)/\u00043q\u007f\u0006-\u0004/\u0013sd*lZ\u0013g&\u0015\u0005\u0002c}\u001b7m\n\u0012\u007f.-d\u0000CU%9{\rDR\u0011\u0013]\u0018JU\u0012%P\u0004y",
         double.class,
         float.class,
         "?}\u0011\fw\u0002?}\u0006P{\r%6\u0006N{\u0018\"GW\u001a.]u{\tCi\u0018\u000e*]\u0016-",
         ".?a: \u0000.?vf,\u000f4tvx,\u001a3\u0005''xY",
         "r{/GUGls5\b4Bls6H\u001a^",
         "\u0005;\u0007\b\\\u0004\u001b3\u001dG1\u001e\u0002*\u0010\u001b\u0013\u0005\u0000(",
         "*%\u0007{J 4-\u001d4\u0002 .'\u0005s\u000b;n\u0002\u0004t\u0007!)+\u001f",
         "`^e{W\u0007`^r'[\bz\u0015r9[\u001d}d#m\bV",
         "6)\u0013\u0016je8 T\u001em~u!\u0019_pe\f-J\u001e`2j$K,U=5\u001ci\u000fvK\u0019|Y\u0002tFc>N\roo2\u0004\f\u000bj9\u0017\u000ej\u0019Jdju[H2@2?m:Tf\b5g\bsX5.p\u001cnk\u0002}\u000eC[=m\u0002{J[;\u0002=h7yx3\u0001H\u000fv^o.\u000f\u001d;",
         "\fWS]A\u0011\fWD\u0001M\u001e\u0016\u001cD\u001fM\u000b\u0011m\u0015F\u0015N",
         "a)O\u0015eCo \b\u001dbX\"!E\\aeu>\u0018\fk^]\u0018\u0007(:JI\u001f.Nn\u001fD9\u0011)cU}\u001d'>}A@*\u0016\t]H:x\r0|Z\\&\u0018\u001fE\u001fb*\r\t4jk\"\u0012/k]C\u007f6\u0010Ji]-\u0007Jye\\9\u001bK<nC\u000b\r/5jn<$NNnk'\u001bHZ",
         "k\u0015`\"+.k\u0015w~'!q^w`'4v/\"?~",
         "C\u0016}$5(M\u001f:,23\u0000\u001ewm\u001a/k\u0004\u001f/\u0015\nC\u00106{1rFE\u00019\n\bXKb\u0000=\u000bF81#\u0018\bO\naye\u0005KD\u0002\u000b\u000b\u0004AA'q\n3@ 0\u001f\u0011,[ \u0019\u0004/\u001f@%8=,\t\u007f\u001d\u000b\u0004$?\u001e6\u00018o\u0005\u0016\t8\u000f\tvk$g1\u0016w\u001d\n$>+",
         long.class,
         "W2\u007fO\u0011@Y;8G\u0016[\u0014:u\u0006;cn\u0011 \u0016@xX\u001d9WKLr\u0007\u0013r iK\u0011(\u0010\ny\r'6i2\u001e\\\u0002)u6CCf<N,zk\u0014\u0016n\u0014v`/eA\u000b\u001f\\.(t\u001cdl\u0001%QKhC\"\u0017h1XL3:r/\\t\u001d5F\u000bfv6%\u0011 C_\u0002)\u0012I",
         "$F'\u0000J\b$F0\\F\u0007>\r0BF\u00129|b\u0018\u0012V",
         "_:\u0007\u000e;#Q3@\u0006<8\u001c2\rG\u0017\u000fE\u001aL\u000f\u0019z}2lP>\u000b];x\u0005\u001ct\u0004\u0018M\b+\u001d@h^\u0017g\"P,A5\u001b\t|9O$\u0010\u0003ph\\\t\u0010\u0003j\u001bN\t3\u001fA>}$\u0013\u001bw(@[\u001f\u0005c=B\"\u0018{\u00008A5d\u0015F\u000fc\u000f5*\u0006\n\u001e.\u001e)ffl.\u0013",
         "\"Q\u0001(<!,XF ;:aY\u000ba\u001a7\u001f\u0003}\f\u001a45]B\u0015379`\u001d*d\u0019\u0019nbs6\u001c;XW\u00021\u007f\u0005fL\u00141\u0000.Vc78\b\u007fBcw\r\u0007:cz0\r<\u000eA_!\u0018\"\r\rnpd\u0001\u0006z\\\u0000\f|\u001ae}\u0007`\"\t\u0001f#\u0004x\u0019^\u0018r\r{9\u0000e\t%",
         "uF\u001b<ux{O\\4rc6N\u0011u-ZNQ\u00064VM\u007f{A\u001cJ}y\u001ba\u0013L!{Kw\bno[\u0014thYm]Gc\"q{mv`\u0014zq*\u0017parft\u0012V\"p i\u0017a\u001d)Ujn\u00029n@Q\u0012Q([cTfe#ePOoG\u0003qs.GX\u0014s\u007f\\\u001bMfu",
         "X\u0016u>\u0018\u0011\u0001Awk'MW\u0000q`K\u007f\u0000F*;\u0018(\u0000\u0018\u007fvU\u0017E\u0005+`'\u0011\u0007\u0000x6GOY\u0016*\u0007",
         "e&nqwS%#?+\u0007^=<F'{\\;M<'y\u000e ,z*7\r[t>2n\u0006;*`$<7",
         ",\ffP.37GgWEna\u0010t2/u\rXw7,U\u001fn=\u0019\u00002\u0003gy\u000e4i,zC$\u001fguGzU}q0[;/\u00041v[W//6\u000eNw*?i<gB\u0019~6'dl\u0004\u0001R2X}\r:I\u0010Bt(\u0006u\u0006@]\u0011,6-VJ6\u0019z\np{2\u007f3\u0013@_i.6'A|\u0016}3\"C\u0005\u0000,h \u0001yQyf!<",
         "\u00067\n\u0004\u001bv]}\u0014\u000b\"-\u001b+.\u0004\u001b3NBQ\u0006s.iX%\u001b^4RF[?A\u0017XVZ\u0017x#JxU8s\b{9\bWB\r|H&#b\nGv\u0015&~\u000ftb!'Z,}k\b;Z6]d85[-x7(\u001cG3\\h\u0012\\`s\u0007x\u001a\u001di4q9\b6\u0012tW=\ng\u0019'\u0006}\u0015]M9E:j]F&FuU\u0018[rP\u0007",
         "O\u001br7p\u001e\n\u0006&!\u0002D\u0018\u0003|!nvON#\u007f?!EE&vk\u001b\u0005\u001es'\u0002\u001f\u001e\u0012#6f_\u001bCyF",
         "]6s/hs\u0015#<\"\u0013o\u00006c(\u007f]Pz9~\u0013:Wp3&)z\f%bO",
         "\u0003'\u0018\u001f%\u001b_%]\u0011Z\u0010\u00151\\\u0003;\u0011UZD\u0015\u0018\u000b|Qa\u0005>\u0005UWa\u0016\u00032k-\u0018(\u00107@Oo\u00126+A\\BHd)uVB\u0006!5DCi6\u0014Dcy{=\u0016.\u0003Cn&8\u0007a~~\u001b\u0017HA}aD\b\u0012E_KA\u0016.GYk)\u001a?\u007f`d(0\u001a[wLx`\u0011WlWG%\f\u0003z%Ag\tP,E\u001f9\u001f\u0002\u001d",
         "sH0\u001d^C(\u0002.\u0012g\u0018nT\u0019G5\u001b(\u0018\u0010\u001d=#s\u0018n=<\u0014<17\u00108\u001b+\u0019\"\u001e\\4{\u001a\r1\f:/85@\u001b\u0011\f?a=V-$'\u0015\"\\3\u0010B\u0019%\r';\u0011\u00171\u001c\u001b\u0005<l;\u00187!\nhF+E.\u0006\u0012\u0014<%:=.\u000e9\u0003\u0001\u00000O\u00004\u0001:\n~\\\u0012s\u0002/D\b\f0EPGZ\u0001+I0\u0019\u0004\u0017yx",
         "\u0019(~\f_\u0011\u0011+3\r<\u0007\u000f\u001b+KQ`I/v]Q\u0006\u0015?$_<\\\fo\"]Z\u0000\u001c= 0",
         "N\u0007/E\u0004A\u0012\u0005jK{JX\u0011mK*E2{mGJ\u0015/_oE \u00143qjd:@\u0019\u0007*i8V\u001b]lX\u000b_;[M^\u0002aND.g?}IRBs\u0002B2\f{^Cr?AxbAQ\tSk\u0013\u0007l\u0014EmD \u00124luy\u001cRD\u0006nM\u001e\u0016\u0011GkG\u0006wIYP\"AK\u001aL`\u001d\u0004VNZ\u0012\u0019\u0014\u001e\u000eB(M\n]I=+\u001f\u0007FE]uA\u0011\u0014t",
         "-!@\"}7-3\u001d$\u0016)/=\u001d|z\u001b{{G$.L)|\u0017fo3zy\u0012d\u0016'\u007f+\u0000bitz.\u0002\u001b",
         "?tSc!\u0006\u007f/\u00062HYb2\t4$k>\u007fXSx\u00065~\u0000i8]`/icr\u0006?'S#)SnN",
         "@\u0003!\u001dVi@\u0011|\u001b=wB\u001f|CQE\u0016Y&\u001b\u0004\u0012D^vYDm\u0017[s[=y\u0012\ta]B*\u0017\fc$",
         ":\u000bUp_7#VCl5\u000e\u001b\u0011tXT70\n\u0018S\be!)zM\n\u0005\u0006\u000eArPdb)B{Dd\u0006)\u001fi|\u0007.7u4J\u0005\u0016$LbH8\u001dWO5{1\u0011\u000ejsy&\u0006\u0006xUm'\u00009\u0014Cq9\u001fVGsG2c*BTe\u001a1PtRu7\u0015.U0u,?%e\tV7eRZrMm2X%2Zm%\u0016\u001ffD.bi",
         "-,0N\"\u001b1?0\u001fI\u001agm;j :\u0011\u0010$g*-\u0004:8^t!\u001bz\u0019A\r=r \u0004t*1\u0011.%e\u0004\u0018-\u0004\u001abt!2$ym9\u001b\u001b+\u0010F9\"\u0015z|_/\u001er,\u000b}x/\u0006{<v\u0019\u000f\u0011\u0010\u0006X&!+\u0018'T9\u001c\u0013\u007f\fY)?/\u001e\u0012C\r6\u0000=<$r\u0010z;?\u001e&\u000e9|@",
         "r\u0019cH,>y\u0015l\u0013B&>\t^\u0001\u001cx{E\u007fD{~}Bw\u001b\r\u0002hFR\t\u0010'Ngq5\u001c JOq's;`Tr)\u0018z*[Q\u0006ry{ay;\u001b(*\u0018)\u0016\u0005\u0007Kfz=>\u001a{\u007fY\u0007s\u001bY\u001dr>8\u0004qFo\u0013$\u000eJOXC:\r`@I\u001d#z`t_y\"<)\u001eo\u0010(.m\u0015\u0013",
         ";)-\u000b=S b,\fV\u000ev56}\u0004\u0019(\u007f0ro\u00048gw\\\t:8`\t\u0002m,>W\u0016x<\u0006<\\\u0016C\u0019$\bk~\t\u001d\u0015?u\u000b}fU&I\u0017]\u0014Q\u0013$>Y\fR!E~I\u001c\u0002\u0004B>Nf\u0011&X\u0003^=67c\u000fo\bW3_\u0004_\u001f\r'K\rll*(E~2=V0d7MnS5fN",
         "^\b_\f^p\\\u0010\u000b\u001f4w\u001b\\9#eyeM\u0003?RsW\u0013\f\u0003Uoy!<\u0006xhk\u001eY\u000eI({;<\u001fxtO\u0019\u001d\u001c}YX5\u001cXUnJ\"]\u001e\rm\\\"T<QW|!'[on\b\r\u0004<^\u007fp+\u0014:dKm\u0015#\bW@L5\u0002:HIY\u000e\u001e\\\u000bT}\u0011 c_v\t\r\u0015\u001d\u000fv\u0006\u000eeYP|F\u0002Z\u001cM(Pp\t\\\rx\f\u0001Z\u0004\rl7\u0019\f\u0000Y/KHY\u000eX\u0012",
         "G\rC\bF.\\FB\u000f-s\n\u0011\\W\u0010-ccD\u000biM\u0018tmS\u0011DV`LJ\u0012poMd\\f-fVRPU/\u007fl\u001brrqvPbk\u001dT\u001fmerm]C{@\\\u0010jFS\u001dZLD^{\u001e\u000b}Rh~|\u0000]F_`ltIjX|DONOhsgAmGa|Y1F+L@YN\u0015.IB XDuK\u0000\\\t\u0011{J=",
         "3\u0010?'d1([> \u000fl~\f3FAu\n\u001bc}bu\u0000f0zWv/m\u0017]Do\u0016\u0010duMd\u001fx\u0001n_`(C=O>dhN zt3\u000f`\u0004C}HmL\u0018~0D\u0015\u0010mQjX\r_ \\OD-Gdb^blc:E]G;m\u0019|_O9~dlUfhz\u001b\u001ed48]%a71=_\\wfj?\u001d &3d> ",
         "\u0006E\u0002\u0018#N_V\u000bP\u0012FI\u0019\u001a)i\u00188h\u0012'[Q.J\u000e\u000b\"f\u0004J/9hh\u001ak\u000f\rvDTx10hf\u0002\u000bBVSF8R\u0011.)x=h\u000e\r-r\u0001H\u0013\u001b][X\u00057Smj\u0019N\t)YlYn\u000b\u0016\\[\u000b_\u0016\u000b\\a!v?5pmTI+YqQ4oCivR[YL\u0017*\u001eX\rsR}\u0012\u001fJI\u0006cQX5JTnJTU\u0014\nx\u0018e",
         "\u0012k>c\u0004\\_n!\"uH\u0003\u007f\n!\u0007gB\u000f$S;Sn\riG\u0013\u0015I\u001d3B\u0011\\h\u0015!r\u0010|N\u0003b[)@K\u001e:y8kv\u0018\u001c#L\u0012e\u001a\u0003o0_r\n\u0013 >Icb\tA\u0012}F\fc-\u0015hl+\u0019|>wA4*Q\u000bCh#cq<MR\u000b\u0016P\u0013L\u001e/<\u001dK\u0010Wl({\b\u0010V4X",
         "ND{cNr\f\u001e:95q\u0018]\u0014;Qc\u0018!v+\fs\u0018G*;^qu",
         "\f&%:3\u000eL#t`C\u000f[5Hk3TIry|\u007fZ[Mvn.UB)6k\u007f\u000f2",
         "_6u\u0013kC_utw|HX*x\u001epqV*h\u001a\u0016\u0016\u00022|FvH\\$.w",
         "\u0012o\u001a\u0010}|\u0010wN\u0003\u0017{W;|?Fu)*F#q\u007f\u001btI\u001fvc5Fy\u001a[d'y\u001c\u0012j$7\\y\u0003[x\u0003~X\u0000^U\u0014RYDvb\u0006E\u0018\u0002.a\u0010E\u0011 r[0FbGLbDjA }s<LQ&GG!rf\u0014tL\u0000RG&kE\u0015i[@(X1ve\u007f}|\u0010}\u0018\u0014&/\u0001q \u0015uu\u0011/KN&d\u001d\u0017J\u001d|tC|\u0011Nmx{|\u001d\u0015jg\u0004/\u0018\u0010h\u001e\u0010*J\u0002naC/O\u0000\u0017'FkINwy\u0018}\u001b\u007f~w\u0018z\u001d\u0003/\"\u0016{ ",
         "hNZXZF~\u0003\bQ3Ba\u0017MTIH`\u001d5SC\u0017}M\u0004D\u000f\u0019or[\u0001\\Lo\u001dML\u000eE\u0006",
         "m\flfU\u0016%\u0019#k.\n0\f|aB8gK'?\u001eo7\u0012wl\u0016\u0004lAf`.",
         "\bs$\u0000y\u0000\u0018l!Y\u0010\u0007F9[)p \u0005wT\r*\u0002;%GXs0\u000eR|\u0019,\u0004P)u%\\%0JR?l.ZX\"^s[ZrQ\"w!\u0016-C\to\r\u0015-D\u0006W\u0018.^#\u0018Z\u0003Tpr^n&2kx\u0000j9&(s;|'[qL;P>0NZ9W&,~Zbs\tP.a\u0019hS\u0007$\u001e[-\u001e\u0003$~\u0005s\bQ\u0015",
         "\u0010>uU-pP;$\u000f]qG%\u0018\u0004a{K<w\u0012,)BUt\u0014l(M$|\u0017!).",
         ";\"\u001eb\u0016\u000e i\u001fe}Sv>,e,\u0007\u0011]Ce\u0017jcXC`\u0013S\u0018\u007f\u0018>=m\"v?\u0019>_=rL\u000b\u0019Y3.?\u001eEO\u0018U\u0017?\u0005L9L'\u0018\u0018d\"n\u001a\u0002<j&R\u00172\u0003t\u0003H\u000f0\u0004I\u0017I\u001c\u0003\u0016j\u001aH#c\u001f\n\u0011O@`\u0000}a`\r\u0011@\n\u0017`4[\u0016\u000b0o\u0004$E\u000e5m}",
         "9J\u0012\t0k.\u0016F\u0011Ybs\u0002lJe}\u0001R`)fUdeP\u001e!a\u0005u\u0011(\u0006D\u0001c\u0013.\u001e[\u0012\u0017s5<y2Se(>M#|f\u0019)F\u000f\u0014\u0014 bA\u0015EB\u001e3[`rK>c]aWoA\u001fI\u0005SU.\u0003]\"@e1$=9\u001el\u00008:!_mL)Y\rPnp0n<C\u0014\fa;2B)",
         "do\u0015%W#,zZ(,?9o\u0005\"@\ri-_u,a;\"\u001f:\u00165%aXE",
         "$Cn\u0016\u0015%lV!\u001bn9yC~\u0011\u0002\u000b.\u0004%OQ\\~]u\u001cV7%\u000ed\u0010n",
         "6\u001e(Tv,vE}\u0005\u001fskXr\u0003sA7\u0015/dutmN*\u000f.'|B\u0012",
         "&rAdR\u0005fw\u0010>\"\u000fy}P6Xa'pRbY\u0000a}\u001ca\"_st\u0013+F\u001fv%I[",
         "UX^\u000fSJ\u000e\u0012@\u0000j\u0011HDr\u0001\r\u001e\n$a\u0000:\u0019<(q\u001cU\u0010\u0001:P\u0012\u0007+\t.b\u00050\u0012;1a\u0001W\u0019\n\u0004}1\u0011\u0004[V\\\nZ\n\u0014-O'\u000e66\fU\u001c\t\u0013\u0005\f\u0003\u001e\u0001\u0017Y!D\"\u0016>_\u001a\u007f\u0012\u001b\u0014\n9n\u00013I^4_\nQ\u0016\u001dRo\u0007\u0001\u001a\u0004\u0010@lQ\u001bU\u0012AV\u0005\u0005\u0016U>\u0005\u0003\u0017\tUBTV\u0019\bh",
         "j\u0006j=[Y\"\u0013%0 E7\u0006z:LwdC m \u0019g\u0006sl@G9\u0010!]",
         "\u0006vkd0hNc$iKt[v{c'F\f6+>{\u0011\u000f7gmzqQiq?K",
         "iR\u001d=ndi@@;\u0005zkN@ciH=\f\u0019;?\u001f?\u000f\\m4\u007faQJ?\u0005",
         "kk\u000bz1Ep \n}Z\u0018&w\u0012?\u0015\fG!6~d6W\u0003\u0013$$G4\u0001$2\u0014\u001ec Q9\u000b,o\u001b\u0002\"\u0011:f\u001f\u0011\u000e\u0006Ai\u001c\u000b$74t\"0s\u0018,P\u0001\u0016\u000f\u001a\u0000l\u0017\u000fz\u001e\rd\u0017\u0013z \u00103e\u0011\u000e\u0010#: U\r\u0014\u0007Q583'8w \u0005\u0011e\u0013a\u0012PC1@`&\u0011<bEe$h",
         "<\f\u0015/A\u0010t\u0019Z\":\fa\f\u0005(V>6K^u\u0003if\u0012\u000e%\u0002\u0002=A\u001f):"
      };
      i = var4;
      String[] var5 = new String[77];
      var5[1] = "java/lang/Boolean";
      var5[4] = "java/lang/Integer";
      var5[14] = "java/lang/Void";
      var5[16] = "java/lang/Double";
      var5[17] = "java/lang/Float";
      var5[29] = "java/lang/Long";
      j = var5;
   }
}
