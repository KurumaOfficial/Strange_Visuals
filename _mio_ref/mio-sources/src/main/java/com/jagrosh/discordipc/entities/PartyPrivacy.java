package com.jagrosh.discordipc.entities;

public enum PartyPrivacy {
   Private,
   Public;

   public static PartyPrivacy from(int var0) {
      for (PartyPrivacy var4 : values()) {
         if (var4.ordinal() == var0) {
            return var4;
         }
      }

      return Public;
   }

   // $VF: synthetic method
   private static PartyPrivacy[] $values() {
      return new PartyPrivacy[]{Private, Public};
   }
}
