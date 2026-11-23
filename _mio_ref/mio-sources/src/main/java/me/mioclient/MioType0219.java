package me.mioclient;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Predicate;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.crash.CrashException;

public final class MioType0219 {
   private final AntiCheatModule m$$W331frcOHwh7mDzVRoGaEVOXxqWgz8rjDHvAphN3px7Te1iixl0OGlXIpT8qkY3mx0Y4JdC9cBzGn27p1UqRngYQ3M4psf1W3;
   private final Lock m$$wLQuyscpfyc2Z2gN6627bM6TMSBcrjeUxBpWiy9AmfBWOKXG1p6hrIbnPP8iw5E5bvsE8Mw0DCwFZS5QV5mVlEnmpg7BgmuU3 = new ReentrantLock();
   private final MioType0219.MioType0220 m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW;
   private final MioType0219.MioType0220 m$$ExlF1Ar4ehiu4XNPPyFB2vrn4ZADx4hNPCTQurbQd6FwtVg74serPiIAgSLXmEpuHiiETnNfNduDHm2FN9kod2ZSrpUhmUBXX;
   private final List m$$1nBLRKS5Fs4as13Ax1bQUaYR0Vr63EOZKli8K7R2bZ5M0XPU5LM07aiT8grudzfuWTwJHXo5VDafhuspyUYCHtiytHG4AKoWr;

   public MioType0219(AntiCheatModule var1) {
      String var10001 = recoveredText$0();
      Predicate<Packet> lambdaLocal5 = var0 -> var0 instanceof PlayerInteractEntityC2SPacket
         || var0 instanceof PlayerInteractItemC2SPacket
         || var0 instanceof PlayerInteractBlockC2SPacket
         || var0 instanceof PlayerActionC2SPacket
         || var0 instanceof CommonPongC2SPacket;
      short var4 = 320;
      short var3 = 280;
      String var2 = var10001;
      this.m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW = MioType0219.MioType0220.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var2, var3, var4, lambdaLocal5
      );
      var10001 = recoveredText$1();
      Predicate<Packet> lambdaLocal9 = var0 -> var0 instanceof PlayerInteractEntityC2SPacket || var0 instanceof PlayerActionC2SPacket;
      byte var8 = 100;
      byte var7 = 90;
      String var6 = var10001;
      this.m$$ExlF1Ar4ehiu4XNPPyFB2vrn4ZADx4hNPCTQurbQd6FwtVg74serPiIAgSLXmEpuHiiETnNfNduDHm2FN9kod2ZSrpUhmUBXX = MioType0219.MioType0220.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var6, var7, var8, lambdaLocal9
      );
      MioType0219.MioType0220 var11 = this.m$$ExlF1Ar4ehiu4XNPPyFB2vrn4ZADx4hNPCTQurbQd6FwtVg74serPiIAgSLXmEpuHiiETnNfNduDHm2FN9kod2ZSrpUhmUBXX;
      MioType0219.MioType0220 var10 = this.m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW;
      this.m$$1nBLRKS5Fs4as13Ax1bQUaYR0Vr63EOZKli8K7R2bZ5M0XPU5LM07aiT8grudzfuWTwJHXo5VDafhuspyUYCHtiytHG4AKoWr = List.of(var10, var11);
      this.m$$W331frcOHwh7mDzVRoGaEVOXxqWgz8rjDHvAphN3px7Te1iixl0OGlXIpT8qkY3mx0Y4JdC9cBzGn27p1UqRngYQ3M4psf1W3 = var1;
   }

   public boolean m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Packet var1) {
      int var10 = -975260136;
      Packet var9 = var1;
      MioType0219 var8 = this;
      if (var8.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var9, var10)) {
         return false;
      }

      int var12 = 1503775854;
      MioType0626 var11 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
      if (var11.m$$4UxcLYWFravs5EqkWg887EyrAAWuytCXgnm2c5SxYQWbDrluUD8cD7ZKL1XpdCAzboTXSzeJ5ChSfQXW8JqrDmyZRUvKY1JgI(var12)) {
         return false;
      }

      Lock var13 = this.m$$wLQuyscpfyc2Z2gN6627bM6TMSBcrjeUxBpWiy9AmfBWOKXG1p6hrIbnPP8iw5E5bvsE8Mw0DCwFZS5QV5mVlEnmpg7BgmuU3;
      var13.lock();

      try {
         long var2 = System.currentTimeMillis();
         int var16 = -782055344;
         Packet var15 = var1;
         MioType0219 var14 = this;
         if (var14.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var15, var16)) {
            long var18 = var2;
            MioType0219.MioType0220 var17 = this.m$$ExlF1Ar4ehiu4XNPPyFB2vrn4ZADx4hNPCTQurbQd6FwtVg74serPiIAgSLXmEpuHiiETnNfNduDHm2FN9kod2ZSrpUhmUBXX;
            int var10000 = var17.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var18);
            MioType0219.MioType0220 var20 = this.m$$ExlF1Ar4ehiu4XNPPyFB2vrn4ZADx4hNPCTQurbQd6FwtVg74serPiIAgSLXmEpuHiiETnNfNduDHm2FN9kod2ZSrpUhmUBXX;
            if (var10000 >= var20.b()) {
               return true;
            }
         }

         List var22 = this.m$$1nBLRKS5Fs4as13Ax1bQUaYR0Vr63EOZKli8K7R2bZ5M0XPU5LM07aiT8grudzfuWTwJHXo5VDafhuspyUYCHtiytHG4AKoWr;
         Iterator var4 = var22.iterator();

         while (true) {
            Iterator var23 = var4;
            if (!var23.hasNext()) {
               List var35 = this.m$$1nBLRKS5Fs4as13Ax1bQUaYR0Vr63EOZKli8K7R2bZ5M0XPU5LM07aiT8grudzfuWTwJHXo5VDafhuspyUYCHtiytHG4AKoWr;
               var4 = var35.iterator();

               while (true) {
                  Iterator var36 = var4;
                  if (!var36.hasNext()) {
                     return false;
                  }

                  Iterator var37 = var4;
                  MioType0219.MioType0220 var51 = (MioType0219.MioType0220)var37.next();
                  MioType0219.MioType0220 var38 = var51;
                  Predicate var54 = var38.d();
                  Packet var40 = var1;
                  Predicate var39 = var54;
                  if (var39.test(var40)) {
                     MioType0219.MioType0220 var41 = var51;
                     Deque var55 = var41.e();
                     long var42 = var2;
                     Long var45 = var42;
                     Deque var44 = var55;
                     var44.addLast(var45);
                  }
               }
            }

            Iterator var24 = var4;
            MioType0219.MioType0220 var5 = (MioType0219.MioType0220)var24.next();
            MioType0219.MioType0220 var25 = var5;
            Predicate var52 = var25.d();
            Packet var27 = var1;
            Predicate var26 = var52;
            if (var26.test(var27)) {
               long var29 = var2;
               MioType0219.MioType0220 var28 = var5;
               int var53 = var28.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var29);
               Packet var33 = var1;
               MioType0219.MioType0220 var32 = var5;
               MioType0219 var31 = this;
               if (var53 >= var31.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32, var33)) {
                  return true;
               }
            }
         }
      } finally {
         Lock var47 = this.m$$wLQuyscpfyc2Z2gN6627bM6TMSBcrjeUxBpWiy9AmfBWOKXG1p6hrIbnPP8iw5E5bvsE8Mw0DCwFZS5QV5mVlEnmpg7BgmuU3;
         var47.unlock();
      }
   }

   public int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0219.MioType0220 var1) {
      Lock var4 = this.m$$wLQuyscpfyc2Z2gN6627bM6TMSBcrjeUxBpWiy9AmfBWOKXG1p6hrIbnPP8iw5E5bvsE8Mw0DCwFZS5QV5mVlEnmpg7BgmuU3;
      var4.lock();

      try {
         long var6 = System.currentTimeMillis();
         MioType0219.MioType0220 var5 = var1;
         return var5.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6);
      } finally {
         Lock var9 = this.m$$wLQuyscpfyc2Z2gN6627bM6TMSBcrjeUxBpWiy9AmfBWOKXG1p6hrIbnPP8iw5E5bvsE8Mw0DCwFZS5QV5mVlEnmpg7BgmuU3;
         var9.unlock();
      }
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0219.MioType0220 var1) {
      MioType0219.MioType0220 var3 = var1;
      MioType0219 var2 = this;
      int var10000 = var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
      MioType0219.MioType0220 var4 = var1;
      return var10000 >= var4.b();
   }

   private int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0219.MioType0220 var1, Packet var2) {
      int var5 = 946256519;
      Packet var4 = var2;
      MioType0219 var3 = this;
      int var10000;
      if (var3.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var4, var5)) {
         MioType0219.MioType0220 var6 = var1;
         var10000 = var6.c();
      } else {
         MioType0219.MioType0220 var7 = var1;
         var10000 = var7.b();
      }

      return var10000;
   }

   private boolean m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Packet var1, int var2) {
      if (var1 instanceof PlayerActionC2SPacket var3) {
         PlayerActionC2SPacket var4 = var3;
         if (var4.getAction() == Action.ABORT_DESTROY_BLOCK) {
            return true;
         }

         PlayerActionC2SPacket var5 = var3;
         if (var5.getAction() == Action.START_DESTROY_BLOCK) {
            return true;
         }

         PlayerActionC2SPacket var6 = var3;
         if (var6.getAction() == Action.SWAP_ITEM_WITH_OFFHAND) {
            return true;
         }
      }

      if (var1 instanceof CommonPongC2SPacket) {
         return true;
      }

      if (var1 instanceof MioContract1046 var8) {
         MioContract1046 var7 = var8;
         if (var7.mio$isImportant()) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(Packet var1, int var2) {
      return var1 instanceof PlayerMoveC2SPacket
         || var1 instanceof KeepAliveC2SPacket
         || var1 instanceof TeleportConfirmC2SPacket
         || var1 instanceof CloseHandledScreenC2SPacket;
   }

   private boolean m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(Packet var1, int var2) {
      return var1 instanceof HandSwingC2SPacket;
   }

   public MioType0219.MioType0220 m$$yOeOdfCuf2QhWoQQD3IWt6zmryJ8bjz2nceharwqNVwHe9MJQBjBYAESCMsu0ie4p0YmTq5d1gYSCgMw8ruTIHKlrCySYHbIo(int var1) {
      return this.m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW;
   }

   public MioType0219.MioType0220 m$$4Dfxov85M0Adeg8AFu6ou2sxKTidvakbJ3x4x3UZBWJXLf3y8KJvreab9IFX2hylEu4fwWBDFPQz8jbdAVlnEMrH6vfVXmrU5(int var1) {
      return this.m$$ExlF1Ar4ehiu4XNPPyFB2vrn4ZADx4hNPCTQurbQd6FwtVg74serPiIAgSLXmEpuHiiETnNfNduDHm2FN9kod2ZSrpUhmUBXX;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Global";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Interacts";
   }

   public record MioType0220(String a, int b, int c, Predicate d, Deque e) {
      static MioType0219.MioType0220 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         String var0, int var1, int var2, Predicate var3
      ) {
         return new MioType0219.MioType0220(var0, var1, var2, var3, new ArrayDeque());
      }

      int m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(long var1) {
         while (true) {
            Deque var3 = this.e;
            if (!var3.isEmpty()) {
               Deque var4 = this.e;
               Long var5 = (Long)var4.peekFirst();
               if (var1 - var5 > 1000L) {
                  Deque var6 = this.e;
                  var6.pollFirst();
                  continue;
               }
            }

            Deque var7 = this.e;
            return var7.size();
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
