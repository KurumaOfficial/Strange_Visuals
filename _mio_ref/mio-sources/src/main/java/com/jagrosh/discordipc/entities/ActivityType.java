package com.jagrosh.discordipc.entities;

public enum ActivityType {
   Playing,
   Streaming,
   Listening,
   Watching,
   Custom,
   Competing;

   public static ActivityType from(int var0) {
      for (ActivityType var4 : values()) {
         if (var4.ordinal() == var0) {
            return var4;
         }
      }

      return Playing;
   }

   // $VF: synthetic method
   private static ActivityType[] $values() {
      return new ActivityType[]{Playing, Streaming, Listening, Watching, Custom, Competing};
   }
}
