package com.jagrosh.discordipc.entities;

public enum Packet$Packet$OpCode {
   HANDSHAKE,
   FRAME,
   CLOSE,
   PING,
   PONG;

   // $VF: synthetic method
   private static Packet$Packet$OpCode[] $values() {
      return new Packet$Packet$OpCode[]{HANDSHAKE, FRAME, CLOSE, PING, PONG};
   }
}
