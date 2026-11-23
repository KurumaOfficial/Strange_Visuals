package me.mioclient;

import net.minecraft.entity.player.PlayerEntity;

public final class MioType1092 extends MioType0065 {
   private final PlayerEntity m$$Oa5JshMWeA4GSnJaH6XOdF7v09TIJk4p95p0yU3s5UgTb4Ge2IhVisbWuttXBd8aUyIi7IoXHKYEkZrBi0RoxcQ94Di5C0TPr;
   private final int m$$vTW2tldYi5LYee3PALojycgTlbWj7p60Ge9fbiB5ThLllphVGq6P8o1jdu5rsiahqvaC3hO1VoF2rnBoy8zCSsZaASXtgswXU;
   private final MioType1092.MioEnum1093 m$$BqyAKyPWJqVORoLRRC1IYWh6AJOzyGsYq3oNbgcxwleoRyT7CbRlshui4ZJe8cqqLvXhIac7pZ3MHOZZeFSjyb1toApfHv9QF;
   private static int protectionSeed;

   public MioType1092(PlayerEntity var1, int var2, MioType1092.MioEnum1093 var3) {
      this.m$$Oa5JshMWeA4GSnJaH6XOdF7v09TIJk4p95p0yU3s5UgTb4Ge2IhVisbWuttXBd8aUyIi7IoXHKYEkZrBi0RoxcQ94Di5C0TPr = var1;
      this.m$$vTW2tldYi5LYee3PALojycgTlbWj7p60Ge9fbiB5ThLllphVGq6P8o1jdu5rsiahqvaC3hO1VoF2rnBoy8zCSsZaASXtgswXU = var2;
      this.m$$BqyAKyPWJqVORoLRRC1IYWh6AJOzyGsYq3oNbgcxwleoRyT7CbRlshui4ZJe8cqqLvXhIac7pZ3MHOZZeFSjyb1toApfHv9QF = var3;
   }

   public PlayerEntity m$$aXBfwLUjWAUB5wI5tXCXZTjcFWTz77TfNUn5aNgWSlg7mbeEu4b55KYYmntrpHUJHkwJi5TidrLNa3XXOBMLvtZjk1DAzCWDR() {
      return this.m$$Oa5JshMWeA4GSnJaH6XOdF7v09TIJk4p95p0yU3s5UgTb4Ge2IhVisbWuttXBd8aUyIi7IoXHKYEkZrBi0RoxcQ94Di5C0TPr;
   }

   public int m$$2PT8uVjm5WWcabrTRSESnEDrb27PRwmqp87qLqeByMrCmfsDwQo40SJYf9kyHkEIsR1sSSLrPFYL6pbedjnjQgr0maf5eVgcO() {
      return this.m$$vTW2tldYi5LYee3PALojycgTlbWj7p60Ge9fbiB5ThLllphVGq6P8o1jdu5rsiahqvaC3hO1VoF2rnBoy8zCSsZaASXtgswXU;
   }

   public MioType1092.MioEnum1093 m$$V8FlKkhy706rjZEm5Bi00uwmGOdZtmyHOwnErVgIE5UjDq76yGCaKJjsFna3xLAGR1FxtbTxqgkZWWdmPMGwUEyi8AgqdC5Rk() {
      return this.m$$BqyAKyPWJqVORoLRRC1IYWh6AJOzyGsYq3oNbgcxwleoRyT7CbRlshui4ZJe8cqqLvXhIac7pZ3MHOZZeFSjyb1toApfHv9QF;
   }

   public String getName() {
      return this.m$$Oa5JshMWeA4GSnJaH6XOdF7v09TIJk4p95p0yU3s5UgTb4Ge2IhVisbWuttXBd8aUyIi7IoXHKYEkZrBi0RoxcQ94Di5C0TPr.getGameProfile().name();
   }

   public enum MioEnum1093 {
      TOTEM_POP,
      DEATH;

      // $VF: synthetic method
      private static MioType1092.MioEnum1093[] m$$S5mcc1Uyd1Av9ehpXVD966KuL0D8GgqIwycuLWR4QVBKnWuB2tRQK9XsQOHX2BQ4BIww8KJN6WeTBu631W5BSempLk04t4Pmw() {
         return new MioType1092.MioEnum1093[]{TOTEM_POP, DEATH};
      }
   }
}
