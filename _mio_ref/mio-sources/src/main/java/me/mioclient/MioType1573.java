package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType1573 implements ArgumentType {
   private static final String a = "Macro %s doesn't exists";

   public MioType1579 parse(StringReader var1, int var2) {
      try {

      StringReader var6 = var1;
      String var3 = var6.readString();
      MioType0509 var7 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
      List var8 = (List)var7.getRegistry();
      Iterator var4 = var8.iterator();

      MioType1579 var5;
      String var12;
      String var13;
      do {
         Iterator var9 = var4;
         if (!var9.hasNext()) {
            DynamicCommandExceptionType var16 = new DynamicCommandExceptionType(var0 -> {
               String var10000x = a;
               Object[] var2x = new Object[]{var0};
               String var1x = var10000x;
               String var3x = String.format(var1x, var2x);
               return Text.literal(var3x);
            });
            String var15 = var3;
            DynamicCommandExceptionType var14 = var16;
            throw var14.create(var15);
         }

         Iterator var10 = var4;
         var5 = (MioType1579)var10.next();
         MioType1579 var11 = var5;
         String var10000 = var11.getName();
         var13 = var3;
         var12 = var10000;
      } while (!var12.equalsIgnoreCase(var13));

      return var5;
   
      } catch (Throwable $sourceException55) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException55);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      MioType0509 var3 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
      List var4 = (List)var3.getRegistry();
      Stream var10000 = var4.stream();
      Function<MioType1579, String> lambdaLocal6 = MioType1695::getName;
      Stream var5 = var10000;
      var10000 = var5.map(lambdaLocal6);
      SuggestionsBuilder var8 = var2;
      Stream var7 = var10000;
      return CommandSource.suggestMatching(var7, var8);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, -415761440);
   }
}
