package me.mioclient;

import java.util.Iterator;
import java.util.Set;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;

public class SoundBlockerModule extends Module {
   private MioType0042 m$$2tD0EMzh0kw0eYDIcgnaeHqlvnGVyeo4wFRik2yLnhEZKiCNogA3YUsztz1jsJraiKXsutUanlyVkEBWziRXi3bfQ1nmYqWM4;

   public SoundBlockerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      SoundBlockerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0624 var1) {
      MioType0042 var4 = this.m$$2tD0EMzh0kw0eYDIcgnaeHqlvnGVyeo4wFRik2yLnhEZKiCNogA3YUsztz1jsJraiKXsutUanlyVkEBWziRXi3bfQ1nmYqWM4;
      Set var5 = (Set)var4.getValue();
      Iterator var2 = var5.iterator();

      while (true) {
         Iterator var6 = var2;
         if (!var6.hasNext()) {
            break;
         }

         Iterator var7 = var2;
         SoundEvent var3 = (SoundEvent)var7.next();
         SoundEvent var8 = var3;
         Identifier var10000 = var8.id();
         MioType0624 var9 = var1;
         SoundInstance var10 = var9.m$$RyAE38BOrINSpo9iQupvmTAu1xJetZHiEbrlztw9cnztLUV7RgjmTgHpsUTH1fVQ7qsacqaGK9lljFNsPH7a0YN2m4AhdeBEA();
         if (var10000.equals(var10.getId())) {
            MioType0624 var11 = var1;
            var11.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            break;
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "SoundBlocker";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Blocks certain sounds from being played.";
   }
}
