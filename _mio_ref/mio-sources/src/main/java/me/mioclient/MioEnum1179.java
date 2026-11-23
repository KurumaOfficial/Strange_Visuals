package me.mioclient;

import net.minecraft.util.crash.CrashException;

public enum MioEnum1179 implements MioContract1193 {
   PLAIN("Plain"),
   TEXT("Text"),
   BOTH("Both");

   private final String m$$y5aBTJjbSxadxwRAsvhdJRUdsoNEaFqkiUi47EZiz9vHJ96pqGHrY8JT7AnoNaOK4mHmMeQVxc87h7vpKZs9bPrRwVqM5J5NE;

   MioEnum1179(String var3) {
      this.m$$y5aBTJjbSxadxwRAsvhdJRUdsoNEaFqkiUi47EZiz9vHJ96pqGHrY8JT7AnoNaOK4mHmMeQVxc87h7vpKZs9bPrRwVqM5J5NE = var3;
   }

   @Override
   public String getName() {
      return this.m$$y5aBTJjbSxadxwRAsvhdJRUdsoNEaFqkiUi47EZiz9vHJ96pqGHrY8JT7AnoNaOK4mHmMeQVxc87h7vpKZs9bPrRwVqM5J5NE;
   }

   public boolean m$$scM4Ch8NDb5QDB8zblSZfw2JZsaIyeSHv5lC3a1DHJBUlKsDur06sy0h9776HaYTPrE6etQVLGyXRVXoso5887y4CuYHRonbx() {
      return this == TEXT || this == BOTH;
   }

   public boolean m$$GEczzSd0efxe5Jp6gX1Q7UdnT9Ur4MaPhryxL0a7a1EvYk24wfnZgGokkhOxCRONnvqbaMXsYm3aCcdXDP9h8yheN3UuSEDxV() {
      return this == PLAIN || this == BOTH;
   }

   // $VF: synthetic method
   private static MioEnum1179[] m$$T1B8GjCG3vi5nid4WzppnQ8BH37rtuxfGxKVSPkNZNhYgGQ49TjX3zsbwv0d19g1FO5o50Z9bcKZz1P34lSY6ewBEdkj95aYW() {
      return new MioEnum1179[]{PLAIN, TEXT, BOTH};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
