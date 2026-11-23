package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.BuiltInExceptionProvider;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import net.minecraft.command.CommandSource;
import net.minecraft.util.crash.CrashException;

public class MioType1156 implements ArgumentType {
   private final String[] m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr;

   public MioType1156(String... var1) {
      this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr = var1;
   }

   public String parse(StringReader var1, int var2) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
      StringReader var8 = var1;
      String var3 = var8.readString();

      for (String var7 : this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr) {
         if (var7.equals(var3)) {
            return var7;
         }
      }

      BuiltInExceptionProvider var9 = CommandSyntaxException.BUILT_IN_EXCEPTIONS;
      DynamicCommandExceptionType var10000 = var9.literalIncorrect();
      String[] var10 = this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr;
      String var13 = Arrays.toString(var10);
      StringReader var12 = var1;
      DynamicCommandExceptionType var11 = var10000;
      throw var11.createWithContext(var12, var13);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      SuggestionsBuilder var8 = var2;
      String var3 = var8.getRemaining();

      for (String var7 : this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr) {
         if (var7.equals(var3)) {
            String var10 = var7;
            SuggestionsBuilder var9 = var2;
            var9.suggest(var10);
            SuggestionsBuilder var11 = var2;
            return var11.buildFuture();
         }
      }

      SuggestionsBuilder var12 = var2;
      String var10000 = var12.getRemaining();
      String var14 = this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr[0];
      String var13 = var10000;
      if (CommandSource.shouldSuggest(var13, var14)) {
         String var16 = this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr[0];
         SuggestionsBuilder var15 = var2;
         var15.suggest(var16);
      }

      SuggestionsBuilder var17 = var2;
      return var17.buildFuture();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
      return this.parse(arg0, -159719619);
   }
}
