package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.command.CommandSource;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class MioType1150 implements ArgumentType, MioContract1416 {
   private static final String c = "Element not found \u0001";

   public String parse(StringReader var1, int var2) {
      try {

      StringReader var6 = var1;
      String var3 = var6.readString();
      ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      DynamicRegistryManager var4 = ((World)var7).getRegistryManager();
      RegistryKey var9 = RegistryKeys.ENCHANTMENT;
      DynamicRegistryManager var8 = var4;
      Registry var5 = var8.getOrThrow(var9);
      String var10 = var3;
      Identifier var12 = Identifier.of(var10);
      Registry var11 = var5;
      Optional var10000 = var11.getEntry(var12);
      Supplier<CommandSyntaxException> lambdaLocal14 = () -> {
         DynamicCommandExceptionType var10000x = new DynamicCommandExceptionType(
            var0x -> {
               Object var1xx = var0x;
               String var2xx = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1xx))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(c);
               return Text.of(var2xx);
            }
         );
         String var2x = var3;
         DynamicCommandExceptionType var1x = var10000x;
         return var1x.create(var2x);
      };
      Optional var13 = var10000;
      var13.orElseThrow(lambdaLocal14);
      return var3;
   
      } catch (Throwable $sourceException39) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException39);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      DynamicRegistryManager var3 = ((World)var5).getRegistryManager();
      RegistryKey var7 = RegistryKeys.ENCHANTMENT;
      DynamicRegistryManager var6 = var3;
      Registry var4 = var6.getOrThrow(var7);
      Registry var8 = var4;
      Set var9 = var8.getIds();
      Stream var10000 = var9.stream();
      Function<Identifier, String> lambdaLocal11 = Identifier::toShortTranslationKey;
      Stream var10 = var10000;
      var10000 = var10.map(lambdaLocal11);
      SuggestionsBuilder var13 = var2;
      Stream var12 = var10000;
      return CommandSource.suggestMatching(var12, var13);
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 870693170);
   }
}
