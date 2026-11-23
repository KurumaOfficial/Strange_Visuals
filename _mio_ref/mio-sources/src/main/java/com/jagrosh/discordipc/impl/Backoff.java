package com.jagrosh.discordipc.impl;

import java.util.Random;

public class Backoff {
   private final long minAmount;
   private final long maxAmount;
   private final Random randGenerator;
   private long current;
   private int fails;

   public Backoff(long var1, long var3) {
      this.minAmount = var1;
      this.maxAmount = var3;
      this.current = var1;
      this.fails = 0;
      this.randGenerator = new Random();
   }

   public void reset() {
      this.fails = 0;
      this.current = this.minAmount;
   }

   public long nextDelay() {
      this.fails++;
      double var1 = this.current * 2.0 * this.rand01();
      this.current = Math.min(this.current + (long)var1, this.maxAmount);
      return this.current;
   }

   private double rand01() {
      return this.randGenerator.nextDouble();
   }
}
