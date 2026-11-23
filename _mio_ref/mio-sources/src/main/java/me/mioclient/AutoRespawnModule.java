package me.mioclient;

import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.util.crash.CrashException;

public class AutoRespawnModule extends Module {
   private final MioType0557 m$$POtGovFjQ059o8NpglDQ4Yjx4nZbEsPM1fTddkgPr5z1UmRSA8xSfZPHd1KJd32CvSAL1ziscCe5CeqFB2swTbfuFVahERDRr = new MioType0557();
   private MioType0042 m$$DeECF9vvyKnpQNbGNAuaeHDzn9ecAgDWwCbXyQd4Kz85GpdYfEq5UyrmZQsJUdqL9BOz4buajruxxgdhbLDrz8uDUS2QDVl25;
   private MioType0042 m$$zLkR55LuBAR2ZltF5z9I0kRW1Ufdis1uOFfSunvhFTvnszBs1aW1pnky9xI3iaTvoX1fyxGr4cQP8rte1DQrfh8k0WDmPBrs8;

   public AutoRespawnModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      AutoRespawnModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      AutoRespawnModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof DeathScreen) {
         int var5 = -1642444778;
         long var3 = 100L;
         MioType0557 var2 = this.m$$POtGovFjQ059o8NpglDQ4Yjx4nZbEsPM1fTddkgPr5z1UmRSA8xSfZPHd1KJd32CvSAL1ziscCe5CeqFB2swTbfuFVahERDRr;
         if (var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var5)) {
            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var6.requestRespawn();
            int var8 = -1036018400;
            MioType0557 var7 = this.m$$POtGovFjQ059o8NpglDQ4Yjx4nZbEsPM1fTddkgPr5z1UmRSA8xSfZPHd1KJd32CvSAL1ziscCe5CeqFB2swTbfuFVahERDRr;
            var7.reset(var8);
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerRespawnS2CPacket) {
         MioType0042 var3 = this.m$$DeECF9vvyKnpQNbGNAuaeHDzn9ecAgDWwCbXyQd4Kz85GpdYfEq5UyrmZQsJUdqL9BOz4buajruxxgdhbLDrz8uDUS2QDVl25;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
            Runnable var10001 = () -> {
               MioType0042 var1x = this.m$$zLkR55LuBAR2ZltF5z9I0kRW1Ufdis1uOFfSunvhFTvnszBs1aW1pnky9xI3iaTvoX1fyxGr4cQP8rte1DQrfh8k0WDmPBrs8;
               String var10000x = (String)var1x.getValue();
               int var3x = -1720953652;
               String var2x = var10000x;
               MioType0941.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var2x, var3x);
            };
            byte var7 = 2;
            Runnable var6 = var10001;
            MioType0530 var5 = var10000;
            var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
         }
      }

      MioType1552.MioType1554 var8 = var1;
      if (var8.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DeathMessageS2CPacket) {
         int var10 = -1036018400;
         MioType0557 var9 = this.m$$POtGovFjQ059o8NpglDQ4Yjx4nZbEsPM1fTddkgPr5z1UmRSA8xSfZPHd1KJd32CvSAL1ziscCe5CeqFB2swTbfuFVahERDRr;
         var9.reset(var10);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoRespawn";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Respawns automatically.";
   }
}
