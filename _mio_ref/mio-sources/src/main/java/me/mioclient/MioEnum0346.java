package me.mioclient;

import net.minecraft.util.crash.CrashException;

public enum MioEnum0346 implements MioContract1193 {
   NONE("None"),
   STRICT("Strict"),
   STRONG("Strong");

   private final String m$$uCJP2oPLOOyshDp1noi4LKRV5C9D8V9MOPhxBoOh6uDdMSvVsiBkvKEHxxUiXekS12BAncbTpuT02Z0IuwNO6JyyrHHErfiez;

   MioEnum0346(String var3) {
      this.m$$uCJP2oPLOOyshDp1noi4LKRV5C9D8V9MOPhxBoOh6uDdMSvVsiBkvKEHxxUiXekS12BAncbTpuT02Z0IuwNO6JyyrHHErfiez = var3;
   }

   @Override
   public String getName() {
      return this.m$$uCJP2oPLOOyshDp1noi4LKRV5C9D8V9MOPhxBoOh6uDdMSvVsiBkvKEHxxUiXekS12BAncbTpuT02Z0IuwNO6JyyrHHErfiez;
   }

   public boolean m$$5cTiobPvXYUUh7LeSvojfZ5enARof72jyOUAZ1Vr7frCZFgQhlgJQwugOSbOU6EGpNi9EROR8K401kwaaWAEAeSeEbsUcDI0K() {
      return this != NONE;
   }

   // $VF: synthetic method
   private static MioEnum0346[] m$$O5KTfugLmy0rZzJV18TDn4VZcIHECDvNjvt4jiOoHTr2ZNCmDPSrh2ex1E1JKhnR6mbxdeoKnTaCq04iryj1SaPw3wU2eQYlx() {
      return new MioEnum0346[]{NONE, STRICT, STRONG};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
