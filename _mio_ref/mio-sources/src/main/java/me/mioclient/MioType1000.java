package me.mioclient;

import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.EventLoop;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class MioType1000 implements MioContract1416 {
   private static int protectionSeed = -236086246;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType1000() {
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Hand var0, BlockHitResult var1) {
      int var2 = 1079249820;
      PlayerInteractBlockC2SPacket var3 = new PlayerInteractBlockC2SPacket(
         var0, var1, m$$7OsbogrPnWsOIIG7ktJfl7wFZglrBSzUIDmwXZt1yCrD7H7OfxdlqNkWbwYJ3a7WqnfGKWYkWSF9ZmgDg1Wz7ThlNzqfwF1pA(var2)
      );
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var3);
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Hand var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10001 = ((Entity)var1).getYaw();
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var5 = ((Entity)var2).getPitch();
      float var4 = var10001;
      Hand var3 = var0;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Hand var0, float var1, float var2) {
      int var3 = 1079249820;
      PlayerInteractItemC2SPacket var4 = new PlayerInteractItemC2SPacket(
         var0, m$$7OsbogrPnWsOIIG7ktJfl7wFZglrBSzUIDmwXZt1yCrD7H7OfxdlqNkWbwYJ3a7WqnfGKWYkWSF9ZmgDg1Wz7ThlNzqfwF1pA(var3), var1, var2
      );
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var4);
   }

   public static void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Hand var0, int var1) {
      HandSwingC2SPacket var2 = new HandSwingC2SPacket(var0);
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var2);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var0, float var1, boolean var2) {
      int var3 = 1972218777;
      LookAndOnGround var4 = new LookAndOnGround(
         var0, var1, var2, m$$uLhRhjo9wrBM0YGebqFvTX8pRqFPYq6g7Qw7j4dpvNwnlGsHGbUYlk0mUENhKIuwjidvyJUzfON14g1XeYLIqwIJ3R1tqTzqn(var3)
      );
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var4);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float[] var0, boolean var1) {
      if (var0 != null && var0.length >= 2) {
         float var10000 = var0[0];
         float var10001 = var0[1];
         boolean var4 = var1;
         float var3 = var10001;
         float var2 = var10000;
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3, var4);
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, double var4, boolean var6
   ) {
      int var7 = 1972218777;
      PositionAndOnGround var8 = new PositionAndOnGround(
         var0, var2, var4, var6, m$$uLhRhjo9wrBM0YGebqFvTX8pRqFPYq6g7Qw7j4dpvNwnlGsHGbUYlk0mUENhKIuwjidvyJUzfON14g1XeYLIqwIJ3R1tqTzqn(var7)
      );
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var8);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, double var4, float var6, float var7, boolean var8
   ) {
      int var9 = 1972218777;
      Full var10 = new Full(
         var0, var2, var4, var6, var7, var8, m$$uLhRhjo9wrBM0YGebqFvTX8pRqFPYq6g7Qw7j4dpvNwnlGsHGbUYlk0mUENhKIuwjidvyJUzfON14g1XeYLIqwIJ3R1tqTzqn(var9)
      );
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var10);
   }

   public static void m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(int var0, int var1) {
      PacketByteBuf var2 = new PacketByteBuf(Unpooled.buffer());
      var2.writeVarInt(var0);
      var2.writeVarInt(1);
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      boolean var6 = var4.isSneaking();
      PacketByteBuf var5 = var2;
      var5.writeBoolean(var6);
      PlayerInteractEntityC2SPacket var3 = new PlayerInteractEntityC2SPacket(var2);
      PlayerInteractEntityC2SPacket var7 = var3;
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var7);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Action var0, BlockPos var1, Direction var2
   ) {
      int var10000;
      if (var0 != Action.ABORT_DESTROY_BLOCK && var0 != Action.RELEASE_USE_ITEM) {
         int var4 = 1079249820;
         var10000 = m$$7OsbogrPnWsOIIG7ktJfl7wFZglrBSzUIDmwXZt1yCrD7H7OfxdlqNkWbwYJ3a7WqnfGKWYkWSF9ZmgDg1Wz7ThlNzqfwF1pA(var4);
      } else {
         var10000 = 0;
      }

      int var3 = var10000;
      PlayerActionC2SPacket var5 = new PlayerActionC2SPacket(var0, var1, var2, var3);
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var5);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Packet var0) {
      if (var0 instanceof MioContract1046 var1) {
         MioContract1046 var2 = var1;
         var2.mio$markImportant();
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Mode var0) {
      byte var3 = 0;
      Mode var2 = var0;
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var1, var2, var3);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Entity var0, Mode var1) {
      byte var4 = 0;
      Mode var3 = var1;
      Entity var2 = var0;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3, var4);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Entity var0, Mode var1, int var2) {
      ClientCommandC2SPacket var3 = new ClientCommandC2SPacket(var0, var1, var2);
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var3);
   }

   public static void m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(int var0) {
      byte var3 = 0;
      Mode var2 = Mode.START_FALL_FLYING;
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var1, var2, var3);
   }

   public static void m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(int var0) {
      PlayerActionC2SPacket var1 = new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN);
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var1);
   }

   public static void m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(int var0, int var1) {
      int var4 = 37736196;
      boolean var3 = false;
      int var2 = var0;
      m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var2, var3, var4);
   }

   public static void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(int var0, boolean var1, int var2) {
      if (!var1) {
         int var4 = (
               (((674074202 ^ protectionSeed + var2) >>> 7 | (674074202 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((674074202 ^ protectionSeed + var2) >>> 7 | (674074202 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
         MioType0948 var3 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
         if (var3.m$$f8sp5sDJNu83wQxN3P8YeWNIoamCtCfRda3iwQYZObjbxj4RulBKhcXmZfGAt3w0XZ7MdUqHyuwMKRo83dIkms9AwqDxGDkvU(var4) == var0) {
            return;
         }
      }

      UpdateSelectedSlotC2SPacket var5 = new UpdateSelectedSlotC2SPacket(var0);
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var5);
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Packet var0) {
      Packet var2 = var0;
      ClientPlayNetworkHandler var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
      ((ClientCommonNetworkHandler)var1).sendPacket(var2);
   }

   public static int m$$7OsbogrPnWsOIIG7ktJfl7wFZglrBSzUIDmwXZt1yCrD7H7OfxdlqNkWbwYJ3a7WqnfGKWYkWSF9ZmgDg1Wz7ThlNzqfwF1pA(int var0) {
      MioType0406 var10000 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      int var1 = 1835761339;
      int var10001 = (Integer.reverseBytes(var1) ^ var0 - 37) + 43 << 16;
      int var2 = 1835761339;
      int var3 = (var10001 | (Integer.reverseBytes(var2) ^ var0 - 37) + 43 >>> 16) ^ -236086205;
      int var5 = Integer.reverse(var3) - 37;
      MioType0406 var4 = var10000;
      return var4.m$$N57IisSQaHV6A3EiWeRAirUdCRUAR1qSGg8vETJNEYWfdQzXiCoPueFIzq6btuLHaSSsB79Er8JInEBFmylYVcPjjYcThavGu(var5);
   }

   public static void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Packet var0, int var1) {
      if (var0 != null) {
         ClientPlayNetworkHandler var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
         ClientConnection var2 = var3.getConnection();
         ClientConnection var4 = var2;
         if (var4.isOpen()) {
            var2.packetsSentCounter++;
            Channel var5 = var2.channel;
            EventLoop var6 = var5.eventLoop();
            if (var6.inEventLoop()) {
               Packet var8 = var0;
               Channel var7 = var2.channel;
               var7.writeAndFlush(var8);
            } else {
               Channel var9 = var2.channel;
               EventLoop var10000 = var9.eventLoop();
               Runnable var11 = () -> {
                  Packet var3x = var0;
                  Channel var2x = var2.channel;
                  var2x.writeAndFlush(var3x);
               };
               EventLoop var10 = var10000;
               var10.execute(var11);
            }
         }
      }
   }

   private static boolean m$$uLhRhjo9wrBM0YGebqFvTX8pRqFPYq6g7Qw7j4dpvNwnlGsHGbUYlk0mUENhKIuwjidvyJUzfON14g1XeYLIqwIJ3R1tqTzqn(int var0) {
      return m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.horizontalCollision;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         8465747561488822123L,
         -9217700041011465950L,
         2053458674501301774L,
         -5086615591711831130L,
         -2446200156283150176L,
         8334466797004661139L,
         -2727038710574753500L,
         -3327867043186046493L,
         -680663357885046835L,
         -526533496192967701L,
         3753546400494940709L,
         3998887253612453028L,
         -7672088820859353475L,
         -9086790906055101092L,
         -2192502294110464094L,
         6584268208899550618L,
         -2936598264642245356L,
         5455342887126876904L,
         -5814628257699718124L,
         -3881817483469622856L,
         -9158605479373092690L,
         -19274944521058050L,
         1941688261712585921L,
         -4498452582254241191L,
         -2649384828701448710L,
         3088656228604399026L,
         -902558475851665281L,
         -114645182587400950L,
         -6096150708492176191L,
         8562199266466365740L,
         -1393792538262479096L,
         3973062674708839898L,
         -4136434909046559438L,
         -8054642292349602856L
      };
      c = var0;
      Integer[] var1 = new Integer[34];
      d = var1;
      long[] var2 = new long[]{4815444059608743305L, 9041048879341772324L, 7989427208708263210L, 4486315396402821516L, 1487853083376684204L};
      e = var2;
      Long[] var3 = new Long[5];
      f = var3;
      Object[] var4 = new Object[]{
         "\u001aukO\u0005V\u0014|,G\u0002MY}a\u00064z\u001a_\u000e{<|\u001cT1p\\r\u0000$sg\u001cH\u001ei\b\u0012<\u000f\u0019B\"j!}Ce(\u001bTC\u0018R\u001dW\u000bx5h\f\u0013^T.F\u0017J=LBv-h/x\u0016Z(\u0014#\b\u0000^&\u0013\u001c};C+\u0015X\rE(ve\r\u0001'Fqe\u0014l5V.k\"",
         int.class,
         "'Vnd]()_)lZ3d^d-n\u001f\u0002`\u0015zFr\u0006\u007f2?n+\u001ba.>a\u0003\u0010r6:B/\u0010J\u0001z\u0004\u0000\u0000\u0007\u0004ps$,D\u0007pP\u0017?\u007fxSe\u001d\u0010}xO\u0007\u0011rz\u0010:\u0007\u00050Eybw\u001f\rg\u0011j\u0006\u001d8}\u0018`W73i\u0007mP0\u0007C!x^7\u0004u,dm",
         "\u001c~9dJ7\u001c~.8F8\u00065.&F-\u0001D\u007f\u007f\u001eh",
         void.class,
         float.class,
         boolean.class,
         ";V\\\u0013]\u0018;VKOQ\u0017!\u001dKQQ\u0002&l\u001f\t\u0006",
         "\u0018aCY);\u0005wCU9)\u0017k\u001f\u0019\u0019!\u0001a\u0002[)+",
         "B9\u00159\u0001\u000e_/\u00155\u0011\u001cM3Iy&\u0003_3y\"\u0002",
         "~C\u001f\u001d<t~C\bA0{d\b\b_0ncyY\u0006e-",
         "[\u007fY\u00040KUv\u001e\f7P\u0018wSM;m^--[0S\u0004(% \u0001uxk\u001a-\tPp\u007f!\\/\u0011\u0006[\u000f/!c|)\"\r(M\u0001J\u0000\u001a?agc\u0002\n-]DR&$=n\u0003l:\u000b\nooK;!h\u0012DP8=owfK9.5A\u0001C\u001d(\u001dNr.\u001e\u0004\u001aC\u0005M/\u000e(",
         ":\u001b\u001b;\u001d\u0013:\u001b\fg\u0011\u001c P\fy\u0011\t'!^'IM",
         "\u001fi0oIF\u001fi'3EI\u0005\"'-E\\\u0002Svy\u0010\u0017Uo( W\\.>|u\u001d",
         "\\\n5A\u0002vA\u001c5L\u000fc[\u000b~CIA]\u0004uA\u0002n",
         "!h\u0015vtB*g\u00049\u0015L!l\u0000c",
         "%\u00068\riR8\u00108\u0000dG\"\u0007s\u000f\"e$\bx\riJ\n\u001cb\u0016~C",
         "& \\\u001eK\f()\u001b\u0016L\u0017e(VWg\u0017\u0006\n\u00147a4\b\u0015 \u0000j (\u0011(Gl\u0013\u001c K8a!/v\u0016\u000bv\f\u001d6\u0018:d\u0016\u000e\u001d\u0003\u0006X\u000e\u0019(\u0000%k2-v\u0018\u0005\u0012[\n\u0014#=n \u000f\u0017%4[U\u001dt\u001a*o7%6A\u0014Q\b\u00063\"DHZ\u0007vK\u0018@2\u000f)\u0013\u0015V",
         "f4_\nBVm;NE%Tx0N\u000e\u001e",
         "[m\bVd/F{\b[i:\\lCT/\u001eDgHLM4]r",
         "\u007f{0;\u001dwtt!tan{t'8_~",
         "gZ\tV4\u0010gZ\u001e\n8\u001f}\u0011\u001e\u00148\nz`OMjL",
         "\"{`x-m\"{w$!b80w:!w?A\"et",
         "o*5Q{}o*\"\rwrua\"\u0013wgr\u0010pM ,",
         "A_\u0014\u007f\u0001hOVSw\u0006s\u0002W\u001e6-D[\u007f_~#1cW\u007f!\u0004@C^kt&?\u001a}^y\u0011V^\rMf]iNIRD!Bb\\\\U*Hn\rOx*Ht~]x\tT_[nU)PiMS*%N}XQS\"0\u001e]RD^^Xjp~\u000fa\u0018o\r_$bx\u0003\u007f_)",
         long.class,
         "j\u000b94\u000b**\u00068mp&\u007fU\u0000\u0014!(\u0001D:\b\u0016\"3\u001a54\u0011>\u001d(\u00051<9\u000f\u0017`9\ry\u001f2\u0005(<%+\u0010$+9\b<<%o\u0011?.+d)I<8+m\u000b\u0015\u0006\u0018(\u001el+?l\u0004=\u000b\u001a.\u0014\"-\r \u001a\t\u001c\u001a?\u0013\u0011(<;\r\f\u0018=\u0007'kO\u0005\u0019\u0018\u0019T\u001f-nE6/\u0015:l\u0014\\o\u000e;2\u0010g8\u0001rjyg*\b\":B0%AzSBe3L&-DbjAC",
         "\u000e;]q\\1\u0003p\\\u0012Bq\u0013%Pi_`D\u0007\"TZm\u000449bafg{1\u007fx\u001b~,\twl!t%:~Nf^49Cu\u001aU)\nbEae6\u0004Xd=T\u001b\u0005@I\u0012v7[m\u001f\rmt%~z$\u007f:\u001dmb\u001ee,P)K\u001c\\.\u001b#n\"F\u0007\u0010]k>A\u0016`mV-Sp\u0003vF$?4\u0011bKf\\/\u0001k'",
         "GmP\n|=\u0007`QS\u00071R3EW^\u0014B[\u000e\na9\u000f.L\u0007^;\"eW5@%\u0012]s)x\u00175Gw+h\t\u000f/m+A\u00142gWSV\u0010FE\n3v\u000e\u001fcx8nn/fp16\u0016\"$\u0005\u000e?5\u001bc\t\u0014}1D%y\u000e@>\"n\u0004\fN\b#&W\u0011jh2PNjx%\u000es\u000e\tc5\u0007\u001f\t\u0013:5\u0007uR\u001a}(~`D\u001ako\u001d{T\u0013\u0007oGx\t\u000fyi@!\u0004j",
         "N\u0007l\u000f\u0000\tN\u0012q\u001609e\u0006C\"Q\u0000N\u001d/)\rR_>M7\u000f2x\u0019v\bUS\u001c>u\u0001ASx>(\u0013y0P BNO2h3{\u0018M\u000fc@xO~\u0006o\u0019]\t|\u0011x\u0011O/h\u0010~.#9t\u000eaAp\tB\u0005\u001d=u.`-OGC(p\u0000k9bJp\u001bA2RsP\u0010F\u0012)\n\n[F\u0003\u0012\fA\u001bMEq\u0017Q\u0012!",
         "z^G)V6>V\u001c|)-:TB(SGyA\u0015(Y ~\nVz)",
         "|\u0017{\u001cR_<\u001b\"\u001c1X-\u0019%A]j{[y\u001b\r={\u001b=GX\u0006,\u0014t\u001f1",
         "$\u0004Bd[s`G@2=ww\n@hQE'L\u00111\u0001\u0012&\u000f\u001dnDx}\u0006Zs=,h\u0014Ki\\h+\u0016\u001d\u000f",
         "wq~9\b2dxv:0!qm*!K6\u001cl6+\\`\u007fw&\"0$mc+`S?}jG",
         "S\u001f^\u0007ouM\u0003R\u0006\u0004hP\u0004\u000e\u001fhZ\u0000BQH;\r\u0007\u0001\u0005\u0012a<\u0002\u0011RF\u00046\u0004\u001fR\u001dz0\u0003F_x",
         "\u0015A\u0015\rKfUL\u0014T0j\u0000\u001f,-ad~\u000e\u00161VnLP\u0019\rQrbb)\b|up]L\u0000M5`x)\u0011|iTZ\b\u0012yDCv\tVQsQaH\u0010\tpGaA2UJgb2Uks\u0013N\u00112Zbkh\u00014`VvV6\u0006S]Wv\u00174LTBM\u000bR\u000fIfR5m\u0000qW\u000b\u0001QMkVKp\\]3\u0013\b\u0015\u0007]pB3\u000f\u001c@c\u0017P\u0014\fI\u000f\u0017\n\u0017QUq\u0011\rN\\0",
         "\t\u0002IFT,\u001a\u000bAEl?\u000f\u001e\u001d^\u0017((\u0011\fI\u0017E\u001d\u0011\u0000HW&\u0006\u0001\t$\u00134\u0012\fKG\b$\u001b`",
         "G]\u001b~&k\u0007P\u001a']gR\u0003\"^\fi,\u0012\u0018B;c\u001eL\u0017~<\u007f0~'{\u0011x\"ABs 82d'b\u0011d\u0006F\u0006a\u0014I\u0011j\u0007%<~\u0003}Fcd}\u0015}OA8G5~<&\u0006~AR\u001fA7o9t\u000fG\r[$J8u>P\u0005j\u0019G!Y\u0010Q\u0005!bD4N;\u001ef|\u0006N\u0017%1sO\u0016~%#z\u001fFEr,3G/Bg`c\u0007E\u0019n'~~\u0014Gyag\u0000\u0012@ l\u0002",
         "T_c{c\u0002\u0001Se{\u000e\u001a\u0013\u001dD(1>^JYLg?a\u000fK.C\u001e`\\X\\o\u0005b]IOS6e\b{NA\u0010\u000fOOIL9r`]{b&Mac^i'B\\LT|\u0006\u0001[~hJ?VjYnD@\u000e|x%L>Y|H[k\u000e[`\\~V\u001d]`iIn\u0016A~\u007f\u0015q\u000eO]9vj\u001eF1}d~\u0013\u0004Rftw\u007f",
         "}\u0011\u0005V\u0016'=\u001c\u0004\u000fm+hO_q\u0016$#\f\u001an\u000b\u0011?$!w\"q'\u001f\"X\tq;-2Y\t4\u000e8\u0012k,\u0002!\u001c0d\u0011w5(\u001azR\u000e{$\u000eF\u0001*=%\u0003i\u00071\u0015![_R\u0011=\u0005\u000ey.\u0011\u0015\u0000?m#\u007f\u0016\u0006\u000fz\u0002w\u001b\u0011_j\r*\u0002\u0011\u0019X\u0012\u0000}\u001b)6\u0012?4\u000f[U\t/=c\u001fG\u001d\"\u007f\u0000\u0004W\u0014N",
         "'\u0014Twq8(\u0014\u001b6\u0001<;\u001d\u00002}<K\u001c\u001bt\u007fo3\u001f\u0012!8QpI\fsd/vNU~\u0001",
         "0v\u001b'\u0005`pzB'fgaxEz\nU1;\u001c f>u9Dd\fe|~Y\u001d",
         "\u0002\u0010\u000e\u001b\u000fLB\u001d\u000fBt@\u0017N\u0011\n\u0013Yw:.\t6}A?-%N\u0018b8\u0014\u0012*Tb\u000e\u0014:+JQ\u000e79\n\u0019W(\n2>u@\u0002P*\fNT,\u0004\u001f\b[y\u0002\u000e\u0002I_}\u001eV@\t\u001fG:Q$\fhC\u0019Q40^Q\u001e\u000e\u0016\u001ao\u007f\u000b6A1t\u0006]\u0006\u0000\u0019KJ/9{N\\P\b\u000eJKL\u0007\\k@MB\u0007\u0007\u0015FJ\u001b\nb",
         ",6\u0019o\u0011\u007fp4\u00042(jr/W;Aup\t\u001e&Ouo!\u001d\"(4*/G;V2-vJ^",
         "C%PjPI\u0003)\tj3N\u0012+\u000e7_|DiRm\u000e+D)\u00161Z\u0010\u0013&_i3",
         "w\f\u000b\u0007c:7\u0001\n^\u00186bR\u0013#x\t.\u001c\tVg)\u0004;V6W>$\u0007 \u0019D\u0003~\u00064\u001eV\u000b\u001f\u0007P\b'\n1A\f[t+08\u0011\u0001|\u001c5>!\rE\u0002*\u001dV\u0002E\u001e\b\u001e-&e,,\u001f\u0002\u0019i\u0011\u0013\f\u0000 ^jr\u0011W7u\u0002\n?\u0017\u0018Y\u0011u$W\u001ba\u000f<\u0007\bgg\">\u0012U\u0004|27~R\u001e%27\u0014\t\u0017b/N",
         "[xx\u001bS\u001dUljDk\b\u0014j|\u0003/\u0002\r\u007f\u001a\u0013\u000fZRws\u001c\u000f\u0015\u0013\u0007",
         "\\\tG5=yV\\\u000f;^e\\\u0010\u001632W\bTIin\u0000\r\u0015K5'jV\u001c\f(^",
         "2\u0012o\u0004,w=\u0012 E\\\u007f8;.Q:b\u001a\u00117D\\\"'K1E6y.\f,<",
         "J]0#5\u0013DI\"|\r\u0014\u0001C.*D\r\u0017l6:v\u000b{K58rT\u0006O7|dk\u0011On'0\u0001KN?=\r",
         "\u001fF2]t8\u0001Z>\\\u001f%\u001c]bEs\u0017M\u00118\u0013!@\u001cD3C|9\u0016\u0011{M\u001f"
      };
      g = var4;
      String[] var5 = new String[51];
      var5[1] = "java/lang/Integer";
      var5[4] = "java/lang/Void";
      var5[5] = "java/lang/Float";
      var5[6] = "java/lang/Boolean";
      var5[25] = "java/lang/Long";
      h = var5;
   }
}
