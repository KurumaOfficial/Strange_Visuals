package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import me.mioclient.BetterChatModule;
import me.mioclient.FontsModule;
import me.mioclient.MioClient;
import me.mioclient.MioType0674;
import me.mioclient.MioType1540;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextHandler;
import net.minecraft.client.util.ChatMessages;
import net.minecraft.text.MutableText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChatMessages.class)
public class MioType1872 {
   private static BetterChatModule m$$Gw48TQHnL9wE1pKVnO3peeqCuULQTijTRwfxTRZGAtpJUN2IegLwNLeIxNwjJpzw7yqL1Q0NGT5br83wUb0Z7b6g6Ui7ory5D;
   private static FontsModule m$$gHaS0npaJUYx2f9jho13ztMeXfl1AmzQlqQisQ6rVlfKS4vFVoe6ybaK9YqSVTBk3gjTO69fatNVS0LRdH4ogdmoSiR5CdS2e;
   private static int protectionSeed;

   @ModifyExpressionValue(
      method = "breakRenderedChatMessageLines(Lnet/minecraft/text/StringVisitable;ILnet/minecraft/client/font/TextRenderer;)Ljava/util/List;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/font/TextRenderer;getTextHandler()Lnet/minecraft/client/font/TextHandler;")
   )
   private static TextHandler m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(TextHandler var0) {
      MioType1540 var1 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$UJLH76v3UN7bFSCmh7ev9frX05PfWStzZEUytaZKVIo2dfLOp5vW4GofWSdIWag6hDsZDvXVRdJS4IB262GMQKAqd7Btx7TSm();
      return var1 != null
            && ((FontsModule)NativeBridge.module(FontsModule.class)).isToggled()
            && ((java.lang.Boolean)(((FontsModule)NativeBridge.module(FontsModule.class))
               .m$$CQoDutVF8L7y5IwdPddrKeRezP3tBFu6H0NOEp0SlHZcBzS7fC78SgWQRAhkMYzPlI1Jkm4yxrg5Vp3SGJ1qr8sjnnh2ZpG1r
               .getValue()))
         ? var1.m$$BTjMwUastDOzVnICsIs9HbnrVEwdwut7lhgc1iTgJj9dLFXETGdIkcD8tCc1wNCpRC7kyRzFbGDnTtQH0FF23LuINVKT0FoJw(
            ((2099844237 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (2099844237 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8
         )
         : var0;
   }

   @ModifyVariable(method = "breakRenderedChatMessageLines(Lnet/minecraft/text/StringVisitable;ILnet/minecraft/client/font/TextRenderer;)Ljava/util/List;", at = @At("HEAD"), ordinal = 0, argsOnly = true)
   private static StringVisitable m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(StringVisitable var0) {
      if (((BetterChatModule)NativeBridge.module(BetterChatModule.class)).isToggled()
         && (Boolean)((BetterChatModule)NativeBridge.module(BetterChatModule.class))
            .m$$EgVJE03TK32fV02hkgwuFEel7Q7vUi1F7385pUW9mhorOrVDRld72pl02tvOeL7efmHtUbQwq0b4Ebu19gSPhybiYQTc1jRdx
            .getValue()) {
         List var1 = m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ();
         if (var1.isEmpty()) {
            return var0;
         }

         MutableText var2 = Text.empty();
         var0.visit((var2x, var3) -> {
            m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var2, var3, var2x, var1);
            return Optional.empty();
         }, Style.EMPTY);
         return var2;
      } else {
         return var0;
      }
   }

   private static List m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ() {
      ArrayList var0 = new ArrayList();
      if ((Boolean)((BetterChatModule)NativeBridge.module(BetterChatModule.class))
         .m$$2wsuXZKDj4sb9Xwr5lZsazKGv4eO2AlLLWhu9DeSzW3imNF87rnBPUycGlZtFiGlEbv7pFhAEg6dWuGpno2bkgixBnYehJYrR
         .getValue()) {
         var0.add(
            new ChatNameColor(
               MinecraftClient.getInstance().getSession().getUsername(),
               (Color)((BetterChatModule)NativeBridge.module(BetterChatModule.class))
                  .m$$PmWz4aI4QCgxdPsKZQGDfifMTyHuR2dSQLcXPXjAfs1NWLer0xYftKz8nMqisAU3J0UNbcFxkHDdgV538QufAznoDwjCs26YD
                  .getValue()
            )
         );
      }

      if ((Boolean)((BetterChatModule)NativeBridge.module(BetterChatModule.class))
         .m$$dKvxpY1SGDgjbwzR1PrZiI8IWZ5iP7wwqXrB6tvDjJXDLPlRXT7s003UT0zyjBWOx3Pe6QDulTtqdvq905d25vNpKTSRfOedM
         .getValue()) {
         for (GameProfile var2 : ((java.util.List<com.mojang.authlib.GameProfile>) (java.util.List) (MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX
            .m$$bcr8G5IqI7SUJIgv4JulXl59i1V3o8MXhWSZZidb6kYVmC39iQzC1KY6XDY3ebNtdshi7ZFPIA9UbwpzzBnhAaIfUkyLYbK93(
               -1189749686 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
            )))) {
            var0.add(
               new ChatNameColor(
                  var2.name(),
                  MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX
                     .m$$lqMQkpOJePlf0jJQeNqSsa5OjP4BOtG2kx4ah5r8OXPtZwJACdgDxWq3amagjZhomxfRMV15kEBXVazyCGCNQvziUC0pDADXi(
                        (-1633790878 ^ protectionSeed) >>> (protectionSeed & 31) | (-1633790878 ^ protectionSeed) << 32 - (protectionSeed & 31)
                     )
               )
            );
         }
      }

      if ((Boolean)((BetterChatModule)NativeBridge.module(BetterChatModule.class))
         .m$$eHZGtygcUETRG24ElQZvmxqBlFd8VRubUMgO5O6qxxBCpsoGO0OZUhat4rThMM34vYozm0Z2ydQZKCbtcLgP2P9i9oYNY3Y8G
         .getValue()) {
         for (GameProfile var4 : ((java.util.List<com.mojang.authlib.GameProfile>) (java.util.List) (MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX
            .m$$rcOtvLaqLI5WYn93NJu0XQJXCmhB1hYOSCWBEQG0OzatS4nypLiUEE05hGuACTmL6cg5Rc7PYwr9gP1l3r4yXOu5t5ADHfheR(
               (14555 ^ protectionSeed >>> 16 & 65535) << 16 | 11793 - (protectionSeed & 65535) & 65535
            )))) {
            var0.add(
               new ChatNameColor(
                  var4.name(),
                  MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX
                     .m$$hQUbYtrYprNqGLnSSrRqPTAesNrFi54zf5bD7NmzCEafolqVj0bDKV5e3ZZAPMYri5LRrUAtjvFYOMl5ZX1je7Hf1RV0PHOVJ(
                        (-576178991 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
                     )
               )
            );
         }
      }

      return var0;
   }

   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      MutableText var0, String var1, Style var2, List var3
   ) {
      int var4 = var1.length();
      int var5 = 0;
      int var6 = 0;

      while (var5 < var4) {
         ChatNameColor var7 = null;
         int var8 = 0;

         for (ChatNameColor var10 : (List<ChatNameColor>) var3) {
            String var11 = var10.username();
            int var12 = var11.length();
            if (var12 != 0
               && var5 + var12 <= var4
               && var1.regionMatches(var5, var11, 0, var12)
               && (var5 <= 0 || !m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var1.charAt(var5 - 1)))) {
               int var13 = var5 + var12;
               if ((var13 >= var4 || !m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var1.charAt(var13)))
                  && (var7 == null || var12 > var8)) {
                  var7 = var10;
                  var8 = var12;
               }
            }
         }

         if (var7 == null) {
            var5++;
         } else {
            if (var5 > var6) {
               var0.append(Text.literal(var1.substring(var6, var5)).setStyle(var2));
            }

            String var14 = var1.substring(var5, var5 + var8);
            Color var15 = var7.color();
            MutableText var16 = Text.literal(var14)
               .styled(
                  var2x -> var2x.withColor(
                        new Color(var15.getRed(), var15.getGreen(), var15.getBlue(), (57925 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535))
                           .getRGB()
                     )
                     .withBold(var2.isBold())
                     .withItalic(var2.isItalic())
                     .withUnderline(var2.isUnderlined())
                     .withObfuscated(var2.isObfuscated())
                     .withStrikethrough(var2.isStrikethrough())
               );
            var0.append(var16);
            var5 += var8;
            var6 = var5;
         }
      }

      if (var6 < var4) {
         var0.append(Text.literal(var1.substring(var6)).setStyle(var2));
      }
   }

   private static boolean m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(char var0) {
      return var0 >= (58083 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
            && var0
               <= (
                  ((719835317 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (719835317 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                     ^ protectionSeed >>> 8
               )
         || var0 >= (-1091805713 ^ protectionSeed)
            && var0 <= (((int)(23982L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 48786L) & 65535);
   }
   // Restored from the exact decoded mixin class, including its canonical constructor and accessors.
   static record ChatNameColor(String username, Color color) {
      private static int protectionSeed = 952491447;
   }
}
