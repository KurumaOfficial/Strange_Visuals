package me.mioclient.support;

import me.mioclient.SkyboxModule;

public final class SkyboxEnumSwitches {
   public static final int[] m$$mxSKzAOUxREPt2AeSxFEiz8ujYKc2TSCGr81Q18AbS3F2RIpWwUmCgXzPKGdddxLG4trDJVUxCPgQLHfkfqUK40tRN4p5dBJV = new int[SkyboxModule.MioEnum0971.values().length];
   private static int protectionSeed;

   static {
      try {
         m$$mxSKzAOUxREPt2AeSxFEiz8ujYKc2TSCGr81Q18AbS3F2RIpWwUmCgXzPKGdddxLG4trDJVUxCPgQLHfkfqUK40tRN4p5dBJV[SkyboxModule.MioEnum0971.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         m$$mxSKzAOUxREPt2AeSxFEiz8ujYKc2TSCGr81Q18AbS3F2RIpWwUmCgXzPKGdddxLG4trDJVUxCPgQLHfkfqUK40tRN4p5dBJV[SkyboxModule.MioEnum0971.OVERWORLD.ordinal()] = -851194106
            ^ protectionSeed << 2
            ^ protectionSeed >>> 1
            ^ protectionSeed << 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         m$$mxSKzAOUxREPt2AeSxFEiz8ujYKc2TSCGr81Q18AbS3F2RIpWwUmCgXzPKGdddxLG4trDJVUxCPgQLHfkfqUK40tRN4p5dBJV[SkyboxModule.MioEnum0971.FLAT.ordinal()] = (
               ~(-27193 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535
            )
            - (protectionSeed & 65535);
      } catch (NoSuchFieldError var2) {
      }

      try {
         m$$mxSKzAOUxREPt2AeSxFEiz8ujYKc2TSCGr81Q18AbS3F2RIpWwUmCgXzPKGdddxLG4trDJVUxCPgQLHfkfqUK40tRN4p5dBJV[SkyboxModule.MioEnum0971.END.ordinal()] = 1371196529
            ^ protectionSeed;
      } catch (NoSuchFieldError var1) {
      }
   }
}
