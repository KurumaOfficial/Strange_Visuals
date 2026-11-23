package me.mioclient;

import java.awt.Color;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.util.crash.CrashException;

public enum MioEnum0858 implements MioContract1193 {
   NONE("None") {
      private static final long a = 6446334481967153397L;

      @Override
      public Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(HUDModule var1, float var2) {
         MioType1595 var10000 = (MioType1595)var1.m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM;
         int var4 = (int)a;
         MioType1595 var3 = var10000;
         if (var3.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var4)) {
            var10000 = (MioType1595)var1.m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM;
            MioType0042 var5 = var1.m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM;
            Color var10001 = (Color)var5.getValue();
            MioType0042 var6 = var1.m$$gUxNandMlKQ60vrD6AxKCtjpcpygTVzrihYJc5saMaRVbiXQgJKjUsm4BBMMRz6i82PuoYsWZGC3HTS7GiTwS4JiXHzxdYs78;
            Integer var7 = (Integer)var6.getValue();
            int var10 = (int)(
               var2 * var7.intValue() * MioEnum0858.m$$1M3cbjpgFtt2jZ1bcMhdFqJCvTG1EjuQspzhY96JWXf3EvGhIiYqkaDooyF02e0wvfS4QasTT0gZa8WpWD7NJXAoE5pFfxtY4()
            );
            Color var9 = var10001;
            MioType1595 var8 = var10000;
            return var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
         } else {
            MioType0042 var11 = var1.m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM;
            return (Color)var11.getValue();
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   },
   PULSE("Pulse") {
      @Override
      public Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(HUDModule var1, float var2) {
         MioType0042 var3 = var1.m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM;
         Color var10000 = (Color)var3.getValue();
         MioType0042 var4 = var1.m$$WGi0ld58JUZ1Ytl9dOasz3fSYZzRzWiXskP2rb6yzrEs6U3xnMlcrhwkENrH7hQU1QXDdjc2gmLTN9dVlweAIpraTJ7ePomre;
         Color var10001 = (Color)var4.getValue();
         MioType0042 var5 = var1.m$$gUxNandMlKQ60vrD6AxKCtjpcpygTVzrihYJc5saMaRVbiXQgJKjUsm4BBMMRz6i82PuoYsWZGC3HTS7GiTwS4JiXHzxdYs78;
         Integer var6 = (Integer)var5.getValue();
         return MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var10000,
            var10001,
            2000.0,
            var2 * var6.intValue() * MioEnum0858.m$$1M3cbjpgFtt2jZ1bcMhdFqJCvTG1EjuQspzhY96JWXf3EvGhIiYqkaDooyF02e0wvfS4QasTT0gZa8WpWD7NJXAoE5pFfxtY4()
         );
      }
   },
   RAINBOW("Rainbow") {
      private static ColorsModule m$$FLpZpz8JLn18QzyHAQRxTCmrNbnlhjroHusRtLNxUkWdgmV9DRKFSZZ3lGzIvt75iXmOtEfaRvAwHO0C78VHVFjrTUhBVSSdP;

      @Override
      public Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(HUDModule var1, float var2) {
         MioType0042 var5 = var1.m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM;
         Color var3 = (Color)var5.getValue();
         Color var6 = var3;
         int var10000 = var6.getRed();
         Color var7 = var3;
         int var10001 = var7.getGreen();
         Color var8 = var3;
         int var10002 = var8.getBlue();
         Object var12 = null;
         int var11 = var10002;
         int var10 = var10001;
         int var9 = var10000;
         float[] var4 = Color.RGBtoHSB(var9, var10, var11, (float[])var12);
         var2 *= 5.0F;
         float var18 = MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu;
         ColorsModule var20 = (ColorsModule)NativeBridge.module(ColorsModule.class);
         int var14 = 940298414;
         ColorsModule var13 = var20;
         var10000 = (int)(var18 * var13.m$$FuF4BXl3VoKSPRZlvKnBFBipWOoZ2byaWV8ZVRSglStdL8QicgExnPTUgoKGDsylxukAJhhOiLjkwVYg8uRcZ3Lr7ghy4sbmZ(var14));
         MioType0042 var15 = var1.m$$gUxNandMlKQ60vrD6AxKCtjpcpygTVzrihYJc5saMaRVbiXQgJKjUsm4BBMMRz6i82PuoYsWZGC3HTS7GiTwS4JiXHzxdYs78;
         Integer var16 = (Integer)var15.getValue();
         return MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var10000,
            (int)(var2 * var16.intValue() * MioEnum0858.m$$1M3cbjpgFtt2jZ1bcMhdFqJCvTG1EjuQspzhY96JWXf3EvGhIiYqkaDooyF02e0wvfS4QasTT0gZa8WpWD7NJXAoE5pFfxtY4()),
            var4[1],
            var4[2],
            255
         );
      }
   },
   RAW("Raw") {
      @Override
      public Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(HUDModule var1, float var2) {
         MioType0042 var8 = var1.m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe;
         Integer var9 = (Integer)var8.getValue();
         int var3 = var9;
         MioType0042 var10 = var1.m$$gUxNandMlKQ60vrD6AxKCtjpcpygTVzrihYJc5saMaRVbiXQgJKjUsm4BBMMRz6i82PuoYsWZGC3HTS7GiTwS4JiXHzxdYs78;
         Integer var11 = (Integer)var10.getValue();
         int var4 = var11;
         float var5 = 1.0F / var4;
         long var10000 = System.currentTimeMillis();
         MioType0042 var12 = var1.m$$gg5wJHczbg8dargScLX5qnMC9pRcElvrNRJVWcCMfu7VXMpB2zJZh41XDivtmOpSLkTIGaUamc6mWQg3wSeqAdcLSNqacBdBC;
         Integer var13 = (Integer)var12.getValue();
         int var6 = (int)(
            (float)(var10000 / var13.intValue() % (var3 * var4))
               + var2 / MioEnum0858.m$$1M3cbjpgFtt2jZ1bcMhdFqJCvTG1EjuQspzhY96JWXf3EvGhIiYqkaDooyF02e0wvfS4QasTT0gZa8WpWD7NJXAoE5pFfxtY4()
         );
         double var14 = var6 * var5;
         int var7 = (int)Math.floor(var14);
         if (var7 < 0) {
            var7 = 0;
         }

         MioType0042 var16 = var1.m$$kq0A9WZPwoCvP63AvSL44rQzFEZjEzmJKjaFCvXKIbYR8a3lVL9CqzJUDyypBH3kz2mexWaku4sughgjUHpyMyTbpFFWX44kE;
         Boolean var17 = (Boolean)var16.getValue();
         if (var17) {
            int var19 = var7 % var3;
            List var18 = var1.m$$vzOx0clR4jObA5xhy0T0k4U5JUq8rtj6QeBLnZMfQkUJwOZOVp5EYH29tvfS3ObEYxS2euWG6uaTbuZ1kuuBryGtL4pynJ4Ib;
            MioType0042 var20 = (MioType0042)var18.get(var19);
            Color var27 = (Color)var20.getValue();
            int var22 = (var7 + 1) % var3;
            List var21 = var1.m$$vzOx0clR4jObA5xhy0T0k4U5JUq8rtj6QeBLnZMfQkUJwOZOVp5EYH29tvfS3ObEYxS2euWG6uaTbuZ1kuuBryGtL4pynJ4Ib;
            MioType0042 var23 = (MioType0042)var21.get(var22);
            return MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var27, (Color)var23.getValue(), 1.0F - (var6 * var5 - var7)
            );
         } else {
            int var25 = var7 % var3;
            List var24 = var1.m$$vzOx0clR4jObA5xhy0T0k4U5JUq8rtj6QeBLnZMfQkUJwOZOVp5EYH29tvfS3ObEYxS2euWG6uaTbuZ1kuuBryGtL4pynJ4Ib;
            MioType0042 var26 = (MioType0042)var24.get(var25);
            return (Color)var26.getValue();
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   };

   private final String m$$dmUzi41RPBgx7Mb7Q1fHRRt1tt8Owj7oINFsegWujSAlUaXiZ4cQ2pTBbJIYIrduk8tirLzteqcAu5JyGvFRwPzJiU6vY4VhM;

   MioEnum0858(String var3) {
      this.m$$dmUzi41RPBgx7Mb7Q1fHRRt1tt8Owj7oINFsegWujSAlUaXiZ4cQ2pTBbJIYIrduk8tirLzteqcAu5JyGvFRwPzJiU6vY4VhM = var3;
   }

   @Override
   public String getName() {
      return this.m$$dmUzi41RPBgx7Mb7Q1fHRRt1tt8Owj7oINFsegWujSAlUaXiZ4cQ2pTBbJIYIrduk8tirLzteqcAu5JyGvFRwPzJiU6vY4VhM;
   }

   public abstract Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(HUDModule var1, float var2);

   private static float m$$1M3cbjpgFtt2jZ1bcMhdFqJCvTG1EjuQspzhY96JWXf3EvGhIiYqkaDooyF02e0wvfS4QasTT0gZa8WpWD7NJXAoE5pFfxtY4() {
      return 10.0F
         / (
            MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
               + 2
         );
   }

   // $VF: synthetic method
   private static MioEnum0858[] m$$T8yjP6JPT3lC7AqIZQVypIAZuWBBTqXAVsluDwol1ffp7veqIcPerWsgHTeHZCXwYHvKaOXM5DpoecQd5uyDu4223iUFc56T3() {
      return new MioEnum0858[]{NONE, PULSE, RAINBOW, RAW};
   }
}
