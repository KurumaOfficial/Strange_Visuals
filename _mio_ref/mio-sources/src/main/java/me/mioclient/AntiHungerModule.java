package me.mioclient;

import me.mioclient.mixin.MioContract1924;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.thread.ReentrantThreadExecutor;

public class AntiHungerModule extends Module {
   private boolean m$$jKPbmKro41PDB2RqIaEhZ6WeOGez8wHsALQ7uyI6KFwJzulmD3hpH5lcX5jJXF5Dem64LddzguFftDPdueLKrmvTTXNy93eKP = false;

   public AntiHungerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      label28:
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ClientCommandC2SPacket var2) {
         ClientCommandC2SPacket var5 = var2;
         if (var5.getMode() != Mode.STOP_SPRINTING) {
            ClientCommandC2SPacket var6 = var2;
            if (var6.getMode() != Mode.START_SPRINTING) {
               break label28;
            }
         }

         MioType1552.MioType1555 var7 = var1;
         var7.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }

      MioType1552.MioType1555 var8 = var1;
      if (var8.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var10) {
         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         boolean var12 = ((Entity)var9).isOnGround();
         if (this.m$$jKPbmKro41PDB2RqIaEhZ6WeOGez8wHsALQ7uyI6KFwJzulmD3hpH5lcX5jJXF5Dem64LddzguFftDPdueLKrmvTTXNy93eKP
            && var12
            && ((MioContract1924)var10).isChangePosition()) {
            ((MioContract1924)var10).setOnGround(false);
         }

         this.m$$jKPbmKro41PDB2RqIaEhZ6WeOGez8wHsALQ7uyI6KFwJzulmD3hpH5lcX5jJXF5Dem64LddzguFftDPdueLKrmvTTXNy93eKP = var12;
      }
   }

   @Override
   public void onEnable() {
      this.m$$jKPbmKro41PDB2RqIaEhZ6WeOGez8wHsALQ7uyI6KFwJzulmD3hpH5lcX5jJXF5Dem64LddzguFftDPdueLKrmvTTXNy93eKP = false;
      MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Runnable var2 = () -> {
         AntiHungerModule var1x = this;
         if (!var1x.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            ClientCommandC2SPacket var2x = new ClientCommandC2SPacket(
               m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player, Mode.STOP_SPRINTING
            );
            MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var2x);
         }
      };
      MinecraftClient var1 = var10000;
      ((ReentrantThreadExecutor)var1).executeTask(var2);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AntiHunger";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Prevents you from losing hunger points.";
   }
}
