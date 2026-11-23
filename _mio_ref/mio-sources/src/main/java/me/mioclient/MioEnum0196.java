package me.mioclient;

import java.util.function.Function;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;

public enum MioEnum0196 implements MioContract1416 {
   XP(var0 -> {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10000 = ((Entity)var1).getX();
      Integer var2 = var0;
      var10000 += var2.intValue();
      double var7 = 0.0;
      double var5 = 0.0;
      double var3 = var10000;
      return BlockPos.ofFloored(var3, var5, var7);
   }),
   XN(var0 -> {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10000 = ((Entity)var1).getX();
      Integer var2 = var0;
      var10000 -= var2.intValue();
      double var7 = 0.0;
      double var5 = 0.0;
      double var3 = var10000;
      return BlockPos.ofFloored(var3, var5, var7);
   }),
   ZP(var0 -> {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10002 = ((Entity)var1).getZ();
      Integer var2 = var0;
      double var7 = var10002 + var2.intValue();
      double var5 = 0.0;
      double var3 = 0.0;
      return BlockPos.ofFloored(var3, var5, var7);
   }),
   ZN(var0 -> {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10002 = ((Entity)var1).getZ();
      Integer var2 = var0;
      double var7 = var10002 - var2.intValue();
      double var5 = 0.0;
      double var3 = 0.0;
      return BlockPos.ofFloored(var3, var5, var7);
   }),
   XP_ZP(var0 -> {
      int var10000 = m$$toUJdJgnDW8v8sRPpCqM8GloTcCbqikr7fAT5gUCwr7l4o8PIc1bXtjwTgvvB2aLelHbs0t1TbFynzp7ftPWuQC8YiVuT1cDY();
      Integer var1 = var0;
      double var9 = var10000 + var1;
      int var10002 = m$$dUEf8BUuOisHAC6WeO7WluYHjMUGbKuqE9qNqHeNcN7r7ZNMOudJjG8UaiK3YcKPPiVyM8aRJVQjRgcXcbGK1LCtIivlZIUNE();
      Integer var2 = var0;
      double var7 = var10002 + var2;
      double var5 = 0.0;
      double var3 = var9;
      return BlockPos.ofFloored(var3, var5, var7);
   }),
   XN_ZP(var0 -> {
      int var10000 = m$$toUJdJgnDW8v8sRPpCqM8GloTcCbqikr7fAT5gUCwr7l4o8PIc1bXtjwTgvvB2aLelHbs0t1TbFynzp7ftPWuQC8YiVuT1cDY();
      Integer var1 = var0;
      double var9 = var10000 - var1;
      int var10002 = m$$dUEf8BUuOisHAC6WeO7WluYHjMUGbKuqE9qNqHeNcN7r7ZNMOudJjG8UaiK3YcKPPiVyM8aRJVQjRgcXcbGK1LCtIivlZIUNE();
      Integer var2 = var0;
      double var7 = var10002 + var2;
      double var5 = 0.0;
      double var3 = var9;
      return BlockPos.ofFloored(var3, var5, var7);
   }),
   XP_ZN(var0 -> {
      int var10000 = m$$toUJdJgnDW8v8sRPpCqM8GloTcCbqikr7fAT5gUCwr7l4o8PIc1bXtjwTgvvB2aLelHbs0t1TbFynzp7ftPWuQC8YiVuT1cDY();
      Integer var1 = var0;
      double var9 = var10000 + var1;
      int var10002 = m$$dUEf8BUuOisHAC6WeO7WluYHjMUGbKuqE9qNqHeNcN7r7ZNMOudJjG8UaiK3YcKPPiVyM8aRJVQjRgcXcbGK1LCtIivlZIUNE();
      Integer var2 = var0;
      double var7 = var10002 - var2;
      double var5 = 0.0;
      double var3 = var9;
      return BlockPos.ofFloored(var3, var5, var7);
   }),
   XN_ZN(var0 -> {
      int var10000 = m$$toUJdJgnDW8v8sRPpCqM8GloTcCbqikr7fAT5gUCwr7l4o8PIc1bXtjwTgvvB2aLelHbs0t1TbFynzp7ftPWuQC8YiVuT1cDY();
      Integer var1 = var0;
      double var9 = var10000 - var1;
      int var10002 = m$$dUEf8BUuOisHAC6WeO7WluYHjMUGbKuqE9qNqHeNcN7r7ZNMOudJjG8UaiK3YcKPPiVyM8aRJVQjRgcXcbGK1LCtIivlZIUNE();
      Integer var2 = var0;
      double var7 = var10002 - var2;
      double var5 = 0.0;
      double var3 = var9;
      return BlockPos.ofFloored(var3, var5, var7);
   });

   public final Function<Integer, BlockPos> m$$UfMz0LCfVzoyhto3fkTcZ46cqkANEH39peFIL07z8LwyqSmLABcxlpGr5jFh6ZMTiv03qGAMz0IuDPstqfv5UbyEnyJBIsMLc;

   MioEnum0196(Function<Integer, BlockPos> var3) {
      this.m$$UfMz0LCfVzoyhto3fkTcZ46cqkANEH39peFIL07z8LwyqSmLABcxlpGr5jFh6ZMTiv03qGAMz0IuDPstqfv5UbyEnyJBIsMLc = var3;
   }

   private static int m$$GGuqswhBOEebDSZTTDMr5Gm9ojPY3IbB5sl64D1NBX2l0cdpAhd3S2CHjso1gBR730VADE7LQpJX7RcEx0tEUxuYe8RN6tbOB() {
      ClientPlayerEntity var0 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var1 = ((Entity)var0).getX();
      double var10000 = Math.abs(var1);
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var4 = ((Entity)var3).getZ();
      double var8 = Math.abs(var4);
      double var6 = var10000;
      return (int)Math.max(var6, var8);
   }

   private static int m$$toUJdJgnDW8v8sRPpCqM8GloTcCbqikr7fAT5gUCwr7l4o8PIc1bXtjwTgvvB2aLelHbs0t1TbFynzp7ftPWuQC8YiVuT1cDY() {
      double var10000 = m$$GGuqswhBOEebDSZTTDMr5Gm9ojPY3IbB5sl64D1NBX2l0cdpAhd3S2CHjso1gBR730VADE7LQpJX7RcEx0tEUxuYe8RN6tbOB();
      ClientPlayerEntity var0 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var1 = ((Entity)var0).getX();
      return (int)(var10000 * Math.signum(var1));
   }

   private static int m$$dUEf8BUuOisHAC6WeO7WluYHjMUGbKuqE9qNqHeNcN7r7ZNMOudJjG8UaiK3YcKPPiVyM8aRJVQjRgcXcbGK1LCtIivlZIUNE() {
      double var10000 = m$$GGuqswhBOEebDSZTTDMr5Gm9ojPY3IbB5sl64D1NBX2l0cdpAhd3S2CHjso1gBR730VADE7LQpJX7RcEx0tEUxuYe8RN6tbOB();
      ClientPlayerEntity var0 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var1 = ((Entity)var0).getZ();
      return (int)(var10000 * Math.signum(var1));
   }

   public static MioEnum0196 m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(float var0) {
      int var2 = -506267385;
      float var1 = var0;

      return switch (MioType0626.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var1, var2)) {
         case 0 -> ZP;
         case 1 -> XN_ZP;
         case 2 -> XN;
         case 3 -> XN_ZN;
         case 4 -> ZN;
         case 5 -> XP_ZN;
         case 6 -> XP;
         case 7 -> XP_ZP;
         default -> null;
      };
   }

   // $VF: synthetic method
   private static MioEnum0196[] m$$p2VhsEqD2kFRG1MFi38YX0PGaJL4oK3MsJNZ4Jbrz3r7eO0CeYuIrfwo0rBgvZYVta9NtfyTNYg7JbGzQfYE5x6Nob2k02ZCs() {
      return new MioEnum0196[]{XP, XN, ZP, ZN, XP_ZP, XN_ZP, XP_ZN, XN_ZN};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
