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
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;

public class MioType0210 extends LiteralArgumentBuilder {
   public MioType0210(String var1) {
      super(var1);
   }

   @Override
   public LiteralCommandNode build() {
      MioType0210 var4 = this;
      String var10002 = var4.getLiteral();
      MioType0210 var5 = this;
      Command var10003 = var5.getCommand();
      MioType0210 var6 = this;
      Predicate var10004 = var6.getRequirement();
      MioType0210 var7 = this;
      CommandNode var10005 = var7.getRedirect();
      MioType0210 var8 = this;
      RedirectModifier var10006 = var8.getRedirectModifier();
      MioType0210 var9 = this;
      MioType0210.MioType0211 var1 = new MioType0210.MioType0211(var10002, var10003, var10004, var10005, var10006, var9.isFork());
      MioType0210 var10 = this;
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
         MioType0210.MioType0211 var14 = var1;
         var14.addChild(var15);
      }
   }

   public static class MioType0211 extends LiteralCommandNode {
      public MioType0211(String var1, Command var2, Predicate var3, CommandNode var4, RedirectModifier var5, boolean var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      @Override
      public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
         MioType1681 var5 = MioClient.m$$ekoFkoxrNbpTPfptwSYFSqrCIi7OGixyjCXEdw2ZXrtdU1FY3yt8ZQVISZrI0VJFwzTbwbuMgVOyMcSRGnyN1yxcRhB1RCrYW;
         List var6 = (List)var5.getRegistry();
         Iterator var3 = var6.iterator();

         String var11;
         String var12;
         do {
            Iterator var7 = var3;
            if (!var7.hasNext()) {
               return super.listSuggestions(var1, var2);
            }

            Iterator var8 = var3;
            MioType0758 var4 = (MioType0758)var8.next();
            MioType0758 var9 = var4;
            String var10000 = var9.getName();
            SuggestionsBuilder var10 = var2;
            var12 = var10.getRemainingLowerCase();
            var11 = var10000;
         } while (!var11.startsWith(var12));

         return Suggestions.empty();
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
