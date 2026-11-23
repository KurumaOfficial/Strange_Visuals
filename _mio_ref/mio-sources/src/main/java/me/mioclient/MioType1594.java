package me.mioclient;

import java.util.ArrayDeque;
import java.util.Queue;
import me.mioclient.mixin.MioContract1816;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;

public class MioType1594 extends MioType1692 {
   private final Queue m$$lHoJ9f5d8h7qqrY4qkBuTpXv2qQXCSV5zvo9CxN9gtyt9k2E5gM4Ng3A1VeCpJDS6MipCLVucomSbDtmvlUuDDI5POAW21o13 = new ArrayDeque();
   private boolean m$$ajdJPxwjWbg9iTzvUCTuq3QaKt7sBiXp8HghcV8twjvWqQihUuf9L8YFm792uwVqmS537cwqvxLP75FiKOVoqliJXl4OgVtC9;
   private boolean m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh;
   private boolean m$$a5eDiGrS6zzPjuYHwSPRUklGEB4D93JcfTHws05sKLp8LYg8y9U3G93HHzIOCLIYzLVTJY3h4ZkjahuEFDHlZ6vP7Tgfu193o;
   private boolean m$$XU0Yanw5GSnlu381KnkD6LsTGcu6rPq0MAyC8yknbUwBvbTPl2iBDbrb0FkeDmRQdV2fkX61vrquj2hEGt1KevjE94fNB6GeZ;
   private static int protectionSeed = 1208672270;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType1594(NoSlowModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      if (!this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh) {
         int var5 = -1511393168;
         MioType1594 var4 = this;
         if (!var4.m$$bRN4widwWNHBwfCIlZwCY7nIm2nKKPpEku8Q4mHe2vNuFJ99MfBQpIZnG6hi1WNPKIDvnbgGLI0iyLKoiJOaWtuSWVAUjaS2J(var5)) {
            MioType1552.MioType1555 var6 = var1;
            if (var6.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ClickSlotC2SPacket var2
               && this.m$$a5eDiGrS6zzPjuYHwSPRUklGEB4D93JcfTHws05sKLp8LYg8y9U3G93HHzIOCLIYzLVTJY3h4ZkjahuEFDHlZ6vP7Tgfu193o) {
               int var7 = 1544213453;
               if (!MioType0684.m$$ZnTxgT3x2u3ZKnZFztYUzSSKykLWIIPF99xQEq9MdDgUo4UYH47QtQk1v2T3uiEaGhd1C1ZTmMZ6rNvMTQ6Lqq0fCtT4nSdnd(var7)) {
                  Runnable var10001 = () -> {
                     ClickSlotC2SPacket var1x = var2;
                     MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var1x);
                  };
                  int var10 = -376389488;
                  Runnable var9 = var10001;
                  MioType1594 var8 = this;
                  var8.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var9, var10);
               }
            }

            MioType1552.MioType1555 var11 = var1;
            Packet var33 = var11.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
            int var14 = 1450421649;
            Packet var13 = var33;
            MioType1594 var12 = this;
            if (var12.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var13, var14)
               && this.m$$a5eDiGrS6zzPjuYHwSPRUklGEB4D93JcfTHws05sKLp8LYg8y9U3G93HHzIOCLIYzLVTJY3h4ZkjahuEFDHlZ6vP7Tgfu193o) {
               Queue var15 = this.m$$lHoJ9f5d8h7qqrY4qkBuTpXv2qQXCSV5zvo9CxN9gtyt9k2E5gM4Ng3A1VeCpJDS6MipCLVucomSbDtmvlUuDDI5POAW21o13;
               if (!var15.isEmpty()) {
                  Runnable var34 = () -> {
                     MioType1552.MioType1555 var1x = var1;
                     Packet var2x = var1x.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
                     MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2x);
                  };
                  int var18 = -376389488;
                  Runnable var17 = var34;
                  MioType1594 var16 = this;
                  var16.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var17, var18);
                  MioType1552.MioType1555 var19 = var1;
                  var19.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               }
            }

            MioType1552.MioType1555 var20 = var1;
            if (var20.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CloseHandledScreenC2SPacket var29
               && this.m$$a5eDiGrS6zzPjuYHwSPRUklGEB4D93JcfTHws05sKLp8LYg8y9U3G93HHzIOCLIYzLVTJY3h4ZkjahuEFDHlZ6vP7Tgfu193o) {
               Runnable var35 = () -> {
                  CloseHandledScreenC2SPacket var1x = var29;
                  MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var1x);
               };
               int var23 = -376389488;
               Runnable var22 = var35;
               MioType1594 var21 = this;
               var21.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var22, var23);
               MioType1552.MioType1555 var24 = var1;
               var24.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            }

            MioType1552.MioType1555 var25 = var1;
            if (var25.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ClientCommandC2SPacket var30
               )
             {
               ClientCommandC2SPacket var26 = var30;
               if (var26.getMode() == Mode.START_FALL_FLYING) {
                  this.m$$a5eDiGrS6zzPjuYHwSPRUklGEB4D93JcfTHws05sKLp8LYg8y9U3G93HHzIOCLIYzLVTJY3h4ZkjahuEFDHlZ6vP7Tgfu193o = false;
                  int var28 = 95429718;
                  MioType1594 var27 = this;
                  var27.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN(var28);
               }
            }

            return;
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0550.MioType0552 var1) {
      int var7 = -1511393168;
      MioType1594 var6 = this;
      if (!var6.m$$bRN4widwWNHBwfCIlZwCY7nIm2nKKPpEku8Q4mHe2vNuFJ99MfBQpIZnG6hi1WNPKIDvnbgGLI0iyLKoiJOaWtuSWVAUjaS2J(var7)) {
         if (!this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh
            && this.m$$a5eDiGrS6zzPjuYHwSPRUklGEB4D93JcfTHws05sKLp8LYg8y9U3G93HHzIOCLIYzLVTJY3h4ZkjahuEFDHlZ6vP7Tgfu193o) {
            MioType0550.MioType0552 var8 = var1;
            int var2 = var8.m$$gQY1dZg9jiZYZspmxd5EN1QHDOdH6RL3sxsNHak7S3uu5zNsTt8rvQoukTd4QN4yI3pHDQS8kmPJKcDrqdwxRWoHhAWe1ZWjf();
            MioType0550.MioType0552 var9 = var1;
            int var3 = var9.m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g();
            MioType0550.MioType0552 var10 = var1;
            int var4 = var10.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE();
            MioType0550.MioType0552 var11 = var1;
            SlotActionType var5 = var11.m$$j3i0SSQB7pEsvDGkCxVf9Fgj8yJG4wZxVBsvmyqC4JHtaHYebSPwfoHbiCJMZsyQw21HO16zCQAdwxk7FNvabdC43GbYtQcYz();
            Runnable var10001 = () -> {
               ClientPlayerEntity var9x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               SlotActionType var8x = var5;
               int var7x = var4;
               int var6x = var3;
               int var5x = var2;
               ClientPlayerInteractionManager var4x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
               var4x.clickSlot(var5x, var6x, var7x, var8x, (PlayerEntity)var9x);
            };
            int var14 = -376389488;
            Runnable var13 = var10001;
            MioType1594 var12 = this;
            var12.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var13, var14);
            MioType0550.MioType0552 var15 = var1;
            var15.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0550.MioType0551 var1) {
      int var3 = -1511393168;
      MioType1594 var2 = this;
      if (!var2.m$$bRN4widwWNHBwfCIlZwCY7nIm2nKKPpEku8Q4mHe2vNuFJ99MfBQpIZnG6hi1WNPKIDvnbgGLI0iyLKoiJOaWtuSWVAUjaS2J(var3)) {
         if (this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh) {
            MioType0550.MioType0551 var4 = var1;
            var4.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      if (this.m$$ajdJPxwjWbg9iTzvUCTuq3QaKt7sBiXp8HghcV8twjvWqQihUuf9L8YFm792uwVqmS537cwqvxLP75FiKOVoqliJXl4OgVtC9) {
         int var3 = 95429718;
         MioType1594 var2 = this;
         var2.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN(var3);
         this.m$$ajdJPxwjWbg9iTzvUCTuq3QaKt7sBiXp8HghcV8twjvWqQihUuf9L8YFm792uwVqmS537cwqvxLP75FiKOVoqliJXl4OgVtC9 = false;
      }

      label32: {
         int var5 = -1761077880;
         MioType1594 var4 = this;
         this.m$$a5eDiGrS6zzPjuYHwSPRUklGEB4D93JcfTHws05sKLp8LYg8y9U3G93HHzIOCLIYzLVTJY3h4ZkjahuEFDHlZ6vP7Tgfu193o = var4.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(
            var5
         );
         if (this.m$$a5eDiGrS6zzPjuYHwSPRUklGEB4D93JcfTHws05sKLp8LYg8y9U3G93HHzIOCLIYzLVTJY3h4ZkjahuEFDHlZ6vP7Tgfu193o
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof HandledScreen) {
            int var6 = 992211377;
            ItemStack var7 = MioType1253.m$$FLpZpz8JLn18QzyHAQRxTCmrNbnlhjroHusRtLNxUkWdgmV9DRKFSZZ3lGzIvt75iXmOtEfaRvAwHO0C78VHVFjrTUhBVSSdP(var6);
            if (!var7.isEmpty()) {
               break label32;
            }
         }

         Queue var8 = this.m$$lHoJ9f5d8h7qqrY4qkBuTpXv2qQXCSV5zvo9CxN9gtyt9k2E5gM4Ng3A1VeCpJDS6MipCLVucomSbDtmvlUuDDI5POAW21o13;
         this.m$$ajdJPxwjWbg9iTzvUCTuq3QaKt7sBiXp8HghcV8twjvWqQihUuf9L8YFm792uwVqmS537cwqvxLP75FiKOVoqliJXl4OgVtC9 = !var8.isEmpty();
      }

      if (this.m$$ajdJPxwjWbg9iTzvUCTuq3QaKt7sBiXp8HghcV8twjvWqQihUuf9L8YFm792uwVqmS537cwqvxLP75FiKOVoqliJXl4OgVtC9) {
         int var10 = -1417901391;
         MioType1739 var9 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
         var9.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(var10);
         boolean var12 = false;
         ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((LivingEntity)var11).setSprinting(var12);
      }
   }

   @Override
   public void m$$Ze2jXtarGPaC9UyhTOoOBOU88JcXueHHlTwL3sl7zAVGGbM8p3yfR6LokgomOlYAFn1W5tBb7mRncHtzfxfdpnZKRxhivtUb1() {
      if (this.m$$ajdJPxwjWbg9iTzvUCTuq3QaKt7sBiXp8HghcV8twjvWqQihUuf9L8YFm792uwVqmS537cwqvxLP75FiKOVoqliJXl4OgVtC9
         || this.m$$XU0Yanw5GSnlu381KnkD6LsTGcu6rPq0MAyC8yknbUwBvbTPl2iBDbrb0FkeDmRQdV2fkX61vrquj2hEGt1KevjE94fNB6GeZ) {
         boolean var2 = false;
         ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((LivingEntity)var1).setSprinting(var2);
      }
   }

   @Override
   public void m$$KGMHEenmNegMJf3yLbjCNPAMWOPs0Mgp8R9q9vPpCgTZjgl38JC6skupocT3nLxpAy4fSCfKFInByYn3kk99nMOqlxYysEMNa() {
      int var2 = -1761077880;
      MioType1594 var1 = this;
      this.m$$a5eDiGrS6zzPjuYHwSPRUklGEB4D93JcfTHws05sKLp8LYg8y9U3G93HHzIOCLIYzLVTJY3h4ZkjahuEFDHlZ6vP7Tgfu193o = var1.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(
         var2
      );
      this.m$$XU0Yanw5GSnlu381KnkD6LsTGcu6rPq0MAyC8yknbUwBvbTPl2iBDbrb0FkeDmRQdV2fkX61vrquj2hEGt1KevjE94fNB6GeZ = false;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1025 var1) {
      int var4 = -1511393168;
      MioType1594 var3 = this;
      if (var3.m$$bRN4widwWNHBwfCIlZwCY7nIm2nKKPpEku8Q4mHe2vNuFJ99MfBQpIZnG6hi1WNPKIDvnbgGLI0iyLKoiJOaWtuSWVAUjaS2J(var4)
         && !this.m$$XU0Yanw5GSnlu381KnkD6LsTGcu6rPq0MAyC8yknbUwBvbTPl2iBDbrb0FkeDmRQdV2fkX61vrquj2hEGt1KevjE94fNB6GeZ) {
         PlayerInput var2 = new PlayerInput(false, false, false, false, false, false, false);
         PlayerInputC2SPacket var5 = new PlayerInputC2SPacket(var2);
         MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var5);
         Mode var6 = Mode.STOP_SPRINTING;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
         ((MioContract1816)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)
            .mio$setLastPlayerInput(var2);
         ((MioContract1816)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)
            .mio$setLastSprinting(false);
         int var8 = -644168098;
         MioType1739 var7 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
         var7.m$$58so3kbFYLqzdYIjBgwIUyEDau6GLpQOqmCEjyCYISByKkRPcKJPCPJalIk4PxcKmK6ahpwBZOp4I6y32FTLiB3j8eEfJfUvX(var8);
         this.m$$XU0Yanw5GSnlu381KnkD6LsTGcu6rPq0MAyC8yknbUwBvbTPl2iBDbrb0FkeDmRQdV2fkX61vrquj2hEGt1KevjE94fNB6GeZ = true;
      }
   }

   private void m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN(int var1) {
      Queue var5 = this.m$$lHoJ9f5d8h7qqrY4qkBuTpXv2qQXCSV5zvo9CxN9gtyt9k2E5gM4Ng3A1VeCpJDS6MipCLVucomSbDtmvlUuDDI5POAW21o13;
      if (!var5.isEmpty()) {
         long var2 = 0L;

         while (true) {
            Queue var6 = this.m$$lHoJ9f5d8h7qqrY4qkBuTpXv2qQXCSV5zvo9CxN9gtyt9k2E5gM4Ng3A1VeCpJDS6MipCLVucomSbDtmvlUuDDI5POAW21o13;
            if (var6.isEmpty() || ++var2 > 50L) {
               Queue var10 = this.m$$lHoJ9f5d8h7qqrY4qkBuTpXv2qQXCSV5zvo9CxN9gtyt9k2E5gM4Ng3A1VeCpJDS6MipCLVucomSbDtmvlUuDDI5POAW21o13;
               var10.clear();
               return;
            }

            Queue var7 = this.m$$lHoJ9f5d8h7qqrY4qkBuTpXv2qQXCSV5zvo9CxN9gtyt9k2E5gM4Ng3A1VeCpJDS6MipCLVucomSbDtmvlUuDDI5POAW21o13;
            Runnable var4 = (Runnable)var7.poll();
            if (var4 != null) {
               Runnable var9 = var4;
               MioType1594 var8 = this;
               var8.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var9);
            }
         }
      }
   }

   private boolean m$$bRN4widwWNHBwfCIlZwCY7nIm2nKKPpEku8Q4mHe2vNuFJ99MfBQpIZnG6hi1WNPKIDvnbgGLI0iyLKoiJOaWtuSWVAUjaS2J(int var1) {
      int var2 = (831007766 ^ var1 >>> 4) - -539721788 ^ protectionSeed & var1;
      if (MioType0684.m$$ZnTxgT3x2u3ZKnZFztYUzSSKykLWIIPF99xQEq9MdDgUo4UYH47QtQk1v2T3uiEaGhd1C1ZTmMZ6rNvMTQ6Lqq0fCtT4nSdnd(var2)) {
         int var3 = (int)(1284113615L ^ var1 >>> 8);
         MioContract0627 var4 = MioType0684.m$$0Y2KlTjiZweEQlNQw7lwjSQv7AcANYj1LCWaSKXPbTEfYDzHkyjFlLvkmjSptWmXGHez7L0kHOr002NBNyYrmmBThiZKAs6tv(var3);
         if (var4.olderEq_1_21_5()) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$VHQUiuXmwNZekTHffRWqh3nkDMtcj53JYbR4pnIXpOwEtc9Lbg0Lohc5grkkDvCMIs9lIMv0psEPo64FvwPfdf3DUEXHIyKTh(int var1) {
      return this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh;
   }

   private boolean m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(Packet var1, int var2) {
      if (!(var1 instanceof PlayerInteractItemC2SPacket) && !(var1 instanceof HandSwingC2SPacket)) {
         if (var1 instanceof Full) {
            int var3 = (-312769690 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
            if (MioType0626.m$$MmsdzkeANpTLf3d4MAJeGbKs1wUp1oulizaBBbFT7OXpvyKrEW3Nebjw8OYqaGuJd37pv5MdqMBlbca6HIRsgELsnpAze3yUq(var3)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public synchronized void m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(Runnable var1, int var2) {
      if (!this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh) {
         MioType0042 var3 = this.m$$3w4PpqlDM6SZnBMMIapgozZfw1QeAvAkTQlD2fRIpfKiZRf9ZREpMzkcVAbdEfnWJ2M8OGPq9hnfy6yHAG0PobQFsfXB22s7g.m$$WHeXZVoX8MkiISlICYvhhVwUliQWkFTSeC7VZ0fdnX9hvImXzQqCBkiwSLpon0Vd9fYR2zLS17laM4zDPjgJYKv5RaAGouhFC;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            int var6 = (
                  (((-47077772 ^ protectionSeed + var2) >>> 7 | (-47077772 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                     | (((-47077772 ^ protectionSeed + var2) >>> 7 | (-47077772 ^ protectionSeed + var2) << 25) ^ var2) << 29
               )
               ^ protectionSeed;
            MioType1594 var5 = this;
            if (var5.m$$4BkkbPPYkeZr0XrbUy5DFHDduD754L7YtqZuBriSzSeauiMwow58lQbj0T72ltAPacQXjUaDndM0SOydbKF1mcoSxwg469cWS(var6)) {
               Runnable var10 = var1;
               Queue var9 = this.m$$lHoJ9f5d8h7qqrY4qkBuTpXv2qQXCSV5zvo9CxN9gtyt9k2E5gM4Ng3A1VeCpJDS6MipCLVucomSbDtmvlUuDDI5POAW21o13;
               var9.add(var10);
               return;
            }
         }

         Runnable var8 = var1;
         MioType1594 var7 = this;
         var7.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var8);
      }
   }

   private boolean m$$4BkkbPPYkeZr0XrbUy5DFHDduD754L7YtqZuBriSzSeauiMwow58lQbj0T72ltAPacQXjUaDndM0SOydbKF1mcoSxwg469cWS(int var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof HandledScreen var2) {
         MioType0042 var4 = this.m$$3w4PpqlDM6SZnBMMIapgozZfw1QeAvAkTQlD2fRIpfKiZRf9ZREpMzkcVAbdEfnWJ2M8OGPq9hnfy6yHAG0PobQFsfXB22s7g.m$$wHfEbPZOrL4ScSc0C6GupeSyOYvFqT192um2mQwOREsBp74NTqYHTtTRuhAb8PDmXMqFXpwwdUWUi4ZECZaIcrGp3mK8UIMqJ;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            HandledScreen var6 = var2;
            return var6.getScreenHandler()
               == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler;
         }
      }

      return true;
   }

   private boolean m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(int var1) {
      PlayerInput var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
      PlayerInput var3 = var2;
      if (!var3.forward()) {
         PlayerInput var4 = var2;
         if (!var4.backward()) {
            PlayerInput var5 = var2;
            if (!var5.left()) {
               PlayerInput var6 = var2;
               if (!var6.right()) {
                  PlayerInput var7 = var2;
                  if (!var7.jump()) {
                     PlayerInput var8 = var2;
                     if (!var8.sneak()) {
                        PlayerInput var9 = var2;
                        if (!var9.sprint()) {
                           return false;
                        }
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   private synchronized void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Runnable var1) {
      this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = true;
      Runnable var2 = var1;
      var2.run();
      this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         7565214134548039189L,
         8075336112490812676L,
         -8493721373598647168L,
         -4160952220746574005L,
         -2647208237842346756L,
         -6492733626127610282L,
         6175489794979196299L,
         7286888730891986881L,
         3152785360904665437L,
         -4973015068421768559L,
         8569820415426098216L,
         7457939210888077182L,
         -2364350192740357922L,
         -4387669596364507489L,
         -1702068145635675967L,
         -5952711517281673044L,
         4558037951460137700L,
         -7489733728336693308L,
         -3828258657570619407L,
         604067697570463522L,
         -4573946003656229680L,
         3870780393097849632L,
         1324981537402845272L,
         -1153354495840659718L,
         -3587379592219065488L,
         -3267792582756654764L,
         -8635105863271358524L,
         7846051117494969401L,
         -6560289606590095899L,
         -3960790887400808282L,
         -9137355047291923712L,
         1919866184979673635L,
         4964010665677380248L,
         -2455984027488185443L,
         4403652270500591835L,
         -7191133588393000677L,
         -3566575165674751299L,
         -5027853798096045390L,
         3042691211390967129L,
         875274012678925205L,
         -3094600761422651401L,
         -3446380834239507654L,
         -3156927655289319108L,
         -3815609272364238119L,
         -3496747914548066099L,
         -1653179563814426586L,
         -3077980572651652616L,
         -6640110348736214298L,
         -6952900181944218531L,
         2076882365444457775L
      };
      c = var0;
      Integer[] var1 = new Integer[50];
      d = var1;
      long[] var2 = new long[]{
         778830678624296964L,
         5683948562695782396L,
         -1632787863387562146L,
         4951376102001416791L,
         1429207984633619246L,
         6859788157780212379L,
         2370071733295692188L,
         3087391069729692812L,
         806936914392128384L,
         1048923318230101657L,
         -3442118321594208173L
      };
      e = var2;
      Long[] var3 = new Long[11];
      f = var3;
      Object[] var4 = new Object[]{
         "p\"\u0017g|a~+Po{z3*\u001d.X;g\u0001q]%\\J\bNlQBsr\u0000cZIRs{Sm[^pWnZ=erImqi$*}BXJu${{E<U)J{ohx\u0012\rb\"D_0nl}T.&v8AM($XIPcP2}I[7w)qfcGL\u000foaP",
         int.class,
         boolean.class,
         "V\u0015\u0011m\r<]\u001a\u0000\"q%R\u001a\u0006nO5",
         void.class,
         "\u001ehV.8*\u0010a\u0011&?1]`\\g\u0014\u0006\u0004H\u001d/\u001as<`=p=\u0002\u001ci)%\u001f}EJ\u001c((\u0014\u0001:\u000f7d+\u0011~\u0010\u0015\u0018\u0000=k\u001e\u0004\u0013\n1:\r)\u0013\n+I\u001f)0\u0016\u0000l,\u0004\u0010\u00126z\u0011{\u001c\f\"o\u0013\u0002\u001brAj\u0010\u0015g\u001c\u0007]2/6#GXO\u000e\u001d '4=\u000e\u0010",
         long.class,
         "5PoVW\u0018>_~\u0019;\u001b0]|V\u0017",
         "&\u0012\u0016\u0002o\u001f(\u001bQ\nh\u0004e\u001a\u001cKs4\t\u0013a_?#\u0007#{\u0018~\u001er\u0010}\u001e_H&\u001b]81$ A\bY5\u0002=E{^S\u0002\n\u0014~\u000bg\u001f/0\u000e6>\u001d,3v I\u0001s@b;1?\"\u001b\u000bZ\\\u0015<\u0004lWO<\f0A*1\u0005\tEh\u000bWF-\u0019O>d \u0011\u0011l\"m",
         "hls\u000fHbvdi@7bgx`",
         ">n8Fp\u00075a)\t\u0011\t>j-S",
         "\u007f?z9c<q6=1d'<7pp:\u0004\\\u0000 \u000e92W0m#9j h<?F)x*\u0000\u001a\\<!\u001f\u001c\u0013B#`='\u001ay:k\u0017\u00187c\u001eH*?!P=*2d'>;V6f\u0005k\u0006f\u000e\u0012`K8]90$LaH\t\f\u0011R\u0003[\u0002m\u0012C\u0018]bb3{+\u007f53\u001dn",
         "&&\u001a\u0016\u0001r&&\rJ\r}<m\rT\rh;\u001cY\fZ",
         "^,]Bu/P%\u001aJr4\u001d$W\u000bF\u0018{\u001a&\\nu\u007f\u0005\u0001\u0019F,b\u001b\u001d\u0018I\u0004i\b\u0005\u001cj(i02\\,\u0007y}7V[#U>4Vx\u0010F\u0005KuM\u001ai\u0007Ki/\u0016\u000b\u0000#\u001c/\u0002I?JD_\u0018t\u001d\"L.\u001aA\u0007+F\u007f0J\u00134Kx7~9\u0012^v0}\u000f\u001fBE",
         "O\u000fN<[\u0014O\u000fY`W\u001bUDY~W\u000eR5\b'\u000fK",
         "\u0006XZ\nP\r\bQ\u001d\u0002W\u0016EPPCJ\r<\\\u0003\u0002ZZZU\u00020oU\u0005m \u0013L#)\r\u0010\u001eN.SO\u0007\u0011U\u0007\u0002uE\u0017PQ'\u007f#\u0005p\fZ\u0004\u0012T\b(\u0002N$&n\u000e8D.\u0014I0\u0005_9\u0000T\u00032\fG_aU]s2VaS2L!+C\u0010\u0003p\u0001\u0013L6__F\u0001\u0001",
         "LO\u00078\u007fPLO\u0010ds_V\u0004\u0010zsJQuE%$",
         "Ag}\u0010\u000e\u000bAgjL\u0002\u0004[,jR\u0002\u0011\\]8\tRQ",
         "!pg/\u0019r!pps\u0015};;pm\u0015h<J\"7A,",
         "'\u0013\tS\u0014\u0012)\u001aN[\u0013\td\u001b\u0003\u001a7.%7K\u000e(.\u0019Os\u0007\n\u0018,5wQ*I#B`Y.5|:USN.\b;Rn3-\u0012\u001emp\t%\u0001%~\b\u000fK\u0019\u0006QR\u000b\u001e}\u0007NH?\u0015}OqXN\u001f\u0005\u001f\u0016\r:+-7r\u000fI\u000e$?OLD9\u001f7LU\u0012\t$Cq_6",
         "Q/I\u001cn\f_&\u000e\u0014i\u0017\u0012'CU6.j8T\u0014M9[\u0012\u0013<Q\t]r33WU_\"%(u\u001b\u007f}&HB\u0019y.1\u0002j\u000fI\u001f24a\u0005\u000e~\"Ai\u0012P{\u0004\u0002kTM~3=2!N\u0007P\u0019u4u{\u0003\b@\u0017p\u000f7\u0003~$k\u0006\u0015#j\u0007\n.\n4h\u000bxr\u001fFn",
         "PHu\u00143m^A2\u001c4v\u0013@\u007f]#FY\u00155\u001f<5e\u001bn.4Jyf\u0016?4KE[\u000fIoW\u0005{8H3nhlk\u001b\u001caML\u0011=>{|a\u00128\u0019v\tg.\u001e(`_\u0018(5\u001bX\u000fW:\u0011\u0015ji[\u001c+\u000bz\\E\t\u0011ljWNb;\f7_a\b2*l\\\u0015\r\u0017\u001e",
         "T5O$Q^T5Xx]QN~Xf]DI\u000f\t2\b\u000f\u001e3WkODeb\u0003>\u0005",
         "b5Z\r&\u001el<\u001d\u0005!\u0005!=PD\u0001\u001d{\u0019M\b7\b9\u0003\u0004$x?L(=*\u001b2Ve\u0000!#\"N\u0002\u0013\n\u001e+B\u0007\u00001&$|\u001e\u0019:\u0016EC\u00055%y\ta<G\u000b.\u0017@\u0011\u000317)a6 \n&Cc$ \u0018\fCzh!X\u000eC[\"C*\u007f)j\u0004\u0005\u0004w\u0015yg'#\u0015",
         "*\u001dt,v\u0015$\u00143$q\u000ei\u0015~eRB2\u0017o,S2\"\r\u001f4)I#\u001d=*S\u001b\n\u001e\u001c3v8\u000653\"jM\u0011\u001f\u0019#j\u001c.\u000ei5F0-3\u00194Y,\b\u001cl\u000bZKs\u0000b\"PC\u001d\u001cb'*Jv\u0001\u0010+J1+5j3H?2\u0014\u0016xfJ,\u001b,\u0006M/\u0005\u001e\u0000;U",
         "\u0011.\u0014M\t}\u0011.\u0003\u0011\u0005r\u000be\u0003\u000f\u0005g\f\u0014QSU,J",
         "\u001cr\u000f\"\u00136\u0012{H*\u0014-_z\u0005k\u0013\u0013B|D\u00060\t7Zr8+\u0000Byi!\u001e<$yG$\b\u001bA{X\u0001K!\u001aFb5<kBte \bn&A@5\u0018<\u0015ot+*k\u0017'k\f4\u001f\u000b!c&\u000f\u000f\u0014Eg\u0005\u0000k4Zp\u001aKi<rr<I\u0018 aS'.n\u0019'S:\"",
         "f:`%aQf:wym^|qwgmK{\u0000%<5\u0001",
         "9\u0015\u001fj^\u001c9\u0015\b6R\u0013#^\b(R\u0006$/_r\u0006",
         "^\u001aZ\u00195a^\u001aME9nDQM[9{C \u001f\u0000h;",
         "R6I|`RR6^ l]H}^>lHO\f\u000fj9\u0003",
         "C!|bx!R!?\u007f\u0000<\u0002}8={>\u00152oCQ\u001dW#i\\A;d>zL](c\u001dlp>\u0016j)\\Jy<e\u001cg|K\bo\nO|C:t\tnNB\u0001e\tGdd\u0018Mm]}k\u001aK\u0012;d`!Q\u001bWJxeoot6:\u0017r\u0015dG;;\u001e<HcB7s/U\ry#G8~mrd\\Q?}d6M.{ay'.",
         "\u0011w!X):\u0004`'HV9R5ufl\u001f\u001aE/V\u0004#\u0013T\u0014S\u0010\u0005\u0001&)H4\u0007'gr~=\u00158H/\u000e\u0012\u0017!p\u0016t\u0006\u0004\u0014E\u0000Y\u0007\u0010\fY.F4\u0012\u001a]3T3>%a1h3\f1Y Ei\u0018Fz\rp,dF#\u000b}\u0010-/c(R\u001c\u0000\u001ex\u001ft\u001f'@e37/&\u0017p6W$a\f\u0019-^m>GxtX?3~",
         "\nh\u001cHF+\u00013\u0015\u0013?'\rn\\x\u0004uT6$\u0016@ R5F\u0011\u0001'\u0006\u000b",
         "5p\u0017\u001fPB$uCR\"Nx;2kZy,eLmfMm'%]Sk\u001dN&_~`1m:EDO4u\u0006HbV/M\u0000kd[\tt#CMN\n&0uae\u000fE.\u0014Fd&V\u0002S\u001d\u00165G\u0019h^f:~&QkT\u0014PDd\u001d\u001b\nW\"a@Q\bJ\u001ce|p\u000f{$/[Q=~\u0007OP\u0016&\u0017\u001dUOTd/MBLJT",
         "\\?\u0000GDX\u0006f\u0015G(\fN(\u000f%nU\u001de\t\u0000w/\"N\u001a\u0011c(\u0006V\u001a4yV\u0004E\u0000EN*!\\\u001d2K\u0014R]Y\u001ah\u0004Xz#\u0002f+S5 \u0011b0\u001aE7\u0019gW\u0002e\\ n1!E)\u0001N\u0003\rK!>\u0010\b\u0013@&\u0018I+%m:\u0003U2=Z,\"J\u00009>'\u007fQ\u0013\u000bm\u001e\u001fZT\u0010\u0004\\\u0000DQ\\f[AC\u0005b",
         "F:F`,)MaO;U%A<\u0006Pnw\u0018`~>*\"\u001eg\u001c9k%JY",
         ">#-i/\u001bf&u=U\u000fy!\u0014<%\u0011k$kx9\fzG",
         "p\u0005GOg\"*\\RO\u000bvb\u0012\u001e=hp$fz&h~\u001cD\u001a'qy\u0013O\u001f;ES\u0002R_;4.rz\u001d&wj\u001cCh\rjH<eO\u001evr\u000bAE\b6#*gH\u00153Oq\u0004F\u000bBK'U{'iN'rD\u001bN+\u0015yS\u001baP\u0000\u0007G\u001clH>AMK5\"%aywri'WY\u0017y.<>\u001b\bg+p\\\u001cI`\u007fN",
         "^N+k`0\u0005Rqh[+YKr67\u0019\u000e\u0006*o[7N^{*;<\tE\u0012(!']Lr#f<4Nh825TE/#[$H]hjc)IGuQ0<J[n(c3O^\u0012k+*[Tm/77J7",
         "\u0006\u0002f\n?B\u0013\u0015`\u001a@AE@X\u0003\u001cT\u000601\u0015zYR>I\u0003\u0012j\u001b\u0010[82\u007f2/{\u0006\u0004{(-R+q\u0015\u00195G\u001cqa\u0005 e8'\u00184=JY\u007f}\u00155i\\>\u001e5Ww\u0004\rM&\ff\\\u000b\u001d;0o \u0012\u001a\u0013*t \u001c}W(s\u001cxJ\"\u0010VY&\u007f\u0005\nfe9^\u0000\u0005q\u00052\u0019\u001bl3\u001a,\u001cW\u000e4[+Hi",
         "eZ1XMya\u001ctY\"E\u001a^\u0019eC|1Eun\u001f. f\u0017p\u001dN\u0007A,OG/cf/FS/\u0007frTkL/x\u0018\t]N\u0017k!__s\u001c\u0018\"\blz\u0010A\u0007Nnm\u0007I\u0015hzl\u0001vy~fr\u001e\u0019*NPybe/irQ0\u001f\u0019ob|\u0014a8\rbg>j\b4\u001ep=YxEDle\u001aHMX~7](F\u001fe^",
         "O,F\u001d(QDwOFQ]H*\u0006-j\u000f\u0012~~C.Z\u0017q\u001cDo]CO",
         "Bm>Th|I67\u000f\u0011pEk~d*\"\u001c4\u0006\nnw\u001a0d\r/pN\u000e",
         "/\u0002j\"fl%\u00026>[l&\u0017m?7^rQ6ff\t%\u000em('d*\u000ei7[",
         "zqG\u0005lina\u001cE]a?04\u0004\u0003?z|\u0015Ad9|{\u001d\u001e\u0012Ei\u007f8\f\u000f`O^\u001b0\u0003gKv\u001b\"l|am\u0018,\u0007=+b;\u0003m>zX\u0013>\u0004o+!C\u0013\u001a@J_\u00108!]zF3\u0002l\\X$\u0018;'Cp\u007f\u0005\u0016;IKv2F%Jay#\u0018<=aM5|4?b!I\u0018;fray",
         "n0p!|q+ ~=\u0018u4!p'\u0018$ (v>g`<5g]",
         "lR\u0011A\f\u0004g\t\u0018\u001au\bkTQqNZ2\r)\u001f\n\u000f4\u000fK\u0018K\b`1",
         "l;\rt\u0004,f,\u001eh9)qp<Uh'\u000fa\u0006I_-=?\tuX1\u0013\r9pu6\u00012\\xDv\u0011\u00179iu*%5\u0018jp\u00072\u0019\u0019.X0 \u000eXh\u000036\u000eQJ\\\t\u0016\r\"-b0b!\u0001JS!\u001a\u0007\u0011Li\u0015\u00079&~Z\u001e&\u0019\u0007LE\u00173\"\u001b*\u0006\n\u0017=%\u0015W)=,\u001cxX)93`/I(2?\u001fkU5#\\",
         "O\u001a\fulG\u001f\r\u000fk\\\u001aC\u001c\u0001m0(\u0011Q_2\\FQ\fY4>A\u0010\u000b\r\n",
         "G8 =,3V8c T.\u0006d?m9\ts:\u0005c\b)K6hm\u001b{j\u0005 *k\u001bA\u0002\u0017=\u000b j\f91\n\u0011A0d\u001e*)\u0010\f\t52q\u0016#\u0015,\t\f\u00131\t3e:L&3<\t\u001b@r\u0003\u001f.qt\u00078inrr(6bd\u0010{8h\u001c;\u000eir \bi\u0007v$\u0018R-1C!\"2&vXHc\"0$I7'>-5*",
         "g\u007fBf`c=&Wf\f7uhhdUo><_.P\r\u0016?]?^24\"\u0019as\u001465\u007fghkc$d`sk\t\u0001XdA#\u0014\u007f_\u0014}k\u0005!\u001b9j(\u001c{f\u001aO9\u0000yhdl0\u000b~\u001a>L\u0016\u001d$C\u001fQ\rb6y\u0006L5i%\u0018b0\u0003h#\u0018dK\u00145!l^66`+]0n38\u007f''v;0?G,1 Y~W:c1&:K'rR",
         "ha\r\u0006ve2tW@\u000bi:m2\u0016o{:\u0011R\u000em`'z\b@6`W",
         "mVH`wZ4P\u001amN\\iS\u001ex\u0003BZ\u0006$8wl0?J}\"\u00033]M<%W\r",
         "jYI\u0013[C0\u0000\\\u00137\u0017xNW`FK\u0006\u0019u\u0011\u0006B12oRS \u000f\u001e\u0017A\t\u0010\u001b\u0002\u001d@k\u00169\u0004\u0015Vk\b\u001a'HF\u0007=\n9FPN8\u000f3]oE3%,I\u001bg\u0003\u0006\u001aBhU)4\tGHP2\n\u001aIQv<\u0011\u001bNDYJl<\\Qm+$\u0000\u001c\u0010^#\u0019\u0006j+N\b=\u000bWKEO&b\u0015T[Jj\u0000\u0012\u0015\\\u001eT",
         "\u0001k'T}%[22T\u0011q\u0013|>\u0007ke\u0003\u001e\"\u0006O$_`0\u0000_IY>\u001f&!l\u007f\u000e,/*nU7} ]+m\u001b\r(`ob\u000b<\u0015li\\\u001dr\rsD@+\u0006\u0013W$F93U,sT\u000b .,U\u000f;#\u0011!*f>\u0010]\u007fv]\t \u0000+^o-\u001bPc^U!\u007flx/Nmr\bwv^-B\u0015k}V+\"\u001e,f?i=\u0000)*]n|\u0007}\u0014",
         "\u0019G>\u0016@oC\u001e+\u0016,;\u000bP5k`&\u0019B?^]\u0007{\u0010\u001cpJ.i,!MU\u001a\u001c\r\u000bLm\u0007~\u0015\u0018IHab\u001f\u0017G\u0010\u0013\u0018 f\u0017C\u0002\u007f!aep\u0017a\u0019\u0016WMcD ``g/\u00198\u0014Cm\u0018E\fd\u0016N\u0013b\u0007!Er\u0002n2g\u0017k,\u001fD&\u0011e\u0018k\u001b\u0007.\u0016:\u001e\u0013!@N?FG[\u0014\\:H\u001f$P@'Y|",
         "44j\u007f\u000094.g}k:t},YU\u0010?l]T:\u0003&\u0001pc\u0002\u0007f\u001fo_\u001a#?\u001cd\"\fea1/@-g\u0004<Vt9\u001f8`({S>\u001c\u001e'A0'a--f%\u0006\u0002\flvW\u0003<>nZ\u00010=`|\u007fQg\u0018)S$Sg\"!FQ1<35Ky\u000fc)my\u0018\u0012%18mx\u0019b*Q",
         "7\u00150\u007fP]7\u000f=};^w\\.#Z\u0003\u0000+\u0015R\u0004C\u0016\u000b2TtX\u0010\u0000\u0012v\nu4\u0012|iytg\u000f\u001eheq \u000e)iBpg2\fdR{\n\u001d&CcD5\u0017\frZp\u00195\u001ecJb$JuX|\u0002e\u0002\u0007ArW$\u0000/'u}%\u0019&tp\u0007`?&IGb0!>\u0018QG1\nw \\F+\u0017L",
         "i\u0017`3+\\,\u0007n/OK0\u000fmOqB1\ry$+\fj\r\t",
         "Km\u0010a\u001f)\u00114\u0005as}Yz7\t6W/\u001a)\u001c\u001aY\u0019\tI&\rD\b\u0004'\"OA\u0018\tE\u0000/w7)6$\u0019`\no%'\u0018c\n\u0007O\u0012\u0013\";\u0018\u000b\u0010\u001dh:\u001f\u000e7:gKh?\u0013\"Y\t,Ni\u000fZ$7\u001c\u00180E(\u001a?\u001e?I<0(;1t\n\u000bK\u0012?\"O.3Y\nb\u001c?\u000e9\u0001%\u0007VO)\u0017w\u0016)\u000b5\nfu",
         "YG\u0013\u00123\u001b\u0000N\u0000LOM\u0002P\u0005\u001b&A;^\u0005\u000b\"'\\H\rNqE[\t\n\u001aO",
         ")*5~\u0000\f)08|k\u000fic\f$\u0019$\u0005\u0010qC4-:!\u0005]\rWt.\u000eV,V\u000f\u001e9D U##\u000e\"\u001bW= %vZ\u000f\t\u000f\fU\u000b\u0001\u000f6\u0011#+\f>6;w\u00067y/v[!\u0015\u001a!)KP\u0003\u0002u\u0015RV\u0001,\u0004\u0004|.\u0017\t\u0004\u000f(\t\f\u0005+7X2*\u001b,\u0004\u0019\u0012\u0010,&2y\u0019W7O",
         "3\u0002E\u0002//3\u0018H\u0000D,sKV<\u0015p35VT&(\r6k\u001e<,/\u000b\u0004(\u0002p\u0006'u\"(\ta=}^?9$!y\f'v\u0004\\D\u0018y;\u0019\u001ce\u0019t3!>^\u0018'\u00153[`#x8\u001e\\A%\b\u0010\u0004WZ\u0000\u001c\u000b\u001c\fu\u001f=% \u0017c:#\t?.f\b}\u001b\u0000\u0005We=36\u000eB\u00056t-g",
         "\u0002\u001fE8-\t\b\bV$\u0010\f\u001fTR(w\u0015\u007f m+R1I%n\u0007*Tj\"W0N\u0018j\u0014W\u0018O\u0006Y\u0014t\u001bnU_2I\u0010Z9H\u0018\u0013\bh\u0002\\6G=l\u0017q\u0018M -\u0013u\u0004\u0015bmSO \u0012\u0006h$K\u0003\u0012\u0016T\u0012Y\u0004M4~#w\u0011ucU8\u000eGE\"}\u0007B5zYyRBE\u0018=v\u000bR\u0005(c`\r\\\u001bW'|\u0010Mx",
         "G\u0005!B\u001eb\u0002\u0015/^zd\u0015\u0015H\u0000\u000bk\u001f\t#ZE0\u001fyqA\u00165G\u001bv\u0000\u0011ay",
         "DDm\fIQ\u0001Tc\u0010-_\u0001ua\bQOz\u0001{\u001c\u0015\u0000\u0018\u0006:\u001bA>",
         "\u0019iqynJR6$sP@Dsx$<r\u00140\"sP\u001cVc }2\u001b\u0017dtCjUM`{<.IPq\u0018",
         "U{k0QJ_ve:7I\u0014gNx\u000bVf7B\u001b\b~\u0003\u0000r,OJb\u00103\u001ahof\u00061\u001cppurQ\u0007RRU6G\u001aPfD\u0019D+Gmhq6\u0012\fjr `,]p\u0007\u0017i\f\rv\u00062Msqbb6w\u001cmvE%G\u0003J\u0016^{N2V\u0011F:O~Grj5LB\r\\\\$h=I@A5\u000b",
         "1</xfx:g&#\u001ft6:oH$&od\u0017&`siau!!t=_",
         "dYCeP7c\u0013\u0014x3kj\u001dMg_Y>^\u0010?\f\u000edQQ?\fk9\u0005Ff3",
         "\u000bK\u001c(?\u0014\u0000\u0010\u0015sF\u0018\fM\\\u0018}JU\u0010$v9\u001fS\u0016Fqx\u0018\u0007(",
         ",\u0005H\u001bkX~TBz5\u000bb!F\u0001<U-\tj<({\n\n\u0018\u0016lb\u0007&N5:d5]\\'(\u001e)\u0019G\u001b\"N\u0004.I4\f\u0018\t4[\u0004!d4)|A\u0016J$\u0006\\J\u0017v7\rl\u0007\u0012Ku[[\u0004mb\"\u001df04M%\r\u001d:\u0011}5\u000bn>+A6-Q\u0017kV\u0013\u001d#\u0003*N'\u001fC\bmUN]\\\u0016h\u0019,Z\u001d\u0011<'"
      };
      i = var4;
      String[] var5 = new String[73];
      var5[1] = "java/lang/Integer";
      var5[2] = "java/lang/Boolean";
      var5[4] = "java/lang/Void";
      var5[6] = "java/lang/Long";
      j = var5;
   }
}
