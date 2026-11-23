package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;

public record MioType1714(String a, String b) {
   public MioType1714 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List var1, Predicate var2) {
      List var5 = var1;
      Iterator var3 = var5.iterator();

      MioType1714 var4;
      Predicate var8;
      MioType1714 var9;
      do {
         Iterator var6 = var3;
         if (!var6.hasNext()) {
            return null;
         }

         Iterator var7 = var3;
         var4 = (MioType1714)var7.next();
         var9 = var4;
         var8 = var2;
      } while (!var8.test(var9));

      return var4;
   }

   public Identifier m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar(int var1) {
      String var10000 = recoveredText$0();
      String var10001 = recoveredText$1();
      Object[] var3 = new Object[]{this.b};
      String var2 = var10001;
      String var5 = var2.formatted(var3);
      String var4 = var10000;
      return Identifier.of(var4, var5);
   }

   public String m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(int var1) {
      return this.a;
   }

   public String m$$ntd1j0pJgku4DNqV6rtZC07It5Rwq2Xca3QKwaUhn1iiuFrMyEXHjB86irX8HHVYX6TtAK0Phj69B57ormsgmFw3uD9OANKza(int var1) {
      return this.b;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "mio";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "capes/%s";
   }
}
