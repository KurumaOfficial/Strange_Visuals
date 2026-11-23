package com.jagrosh.discordipc.entities;

import java.util.function.Consumer;

public class Callback {
   private final Consumer success;
   private final Consumer failure;

   public Callback() {
      this(null, null);
   }

   public Callback(Consumer var1) {
      this(var1, null);
   }

   public Callback(Consumer var1, Consumer var2) {
      this.success = var1;
      this.failure = var2;
   }

   public boolean isEmpty() {
      return this.success == null && this.failure == null;
   }

   public void succeed(Packet var1) {
      if (this.success != null) {
         this.success.accept(var1);
      }
   }

   public void fail(String var1) {
      if (this.failure != null) {
         this.failure.accept(var1);
      }
   }
}
