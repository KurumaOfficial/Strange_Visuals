package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;

public final class ToggleComponent extends MioType0758 {
   public ToggleComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      MioType1490 var3 = new MioType1490();
      String var2 = var10001;
      RequiredArgumentBuilder var14 = MioType0758.argument(var2, var3);
      String var10002 = recoveredText$2();
      BoolArgumentType var5 = BoolArgumentType.bool();
      String var4 = var10002;
      RequiredArgumentBuilder var16 = MioType0758.argument(var4, var5);
      Command var7 = var0 -> {
         String var10001x = recoveredText$1();
         Class<Module> var4x = Module.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         Module var1x = var2x.getArgument(var3x, var4x);
         String var10002x = recoveredText$2();
         Class<Boolean> var7x = Boolean.class;
         String var6x = var10002x;
         CommandContext<?> var5x = var0;
         Boolean var8x = var5x.getArgument(var6x, var7x);
         boolean var10x = var8x;
         Module var9x = var1x;
         var9x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10x);
         return 1;
      };
      RequiredArgumentBuilder var6 = var16;
      ArgumentBuilder var9 = var6.executes(var7);
      RequiredArgumentBuilder var8 = var14;
      RequiredArgumentBuilder var15 = (RequiredArgumentBuilder)var8.then(var9);
      Command var11 = var0 -> {
         String var10001x = recoveredText$1();
         Class<Module> var4x = Module.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         Module var1x = var2x.getArgument(var3x, var4x);
         Module var5x = var1x;
         var5x.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
         return 1;
      };
      RequiredArgumentBuilder var10 = var15;
      ArgumentBuilder var13 = var10.executes(var11);
      LiteralArgumentBuilder var12 = var1;
      var12.then(var13);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "toggle";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "module";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "state";
   }
}
