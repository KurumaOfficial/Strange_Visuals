package com.jagrosh.discordipc.entities.pipe;

public enum PipeStatus {
   UNINITIALIZED,
   CONNECTING,
   CONNECTED,
   CLOSING,
   CLOSED,
   DISCONNECTED;

   // $VF: synthetic method
   private static PipeStatus[] $values() {
      return new PipeStatus[]{UNINITIALIZED, CONNECTING, CONNECTED, CLOSING, CLOSED, DISCONNECTED};
   }
}
