package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;

public class MioType1484 implements ArgumentType, MioContract1416 {
   private final BiPredicate m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ;
   private final Registry m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5;
   private static final String c = "Element not found \u0001";

   public MioType1484(Registry var1, BiPredicate var2) {
      this.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ = var2;
      this.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5 = var1;
   }

   @Override
   public Object parse(StringReader var1) {
      try {

      StringReader var3 = var1;
      String var2 = var3.readString();
      Registry var10000 = this.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5;
      String var4 = var2;
      Identifier var6 = Identifier.of(var4);
      Registry var5 = var10000;
      Optional var10 = var5.getEntry(var6);
      Supplier<CommandSyntaxException> lambdaLocal8 = () -> {
         DynamicCommandExceptionType var10000x = new DynamicCommandExceptionType(
            var0x -> {
               Object var1xx = var0x;
               String var2xx = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1xx))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(c);
               return Text.of(var2xx);
            }
         );
         String var2x = var2;
         DynamicCommandExceptionType var1x = var10000x;
         return var1x.create(var2x);
      };
      Optional var7 = var10;
      Reference var9 = (Reference)var7.orElseThrow(lambdaLocal8);
      return var9.value();
   
      } catch (Throwable $sourceException51) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException51);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      Registry var3 = this.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5;
      Set var4 = var3.getIds();
      Stream var10000 = var4.stream();
      Predicate<Identifier> lambdaLocal6 = var2x -> {
         Identifier var5x = var2x;
         CommandContext<?> var4x = var1;
         MioType1484 var3x = this;
         return var3x.test(var4x, var5x);
      };
      Stream var5 = var10000;
      var10000 = var5.filter(lambdaLocal6);
      Function<Identifier, String> lambdaLocal8 = Identifier::toShortTranslationKey;
      Stream var7 = var10000;
      var10000 = var7.map(lambdaLocal8);
      SuggestionsBuilder var10 = var2;
      Stream var9 = var10000;
      return CommandSource.suggestMatching(var9, var10);
   }

   private boolean test(CommandContext var1, Identifier var2) {
      BiPredicate var10000 = this.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ;
      Identifier var4 = var2;
      Registry var3 = this.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5;
      Object var7 = var3.get(var4);
      CommandContext<?> var6 = var1;
      BiPredicate var5 = var10000;
      return var5.test(var6, var7);
   }

   public static ArgumentType registry(Registry var0, int var1) {
      return new MioType1484(var0, ((java.util.function.BiPredicate<com.mojang.brigadier.context.CommandContext, java.lang.Object>) ((var0x, var1x) -> true)));
   }

   public static ArgumentType registry(Registry var0, BiPredicate var1, int var2) {
      return new MioType1484(var0, var1);
   }

   public static ArgumentType aliased(Registry var0, IntFunction var1, int var2) {
      return new MioType1484.MioType1485(var0, (var0x, var1x) -> true, var1);
   }

   public static ArgumentType aliased(Registry var0, BiPredicate var1, IntFunction var2, int var3) {
      return new MioType1484.MioType1485(var0, var1, var2);
   }

   public static class MioType1485 implements ArgumentType, MioContract1416 {
      private final Registry m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN;
      private final MioContract1524 m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad;
      private final BiPredicate m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y;
      private final IntFunction m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o;
      private static final String c = "Element not found: \u0001";

      public MioType1485(Registry var1, BiPredicate var2, IntFunction var3) {
         this.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN = var1;
         Registry var4 = var1;
         this.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad = MioContract1524.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var4
         );
         this.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y = var2;
         this.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o = var3;
      }

      public Object[] parse(StringReader var1) {
      try {

         StringReader var6 = var1;
         String var2 = var6.readString();
         String var8 = var2;
         MioContract1524 var7 = this.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad;
         Collection var3 = var7.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var8);
         Collection var9 = var3;
         if (!var9.isEmpty()) {
            Collection var10 = var3;
            Stream var24 = var10.stream();
            Function<MioType0458, Object> lambdaLocal12 = MioType0458::b;
            Stream var11 = var24;
            var24 = var11.map(lambdaLocal12);
            IntFunction var14 = this.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o;
            Stream var13 = var24;
            return var13.toArray(var14);
         } else {
            Registry var10000 = this.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN;
            String var15 = var2;
            Identifier var17 = Identifier.of(var15);
            Registry var16 = var10000;
            Optional var23 = var16.getEntry(var17);
            Supplier<CommandSyntaxException> lambdaLocal19 = () -> {
               DynamicCommandExceptionType var10000x = new DynamicCommandExceptionType(
                  var0x -> {
                     Object var1xx = var0x;
                     String var2xx = new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1xx))
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(c);
                     return Text.of(var2xx);
                  }
               );
               String var2x = var2;
               DynamicCommandExceptionType var1x = var10000x;
               return var1x.create(var2x);
            };
            Optional var18 = var23;
            Reference var20 = (Reference)var18.orElseThrow(lambdaLocal19);
            Object var4 = var20.value();
            byte var22 = 1;
            IntFunction var21 = this.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o;
            Object[] var5 = (Object[])var21.apply(var22);
            var5[0] = var4;
            return var5;
         }
      
      } catch (Throwable $sourceException50) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException50);
      }
}

      @Override
      public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
         MioContract1524 var5 = this.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad;
         Collection var6 = var5.m$$CmNr54TCRXvmRkTf0g2q1yNrR3tI4AkpqtkRYSpQiCZS7FSEpvG4OK84y1Y0CwZHP153WvvqbDNSnj5Y10Dk6X3kd8KP3dqcc();
         Stream var10000 = var6.stream();
         Predicate<String> lambdaLocal8 = var2x -> {
            String var4x = var2x;
            MioContract1524 var3x = this.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad;
            Collection var5x = var3x.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var4x);
            Stream var10000x = var5x.stream();
            Function<MioType0458, Object> lambdaLocal7 = MioType0458::b;
            Stream var6x = var10000x;
            var10000x = var6x.map(lambdaLocal7);
            Predicate<Object> lambdaLocal9 = var2xx -> {
               Object var5xx = var2xx;
               CommandContext<?> var4xx = var1;
               BiPredicate var3xx = this.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y;
               return var3xx.test(var4xx, var5xx);
            };
            Stream var8x = var10000x;
            return var8x.anyMatch(lambdaLocal9);
         };
         Stream var7 = var10000;
         Stream var3 = var7.filter(lambdaLocal8);
         Registry var9 = this.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN;
         Set var10 = var9.getIds();
         var10000 = var10.stream();
         Predicate<Identifier> lambdaLocal12 = var2x -> {
            BiPredicate var10000x = this.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y;
            Identifier var4x = var2x;
            Registry var3x = this.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN;
            Object var7x = var3x.get(var4x);
            CommandContext<?> var6x = var1;
            BiPredicate var5x = var10000x;
            return var5x.test(var6x, var7x);
         };
         Stream var11 = var10000;
         var10000 = var11.filter(lambdaLocal12);
         Function<Identifier, String> lambdaLocal14 = Identifier::toShortTranslationKey;
         Stream var13 = var10000;
         Stream var4 = var13.map(lambdaLocal14);
         Stream var16 = var4;
         Stream var15 = var3;
         var10000 = Stream.concat(var15, var16);
         SuggestionsBuilder var18 = var2;
         Stream var17 = var10000;
         return CommandSource.suggestMatching(var17, var18);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
