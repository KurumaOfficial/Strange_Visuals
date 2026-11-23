package me.mioclient;

import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;

public class NoMineAnimationModule extends Module {
   public NoMineAnimationModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1552.MioType1553 var1) {
      MioType1552.MioType1553 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerActionC2SPacket var2) {
         PlayerActionC2SPacket var5 = var2;
         if (var5.getAction() == Action.START_DESTROY_BLOCK) {
            Action var10002 = Action.ABORT_DESTROY_BLOCK;
            PlayerActionC2SPacket var6 = var2;
            BlockPos var10003 = var6.getPos();
            PlayerActionC2SPacket var7 = var2;
            PlayerActionC2SPacket var8 = new PlayerActionC2SPacket(var10002, var10003, var7.getDirection());
            MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var8);
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoMineAnimation";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Hides your mining progress.";
   }
}
