package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType1228 implements ArgumentType {
   private final Class m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji;
   private final String m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6;

   public MioType1228(Class var1) {
      this(var1, recoveredText$0());
   }

   public MioType1228(Class var1, String var2) {
      this.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji = var1;
      this.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6 = var2;
   }

   public Enum parse(StringReader var1, int var2) {
      try {

      StringReader var8 = var1;
      String var3 = var8.readString();
      Class var9 = this.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji;

      for (Enum var7 : (Enum[])var9.getEnumConstants()) {
         Enum var11 = var7;
         MioType1228 var10 = this;
         String var10000 = var10.name(var11);
         String var13 = var3;
         String var12 = var10000;
         if (var12.equalsIgnoreCase(var13)) {
            return var7;
         }
      }

      DynamicCommandExceptionType var16 = new DynamicCommandExceptionType(var1x -> {
         String var10000x = recoveredText$1();
         Object[] var3x = new Object[]{this.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6, var1x};
         String var2x = var10000x;
         String var4 = String.format(var2x, var3x);
         return Text.literal(var4);
      });
      String var15 = var3;
      DynamicCommandExceptionType var14 = var16;
      throw var14.create(var15);
   
      } catch (Throwable $sourceException42) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException42);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      Class var3 = this.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji;
      Enum[] var4 = (Enum[])var3.getEnumConstants();
      Stream var10000 = Arrays.stream(var4);
      Function<Enum, String> lambdaLocal6 = this::name;
      Stream var5 = var10000;
      var10000 = var5.map(lambdaLocal6);
      SuggestionsBuilder var8 = var2;
      Stream var7 = var10000;
      return CommandSource.suggestMatching(var7, var8);
   }

   private String name(Enum var1) {
      if (var1 instanceof MioContract1193 var2) {
         return var2.getName();
      } else {
         Enum var3 = var1;
         String var10000 = var3.name();
         Locale var5 = Locale.ROOT;
         String var4 = var10000;
         return var4.toLowerCase(var5);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Enum";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "%s %s doesn't exist";
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, -685246395);
   }
}
