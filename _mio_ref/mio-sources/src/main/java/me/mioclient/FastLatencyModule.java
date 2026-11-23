package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;
import net.minecraft.network.packet.c2s.play.AdvancementTabC2SPacket;
import net.minecraft.network.packet.c2s.play.AdvancementTabC2SPacket.Action;
import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.SelectAdvancementTabS2CPacket;
import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.thread.ThreadExecutor;

public class FastLatencyModule extends Module {
   private static AntiCheatModule m$$r4cfV5Uox5giTuqbiryUv3cmMIfyPYbXStJRAZ2WvDTorRdwCbyDPrLufHYquB39rpRA50AOLB7uEoTuxufjVKROsBzAcJeWQ;
   private MioType0042 m$$5EmtVsEP721vOfDOgT4AQ4Rd6SgWBJFoRTH11bKRCjzn9wCvicx87izKEAC8XUmvoxFVcv4XTIbwfoDxGXYR5HJ4Eaf5rm0aC;
   private MioType0042 m$$HhOYePdqYMLWEGOSMEJqvDxTeXkIPKh630fiXiUzSzOURRaZ1FF1413B0Rtdqol6aIXbWX0vEcLO44lb3dFoHxCBviEq4Nd7h;
   private MioType0042 m$$5qlv7bA3uUGi9cNCuaf8E4HiUlChjLTq5c1NMD4SjBsImylC17LZ59G13UwIZ9DaVS6dX5WCNQs7NEgm3XTtfgilJvnBw9Okt;
   private static final Identifier[] m$$j8hB96WjhvI3waBHSTE9YsUa6SVr4imn5lhhcD0kUdqXUALhTfC7F9SkNQuYledFik23HTdcwsmFnaWoTZZ05QnWgtfeGQRUF;
   private final AtomicInteger m$$cMLf4yX4QtyTcEpnzensMFB67rjjA5cY8LKOcB0Xeide2Va2rP39s9RQXcx2z0kBXrCycOmi6yAz5TifYD7tUrituqn2y5XSM;
   public MioType0557 m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7;
   private int m$$q8bPSlse9AUdBBRuK6ExErXr2N46RoJB9T394Gx18smkHPTS10s6lpiKVK4ZfoVf3bUapAp2rsf2UpdzmvcFjwSpaxofRGVW7;
   private int m$$BFQtp9gYhqfj9Gfr71InN9auQcs18INFBtvTRnmmZuqaxeJgDzOtDugZJpho0bEhXoirSeCPb53dAZPluabCsOsXKPtEAPTkq;
   private long m$$nyTiekRNEqTx022iayMCq8M50ZLUBOeltWAkQ8nCrfq1RgRtePA99TiYo0ZK4G5g59vVK1pNRuK8ZhzgSXTQfE9kKobGDY7oS;
   private boolean m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh;
   private static int protectionSeed = 1610290242;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public FastLatencyModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.YELLOW))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.EXPLOIT
      );
      FastLatencyModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$cMLf4yX4QtyTcEpnzensMFB67rjjA5cY8LKOcB0Xeide2Va2rP39s9RQXcx2z0kBXrCycOmi6yAz5TifYD7tUrituqn2y5XSM = new AtomicInteger();
      this.m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7 = new MioType0557();
      this.m$$q8bPSlse9AUdBBRuK6ExErXr2N46RoJB9T394Gx18smkHPTS10s6lpiKVK4ZfoVf3bUapAp2rsf2UpdzmvcFjwSpaxofRGVW7 = 0;
      this.m$$BFQtp9gYhqfj9Gfr71InN9auQcs18INFBtvTRnmmZuqaxeJgDzOtDugZJpho0bEhXoirSeCPb53dAZPluabCsOsXKPtEAPTkq = 0;
      this.m$$nyTiekRNEqTx022iayMCq8M50ZLUBOeltWAkQ8nCrfq1RgRtePA99TiYo0ZK4G5g59vVK1pNRuK8ZhzgSXTQfE9kKobGDY7oS = 0L;
      MioType0042 var10000 = this.m$$5EmtVsEP721vOfDOgT4AQ4Rd6SgWBJFoRTH11bKRCjzn9wCvicx87izKEAC8XUmvoxFVcv4XTIbwfoDxGXYR5HJ4Eaf5rm0aC;
      Runnable var3 = this::reset;
      MioType0042 var2 = var10000;
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
   }

   @Override
   public String getInfo() {
      int var3 = -856120152;
      FastLatencyModule var2 = this;
      int var4 = var2.m$$E9TUCQq6PRMURnhIbGGMqnDJ12F31MvFKyNNnsh7LNSQJpNvr7NgIPVN4eX3hPIXESqmhpunXkdTlVmObTLGt3EVlDkbvZyZC(var3);
      String var1 = String.valueOf(var4);
      return new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
   }

   @Override
   public void onEnable() {
      FastLatencyModule var1 = this;
      var1.reset();
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      FastLatencyModule var7 = this;
      if (!var7.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ClientPlayNetworkHandler var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
         ServerInfo var2 = var8.getServerInfo();
         MinecraftClient var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         if (!var9.isInSingleplayer() && var2 != null && var2.address != null) {
            long var3 = System.currentTimeMillis() - this.m$$nyTiekRNEqTx022iayMCq8M50ZLUBOeltWAkQ8nCrfq1RgRtePA99TiYo0ZK4G5g59vVK1pNRuK8ZhzgSXTQfE9kKobGDY7oS;
            MioType0557 var10000 = this.m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7;
            MioType0042 var13 = this.m$$HhOYePdqYMLWEGOSMEJqvDxTeXkIPKh630fiXiUzSzOURRaZ1FF1413B0Rtdqol6aIXbWX0vEcLO44lb3dFoHxCBviEq4Nd7h;
            Float var14 = (Float)var13.getValue();
            double var10001 = var14.floatValue();
            TimeUnit var18 = TimeUnit.SECONDS;
            double var16 = var10001;
            MioType0557 var15 = var10000;
            if (var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var18)) {
               int var20 = -1036018400;
               MioType0557 var19 = this.m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7;
               var19.reset(var20);
               MioType0042 var21 = this.m$$5EmtVsEP721vOfDOgT4AQ4Rd6SgWBJFoRTH11bKRCjzn9wCvicx87izKEAC8XUmvoxFVcv4XTIbwfoDxGXYR5HJ4Eaf5rm0aC;
               if (var21.getValue() == FastLatencyModule.MioEnum0036.OLD) {
                  ExecutorService var29 = m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
                  Runnable var23 = () -> {
                     int var2x = 123974792;
                     FastLatencyModule var1x = this;
                     int var10001x = (int)var1x.m$$Ou6ZkPIvWBWEJT6J0VeHg5Mtab11PtfkajfE8NJhqVpiYUnJi1ZP5jgeqfrPWei4lx2MIFiXANYWrTDLrO4fQXScY4aiXnPsv(var2x);
                     int var5x = 1109024697;
                     int var4 = var10001x;
                     FastLatencyModule var3x = this;
                     var3x.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var4, var5x);
                     int var7x = -1036018400;
                     MioType0557 var6x = this.m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7;
                     var6x.reset(var7x);
                  };
                  ExecutorService var22 = var29;
                  var22.submit(var23);
               } else {
                  MioType0042 var24 = this.m$$5EmtVsEP721vOfDOgT4AQ4Rd6SgWBJFoRTH11bKRCjzn9wCvicx87izKEAC8XUmvoxFVcv4XTIbwfoDxGXYR5HJ4Eaf5rm0aC;
                  if (var24.getValue() == FastLatencyModule.MioEnum0036.ALTERNATIVE) {
                     if (this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh || var3 < 3000L) {
                        return;
                     }

                     try {
                        Identifier var5 = m$$j8hB96WjhvI3waBHSTE9YsUa6SVr4imn5lhhcD0kUdqXUALhTfC7F9SkNQuYledFik23HTdcwsmFnaWoTZZ05QnWgtfeGQRUF[this.m$$BFQtp9gYhqfj9Gfr71InN9auQcs18INFBtvTRnmmZuqaxeJgDzOtDugZJpho0bEhXoirSeCPb53dAZPluabCsOsXKPtEAPTkq++
                           % m$$j8hB96WjhvI3waBHSTE9YsUa6SVr4imn5lhhcD0kUdqXUALhTfC7F9SkNQuYledFik23HTdcwsmFnaWoTZZ05QnWgtfeGQRUF.length];
                        AdvancementTabC2SPacket var6 = new AdvancementTabC2SPacket(Action.OPENED_TAB, var5);
                        this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = true;
                        AdvancementTabC2SPacket var25 = var6;
                        MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var25);
                     } catch (Exception var28) {
                     }
                  } else {
                     MioType0042 var26 = this.m$$5EmtVsEP721vOfDOgT4AQ4Rd6SgWBJFoRTH11bKRCjzn9wCvicx87izKEAC8XUmvoxFVcv4XTIbwfoDxGXYR5HJ4Eaf5rm0aC;
                     if (var26.getValue() == FastLatencyModule.MioEnum0036.VANILLA) {
                        if (this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh && var3 <= 7500L) {
                           return;
                        }

                        QueryPingC2SPacket var27 = new QueryPingC2SPacket(Util.getMeasuringTimeMs());
                        MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var27);
                        this.m$$nyTiekRNEqTx022iayMCq8M50ZLUBOeltWAkQ8nCrfq1RgRtePA99TiYo0ZK4G5g59vVK1pNRuK8ZhzgSXTQfE9kKobGDY7oS = System.currentTimeMillis();
                        this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = true;
                     }
                  }
               }
            }
         } else {
            int var12 = 1109024697;
            byte var11 = 0;
            FastLatencyModule var10 = this;
            var10.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var11, var12);
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1552.MioType1553 var1) {
      MioType1552.MioType1553 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof AdvancementTabC2SPacket) {
         this.m$$nyTiekRNEqTx022iayMCq8M50ZLUBOeltWAkQ8nCrfq1RgRtePA99TiYo0ZK4G5g59vVK1pNRuK8ZhzgSXTQfE9kKobGDY7oS = System.currentTimeMillis();
         this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = false;
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 9999)
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType0042 var9 = this.m$$5EmtVsEP721vOfDOgT4AQ4Rd6SgWBJFoRTH11bKRCjzn9wCvicx87izKEAC8XUmvoxFVcv4XTIbwfoDxGXYR5HJ4Eaf5rm0aC;
      if (var9.getValue() == FastLatencyModule.MioEnum0036.ALTERNATIVE) {
         MioType1552.MioType1554 var10 = var1;
         if (var10.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof SelectAdvancementTabS2CPacket
            && this.m$$nyTiekRNEqTx022iayMCq8M50ZLUBOeltWAkQ8nCrfq1RgRtePA99TiYo0ZK4G5g59vVK1pNRuK8ZhzgSXTQfE9kKobGDY7oS != 0L) {
            int var10001 = (int)(
               System.currentTimeMillis() - this.m$$nyTiekRNEqTx022iayMCq8M50ZLUBOeltWAkQ8nCrfq1RgRtePA99TiYo0ZK4G5g59vVK1pNRuK8ZhzgSXTQfE9kKobGDY7oS
            );
            int var13 = 1109024697;
            int var12 = var10001;
            FastLatencyModule var11 = this;
            var11.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var12, var13);
            this.m$$nyTiekRNEqTx022iayMCq8M50ZLUBOeltWAkQ8nCrfq1RgRtePA99TiYo0ZK4G5g59vVK1pNRuK8ZhzgSXTQfE9kKobGDY7oS = 0L;
            MioType1552.MioType1554 var14 = var1;
            var14.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }

      MioType0042 var15 = this.m$$5EmtVsEP721vOfDOgT4AQ4Rd6SgWBJFoRTH11bKRCjzn9wCvicx87izKEAC8XUmvoxFVcv4XTIbwfoDxGXYR5HJ4Eaf5rm0aC;
      if (var15.getValue() == FastLatencyModule.MioEnum0036.VANILLA) {
         MioType1552.MioType1554 var16 = var1;
         if (var16.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PingResultS2CPacket var2) {
            PingResultS2CPacket var10000 = var2;

            long var50;
try {
               PingResultS2CPacket var17 = var10000;
               var50 = var17.startTime();
            } catch (Throwable var41) {
               throw new MatchException(var41.toString(), var41);
            }

            long var6 = var50;
            long var3 = var6;
            int var52 = (int)(Util.getMeasuringTimeMs() - var3);
            int var20 = 1109024697;
            int var19 = var52;
            FastLatencyModule var18 = this;
            var18.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var19, var20);
            this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = false;
         }
      }

      MioType1552.MioType1554 var21 = var1;
      if (var21.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CommonPingS2CPacket var42) {
         CommonPingS2CPacket var22 = var42;
         CommonPongC2SPacket var47 = new CommonPongC2SPacket(var22.getParameter());
         Runnable var53 = () -> {
            AntiCheatModule var10000x = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
            int var3x = -1707126868;
            AntiCheatModule var2x = var10000x;
            if (var2x.m$$NlKicwVWEn0JiAA7ngBuOIsenfLvJRhQtseflQZiXenh1zUuqWUNMVi9dDVOaXu4prygeY9JwmZpUk5EbiUDT9yWJHHWKF1tQ(var3x)) {
               var10000x = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
               int var6x = -1163252414;
               CommonPongC2SPacket var5 = var47;
               AntiCheatModule var4 = var10000x;
               if (var4.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((Packet)var5, var6x)) {
                  return;
               }
            }

            int var8 = 977545289;
            CommonPongC2SPacket var7 = var47;
            MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Packet)var7, var8);
            MioType1552.MioType1554 var9x = var1;
            var9x.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         };
         int var25 = -1964627152;
         Runnable var24 = var53;
         FastLatencyModule var23 = this;
         var23.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var24, var25);
      }

      MioType1552.MioType1554 var26 = var1;
      if (var26.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof KeepAliveS2CPacket var43) {
         Runnable var54 = () -> {
            KeepAliveS2CPacket var2x = var43;
            KeepAliveC2SPacket var10000x = new KeepAliveC2SPacket(var2x.getId());
            int var4 = 977545289;
            KeepAliveC2SPacket var3x = var10000x;
            MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Packet)var3x, var4);
            MioType1552.MioType1554 var5 = var1;
            var5.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         };
         int var29 = -1964627152;
         Runnable var28 = var54;
         FastLatencyModule var27 = this;
         var27.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var28, var29);
      }

      MioType1552.MioType1554 var30 = var1;
      if (var30.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ResourcePackSendS2CPacket var44
         )
       {
         Runnable var55 = () -> {
            ResourcePackSendS2CPacket var2x = var44;
            ResourcePackStatusC2SPacket var10000x = new ResourcePackStatusC2SPacket(var2x.id(), Status.FAILED_DOWNLOAD);
            int var4 = 977545289;
            ResourcePackStatusC2SPacket var3x = var10000x;
            MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Packet)var3x, var4);
            MioType1552.MioType1554 var5 = var1;
            var5.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         };
         int var33 = -1964627152;
         Runnable var32 = var55;
         FastLatencyModule var31 = this;
         var31.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var32, var33);
      }

      MioType1552.MioType1554 var34 = var1;
      if (var34.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         synchronized (this.m$$cMLf4yX4QtyTcEpnzensMFB67rjjA5cY8LKOcB0Xeide2Va2rP39s9RQXcx2z0kBXrCycOmi6yAz5TifYD7tUrituqn2y5XSM) {
            AtomicInteger var35 = this.m$$cMLf4yX4QtyTcEpnzensMFB67rjjA5cY8LKOcB0Xeide2Va2rP39s9RQXcx2z0kBXrCycOmi6yAz5TifYD7tUrituqn2y5XSM;
            var35.incrementAndGet();
         }

         MioType0530 var51 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
         Runnable var56 = () -> {
            MinecraftClient var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var2x = () -> {
               synchronized (this.m$$cMLf4yX4QtyTcEpnzensMFB67rjjA5cY8LKOcB0Xeide2Va2rP39s9RQXcx2z0kBXrCycOmi6yAz5TifYD7tUrituqn2y5XSM) {
                  AtomicInteger var3x = this.m$$cMLf4yX4QtyTcEpnzensMFB67rjjA5cY8LKOcB0Xeide2Va2rP39s9RQXcx2z0kBXrCycOmi6yAz5TifYD7tUrituqn2y5XSM;
                  var3x.decrementAndGet();
               }
            };
            MinecraftClient var1x = var10000x;
            ((ThreadExecutor)var1x).execute(var2x);
         };
         byte var38 = 0;
         Runnable var37 = var56;
         MioType0530 var36 = var51;
         var36.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var37, var38);
      }
   }

   private void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(Runnable var1, int var2) {
      synchronized (this.m$$cMLf4yX4QtyTcEpnzensMFB67rjjA5cY8LKOcB0Xeide2Va2rP39s9RQXcx2z0kBXrCycOmi6yAz5TifYD7tUrituqn2y5XSM) {
         int var6 = 43935376;
         int var10001 = (Integer.reverseBytes(var6) ^ var2 - 37) + 43 << 16;
         int var7 = 43935376;
         int var8 = (var10001 | (Integer.reverseBytes(var7) ^ var2 - 37) + 43 >>> 16) ^ 1610290283;
         int var10 = Integer.reverse(var8) - 37;
         FastLatencyModule var9 = this;
         if (var9.m$$hmgewvyzQsdDsc1iEfuPSgNtwIlpNXIA4REzlp8eBNlR5oiK9WtZLu3hqrKM43YW86vDBL1ZmriipDAGLDiikEILbFdY1hOMi(var10)) {
            AtomicInteger var11 = this.m$$cMLf4yX4QtyTcEpnzensMFB67rjjA5cY8LKOcB0Xeide2Va2rP39s9RQXcx2z0kBXrCycOmi6yAz5TifYD7tUrituqn2y5XSM;
            if (var11.get() == 0) {
               try {
                  Runnable var12 = var1;
                  var12.run();
               } catch (Throwable var13) {
               }
            }
         }
      }
   }

   private boolean m$$hmgewvyzQsdDsc1iEfuPSgNtwIlpNXIA4REzlp8eBNlR5oiK9WtZLu3hqrKM43YW86vDBL1ZmriipDAGLDiikEILbFdY1hOMi(int var1) {
      MioType0042 var2 = this.m$$5qlv7bA3uUGi9cNCuaf8E4HiUlChjLTq5c1NMD4SjBsImylC17LZ59G13UwIZ9DaVS6dX5WCNQs7NEgm3XTtfgilJvnBw9Okt;
      if (var2.getValue() == FastLatencyModule.MioEnum0037.NONE) {
         return false;
      }

      MioType0042 var3 = this.m$$5qlv7bA3uUGi9cNCuaf8E4HiUlChjLTq5c1NMD4SjBsImylC17LZ59G13UwIZ9DaVS6dX5WCNQs7NEgm3XTtfgilJvnBw9Okt;
      return var3.getValue() == FastLatencyModule.MioEnum0037.IMMEDIATE ? true : System.currentTimeMillis() % 300L < 150L;
   }

   private long m$$Ou6ZkPIvWBWEJT6J0VeHg5Mtab11PtfkajfE8NJhqVpiYUnJi1ZP5jgeqfrPWei4lx2MIFiXANYWrTDLrO4fQXScY4aiXnPsv(int var1) {
      try {
         ClientPlayNetworkHandler var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
         ClientConnection var10 = var9.getConnection();
         InetSocketAddress var2 = (InetSocketAddress)var10.getAddress();
         if (var2 == null) {
            return 0L;
         }

         InetSocketAddress var11 = var2;
         InetAddress var3 = var11.getAddress();
         if (var3 == null) {
            return 0L;
         }

         long var4 = System.currentTimeMillis();
         InetAddress var12 = var3;
         String var10002 = var12.getHostAddress();
         InetSocketAddress var13 = var2;
         Socket var6 = new Socket(var10002, var13.getPort());
         Socket var14 = var6;
         var14.getInputStream();
         long var7 = System.currentTimeMillis();
         Socket var15 = var6;
         var15.close();
         return var7 - var4;
      } catch (Exception var16) {
         return 0L;
      }
   }

   private void m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(int var1, int var2) {
      this.m$$q8bPSlse9AUdBBRuK6ExErXr2N46RoJB9T394Gx18smkHPTS10s6lpiKVK4ZfoVf3bUapAp2rsf2UpdzmvcFjwSpaxofRGVW7 = var1;
      MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Runnable var4 = () -> {
         FastLatencyModule var2x = this;
         if (!var2x.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            ClientPlayNetworkHandler var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
            ClientPlayerEntity var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            GameProfile var4x = ((PlayerEntity)var3x).getGameProfile();
            UUID var6 = var4x.id();
            ClientPlayNetworkHandler var5 = var10000x;
            PlayerListEntry var1x = var5.getPlayerListEntry(var6);
            var1x.setLatency(this.m$$q8bPSlse9AUdBBRuK6ExErXr2N46RoJB9T394Gx18smkHPTS10s6lpiKVK4ZfoVf3bUapAp2rsf2UpdzmvcFjwSpaxofRGVW7);
         }
      };
      MinecraftClient var3 = var10000;
      ((ThreadExecutor)var3).execute(var4);
   }

   public int m$$E9TUCQq6PRMURnhIbGGMqnDJ12F31MvFKyNNnsh7LNSQJpNvr7NgIPVN4eX3hPIXESqmhpunXkdTlVmObTLGt3EVlDkbvZyZC(int var1) {
      return this.m$$q8bPSlse9AUdBBRuK6ExErXr2N46RoJB9T394Gx18smkHPTS10s6lpiKVK4ZfoVf3bUapAp2rsf2UpdzmvcFjwSpaxofRGVW7;
   }

   public boolean m$$YKXKWRh4DoJKUptN9K13Y9DC3rXWVwGucfjbzYmdzyDIUQwMmBRvPaMeohQvSby4KFxluB7ZSYyF2QYn4WNig7nblNEFGxUB2(int var1) {
      FastLatencyModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$5EmtVsEP721vOfDOgT4AQ4Rd6SgWBJFoRTH11bKRCjzn9wCvicx87izKEAC8XUmvoxFVcv4XTIbwfoDxGXYR5HJ4Eaf5rm0aC;
         if (var3.getValue() == FastLatencyModule.MioEnum0036.VANILLA) {
            return true;
         }
      }

      return false;
   }

   private void reset() {
      this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = false;
      this.m$$BFQtp9gYhqfj9Gfr71InN9auQcs18INFBtvTRnmmZuqaxeJgDzOtDugZJpho0bEhXoirSeCPb53dAZPluabCsOsXKPtEAPTkq = 0;
      this.m$$nyTiekRNEqTx022iayMCq8M50ZLUBOeltWAkQ8nCrfq1RgRtePA99TiYo0ZK4G5g59vVK1pNRuK8ZhzgSXTQfE9kKobGDY7oS = 0L;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static void f() {
      m[0] = "f\u000e)\u0013\\df\u000e>OPk|E>QP~{4l\b\u0007";
      m[1] = long.class;
      n[1] = "java/lang/Long";
      m[2] = "T\u0005=WWE_\n,\u0018*PM\u0010.[";
      m[3] = "\"h<6|c\"h+jpl8#+tpy?R{)!";
      m[4] = boolean.class;
      n[4] = "java/lang/Boolean";
      m[5] = "1\u001bQ)\u001f,:\u0014@fw,4\u001bS";
      m[6] = float.class;
      n[6] = "java/lang/Float";
      m[7] = "#\u0019>Go0-\u0010yOh+`\u00114\u000e\\\u0007\u0006/EYtj\u00020b\u001c\\3\u001f.~\u001dS\u001b\u0014=f\u0019p7\u0014\u0005QY6\u0018\u0004HTSA<(\u000bWSb\u000f;0(pW\u0005\u00142(l5\tv5@\u00195\u001d4\n)AE\u0007\t(AI4\u0005<2HCe/7&WNb(\u0003\fq[l/\u0000:|G_";
      m[8] = "z\u001dq\u001cM\u0007z\u001df@A\b`Vf^A\u001dg'7\u0007\u0019X";
      m[9] = void.class;
      n[9] = "java/lang/Void";
      m[10] = "BC\r\u0002:xLJJ\n=c\u0001K\u0007K<S\u0019h\u0011\u0019\u0003~`\u0014s\b\u0018BUK@  AKDy_\u0016/M`v\\\u0002C\u0017vd\u000e8zUOk6\u0017\\aWlZ\u0017\\a\\\u0014\u000b7 \u001e\u0014a:kscbL\u000e)@ioOV#&USI\u000b\u0001Xc\\a9'\u007fbA\u00165\u0017C\u0016Up\u001a\u0005";
      m[11] = "0*\u001d__\n>#ZWX\u0011s\"\u0017\u0016|=\u0010\bavb(<\u0006We\u0002\u0012+\u001bFhl\u0016i\u001eVe\u000e4\t(yE}\u0010??D\u0003n\u0013><Dk\u0004&5}ut@$;7tsE\u0003\u001c8\u0005\u0004t'\u0004\u0006G@\u0005])\u0005j[W,\u0016\u001afvt*\u0019\u0016r\\c\u000f\u0017+Dg\u0000&\u0019}\u0001Bx";
      m[12] = double.class;
      n[12] = "java/lang/Double";
      m[13] = "\u0016\u0015gfhi\b\u001d})%s\u0012\u0017du4y\u0012\u0000?S/q\u0019!\u007fn2";
      m[14] = int.class;
      n[14] = "java/lang/Integer";
      m[15] = "*f\u000e\u0019Lo*f\u0019E@`0-\u0019[@u7\\L\u0004\u0015";
      m[16] = "{-\u0014\u000f$\u000b{-\u0003S(\u0004af\u0003M(\u0011f\u0017V\u0015{";
      m[17] = "\u0004'(b\u0013\u0018\u001a/2-^\u0002\u0000%+qO\b\u00002pFE\b\r3*lO>\u000b4(j^\b";
      m[18] = "\u001d?j'Z_\u00160{h&F\u00190}$\u0018V";
      m[19] = "\u0003)l+[\u001d\u001d!vd\u0016\u0007\u0007+o8\u0007\r\u0007<4\f\u0000\u001c\u001c:\u007f";
      m[20] = "|vkq>(r\u007f,y93?~a8g\u0010_I1Fd&Ty|kd~#!-w\u001b={c\u0011R\u0001(\"V\r[\u001f7ct6R$.h^\t\u007f>\nKc.i\r)){uoc/U\u007fwM6\u0012eG\u0003(\u0016,^p!l\u0011uK@\u001dY\u000f\u0017XK|Z\u001e\f^+s{&?||\"U3";
      m[21] = "\u0005[/#W}\u000eT>l6s\u0005_:6";
      m[22] = "\"\u001a{/\u00119,\u0013<'\u0016\"a\u0012qfH\u001a?0:\u00066o#/\u000f\u0011\n\u0005\u001a\u0011m\u0018\u000b\u001e\u0006>,\u0000\ff!<7\u0017\u0010\u0013.M\"2\u0012\u0015\u001c2\r\bA\u001c\r\u0015\u0006*>\u001b\u001d\u000b!*\u0015\u001f;\n\u0016'\n'*\u0005\u0019*/%\u001cO;\u0000\u0010?{0\u0000u2\u001d\u0017\u001a\u0012p(\u0010\u00152\u0017\u0014\b%8\u000f\u00075:";
      m[23] = "\u001d|\"W#3\u0003t8\u0018n)\u0019~!D\u007f#\u0019izWy)\u001at7\u0018L2\u0018p=UD(\u0003x3S\u007f";
      m[24] = "K?J9\u0007`@0[v`bU;[=[";
      m[25] = "3\f72\u001aa=\u0005p:\u001dzp\u0004={6M),|388\u0011\u0004\\l\u001fI1\rH9=6h.}4\n_,^n+F`<\u001aq\t:K\u0010\u000f\u007f\u00181A\u001c^l51A\u0006-~5\u0012]-\bM\u00182Y\u001b\u001epg>G\u000f\u000br\u001e99l\u000eq\tEW*9S3\u0014hj<.\u0012?k\nP\\\u00122";
      m[26] = "`g_VJ,nn\u0018^M7#oU\u001fw{yE tO-<KCXy1ZC\u0006]Y$\u007fiIRl\b;UHOk\u0017Ts8Np\fzE?hy\u0011fCHq{/Jx=op!4u\u001e\tG:uP\u0012B\u00105^C\u0019Hf{cd\t}f2oi'YOs^NB]s-\\s\u001abw";
      m[27] = "/MaUp\u007f!D&]wdlEk\u001c(]\u0014Z|]SJ%p;uOz#\u0010\u001bzI&!@\rakh\u0001\u001f\u000e\u0001\\j\u0007L\u0019Kt|7}\u001a}\u007fvp\u001c\n\bwa.\u0019,Ku'3\u001c\u001bt,R0exPkG\u000b\u0019+A^d\u000em\u001fJ`W\u0015d=jtttL\"}vx\u0006\u00107\u000fp";
      m[28] = "Ch\u00030m~Hg\u0012\u007f\u0010f[`\u001b6";
      m[29] = "\u001d!V \u0015Y\u001d!A|\u0019V\u0007jAb\u0019C\u0000\u001b\u00108O\u0000";
      m[30] = ">\u001e\u0011#)70\u0017V+.,}\u0016\u001bj\t.\u0011\u001c\u0007\u00048\u001f&7q\u0002w\b\u001f\u0014k\u0001/\u001a2\tT\u00046o13\u0007\u000f\u000f\u001d+2o(\u0017\u0015k4\t(\u0007`\u0004\ng\u0004p(\u0015/j4)\u0002d\u0010];\u0015j>9K\u0002\u0015\u0017 KT:\u0007\u0001\u001eIT\u0005'9\n\u0016R\u001a\u0011\u000b<7\u0006\u0003\",=M]v\r";
      m[31] = "8\u0013iJ\u007f/8\u0013~\u0016s \"X~\bs5%)+W%u";
      m[32] = "N;\r-\u0019!@2J%\u001e:\r3\u0007d\u0003!t?T%\u0013v\u00126U\u0017&yM\u000ew4\u0005\u000fanG9\u0007\u0002\u001b,P6\u001c+J\u0016\u00120\u0019}o\u001ct\"9 \u0012gEsA\u0004J-s\u0001'\"p'y3\u0000\u001cM<n'\u001d/zo\u0010x(y\u0015\u0010eq(\u007fz/v\f\n<K\u0013V4\u0005\u001a\u0017<\u0011&H";
      m[33] = "P\u001d/TQuP\u001d8\b]zJV8\u0016]oM'iC\u000e/";
      m[34] = "?_Cy\u0003=4PR6y9'QByO=0";
      m[35] = "/~\u0002\b~p!wE\u0000yklv\bAVOq*n#\u007f}\u0010#b '|,LU\ry,7\"X)@|\u000ewN7sswsgSmQ,wH\u001d#K\u0001tN\u0017\")\ttT\u0001yt\nVb7yjz.]\u0002]*!P\u001b5\"/3H\u001b/TozZC$El\u001aoA&r+uw\u00143O";
      m[36] = "o>srgg`++@&jn:q";
      m[37] = "%9BB\t< v}MW ;\u000b@QB4\"";
      m[38] = ".t\u0019\u001a6\t.t\u000eF:\u00064?\u000eX:\u00133N_\u0001hU";
      m[39] = "\u0018J,K\u000bL\u0017_tyJA\u0019N.kAF\u0000N)Y";
      m[40] = ",\u001d!r\u0018j#\byZXa2=3wDa5\u000f";
      m[41] = "\u00047f\u0013#c\u000b\">;ch\u001a\u0005\u007f\u0011fh\u001a\u0017t\u0016\u007fh\u001d%";
      m[42] = "\u0011Z\u0003MLm\u0011Z\u0014\u0011@b\u000b\u0011\u0014\u000f@w\f`ET\u00134";
      m[43] = "=X \u0015\u0010a#P:ZkA\u001e}";
      m[44] = "a\u001f\u0014<[\u0013a\u001f\u0003`W\u001c{T\u0003~W\t|%W&\u0000";
      m[45] = "FVn:\u001f\tOXms\\\u0007PMkx\u001b\u0004\u000b~by\u00176WVe}\u001e\u0003";
      m[46] = "\u001e4?/10\u001e4(s=?\u0004\u007f(m=*\u0003\u000e}5l";
      m[47] = "ZT-D\u0010\bZT:\u0018\u001c\u0007@\u001f:\u0006\u001c\u0012GnkSKQ";
      m[48] = "xBJbC^/\u0007In~_?\u0002\\>\u0018H\u001e\u0019C>;U&\u001cG(~\rs\u001dI:\u001fJ#\u0005BS";
      m[49] = "\\\u000e\\e[3\u001a\n\f1&7I\u001f,3^%X8\u0011/K1Ac\u0015/E&T\u0003\u0014*K4$";
      m[50] = "c\n\u0004voho\u001b\u0005,\u00046s\f\u001ewh\u0004!KE,\u0004-pN\u001fi}6u\nF\u0010";
      m[51] = "*pNF\u0006cxd@\u0013e%<o1\u0017\u00043~1\bN\u001d3>\t";
      m[52] = "|-+,~+f*l-\u0003s1l2`;SW\t4EzFP\u0004\u000frD)Y:/c;IG?ar`.$\u000e\u000b$Mlt2\r\"XfV\u001e\u001bW]J&9?t:LV\u001f\"`cwb\u001fhDl/C\u00046rE(t?,p2ID<!\u007fdGs;.TS*M;>Qd(A96\u001d=/\u007f!7&3-c\"Pt9n-p;`hxd@kw9jw14paw\u001d";
      m[53] = "eR\u001bl<\u000el]\u0017q]%AZz@<\u001cjA\u0016K`N{btUb.\\EOj8O8bLc,O\\b\u0011q\u0014,t|{,\".LoBz \u0013G\u001cA-\u0013\u001aKEdk\u0011\r\\MvM\u0005\fZr\u001a[\u0019\u0012E\u001dIk/\u00199aLL\r1k\u001bzJ\u001d\u001cOe[(\u001d\u0007enk\u0011dF`MBp#\u0016xF+xg\u000f5\u0012@l6\u0019|\"";
      m[54] = "H1r/lXDu\u007f,QS@v{'=a\u00164*}i6D0cpa]Pau9Q";
      m[55] = "0l\u007fX>\u000b?|e\\D\u001d3io^DY?~=\u001a}\u0000&~}\"";
      m[56] = "|7\u0015\\?Oc}\u0004YCG5`;Z\u001d\u0019p,\u001a\u001fz\u001fv+\u0012@\fcc/7R\u0011FE\u000e\u0014n\u001dAA&\u0014|rZk=\u0017r\u0019\u001b!24]s\u0018p\b\u001c`\u001aI!qLM\u0004f@\u000f\u001ff?{p\u0016<\\rzRt\u0017e9ez/\nH%oA&=\u0018;lk),F\"\u001bk\u001d:\"}\u001b{-\u0011\u0019s\u0019g.v";
      m[57] = "\u0016g\u0001\"%\u0015\u00176\u0012d^\u000eK'\u0007%^\u001d\u001c$Zi5\tM2\u0013Y`\u0015JcR`9\fJ#j";
      m[58] = ">1C\u001czI;3NXC]%1W7y\u000f\u007fd/\u001dx\u0007~hK\u001exO\"T";
      m[59] = "f\u0013\b=%)sN\u0019mCzp\b*k/op\u000f\u0018\u00079g&\u000e\u0003;3+e\rc";
      m[60] = "f-YM\bB{$M\u000eg@f;m\u0019\u0003RfG]IYNn9J\u001f\u0002U\u000b";
      m[61] = "\u0010 \u0001\"Bz\u001a9\u0000!)t\u0014>\u0011%EFCrN{)lBsM~MoB;\u0011BV/\u0012;\r=SuC q";
      m[62] = "\\7kA-xZ'4ULvR1:K D\u0006tg\u0015s\u0013\u0006|?C%rA,'HL";
      m[63] = "v\u0005\fB\u0004\u0016~\f\u001e\u0014n\u0003kA\u0010B\u000218\u0005N\u0018RfdYO\u001d\n\n;TIEn\u0016>A\u0017O\u001e\u001e7SA%";
      m[64] = "\u0001[u\\\u0001Z\u0006Av\u001ahV^C!\u00186Q^Y%dTDA\u001fu\u0003\u0003SX\\H";
      m[65] = "#\u0017O+M@f\u001e\u0005>pN2\u000bN&\u0017WR\u007fq%2sdzr\tJ\u0016G}K>.ZGKK\u0016/DtKh\u0015\u000e\u0017rmU\u001e:{eG\u000f\u0006\b@qi[3\fU\\GQ.MQX[\tl\r\u0011b\u007f\u000e\b\bff\\\u000e\u00184Pt[Q:\u001eaZNim5z#\u0018Y,\u001dEojfWN\u0012|FSl@\u0010`E4i\u0011G!\u001f\r0\bGa'";
      m[66] = "_N\t|=\u0017P^\u0013xG\u001e\u001d\u001c\u0005o\u0005\u0001i\b4C\u0016$vV+w\u0015$Ww\u0004Fv\u000bc^%b\u0017\u0001\u0000Y9K\u001b\u0017\u000bY*|}K\\J\r=\f2q]1@!\u0019nY*v\u001b\u001bNH\u001dAzAQa;H\u0018:c}JA\u001d\u0003v\b3v\u0000\t\u000ehHA6'\u000f^/txFXO+\u0006,\u0002N_\u0017:~\u0016@\nto}\u0003\u0001\u0000\u001f{,\u0015H0Jg+D\t\t\u0013~+\u00041";
      m[67] = "Ugl\"^I\u0013c<v#IIm&\u007f#\u001cLfb*\u001aEUf\"\u0012";
      m[68] = "\u0010xnI\u0002k\n\u007f)H\u007f3]9S\u001c<7\u001ajK'20IWt16i\u0017z_\u00058\u0017\nxs\u0016;(3Ou!\u0003-\u001c{q!-7!xs\u0018F$,hl'\"\u00104KtI\u0013\u001a/R|(\u0002j\tod\u0017\u0012\u0007@Wj\u001d-.,v(5\u00157,YII\u000e\t3UU'<\u0018HiLx\u0016l\t%%\u0013\u0002=\u001fl\u0015C\u0015l\r\u007fd\u001c\u00124\u0010\u0015";
      m[69] = "VqK9X\u0014Ex\u001b>e\u0001Ti*;_\u0016\t%A/\u000e\u0000@\u0015";
      m[70] = "U\u0007FP=\u000eUQ\u0002CR\u0012\u001fZUA.\u0012o\\GC=\u001cS\u000eSMh\u007fQVR\u0003jF\bORCR";
      m[71] = "a3^S:%lw\u0002]\u00052,b \u00009-^2,c:\u0005;\u0005\u001cT}1Z\u0015]bZ\u0014^\u0003_dB\u000bMw?\u007f`)m3)bb\u001d|\u001c*Su\u0016PtXj>\u0011J%\u000eTo\u000b?\u0012\u0007t?\r>7#\u000bC\u0019Z3\u0019d_\r} ){xmf~ Jdj~?!\u0006u\tR0\":;6lq]\u0003b/l1e";
      m[72] = "))G\u00054d(xTCO`5>p>\u001enK/J\")dyqE\u001e.xWCu\u001b\u0003\u007fE|\u0010\u00132?UYu\u0002\u0003ca{T\u0001\u0006NvWUE.yd@\u0014\u0003vzr@\u001d!*@RCnF\u0014y&oM!%h^I]'\u001f\\Cwj\u0015,WbWK'3^wlWApCSsi~\u007fff)\u0017\u0007v<|+,O*he/S\u00125xx\u0012\u0017\u0014uyscH\u0013-d\u0019";
      m[73] = "a\f\b\u001f\tHh\u0003\u0004\u0002hWz\u0019e\u001f7w|@`(4hB\u0015_/\u0006mP\u0001V\u001b4}] Y>\u001ahh;b:+i83]S\u0004RL\u0016A<\nQ>\u001b\u0003#7n9;\u0007(5ReDS$\u0006aZ\u0010\u0004:UJK\u0002F\u0010Q\rO\u0017|/\f~{\u0001g\u0010\u0004[@'v/\u0012Kz\u0018Jb\u0006\b?\u001d]\u001c\u0011^d\u00068\\\t]>D\u0001\u0005\u0010]~|";
      m[74] = "9\b\bh\u00013k\bL)16/SPtMM9@JzRqkTD/1!9\u0004Il_|4VX\u0015";
      m[75] = "\u001a5\u0019>%f\u0015%\u0003:_oXg=--h+(\r.\u001dT+s5-%5Hz\u000b\u0019\u001256-\u000e\u0015\u0003m9\u0001)&\u000ea\u0019\u0002=t.wO\u000b?#.KJ\u0016_''z\u0018t \u000b\u0018t$\u0006%\u00032A/$)\u0019=z2 .=8h\u00184\u001cz0j4\u0004\r)42M0=\u0000bJ+\u0016\tD60\f{T/\"a\u001a2d-erD{\u000f94d\rKZ%35Lr\u0003<3ut";
      m[76] = "\u0013p}2=}\u000eyiqRuR6m~5l2BR}\u0010H\u0004GQQh-'@hf\fa'vhN\r\u007f\u0014vKM,,\u0012PvF\u0018@\u0005z,^*{\u0011Txk.n<zrvoj8f*4/*\u0002B-P*]\u0006a-@\u0016k\u0014frb<Z:sJ5\u0017AC%zt?~\u000fWE\u000f9i\u0001ut3k}\u000f \u001713|A\".h*|\u0001\u001a";
      m[77] = "\u0005\u000e^\u0013x\t\u0006[\f\u0017DQ\u0019;Z\u001e+T\u000f\u000b=J.\n\u001e\rL\u0015)R\u0003g";
      m[78] = "\u0004\tb -:]\u000e!|\u0011&LH\u0005P@(2Y?Lw\"\u0000\u00070pp>.5\u0000u]9<\ne}ly,/\u0000l]%\u0018\r!oX\b\u000f! +p?\u001d6am(<\u000b6hOt\u0006+5\u001b(J?_\u00198O{.'?(IA\u001a:\u0001\u001f{r\u0011\u001b!>Im\u0018\u000e\u001a\"/.\u0005*\u0005\u001c\u0010z:\u001f\u000b:,(.\u0011^Yy+;PT2mz-\u0019dgq}|X]>h}<`";
      m[79] = "_\f@I~\u0003D\t\u0004\u0010\u0007\u001bMb\u0003\u00136F\u001d\u0006\u0000\u0013~\u001a!";
      m[80] = "\u0005hmWj\u001c\u00100hV\u0001\u001a\u0011usAm(E1,\u001b<\u007f\u0006`#YjBLi*\u001d\u0001";
      m[81] = "b\u000eP[\u0017LwSA\u000bq\u001ft\u0015c\u0006\u000b\f\u0019\u0000\u0001\u0019A@r\u0014P\u000f\bp";
      m[82] = "\u0013:2N\u000f0C'7L}8\u00114c\f\u0006/|#4\u000eMr\u00177e\u0018\u0004B\u0015pvFM)\u0001!`\u000f}";
      m[83] = "S\u001dD\tal\u0016\u0014\u000e\u001c\\bB\u0001OH\u0005GRi\u0004\u0015:j\u001f\u001cF\u0018\u0005h2W]*\u001bv\u0002oy6#D%u}43Z\u001f\u001dg4\u001aG\"U]L\rCVw\u0000,-]\u000fQr'5=?Tz.mE2\u0016\u000f\u0011df\u000bQ\u0003\u000b&bT\u0017s\u0011\u001bm2\\\u000e\u0013\u0015[3\u0014]\u000e1;\"bDub>\fLXNl<\u0010O?\u001cf\u007f^\u001dT\b7i\u0017-\u0001\u001408V\u0014X\r0xn";
      m[84] = "\taG0lC\u001ah\u00177QX\u0000n\\64T\u0000yo==v\u000by&2kAV5M&:W\u001f\u0005";
      m[85] = "m\u00178q_Ag\u000e9r4Oi\t(vX}8Hw*\b*n\u001fxi\u0005Dn\u000e+i4";
      m[86] = "d\u007fS\u0000\u00150koI\u0004o9&-N\u001f\u00001u\u007f_\b6'fMU\u0011V=GoS\"43L}Q;\u000b$LQo3S\u0006GsJ\u0002_1@GJ R;kB\u001f%\u0013\u000eN|\u0015\u001a\u0016&ID\u0012A>\u0003:?P6%\u00183SK\u0000\u000e=rMg5+\u0010k`M7.\u0018`OB+V<MDOz\u0006fr1\u001e\u0011\u00127dx.A\u0005fvk_\u001e\u0002>k\u0001";
      m[87] = "[4\u00139c?\u000b)\u0016;\u00117Y:B{j ~5SljM]~W1!&I/Ax\u0011$\u000e<\u001f1z0_*V\u0001";
      m[88] = "p}\u0004)[F\u007fm\u001e-!O2/>.\u001fx}[8-~`AN;\u000f\u001fh&]\u0014\u0013N\u0017[\u007f\u00109\u0018\u0013F\u007f\u00170HHpNI\u0015cJg]\u00012pwxA\u0018jsr#a\u0016>XDd[&>@\u0016zsC\u0016`d\u007fS0\u0015pud_5\u0017[m\"m \u0003zAO?\u00102qLFx\u0007SH\u0010f3I8\\Apzyj\u0010Oqj\u0018-@Wz\u0003";
      m[89] = "VH\u000b\u001cUD\u0004\u001c\br\u000fX@\u0011\t\u001e=\u000b\u0001AnK[PS\u0018\u000f\f\u000bHXq";
      m[90] = "r\u0004B\u0013{$}\u0014X\u0017\u0001-0VrX]\u0015W#FWY\u0012Y'e\u000fa\tv5p,x.P8\u0006SOs%?A'B9Z<Y\u0012awX<d0C0Z\u0004EVG']\"a/=%LA_1@\u0018Q!F\fa0a\u001co\nm\u0014x$Z.k\u0014X5CRL\u0016x6\\\u0003\u007f\u001am(tihrdJ\u000f\u0002|#r\u0003?\u0000;0,JT\u0014j&ez";
      m[91] = "/Rl\u0018I\u001c/\u0004(\u000b&\bx\u001et\u0013J:,_(N&V\u007fXh\u001eW\tx\u0000ut";
      m[92] = "M\u0012\u000fr~5^\u001b_uC#O\u001d\u0014t&\"D\n'\u007f/\u0000O\nnpy7\u0012F\u0005d(![v";
      m[93] = "S#\u00167@GQ$\u000f.+L@f$\u0001[EV\u0004\u0014%\u0017Y\u00115?\u0019a[\u0017\u000589sj\u000e\u000f?\u0017\u001bx\u0007rV\u001cEM*zV<`V/0\u0006\u000eGq+\u0012;\u0016HmW.[!q\u0016\u0016\u0003\u0004\u001bPo\u0016s8\u0018[@\f\u000f\u001ad\u001bb+\u000b#dbx>wX\fPj\bw\u000f7aG3r\"\\\u0010CV6\f-OD\u000e+f";
      m[94] = "-%7\t2\u001a'it\nRI:+L\u0014)Z\u001e;`\t?],Wn\u0017m\u001e3;1\u001akFW";
      m[95] = "ryJW4\u0010x`KT_\u001evgZP3,'+\u0000\u0006a{bzDF4\u0018w\"AG_";
      m[96] = "L7Pni~\u0013:V6\rlG7\u0012;J|.:U.=\"E.\u00048t\u0012L7Pni~\u0013:V6\r";
      m[97] = "\u0018t-L\u00141A{~Mf9\u0019.9w\\hFrA\u0019W7\u0011\" ^\u0007/\u001aK";
      m[98] = "g]rh\u000eJq]b vXg=pk\u0017BofnuI\u001cd\n1xOD\u0000";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FastLatency";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Resolves your ping faster than the vanilla game method.\n\u0001The FastResponse setting may cause packet kicks.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "\u0001ms";
   }

   static {
      String[] var29 = new String[]{
         "(5\u00ab\u0087\u00b5K\u00d83\"\u00f6\u00d0\u00c6\u00cdy&8\"I\u00e1z\u00ca",
         "\u00edY\u00ef",
         "\u0087\u00c2^y\u000b\u0094\u000f\u00c8\u00d8\u0089\u00899'\u009e\u0098\u0093:\u00a3\u00d6g\u00feI\u008c\u00df",
         "\u00d0{\u00e7V\u00adQ\u0004\u0002\u0014\u00eaX",
         "\u0016rloMV\u00c7\u0090\u00c1\u0082\u00a7CY\u00e4\u00b19e\u00d1",
         "\u00a0\u0017\u007fD\u009e|WD\u0003\u00ec+\u00be\u0095,\u00fe\u00c8\u00cf:z\u00aa\n\u008cx\u00e9\u0087\u00d4\u00b8\u00d6\u008c\u00d1\u00fc\u00ed\u00d3\"?\u00fb\u00a2\u00a9p\u00fa&\u00df\u0005\u00d1\u00e5\u00dc\u0094{6.rd\u00db\u008d\u00d7S\u0010uK\u0015,-\u00c0X!D\u00bb\u00e3\u00ce\u000e\u00c90\u00ff;E&\u00c1y\u00ab\u00bbV\u00f4,\u00db<\u0016\u00b2\u0087,\u00ce;\u00e4\u00de\u00d9\u00c6\u001d\u00b2\u00d1\u00bf\u00ab\u00ba\u0010x~'",
         "\u00afN[\u00e8\u00ab\u00a6\u001b\u008eZA\u00d01!\u00ab\u00f2\u00c8\u0088\u0091\u00af!N\u0081\u009a\u00c6"
      };
      e = var29;
      String[] var30 = new String[7];
      f = var30;
      long[] var31 = new long[]{
         8131471619040321661L,
         -8282771924809495423L,
         -4574163026543028493L,
         7701238358102505475L,
         -1905447965592164188L,
         5445229954098018223L,
         90719815993433788L,
         -6499668323886724145L,
         -264669750022970434L,
         -186926620583557786L,
         1664964606146302109L,
         -3796972299343653389L,
         -837184186257013025L,
         -5143183234255331191L,
         -4373996504848648958L,
         3495870883427032746L,
         -5456971721927652204L,
         -1081299939088784648L,
         2367308593759808034L,
         783721298446383560L,
         633042522390758202L,
         -8530877077085897007L,
         8113171196954564981L,
         -2988811991492703619L,
         -9058474145662034833L,
         -5635475547191011020L,
         6367185125345796652L,
         -4761577854031621896L,
         5531615661680220973L,
         5573807616936745099L,
         -3707964499535319370L,
         5027962458260723974L,
         -4331768994053441268L,
         3504530187745154141L,
         -587731202952284910L,
         -7218583043078906132L,
         -8059917410342275362L
      };
      g = var31;
      Integer[] var32 = new Integer[37];
      h = var32;
      long[] var33 = new long[]{
         693487874211714931L,
         6575836526034484338L,
         724259015704366291L,
         3457984064524743111L,
         627844330516422529L,
         241065446684902599L,
         6799407531281562364L,
         3793178689511216658L,
         7895706850526563933L,
         9003735211620309796L,
         553465258999156068L,
         499923080382851931L,
         207451688409473596L,
         7908758040578243619L,
         986829131059914152L,
         562253949297910005L,
         300122926476294682L
      };
      i = var33;
      Long[] var34 = new Long[17];
      j = var34;
      Object[] var35 = new Object[]{
         "f\u000e)\u0013\\df\u000e>OPk|E>QP~{4l\b\u0007",
         long.class,
         "T\u0005=WWE_\n,\u0018*PM\u0010.[",
         "\"h<6|c\"h+jpl8#+tpy?R{)!",
         boolean.class,
         "1\u001bQ)\u001f,:\u0014@fw,4\u001bS",
         float.class,
         "#\u0019>Go0-\u0010yOh+`\u00114\u000e\\\u0007\u0006/EYtj\u00020b\u001c\\3\u001f.~\u001dS\u001b\u0014=f\u0019p7\u0014\u0005QY6\u0018\u0004HTSA<(\u000bWSb\u000f;0(pW\u0005\u00142(l5\tv5@\u00195\u001d4\n)AE\u0007\t(AI4\u0005<2HCe/7&WNb(\u0003\fq[l/\u0000:|G_",
         "z\u001dq\u001cM\u0007z\u001df@A\b`Vf^A\u001dg'7\u0007\u0019X",
         void.class,
         "BC\r\u0002:xLJJ\n=c\u0001K\u0007K<S\u0019h\u0011\u0019\u0003~`\u0014s\b\u0018BUK@  AKDy_\u0016/M`v\\\u0002C\u0017vd\u000e8zUOk6\u0017\\aWlZ\u0017\\a\\\u0014\u000b7 \u001e\u0014a:kscbL\u000e)@ioOV#&USI\u000b\u0001Xc\\a9'\u007fbA\u00165\u0017C\u0016Up\u001a\u0005",
         "0*\u001d__\n>#ZWX\u0011s\"\u0017\u0016|=\u0010\bavb(<\u0006We\u0002\u0012+\u001bFhl\u0016i\u001eVe\u000e4\t(yE}\u0010??D\u0003n\u0013><Dk\u0004&5}ut@$;7tsE\u0003\u001c8\u0005\u0004t'\u0004\u0006G@\u0005])\u0005j[W,\u0016\u001afvt*\u0019\u0016r\\c\u000f\u0017+Dg\u0000&\u0019}\u0001Bx",
         double.class,
         "\u0016\u0015gfhi\b\u001d})%s\u0012\u0017du4y\u0012\u0000?S/q\u0019!\u007fn2",
         int.class,
         "*f\u000e\u0019Lo*f\u0019E@`0-\u0019[@u7\\L\u0004\u0015",
         "{-\u0014\u000f$\u000b{-\u0003S(\u0004af\u0003M(\u0011f\u0017V\u0015{",
         "\u0004'(b\u0013\u0018\u001a/2-^\u0002\u0000%+qO\b\u00002pFE\b\r3*lO>\u000b4(j^\b",
         "\u001d?j'Z_\u00160{h&F\u00190}$\u0018V",
         "\u0003)l+[\u001d\u001d!vd\u0016\u0007\u0007+o8\u0007\r\u0007<4\f\u0000\u001c\u001c:\u007f",
         "|vkq>(r\u007f,y93?~a8g\u0010_I1Fd&Ty|kd~#!-w\u001b={c\u0011R\u0001(\"V\r[\u001f7ct6R$.h^\t\u007f>\nKc.i\r)){uoc/U\u007fwM6\u0012eG\u0003(\u0016,^p!l\u0011uK@\u001dY\u000f\u0017XK|Z\u001e\f^+s{&?||\"U3",
         "\u0005[/#W}\u000eT>l6s\u0005_:6",
         "\"\u001a{/\u00119,\u0013<'\u0016\"a\u0012qfH\u001a?0:\u00066o#/\u000f\u0011\n\u0005\u001a\u0011m\u0018\u000b\u001e\u0006>,\u0000\ff!<7\u0017\u0010\u0013.M\"2\u0012\u0015\u001c2\r\bA\u001c\r\u0015\u0006*>\u001b\u001d\u000b!*\u0015\u001f;\n\u0016'\n'*\u0005\u0019*/%\u001cO;\u0000\u0010?{0\u0000u2\u001d\u0017\u001a\u0012p(\u0010\u00152\u0017\u0014\b%8\u000f\u00075:",
         "\u001d|\"W#3\u0003t8\u0018n)\u0019~!D\u007f#\u0019izWy)\u001at7\u0018L2\u0018p=UD(\u0003x3S\u007f",
         "K?J9\u0007`@0[v`bU;[=[",
         "3\f72\u001aa=\u0005p:\u001dzp\u0004={6M),|388\u0011\u0004\\l\u001fI1\rH9=6h.}4\n_,^n+F`<\u001aq\t:K\u0010\u000f\u007f\u00181A\u001c^l51A\u0006-~5\u0012]-\bM\u00182Y\u001b\u001epg>G\u000f\u000br\u001e99l\u000eq\tEW*9S3\u0014hj<.\u0012?k\nP\\\u00122",
         "`g_VJ,nn\u0018^M7#oU\u001fw{yE tO-<KCXy1ZC\u0006]Y$\u007fiIRl\b;UHOk\u0017Ts8Np\fzE?hy\u0011fCHq{/Jx=op!4u\u001e\tG:uP\u0012B\u00105^C\u0019Hf{cd\t}f2oi'YOs^NB]s-\\s\u001abw",
         "/MaUp\u007f!D&]wdlEk\u001c(]\u0014Z|]SJ%p;uOz#\u0010\u001bzI&!@\rakh\u0001\u001f\u000e\u0001\\j\u0007L\u0019Kt|7}\u001a}\u007fvp\u001c\n\bwa.\u0019,Ku'3\u001c\u001bt,R0exPkG\u000b\u0019+A^d\u000em\u001fJ`W\u0015d=jtttL\"}vx\u0006\u00107\u000fp",
         "Ch\u00030m~Hg\u0012\u007f\u0010f[`\u001b6",
         "\u001d!V \u0015Y\u001d!A|\u0019V\u0007jAb\u0019C\u0000\u001b\u00108O\u0000",
         ">\u001e\u0011#)70\u0017V+.,}\u0016\u001bj\t.\u0011\u001c\u0007\u00048\u001f&7q\u0002w\b\u001f\u0014k\u0001/\u001a2\tT\u00046o13\u0007\u000f\u000f\u001d+2o(\u0017\u0015k4\t(\u0007`\u0004\ng\u0004p(\u0015/j4)\u0002d\u0010];\u0015j>9K\u0002\u0015\u0017 KT:\u0007\u0001\u001eIT\u0005'9\n\u0016R\u001a\u0011\u000b<7\u0006\u0003\",=M]v\r",
         "8\u0013iJ\u007f/8\u0013~\u0016s \"X~\bs5%)+W%u",
         "N;\r-\u0019!@2J%\u001e:\r3\u0007d\u0003!t?T%\u0013v\u00126U\u0017&yM\u000ew4\u0005\u000fanG9\u0007\u0002\u001b,P6\u001c+J\u0016\u00120\u0019}o\u001ct\"9 \u0012gEsA\u0004J-s\u0001'\"p'y3\u0000\u001cM<n'\u001d/zo\u0010x(y\u0015\u0010eq(\u007fz/v\f\n<K\u0013V4\u0005\u001a\u0017<\u0011&H",
         "P\u001d/TQuP\u001d8\b]zJV8\u0016]oM'iC\u000e/",
         "?_Cy\u0003=4PR6y9'QByO=0",
         "/~\u0002\b~p!wE\u0000yklv\bAVOq*n#\u007f}\u0010#b '|,LU\ry,7\"X)@|\u000ewN7sswsgSmQ,wH\u001d#K\u0001tN\u0017\")\ttT\u0001yt\nVb7yjz.]\u0002]*!P\u001b5\"/3H\u001b/TozZC$El\u001aoA&r+uw\u00143O",
         "o>srgg`++@&jn:q",
         "%9BB\t< v}MW ;\u000b@QB4\"",
         ".t\u0019\u001a6\t.t\u000eF:\u00064?\u000eX:\u00133N_\u0001hU",
         "\u0018J,K\u000bL\u0017_tyJA\u0019N.kAF\u0000N)Y",
         ",\u001d!r\u0018j#\byZXa2=3wDa5\u000f",
         "\u00047f\u0013#c\u000b\">;ch\u001a\u0005\u007f\u0011fh\u001a\u0017t\u0016\u007fh\u001d%",
         "\u0011Z\u0003MLm\u0011Z\u0014\u0011@b\u000b\u0011\u0014\u000f@w\f`ET\u00134",
         "=X \u0015\u0010a#P:ZkA\u001e}",
         "a\u001f\u0014<[\u0013a\u001f\u0003`W\u001c{T\u0003~W\t|%W&\u0000",
         "FVn:\u001f\tOXms\\\u0007PMkx\u001b\u0004\u000b~by\u00176WVe}\u001e\u0003",
         "\u001e4?/10\u001e4(s=?\u0004\u007f(m=*\u0003\u000e}5l",
         "ZT-D\u0010\bZT:\u0018\u001c\u0007@\u001f:\u0006\u001c\u0012GnkSKQ",
         "xBJbC^/\u0007In~_?\u0002\\>\u0018H\u001e\u0019C>;U&\u001cG(~\rs\u001dI:\u001fJ#\u0005BS",
         "\\\u000e\\e[3\u001a\n\f1&7I\u001f,3^%X8\u0011/K1Ac\u0015/E&T\u0003\u0014*K4$",
         "c\n\u0004voho\u001b\u0005,\u00046s\f\u001ewh\u0004!KE,\u0004-pN\u001fi}6u\nF\u0010",
         "*pNF\u0006cxd@\u0013e%<o1\u0017\u00043~1\bN\u001d3>\t",
         "|-+,~+f*l-\u0003s1l2`;SW\t4EzFP\u0004\u000frD)Y:/c;IG?ar`.$\u000e\u000b$Mlt2\r\"XfV\u001e\u001bW]J&9?t:LV\u001f\"`cwb\u001fhDl/C\u00046rE(t?,p2ID<!\u007fdGs;.TS*M;>Qd(A96\u001d=/\u007f!7&3-c\"Pt9n-p;`hxd@kw9jw14paw\u001d",
         "eR\u001bl<\u000el]\u0017q]%AZz@<\u001cjA\u0016K`N{btUb.\\EOj8O8bLc,O\\b\u0011q\u0014,t|{,\".LoBz \u0013G\u001cA-\u0013\u001aKEdk\u0011\r\\MvM\u0005\fZr\u001a[\u0019\u0012E\u001dIk/\u00199aLL\r1k\u001bzJ\u001d\u001cOe[(\u001d\u0007enk\u0011dF`MBp#\u0016xF+xg\u000f5\u0012@l6\u0019|\"",
         "H1r/lXDu\u007f,QS@v{'=a\u00164*}i6D0cpa]Pau9Q",
         "0l\u007fX>\u000b?|e\\D\u001d3io^DY?~=\u001a}\u0000&~}\"",
         "|7\u0015\\?Oc}\u0004YCG5`;Z\u001d\u0019p,\u001a\u001fz\u001fv+\u0012@\fcc/7R\u0011FE\u000e\u0014n\u001dAA&\u0014|rZk=\u0017r\u0019\u001b!24]s\u0018p\b\u001c`\u001aI!qLM\u0004f@\u000f\u001ff?{p\u0016<\\rzRt\u0017e9ez/\nH%oA&=\u0018;lk),F\"\u001bk\u001d:\"}\u001b{-\u0011\u0019s\u0019g.v",
         "\u0016g\u0001\"%\u0015\u00176\u0012d^\u000eK'\u0007%^\u001d\u001c$Zi5\tM2\u0013Y`\u0015JcR`9\fJ#j",
         ">1C\u001czI;3NXC]%1W7y\u000f\u007fd/\u001dx\u0007~hK\u001exO\"T",
         "f\u0013\b=%)sN\u0019mCzp\b*k/op\u000f\u0018\u00079g&\u000e\u0003;3+e\rc",
         "f-YM\bB{$M\u000eg@f;m\u0019\u0003RfG]IYNn9J\u001f\u0002U\u000b",
         "\u0010 \u0001\"Bz\u001a9\u0000!)t\u0014>\u0011%EFCrN{)lBsM~MoB;\u0011BV/\u0012;\r=SuC q",
         "\\7kA-xZ'4ULvR1:K D\u0006tg\u0015s\u0013\u0006|?C%rA,'HL",
         "v\u0005\fB\u0004\u0016~\f\u001e\u0014n\u0003kA\u0010B\u000218\u0005N\u0018RfdYO\u001d\n\n;TIEn\u0016>A\u0017O\u001e\u001e7SA%",
         "\u0001[u\\\u0001Z\u0006Av\u001ahV^C!\u00186Q^Y%dTDA\u001fu\u0003\u0003SX\\H",
         "#\u0017O+M@f\u001e\u0005>pN2\u000bN&\u0017WR\u007fq%2sdzr\tJ\u0016G}K>.ZGKK\u0016/DtKh\u0015\u000e\u0017rmU\u001e:{eG\u000f\u0006\b@qi[3\fU\\GQ.MQX[\tl\r\u0011b\u007f\u000e\b\bff\\\u000e\u00184Pt[Q:\u001eaZNim5z#\u0018Y,\u001dEojfWN\u0012|FSl@\u0010`E4i\u0011G!\u001f\r0\bGa'",
         "_N\t|=\u0017P^\u0013xG\u001e\u001d\u001c\u0005o\u0005\u0001i\b4C\u0016$vV+w\u0015$Ww\u0004Fv\u000bc^%b\u0017\u0001\u0000Y9K\u001b\u0017\u000bY*|}K\\J\r=\f2q]1@!\u0019nY*v\u001b\u001bNH\u001dAzAQa;H\u0018:c}JA\u001d\u0003v\b3v\u0000\t\u000ehHA6'\u000f^/txFXO+\u0006,\u0002N_\u0017:~\u0016@\nto}\u0003\u0001\u0000\u001f{,\u0015H0Jg+D\t\t\u0013~+\u00041",
         "Ugl\"^I\u0013c<v#IIm&\u007f#\u001cLfb*\u001aEUf\"\u0012",
         "\u0010xnI\u0002k\n\u007f)H\u007f3]9S\u001c<7\u001ajK'20IWt16i\u0017z_\u00058\u0017\nxs\u0016;(3Ou!\u0003-\u001c{q!-7!xs\u0018F$,hl'\"\u00104KtI\u0013\u001a/R|(\u0002j\tod\u0017\u0012\u0007@Wj\u001d-.,v(5\u00157,YII\u000e\t3UU'<\u0018HiLx\u0016l\t%%\u0013\u0002=\u001fl\u0015C\u0015l\r\u007fd\u001c\u00124\u0010\u0015",
         "VqK9X\u0014Ex\u001b>e\u0001Ti*;_\u0016\t%A/\u000e\u0000@\u0015",
         "U\u0007FP=\u000eUQ\u0002CR\u0012\u001fZUA.\u0012o\\GC=\u001cS\u000eSMh\u007fQVR\u0003jF\bORCR",
         "a3^S:%lw\u0002]\u00052,b \u00009-^2,c:\u0005;\u0005\u001cT}1Z\u0015]bZ\u0014^\u0003_dB\u000bMw?\u007f`)m3)bb\u001d|\u001c*Su\u0016PtXj>\u0011J%\u000eTo\u000b?\u0012\u0007t?\r>7#\u000bC\u0019Z3\u0019d_\r} ){xmf~ Jdj~?!\u0006u\tR0\":;6lq]\u0003b/l1e",
         "))G\u00054d(xTCO`5>p>\u001enK/J\")dyqE\u001e.xWCu\u001b\u0003\u007fE|\u0010\u00132?UYu\u0002\u0003ca{T\u0001\u0006NvWUE.yd@\u0014\u0003vzr@\u001d!*@RCnF\u0014y&oM!%h^I]'\u001f\\Cwj\u0015,WbWK'3^wlWApCSsi~\u007fff)\u0017\u0007v<|+,O*he/S\u00125xx\u0012\u0017\u0014uyscH\u0013-d\u0019",
         "a\f\b\u001f\tHh\u0003\u0004\u0002hWz\u0019e\u001f7w|@`(4hB\u0015_/\u0006mP\u0001V\u001b4}] Y>\u001ahh;b:+i83]S\u0004RL\u0016A<\nQ>\u001b\u0003#7n9;\u0007(5ReDS$\u0006aZ\u0010\u0004:UJK\u0002F\u0010Q\rO\u0017|/\f~{\u0001g\u0010\u0004[@'v/\u0012Kz\u0018Jb\u0006\b?\u001d]\u001c\u0011^d\u00068\\\t]>D\u0001\u0005\u0010]~|",
         "9\b\bh\u00013k\bL)16/SPtMM9@JzRqkTD/1!9\u0004Il_|4VX\u0015",
         "\u001a5\u0019>%f\u0015%\u0003:_oXg=--h+(\r.\u001dT+s5-%5Hz\u000b\u0019\u001256-\u000e\u0015\u0003m9\u0001)&\u000ea\u0019\u0002=t.wO\u000b?#.KJ\u0016_''z\u0018t \u000b\u0018t$\u0006%\u00032A/$)\u0019=z2 .=8h\u00184\u001cz0j4\u0004\r)42M0=\u0000bJ+\u0016\tD60\f{T/\"a\u001a2d-erD{\u000f94d\rKZ%35Lr\u0003<3ut",
         "\u0013p}2=}\u000eyiqRuR6m~5l2BR}\u0010H\u0004GQQh-'@hf\fa'vhN\r\u007f\u0014vKM,,\u0012PvF\u0018@\u0005z,^*{\u0011Txk.n<zrvoj8f*4/*\u0002B-P*]\u0006a-@\u0016k\u0014frb<Z:sJ5\u0017AC%zt?~\u000fWE\u000f9i\u0001ut3k}\u000f \u001713|A\".h*|\u0001\u001a",
         "\u0005\u000e^\u0013x\t\u0006[\f\u0017DQ\u0019;Z\u001e+T\u000f\u000b=J.\n\u001e\rL\u0015)R\u0003g",
         "\u0004\tb -:]\u000e!|\u0011&LH\u0005P@(2Y?Lw\"\u0000\u00070pp>.5\u0000u]9<\ne}ly,/\u0000l]%\u0018\r!oX\b\u000f! +p?\u001d6am(<\u000b6hOt\u0006+5\u001b(J?_\u00198O{.'?(IA\u001a:\u0001\u001f{r\u0011\u001b!>Im\u0018\u000e\u001a\"/.\u0005*\u0005\u001c\u0010z:\u001f\u000b:,(.\u0011^Yy+;PT2mz-\u0019dgq}|X]>h}<`",
         "_\f@I~\u0003D\t\u0004\u0010\u0007\u001bMb\u0003\u00136F\u001d\u0006\u0000\u0013~\u001a!",
         "\u0005hmWj\u001c\u00100hV\u0001\u001a\u0011usAm(E1,\u001b<\u007f\u0006`#YjBLi*\u001d\u0001",
         "b\u000eP[\u0017LwSA\u000bq\u001ft\u0015c\u0006\u000b\f\u0019\u0000\u0001\u0019A@r\u0014P\u000f\bp",
         "\u0013:2N\u000f0C'7L}8\u00114c\f\u0006/|#4\u000eMr\u00177e\u0018\u0004B\u0015pvFM)\u0001!`\u000f}",
         "S\u001dD\tal\u0016\u0014\u000e\u001c\\bB\u0001OH\u0005GRi\u0004\u0015:j\u001f\u001cF\u0018\u0005h2W]*\u001bv\u0002oy6#D%u}43Z\u001f\u001dg4\u001aG\"U]L\rCVw\u0000,-]\u000fQr'5=?Tz.mE2\u0016\u000f\u0011df\u000bQ\u0003\u000b&bT\u0017s\u0011\u001bm2\\\u000e\u0013\u0015[3\u0014]\u000e1;\"bDub>\fLXNl<\u0010O?\u001cf\u007f^\u001dT\b7i\u0017-\u0001\u001408V\u0014X\r0xn",
         "\taG0lC\u001ah\u00177QX\u0000n\\64T\u0000yo==v\u000by&2kAV5M&:W\u001f\u0005",
         "m\u00178q_Ag\u000e9r4Oi\t(vX}8Hw*\b*n\u001fxi\u0005Dn\u000e+i4",
         "d\u007fS\u0000\u00150koI\u0004o9&-N\u001f\u00001u\u007f_\b6'fMU\u0011V=GoS\"43L}Q;\u000b$LQo3S\u0006GsJ\u0002_1@GJ R;kB\u001f%\u0013\u000eN|\u0015\u001a\u0016&ID\u0012A>\u0003:?P6%\u00183SK\u0000\u000e=rMg5+\u0010k`M7.\u0018`OB+V<MDOz\u0006fr1\u001e\u0011\u00127dx.A\u0005fvk_\u001e\u0002>k\u0001",
         "[4\u00139c?\u000b)\u0016;\u00117Y:B{j ~5SljM]~W1!&I/Ax\u0011$\u000e<\u001f1z0_*V\u0001",
         "p}\u0004)[F\u007fm\u001e-!O2/>.\u001fx}[8-~`AN;\u000f\u001fh&]\u0014\u0013N\u0017[\u007f\u00109\u0018\u0013F\u007f\u00170HHpNI\u0015cJg]\u00012pwxA\u0018jsr#a\u0016>XDd[&>@\u0016zsC\u0016`d\u007fS0\u0015pud_5\u0017[m\"m \u0003zAO?\u00102qLFx\u0007SH\u0010f3I8\\Apzyj\u0010Oqj\u0018-@Wz\u0003",
         "VH\u000b\u001cUD\u0004\u001c\br\u000fX@\u0011\t\u001e=\u000b\u0001AnK[PS\u0018\u000f\f\u000bHXq",
         "r\u0004B\u0013{$}\u0014X\u0017\u0001-0VrX]\u0015W#FWY\u0012Y'e\u000fa\tv5p,x.P8\u0006SOs%?A'B9Z<Y\u0012awX<d0C0Z\u0004EVG']\"a/=%LA_1@\u0018Q!F\fa0a\u001co\nm\u0014x$Z.k\u0014X5CRL\u0016x6\\\u0003\u007f\u001am(tihrdJ\u000f\u0002|#r\u0003?\u0000;0,JT\u0014j&ez",
         "/Rl\u0018I\u001c/\u0004(\u000b&\bx\u001et\u0013J:,_(N&V\u007fXh\u001eW\tx\u0000ut",
         "M\u0012\u000fr~5^\u001b_uC#O\u001d\u0014t&\"D\n'\u007f/\u0000O\nnpy7\u0012F\u0005d(![v",
         "S#\u00167@GQ$\u000f.+L@f$\u0001[EV\u0004\u0014%\u0017Y\u00115?\u0019a[\u0017\u000589sj\u000e\u000f?\u0017\u001bx\u0007rV\u001cEM*zV<`V/0\u0006\u000eGq+\u0012;\u0016HmW.[!q\u0016\u0016\u0003\u0004\u001bPo\u0016s8\u0018[@\f\u000f\u001ad\u001bb+\u000b#dbx>wX\fPj\bw\u000f7aG3r\"\\\u0010CV6\f-OD\u000e+f",
         "-%7\t2\u001a'it\nRI:+L\u0014)Z\u001e;`\t?],Wn\u0017m\u001e3;1\u001akFW",
         "ryJW4\u0010x`KT_\u001evgZP3,'+\u0000\u0006a{bzDF4\u0018w\"AG_",
         "L7Pni~\u0013:V6\rlG7\u0012;J|.:U.=\"E.\u00048t\u0012L7Pni~\u0013:V6\r",
         "\u0018t-L\u00141A{~Mf9\u0019.9w\\hFrA\u0019W7\u0011\" ^\u0007/\u001aK",
         "g]rh\u000eJq]b vXg=pk\u0017BofnuI\u001cd\n1xOD\u0000"
      };
      m = var35;
      String[] var36 = new String[99];
      var36[1] = "java/lang/Long";
      var36[4] = "java/lang/Boolean";
      var36[6] = "java/lang/Float";
      var36[9] = "java/lang/Void";
      var36[12] = "java/lang/Double";
      var36[14] = "java/lang/Integer";
      n = var36;
      Identifier[] var10000 = new Identifier[4];
      String var25 = "minecraft:adventure/root";
      var10000[0] = Identifier.of(var25);
      String var26 = "minecraft:husbandry/root";
      var10000[1] = Identifier.of(var26);
      String var27 = "minecraft:nether/root";
      var10000[2] = Identifier.of(var27);
      String var28 = "minecraft:end/root";
      var10000[3] = Identifier.of(var28);
      m$$j8hB96WjhvI3waBHSTE9YsUa6SVr4imn5lhhcD0kUdqXUALhTfC7F9SkNQuYledFik23HTdcwsmFnaWoTZZ05QnWgtfeGQRUF = var10000;
   }

   public enum MioEnum0036 implements MioContract1193 {
      OLD("Old"),
      ALTERNATIVE("Alternative"),
      VANILLA("Vanilla");

      private final String m$$a9AOad64zIlXUj0pRBkc9w1KWv2Dq5RZlfdGwimFxfK6GOizFVSkXKWrPwMHbbCK9k9qIUNSOIa8F0ZA8CNi9DjSvaljzd56f;

      MioEnum0036(String var3) {
         this.m$$a9AOad64zIlXUj0pRBkc9w1KWv2Dq5RZlfdGwimFxfK6GOizFVSkXKWrPwMHbbCK9k9qIUNSOIa8F0ZA8CNi9DjSvaljzd56f = var3;
      }

      @Override
      public String getName() {
         return this.m$$a9AOad64zIlXUj0pRBkc9w1KWv2Dq5RZlfdGwimFxfK6GOizFVSkXKWrPwMHbbCK9k9qIUNSOIa8F0ZA8CNi9DjSvaljzd56f;
      }

      // $VF: synthetic method
      private static FastLatencyModule.MioEnum0036[] m$$eHbmCj0ChS5uYSEksKNli6Y2ak27Pn8eGtERcRHyqtDrduPCBkNE2MRSvWbIcBkBWS1F7gKWUxgbq4EwLCawcaUZCCB9hDNbG() {
         return new FastLatencyModule.MioEnum0036[]{OLD, ALTERNATIVE, VANILLA};
      }
   }

   public enum MioEnum0037 implements MioContract1193 {
      NONE("Normal"),
      FAST("Fast"),
      IMMEDIATE("Instant");

      private final String m$$EFaKYP4Kz6uQviDbPja8ltsEr8A5c8PHztpVxuXk75k8MkHQoZBo09wbHx0rkz3qKzhliDtrJersjV7eqWv03v8SHINwYh1u3;

      MioEnum0037(String var3) {
         this.m$$EFaKYP4Kz6uQviDbPja8ltsEr8A5c8PHztpVxuXk75k8MkHQoZBo09wbHx0rkz3qKzhliDtrJersjV7eqWv03v8SHINwYh1u3 = var3;
      }

      @Override
      public String getName() {
         return this.m$$EFaKYP4Kz6uQviDbPja8ltsEr8A5c8PHztpVxuXk75k8MkHQoZBo09wbHx0rkz3qKzhliDtrJersjV7eqWv03v8SHINwYh1u3;
      }

      // $VF: synthetic method
      private static FastLatencyModule.MioEnum0037[] m$$01kiPfvoG7wrZ0qSCVgttQA3EK8JGOsquTpJHiNf6kv7efvhzaITvEmCFzLuxhjT4aJ6nB3iN2art823iMnodsxkfsrVJZMwU() {
         return new FastLatencyModule.MioEnum0037[]{NONE, FAST, IMMEDIATE};
      }
   }
}
