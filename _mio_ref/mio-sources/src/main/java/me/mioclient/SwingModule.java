package me.mioclient;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;

public class SwingModule extends Module {
   public MioType0042 m$$AzULV9isOtuVJyZvJWI6a7WY4Ij3GYKjVO5jYH7yp9hmbLD5ibqlXqNq2TtW2kRWbWEe2qdoFz9QaneyKM74GDRVIeDPRJFhY;
   public MioType0042 m$$BLIVPwNqHUUXCmIayByRNRQY0sWGrYM8uapKnP8d05DHfC9WrXYixM7bu7BjJcaIstTDVj34Nh4t2pJHyrMfuqDuk5vgczWY1;
   public MioType0042 m$$oyRwUKSipjZj0m84heAnyvVmah4HBAwqT63VVeL99q12Nmu0Hgc54R8HZeRi7rfwHjUdzCiOL4Jn2D0y7Q1euvVfHPCBnwjAF;
   public MioType0042 m$$COp8cBBnR2VMzn9beCPNIDHCIEXIaeqoT7iJQv8NvCzmbnj93O6ajAGrN8CHSnTvGZJN2ABjo4EKb3y1pmCdtp5pd9YVWADzW;
   private long m$$vbIUWefk4sPM4pOasBqWBHllYjnxLyO4Rxpq9mwSwzUxKdPpztjer26tzRfganJ7TyxKKY22cZjFCnndfC1tsRhVtUOP0UlWu;
   private int m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK;

   public SwingModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      SwingModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof HandSwingC2SPacket
         && System.currentTimeMillis() > this.m$$vbIUWefk4sPM4pOasBqWBHllYjnxLyO4Rxpq9mwSwzUxKdPpztjer26tzRfganJ7TyxKKY22cZjFCnndfC1tsRhVtUOP0UlWu) {
         long var10001 = System.currentTimeMillis();
         ThreadLocalRandom var10002 = ThreadLocalRandom.current();
         short var4 = 350;
         ThreadLocalRandom var3 = var10002;
         this.m$$vbIUWefk4sPM4pOasBqWBHllYjnxLyO4Rxpq9mwSwzUxKdPpztjer26tzRfganJ7TyxKKY22cZjFCnndfC1tsRhVtUOP0UlWu = var10001 + var3.nextInt(var4) + 150L;
         this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = 3;
      }
   }

   public boolean m$$Jl7s3dC2MTxBzbCWktcOGKYyWRgHw2BD58iWER5PIWKZRRWiw0TDVXRrrbT0uSFCkKCV4ujIvo5TgvP7PitBKDsYnu7nKhlwl(int var1) {
      if (this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK > 0) {
         this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK--;
         return true;
      } else {
         return false;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Swing";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Changes your swinging hand.";
   }

   public enum MioEnum1789 implements MioContract1193 {
      VANILLA("Vanilla"),
      MAINHAND("Mainhand", Hand.MAIN_HAND),
      OFFHAND("Offhand", Hand.OFF_HAND),
      PACKET("Packet");

      private final Hand m$$gBQQSV87hLTAq7cdONTpOv8mS8UPZjom8nMx59jmK2h5L6i8pE4v6Jfo1gJmASdOmNR5eahTD9Wua0sC7aoCuMrBleQ0RESfj;
      private final String m$$3WVWcBV11Mdvckuz2kCYbkOT3UmeVd8kKqa1jqTViVJn0OHVCsXadWDcbPpKlJk1aFonFaUz0uCF1JUDEL2I5WiuPT4ISS7gK;

      MioEnum1789(String var3) {
         this(var3, null);
      }

      MioEnum1789(String var3, Hand var4) {
         this.m$$3WVWcBV11Mdvckuz2kCYbkOT3UmeVd8kKqa1jqTViVJn0OHVCsXadWDcbPpKlJk1aFonFaUz0uCF1JUDEL2I5WiuPT4ISS7gK = var3;
         this.m$$gBQQSV87hLTAq7cdONTpOv8mS8UPZjom8nMx59jmK2h5L6i8pE4v6Jfo1gJmASdOmNR5eahTD9Wua0sC7aoCuMrBleQ0RESfj = var4;
      }

      @Override
      public String getName() {
         return this.m$$3WVWcBV11Mdvckuz2kCYbkOT3UmeVd8kKqa1jqTViVJn0OHVCsXadWDcbPpKlJk1aFonFaUz0uCF1JUDEL2I5WiuPT4ISS7gK;
      }

      public Hand m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k() {
         return this.m$$gBQQSV87hLTAq7cdONTpOv8mS8UPZjom8nMx59jmK2h5L6i8pE4v6Jfo1gJmASdOmNR5eahTD9Wua0sC7aoCuMrBleQ0RESfj;
      }

      // $VF: synthetic method
      private static SwingModule.MioEnum1789[] m$$Jnj4ByFI1jzVMCF4Dv2R6lSPd2bY20DL2zApO2hweAiqk1xd1LhkrdST3AVDG92qHaPfEzjcM4XflgZ5QdGQS3JsTJn9O6ELB() {
         return new SwingModule.MioEnum1789[]{VANILLA, MAINHAND, OFFHAND, PACKET};
      }
   }

   public enum MioEnum1790 implements MioContract1193 {
      VANILLA("Vanilla"),
      ONE_TWELVE("1.12"),
      ONE_EIGHT("1.8");

      private final String m$$Xse46vdAjoYKr6u3M52euzH1Q4LcVL7apcBaoPNGzbQ5IYiMRhU1VuG22LjVXRBwyua8c42ZGvWyH70afEEDVy7vpmauCdO2E;

      MioEnum1790(String var3) {
         this.m$$Xse46vdAjoYKr6u3M52euzH1Q4LcVL7apcBaoPNGzbQ5IYiMRhU1VuG22LjVXRBwyua8c42ZGvWyH70afEEDVy7vpmauCdO2E = var3;
      }

      @Override
      public String getName() {
         return this.m$$Xse46vdAjoYKr6u3M52euzH1Q4LcVL7apcBaoPNGzbQ5IYiMRhU1VuG22LjVXRBwyua8c42ZGvWyH70afEEDVy7vpmauCdO2E;
      }

      // $VF: synthetic method
      private static SwingModule.MioEnum1790[] m$$6DL6LUYAE4JKFnI87jbXJiu9rn8Qyp09fB9ubUh3hK1sciPHTORpClr9MN0z5JNChNT6lsbALvsuDkb8aBsAijansLuC3cPIM() {
         return new SwingModule.MioEnum1790[]{VANILLA, ONE_TWELVE, ONE_EIGHT};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private SwingModule m$$O9LiqxkdH3xQKnw0QphlCWPjuFlIJ2DukywwJUHFo5xnEmBUTQFuSVacIiS8lSK679BI0d6gOixuyI1VGtntnjvjb9PJIY7de;

      public VisibilityRule01(SwingModule var1) {
         this.m$$O9LiqxkdH3xQKnw0QphlCWPjuFlIJ2DukywwJUHFo5xnEmBUTQFuSVacIiS8lSK679BI0d6gOixuyI1VGtntnjvjb9PJIY7de = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$O9LiqxkdH3xQKnw0QphlCWPjuFlIJ2DukywwJUHFo5xnEmBUTQFuSVacIiS8lSK679BI0d6gOixuyI1VGtntnjvjb9PJIY7de.m$$BLIVPwNqHUUXCmIayByRNRQY0sWGrYM8uapKnP8d05DHfC9WrXYixM7bu7BjJcaIstTDVj34Nh4t2pJHyrMfuqDuk5vgczWY1;
         return var2.getValue() == SwingModule.MioEnum1790.ONE_TWELVE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
