package com.jagrosh.discordipc;

public enum IPCClient$IPCClient$Event {
   NULL(false),
   READY(false),
   ERROR(false),
   ACTIVITY_JOIN(true),
   ACTIVITY_SPECTATE(true),
   ACTIVITY_JOIN_REQUEST(true),
   UNKNOWN(false);

   private final boolean subscribable;

   IPCClient$IPCClient$Event(boolean var3) {
      this.subscribable = var3;
   }

   static IPCClient$IPCClient$Event of(String var0) {
      if (var0 == null) {
         return NULL;
      }

      for (IPCClient$IPCClient$Event var4 : values()) {
         if (var4 != UNKNOWN && var4.name().equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return UNKNOWN;
   }

   public boolean isSubscribable() {
      return this.subscribable;
   }

   // $VF: synthetic method
   private static IPCClient$IPCClient$Event[] $values() {
      return new IPCClient$IPCClient$Event[]{NULL, READY, ERROR, ACTIVITY_JOIN, ACTIVITY_SPECTATE, ACTIVITY_JOIN_REQUEST, UNKNOWN};
   }
}
