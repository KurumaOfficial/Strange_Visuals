package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.RedirectModifier;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;

public final class MioType0628 extends LiteralArgumentBuilder {
   public MioType0628(String var1) {
      super(var1);
   }

   @Override
   public LiteralCommandNode build() {
      MioType0628 var4 = this;
      String var10002 = var4.getLiteral();
      MioType0628 var5 = this;
      Command var10003 = var5.getCommand();
      MioType0628 var6 = this;
      Predicate var10004 = var6.getRequirement();
      MioType0628 var7 = this;
      CommandNode var10005 = var7.getRedirect();
      MioType0628 var8 = this;
      RedirectModifier var10006 = var8.getRedirectModifier();
      MioType0628 var9 = this;
      MioType0628.MioType0629 var1 = new MioType0628.MioType0629(var10002, var10003, var10004, var10005, var10006, var9.isFork());
      MioType0628 var10 = this;
      Collection var11 = var10.getArguments();
      Iterator var2 = var11.iterator();

      while (true) {
         Iterator var12 = var2;
         if (!var12.hasNext()) {
            return var1;
         }

         Iterator var13 = var2;
         CommandNode var3 = (CommandNode)var13.next();
         CommandNode var15 = var3;
         MioType0628.MioType0629 var14 = var1;
         var14.addChild(var15);
      }
   }

   public static class MioType0629 extends LiteralCommandNode {
      public MioType0629(String var1, Command var2, Predicate var3, CommandNode var4, RedirectModifier var5, boolean var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      @Override
      public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
         MioType0628.MioType0629 var3 = this;
         String var10000 = var3.getName();
         SuggestionsBuilder var4 = var2;
         String var6 = var4.getRemainingLowerCase();
         String var5 = var10000;
         if (var5.startsWith(var6)) {
            SuggestionsBuilder var7 = var2;
            String var8 = var7.getRemainingLowerCase();
            if (var8.length() > 3) {
               MioType0628.MioType0629 var9 = this;
               String var11 = var9.getName();
               SuggestionsBuilder var10 = var2;
               SuggestionsBuilder var12 = var10.suggest(var11);
               return var12.buildFuture();
            }
         }

         return Suggestions.empty();
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
