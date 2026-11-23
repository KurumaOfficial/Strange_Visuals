package me.mioclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;

public class PortalGodModeModule extends Module {
   private final List m$$eJBm4eWLK04B8zkGFVm6EUjtYIeGkErAFqgA95aeTZlByfNgwBRyjY5371TqTLEPr5CayOFWTeB1KstwZEGrlhY68nioxEL2W = new ArrayList();

   public PortalGodModeModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
   }

   @Override
   public void onDisable() {
      PortalGodModeModule var3 = this;
      if (!var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         List var4 = this.m$$eJBm4eWLK04B8zkGFVm6EUjtYIeGkErAFqgA95aeTZlByfNgwBRyjY5371TqTLEPr5CayOFWTeB1KstwZEGrlhY68nioxEL2W;
         Iterator var1 = var4.iterator();

         while (true) {
            Iterator var5 = var1;
            if (!var5.hasNext()) {
               break;
            }

            Iterator var6 = var1;
            TeleportConfirmC2SPacket var2 = (TeleportConfirmC2SPacket)var6.next();
            TeleportConfirmC2SPacket var7 = var2;
            MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var7);
         }
      }

      List var8 = this.m$$eJBm4eWLK04B8zkGFVm6EUjtYIeGkErAFqgA95aeTZlByfNgwBRyjY5371TqTLEPr5CayOFWTeB1KstwZEGrlhY68nioxEL2W;
      var8.clear();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof TeleportConfirmC2SPacket var2) {
         TeleportConfirmC2SPacket var6 = var2;
         List var5 = this.m$$eJBm4eWLK04B8zkGFVm6EUjtYIeGkErAFqgA95aeTZlByfNgwBRyjY5371TqTLEPr5CayOFWTeB1KstwZEGrlhY68nioxEL2W;
         var5.add(var6);
         MioType1552.MioType1555 var7 = var1;
         var7.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "PortalGodMode";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "God mode for dimension change.";
   }
}
