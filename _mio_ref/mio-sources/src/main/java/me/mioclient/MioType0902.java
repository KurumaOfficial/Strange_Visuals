package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.registry.Registry;

public class MioType0902 implements ArgumentType, MioContract1416 {
   private final String m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq;
   private final Module m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb;
   private static final String c = "\u0001:\u0001";

   public String parse(StringReader var1, int var2) {
      StringReader var4 = var1;
      String var3 = var4.getRemaining();
      StringReader var5 = var1;
      int var7 = var5.getTotalLength();
      StringReader var6 = var1;
      var6.setCursor(var7);
      return var3;
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      MioType0042 var3;
      try {
         int var14 = -1894229731;
         String var13 = this.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq;
         Module var12 = this.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb;
         CommandContext<?> var11 = var1;
         var3 = MioType0379.getOption(var11, var12, var13, var14);
      } catch (Exception var91) {
         return Suggestions.empty();
      }

      if (var3 instanceof MioType1316 var103) {
         int var16 = 155362704;
         MioType1316 var15 = var103;
         MioType0251 var104 = MioType0251.bool(var15, var16);
         SuggestionsBuilder var19 = var2;
         CommandContext<?> var18 = var1;
         MioType0251 var17 = var104;
         return var17.listSuggestions(var18, var19);
      } else if (var3 instanceof MioType0394 var4) {
         int var21 = -1247798321;
         MioType0394 var20 = var4;
         Enum var22 = (Enum)var20.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(var21);
         Class var23 = var22.getDeclaringClass();
         Enum[] var24 = (Enum[])var23.getEnumConstants();
         Stream var100 = Arrays.stream(var24);
         Predicate<Enum> lambdaLocal26 = var0 -> {
            int var2x = 1387100127;
            Enum var1x = var0;
            return !MioType0208.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var1x, var2x);
         };
         Stream var25 = var100;
         var100 = var25.filter(lambdaLocal26);
         Function<Enum, String> lambdaLocal28 = MioType0902::getName;
         Stream var27 = var100;
         var100 = var27.map(lambdaLocal28);
         SuggestionsBuilder var30 = var2;
         Stream var29 = var100;
         return CommandSource.suggestMatching(var29, var30);
      } else if (var3 instanceof MioType0535 var5) {
         MioType0535 var31 = var5;
         Number var92 = (Number)var31.getValue();
         SuggestionsBuilder var32 = var2;
         String var33 = var32.getRemaining();
         if (var33.isBlank()) {
            MioType0535 var34 = var5;
            Object var35 = var34.getValue();
            String var37 = String.valueOf(var35);
            SuggestionsBuilder var36 = var2;
            SuggestionsBuilder var38 = var36.suggest(var37);
            return var38.buildFuture();
         } else if (var92 instanceof Float) {
            int var40 = 1436193584;
            MioType0535 var39 = var5;
            Float var41 = (Float)((Number)var39.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(var40));
            float var98 = var41;
            int var43 = -661211107;
            MioType0535 var42 = var5;
            Float var44 = (Float)((Number)var42.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var43));
            float var46 = var44;
            float var45 = var98;
            FloatArgumentType var99 = FloatArgumentType.floatArg(var45, var46);
            SuggestionsBuilder var49 = var2;
            CommandContext<?> var48 = var1;
            FloatArgumentType var47 = var99;
            return var47.listSuggestions(var48, var49);
         } else if (var92 instanceof Double) {
            int var51 = 1436193584;
            MioType0535 var50 = var5;
            Double var52 = (Double)((Number)var50.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(var51));
            double var96 = var52;
            int var54 = -661211107;
            MioType0535 var53 = var5;
            Double var55 = (Double)((Number)var53.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var54));
            double var58 = var55;
            double var56 = var96;
            DoubleArgumentType var97 = DoubleArgumentType.doubleArg(var56, var58);
            SuggestionsBuilder var62 = var2;
            CommandContext<?> var61 = var1;
            DoubleArgumentType var60 = var97;
            return var60.listSuggestions(var61, var62);
         } else {
            int var64 = 1436193584;
            MioType0535 var63 = var5;
            Integer var65 = (Integer)((Number)var63.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(var64));
            int var94 = var65;
            int var67 = -661211107;
            MioType0535 var66 = var5;
            Integer var68 = (Integer)((Number)var66.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var67));
            int var70 = var68;
            int var69 = var94;
            IntegerArgumentType var95 = IntegerArgumentType.integer(var69, var70);
            SuggestionsBuilder var73 = var2;
            CommandContext<?> var72 = var1;
            IntegerArgumentType var71 = var95;
            return var71.listSuggestions(var72, var73);
         }
      } else if (var3 instanceof MioType0708 var6) {
         int var75 = -842041164;
         MioType0708 var74 = var6;
         Collection var8 = var74.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var75);
         if (var3 instanceof MioType1310 var9) {
            int var77 = 781981758;
            MioType1310 var76 = var9;
            Registry var78 = var76.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var77);
            MioContract1524 var10 = MioContract1524.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var78);
            if (var10 != MioContract1524.m$$JSoAl0USS9T9wefCPoW4i4GgSH6Lrm3SBMuPNPXhJNtXKSY6r6Spvlvc7qivBh79Vf3bOi13GVgAU14snIhr9DUAkkotn5VaK) {
               MioContract1524 var79 = var10;
               Collection var81 = var79.m$$CmNr54TCRXvmRkTf0g2q1yNrR3tI4AkpqtkRYSpQiCZS7FSEpvG4OK84y1Y0CwZHP153WvvqbDNSnj5Y10Dk6X3kd8KP3dqcc();
               Collection var80 = var8;
               var80.addAll(var81);
            }
         }

         SuggestionsBuilder var83 = var2;
         Collection var82 = var8;
         return CommandSource.suggestMatching(var82, var83);
      } else if (var3 instanceof MioType1613 var7) {
         int var85 = 209908458;
         MioType0285 var84 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa;
         Set var86 = var84.m$$uDBdY09SLTCwxn9gEqY8mleW7Tk6063rv2C1UrAcFdaodG6Y8mgDNOOq87ZT7Oil35ZewsT8ILGGyE7uB2PdQ6fnwQbPZfTMk(var85);
         Stream var10000 = var86.stream();
         Function<MioType0478, String> lambdaLocal88 = var0 -> {
            MioType0478 var1x = var0;
            String var10000x = var1x.m$$GG1jveGPKTO9fBR5cKTYlcP444LevIMLaz27VLWtpGglBsI6fayOnbHDSTNLaAgqHVshqA3JYmADcy1ogzxTuIuvat1h4EIxB();
            int var3x = 301791371;
            MioType0478 var2x = var0;
            return new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2x.getName(var3x))
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000x)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(c);
         };
         Stream var87 = var10000;
         var10000 = var87.map(lambdaLocal88);
         SuggestionsBuilder var90 = var2;
         Stream var89 = var10000;
         return CommandSource.suggestMatching(var89, var90);
      } else {
         return ArgumentType.super.listSuggestions(var1, var2);
      }
   }

   public MioType0902(Module var1, String var2) {
      this.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq = var2;
      this.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb = var1;
   }

   public static MioType0902 value(Module var0, String var1, int var2) {
      return new MioType0902(var0, var1);
   }

   private static String getName(Enum var0) {
      if (var0 instanceof MioContract1193 var1) {
         MioContract1193 var2 = var1;
         String var3 = var2.getName();
         return var3.toLowerCase();
      } else {
         Enum var4 = var0;
         String var5 = var4.name();
         return var5.toLowerCase();
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, -1047920601);
   }
}
