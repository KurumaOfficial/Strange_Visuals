package me.mioclient;

import net.minecraft.util.crash.CrashException;

public enum MioEnum1507 implements MioContract1193 {
   NONE("None"),
   FAST("Fast"),
   INSTANT("Instant");

   private final String m$$iFErWKk7Ad0YPbrp6KBMn50vFvQZJ5uobMXXzRyzBLpRpD0d4QtQKffuf2PDlbASp4bAPA93AqGWxzUMl3FK6UqDL4SuhAdkN;

   MioEnum1507(String var3) {
      this.m$$iFErWKk7Ad0YPbrp6KBMn50vFvQZJ5uobMXXzRyzBLpRpD0d4QtQKffuf2PDlbASp4bAPA93AqGWxzUMl3FK6UqDL4SuhAdkN = var3;
   }

   @Override
   public String getName() {
      return this.m$$iFErWKk7Ad0YPbrp6KBMn50vFvQZJ5uobMXXzRyzBLpRpD0d4QtQKffuf2PDlbASp4bAPA93AqGWxzUMl3FK6UqDL4SuhAdkN;
   }

   public boolean m$$xFYXHRdVWPqx9hyab44XaGpzzldNzBVhg9jaCF7vOCCPoPCGFYD3hpppPjEIJZyyjaFwsCAAxA69aBJK4KNT2Tf45x9YOMvQb() {
      return this == NONE;
   }

   public boolean m$$3Ce3DAlhF8HfHCyRf3OhAYKxAIQIZEdFrNpXme2EUAaM4jnThOvzrlGfYoLGtuk9kRg2canXDNqtOftvrhZ5v0ihxX7GegHXa() {
      return this == FAST;
   }

   public boolean m$$Y8RyrwCVKH94EN4Q6XiEqJElU83R0JBXcoZUjUo0yT4Rfpi4iUqgzviDlUEgbxrksF3jKIRElkorACyxEaldSnaIgO7H27HES() {
      return this == INSTANT;
   }

   // $VF: synthetic method
   private static MioEnum1507[] m$$UU4h9BF4aIseAQwmPF7BTd25tZ1WRoQ6mAjSGUwZtF5Q0JBgzdOaBbLrvzLRLMgUunrTiPjNbpCMswbYOm7yr7b125u0X9XtC() {
      return new MioEnum1507[]{NONE, FAST, INSTANT};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
