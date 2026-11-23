package me.mioclient;

public class MioType1565 extends RuntimeException {
   private static int protectionSeed;

   public MioType1565(Class var1) {
      super("No registered lambda listener for '" + var1.getName() + "'.");
   }
}
