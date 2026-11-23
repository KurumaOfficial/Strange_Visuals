package me.mioclient;

public class NoJumpDelayModule extends Module {
   public NoJumpDelayModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      int var3 = 11325847;
      boolean var2 = false;
      NoJumpDelayModule var1 = this;
      var1.setDrawn(var2, var3);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoJumpDelay";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Removes the jumping delay when sprint-jumping.";
   }
}
