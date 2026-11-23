package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;

public final class SayComponent extends MioType0758 {
   public SayComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      StringArgumentType var3 = StringArgumentType.greedyString();
      String var2 = var10001;
      RequiredArgumentBuilder var8 = MioType0758.argument(var2, var3);
      Command var5 = var0 -> {
         String var10001x = recoveredText$1();
         Class<String> var4x = String.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         String var1x = var2x.getArgument(var3x, var4x);
         int var6x = -1720953652;
         String var5x = var1x;
         MioType0941.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var5x, var6x);
         return 1;
      };
      RequiredArgumentBuilder var4 = var8;
      ArgumentBuilder var7 = var4.executes(var5);
      LiteralArgumentBuilder var6 = var1;
      var6.then(var7);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "say";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "message";
   }
}
