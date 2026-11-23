package com.jagrosh.discordipc.entities;

public enum User$User$DefaultAvatar {
   BLURPLE("6debd47ed13483642cf09e832ed0bc1b"),
   GREY("322c936a8c8be1b803cd94861bdfa868"),
   GREEN("dd4dbc0016779df1378e7812eabaa04d"),
   ORANGE("0e291f67c9274a1abdddeb3fd919cbaa"),
   RED("1cbd08c76f8af6dddce02c5138971129"),
   PINK("1b3106e166c99cc64682");

   private final String text;

   User$User$DefaultAvatar(String var3) {
      this.text = var3;
   }

   @Override
   public String toString() {
      return this.text;
   }

   // $VF: synthetic method
   private static User$User$DefaultAvatar[] $values() {
      return new User$User$DefaultAvatar[]{BLURPLE, GREY, GREEN, ORANGE, RED, PINK};
   }
}
