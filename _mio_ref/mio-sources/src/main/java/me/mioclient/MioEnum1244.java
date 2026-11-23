package me.mioclient;

public enum MioEnum1244 {
   UP(0, -1),
   RIGHT(1, 0),
   DOWN(0, 1),
   LEFT(-1, 0);

   private final MioType1516 m$$dIOVrdvGH6VjFXvpAhUl2YR5nO74VmHXrkvwy17bkcoAQimU79UBs7uQjEs0DWO7DVafujmFoAlT0DdOx3CCHAdn6vZoWouJP;

   MioEnum1244(int var3, int var4) {
      this.m$$dIOVrdvGH6VjFXvpAhUl2YR5nO74VmHXrkvwy17bkcoAQimU79UBs7uQjEs0DWO7DVafujmFoAlT0DdOx3CCHAdn6vZoWouJP = new MioType1516(var3, var4);
   }

   public MioType1516 m$$G4y2q5XdpVCucl4EsEuSraKwNAP5msLx8Qu7IgjX8ilFTd9Eec4q3XTPV9QYmHMilejZygbLRWyvYo7u3rPF5fUnOBvlrrIMB() {
      return this.m$$dIOVrdvGH6VjFXvpAhUl2YR5nO74VmHXrkvwy17bkcoAQimU79UBs7uQjEs0DWO7DVafujmFoAlT0DdOx3CCHAdn6vZoWouJP;
   }

   public MioEnum1244 m$$BT81G1L0uQfZGGV4QxuDVWgjwOIRhqHczIzPNInMehNxkS2w4UgZw8J0q4zt9uvKGCjR6C8LBN4FBkA5mR2OBdYuHqXK8Y3xH() {
      return switch (this) {
         case UP -> DOWN;
         case RIGHT -> LEFT;
         case DOWN -> UP;
         case LEFT -> RIGHT;
      };
   }

   // $VF: synthetic method
   private static MioEnum1244[] m$$Y3zCCESRiH5bF0O8O7RtsWBNq9rSxogRXTCjRZnT9FRuTg4eCujo9vNjcidpcuKGwA1WaIL8B2nSUazEXAMMRisd5uXQ8Me30() {
      return new MioEnum1244[]{UP, RIGHT, DOWN, LEFT};
   }
}
