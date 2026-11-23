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

public class MioType0768 implements ArgumentType {
   private static final String a = "Preset category not found \u0001";

   public static MioType0597 getManager(CommandContext var0, String var1, int var2) {
      Class<MioEnum0077> var6 = MioEnum0077.class;
      String var5 = var1;
      CommandContext<?> var4 = var0;
      MioEnum0077 var3 = var4.getArgument(var5, var6);
      MioEnum0077 var8 = var3;
      MioType0151 var7 = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
      return var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
   }

   public MioEnum0077 parse(StringReader var1, int var2) {
      try {

      StringReader var5 = var1;
      String var3 = var5.readString();
      String var6 = var3;
      MioEnum0077 var4 = MioEnum0077.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var6);
      if (var4 == null) {
         DynamicCommandExceptionType var10000 = new DynamicCommandExceptionType(
            var0 -> {
               Object var1x = var0;
               String var2x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1x))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(a);
               return Text.of(var2x);
            }
         );
         String var8 = var3;
         DynamicCommandExceptionType var7 = var10000;
         throw var7.create(var8);
      } else {
         return var4;
      }
   
      } catch (Throwable $sourceException34) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException34);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      MioEnum0077[] var3 = MioEnum0077.values();
      Stream var10000 = Arrays.stream(var3);
      Function<MioEnum0077, String> lambdaLocal5 = var0 -> {
         MioEnum0077 var1x = var0;
         String var10000x = var1x.getName();
         Locale var3x = Locale.ROOT;
         String var2x = var10000x;
         return var2x.toLowerCase(var3x);
      };
      Stream var4 = var10000;
      var10000 = var4.map(lambdaLocal5);
      SuggestionsBuilder var7 = var2;
      Stream var6 = var10000;
      return CommandSource.suggestMatching(var6, var7);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, -184155788);
   }
}
