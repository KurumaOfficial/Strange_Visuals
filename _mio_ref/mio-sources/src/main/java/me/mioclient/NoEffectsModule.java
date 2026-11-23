package me.mioclient;

import java.util.List;
import java.util.Set;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.crash.CrashException;

public class NoEffectsModule extends Module {
   private MioType0042 m$$a8LTS2GEJD40xmhwSZ7hcFeRSlPPijhcOLLXRsWqr7ZbECPupqFTbCvp3Zte2bDSYCllBb1uirB33dNiMoecvlhxre0BiVJct;

   public NoEffectsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      NoEffectsModule var2 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var2);
      RegistryEntry var3 = StatusEffects.LEVITATION;
      StatusEffect var10000 = (StatusEffect)var3.value();
      RegistryEntry var4 = StatusEffects.SLOW_FALLING;
      StatusEffect var6 = (StatusEffect)var4.value();
      StatusEffect var5 = var10000;
      List var1 = List.of(var5, var6);
      MioType0042 var7 = this.m$$a8LTS2GEJD40xmhwSZ7hcFeRSlPPijhcOLLXRsWqr7ZbECPupqFTbCvp3Zte2bDSYCllBb1uirB33dNiMoecvlhxre0BiVJct;
      Set var14 = (Set)var7.getValue();
      List var9 = var1;
      Set var8 = var14;
      var8.addAll(var9);
      int var11 = -1247798321;
      MioType0042 var10 = this.m$$a8LTS2GEJD40xmhwSZ7hcFeRSlPPijhcOLLXRsWqr7ZbECPupqFTbCvp3Zte2bDSYCllBb1uirB33dNiMoecvlhxre0BiVJct;
      Set var15 = (Set)var10.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(var11);
      List var13 = var1;
      Set var12 = var15;
      var12.addAll(var13);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1176 var1) {
      MioType1176 var2 = var1;
      RegistryEntry var10001 = var2.m$$sAcyZMTVBfzULPth2k3qNhzfV0ZCq3xqOSkZV5u5slI34LEEChnTidneLh4j9ZkZY4GNNaj7kcQEPwBKY3fdAbSNCNXEUrvn5();
      int var5 = -759654408;
      RegistryEntry var4 = var10001;
      NoEffectsModule var3 = this;
      if (var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var5)) {
         MioType1176 var6 = var1;
         var6.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   public boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(RegistryEntry var1, int var2) {
      MioType0042 var3 = this.m$$a8LTS2GEJD40xmhwSZ7hcFeRSlPPijhcOLLXRsWqr7ZbECPupqFTbCvp3Zte2bDSYCllBb1uirB33dNiMoecvlhxre0BiVJct;
      Set var10000 = (Set)var3.getValue();
      RegistryEntry var4 = var1;
      Object var6 = var4.value();
      Set var5 = var10000;
      return var5.contains(var6);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoEffects";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to cancel certain effects.";
   }
}
