package me.mioclient;

import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class MioType1297 {
   private final EnumMap m$$BHmgVZEmqpyosnIUfnlsJV15wIA2CqNC3rVx4XXbXSwPio3jA4ULY1fHUoR5yRHnTr0Ix0X1d98sbEY9khE9mlFZrEq5BrmSU;

   public MioType1297() {
      MioType1297.MioEnum1298 var10003 = MioType1297.MioEnum1298.PISTON;
      HashMap var10004 = new HashMap();
      MioType1297.MioEnum1298 var10005 = MioType1297.MioEnum1298.REDSTONE;
      HashMap var10006 = new HashMap();
      MioType1297.MioEnum1298 var10007 = MioType1297.MioEnum1298.CRYSTAL;
      HashMap var6 = new HashMap();
      MioType1297.MioEnum1298 var5 = var10007;
      HashMap var4 = var10006;
      MioType1297.MioEnum1298 var3 = var10005;
      HashMap var2 = var10004;
      MioType1297.MioEnum1298 var1 = var10003;
      this.m$$BHmgVZEmqpyosnIUfnlsJV15wIA2CqNC3rVx4XXbXSwPio3jA4ULY1fHUoR5yRHnTr0Ix0X1d98sbEY9khE9mlFZrEq5BrmSU = new EnumMap<>(
         Map.of(var1, var2, var3, var4, var5, var6)
      );
   }

   public void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(int var1) {
      EnumMap var2 = this.m$$BHmgVZEmqpyosnIUfnlsJV15wIA2CqNC3rVx4XXbXSwPio3jA4ULY1fHUoR5yRHnTr0Ix0X1d98sbEY9khE9mlFZrEq5BrmSU;
      Collection var10000 = var2.values();
      Consumer<Map> lambdaLocal4 = var0 -> {
         Map var1x = var0;
         Collection var10000x = var1x.values();
         Predicate<Long> lambdaLocal3 = var0x -> {
            long var10000xx = System.currentTimeMillis();
            Long var1xx = var0x;
            return var10000xx > var1xx;
         };
         Collection var2x = var10000x;
         var2x.removeIf(lambdaLocal3);
      };
      Collection var3 = var10000;
      var3.forEach(lambdaLocal4);
   }

   public void reset(int var1) {
      EnumMap var2 = this.m$$BHmgVZEmqpyosnIUfnlsJV15wIA2CqNC3rVx4XXbXSwPio3jA4ULY1fHUoR5yRHnTr0Ix0X1d98sbEY9khE9mlFZrEq5BrmSU;
      Collection var10000 = var2.values();
      Consumer<Map> lambdaLocal4 = Map::clear;
      Collection var3 = var10000;
      var3.forEach(lambdaLocal4);
   }

   public void m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(BlockPos var1, Direction var2, int var3) {
      MioType1297.MioEnum1298 var10001 = MioType1297.MioEnum1298.PISTON;
      BlockPos var4 = var1;
      BlockPos var7 = var4.toImmutable();
      MioType1297.MioEnum1298 var6 = var10001;
      MioType1297 var5 = this;
      var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6, var7);
      var10001 = MioType1297.MioEnum1298.PISTON;
      BlockPos var8 = var1;
      BlockPos var10002 = var8.toImmutable();
      Direction var10 = var2;
      BlockPos var9 = var10002;
      BlockPos var13 = var9.offset(var10);
      MioType1297.MioEnum1298 var12 = var10001;
      MioType1297 var11 = this;
      var11.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12, var13);
   }

   public void m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g(BlockPos var1, int var2) {
      MioType1297.MioEnum1298 var10001 = MioType1297.MioEnum1298.REDSTONE;
      BlockPos var3 = var1;
      BlockPos var6 = var3.toImmutable();
      MioType1297.MioEnum1298 var5 = var10001;
      MioType1297 var4 = this;
      var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5, var6);
   }

   public void m$$E3FJPmntuPH4HAbmtV3N98zrR7PpaE5WTaT8nNuSNUve7TccQ2ASeNfpBSy2DXakSnE441eV45VtHQxqJ4zBJE4IzxWaUcPxS(BlockPos var1, int var2) {
      MioType1297.MioEnum1298 var10001 = MioType1297.MioEnum1298.CRYSTAL;
      BlockPos var3 = var1;
      BlockPos var6 = var3.toImmutable();
      MioType1297.MioEnum1298 var5 = var10001;
      MioType1297 var4 = this;
      var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5, var6);
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioType1297.MioEnum1298 var1, BlockPos var2
   ) {
      MioType1297.MioEnum1298 var4 = var1;
      MioType1297 var3 = this;
      Map var10000 = var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      long var5 = 0L;
      Long var9 = var5;
      BlockPos var8 = var2;
      Map var7 = var10000;
      Long var10 = ((java.lang.Long) (java.lang.Object) (var7.getOrDefault(var8, var9)));
      return var10 > System.currentTimeMillis();
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MioType1297.MioEnum1298 var1, BlockPos var2
   ) {
      MioType1297.MioEnum1298 var4 = var1;
      MioType1297 var3 = this;
      Map var10000 = var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      long var5 = System.currentTimeMillis() + 300L;
      Long var9 = var5;
      BlockPos var8 = var2;
      Map var7 = var10000;
      var7.put(var8, var9);
   }

   private Map m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1297.MioEnum1298 var1) {
      MioType1297.MioEnum1298 var3 = var1;
      EnumMap var2 = this.m$$BHmgVZEmqpyosnIUfnlsJV15wIA2CqNC3rVx4XXbXSwPio3jA4ULY1fHUoR5yRHnTr0Ix0X1d98sbEY9khE9mlFZrEq5BrmSU;
      return (Map)var2.get(var3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   public enum MioEnum1298 {
      PISTON,
      REDSTONE,
      CRYSTAL;

      // $VF: synthetic method
      private static MioType1297.MioEnum1298[] m$$SfHz8hP8ltEXIKFRnjtp2rAYV8dQgULrlzlSBm2NDe1jjLux589bDSTqn8ZikwHhzN1u1A8ZmUGlBXRfQn7uPCeIwRYVHhuju() {
         return new MioType1297.MioEnum1298[]{PISTON, REDSTONE, CRYSTAL};
      }
   }
}
