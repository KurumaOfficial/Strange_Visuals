package com.jagrosh.discordipc.entities;

public enum StatusDisplayType {
   Name,
   State,
   Details;

   public static StatusDisplayType from(int var0) {
      for (StatusDisplayType var4 : values()) {
         if (var4.ordinal() == var0) {
            return var4;
         }
      }

      return Name;
   }

   // $VF: synthetic method
   private static StatusDisplayType[] $values() {
      return new StatusDisplayType[]{Name, State, Details};
   }
}
