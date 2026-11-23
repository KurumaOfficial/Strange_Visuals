package me.mioclient;

import me.mioclient.mixin.MioContract1879;
import net.fabricmc.fabric.impl.networking.RegistrationPayload;
import net.minecraft.network.packet.BrandCustomPayload;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;

public class FakeVanillaModule extends Module {
   public FakeVanillaModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
      int var3 = 11325847;
      boolean var2 = false;
      FakeVanillaModule var1 = this;
      var1.setDrawn(var2, var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var6 = var1;
      if (var6.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CustomPayloadC2SPacket var2) {
         CustomPayloadC2SPacket var10000 = var2;

         net.minecraft.network.packet.CustomPayload var15;
try {
            CustomPayloadC2SPacket var7 = var10000;
            var15 = var7.payload();
         } catch (Throwable var13) {
            throw new MatchException(var13.toString(), var13);
         }

         CustomPayload var5 = var15;
         CustomPayload var3 = var5;
         CustomPayload var8 = var3;
         if (var8.getId().equals(BrandCustomPayload.ID)) {
            MioType1552.MioType1555 var9 = var1;
            MioContract1879 var14 = (MioContract1879)var9.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
            var14.setCustomPayload(new BrandCustomPayload(recoveredText$2()));
         }

         CustomPayload var10 = var3;
         if (var10.getId().equals(RegistrationPayload.REGISTER)) {
            MioType1552.MioType1555 var11 = var1;
            var11.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FakeVanilla";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes servers think you're on vanilla.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "vanilla";
   }
}
