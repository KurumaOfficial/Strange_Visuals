package ru.pulse.mixin;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.contents.PlainTextContents.LiteralContents;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import pulse.jY;
import pulse.kC;
import pulse.lL;

@Mixin({LiteralContents.class})
public class TextMixin implements jY {
   @Shadow
   @Final
   private String text;
   @Unique
   private static final Pattern holyWorldPattern = Pattern.compile("(СолоЛайт|ДуоЛайт|ТриоЛайт|КланЛайт)\\s*#(\\d{1,2})");
   @Unique
   private static final Pattern funTimePattern = Pattern.compile("Анархия-(\\d+)");
   @Unique
   private static volatile ServerData cachedServerEntry;
   @Unique
   private static volatile boolean cachedSupported;

   @ModifyArg(
      method = {"visit(Lnet/minecraft/network/chat/FormattedText$ContentConsumer;)Ljava/util/Optional;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/chat/FormattedText$ContentConsumer;accept(Ljava/lang/String;)Ljava/util/Optional;"
      )},
      index = 0
   )
   private String redirectVisitor(String var1) {
      return this.getProcessedText(var1);
   }

   @ModifyArg(
      method = {"visit(Lnet/minecraft/network/chat/FormattedText$StyledContentConsumer;Lnet/minecraft/network/chat/Style;)Ljava/util/Optional;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/chat/FormattedText$StyledContentConsumer;accept(Lnet/minecraft/network/chat/Style;Ljava/lang/String;)Ljava/util/Optional;"
      )},
      index = 1
   )
   private String redirectStyledVisitor(String var1) {
      return this.getProcessedText(var1);
   }

   @Unique
   private String getProcessedText(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         lL var2 = kC.ad;
         if (var2 == null || !var2.l()) {
            return var1;
         } else if (lL.p()) {
            return var1;
         } else {
            String var3 = var1;
            boolean var4 = false;
            if (var2.c.c() && a_ != null && a_.getUser() != null) {
               String var5 = lL.a(var1, a_.getUser().getName());
               if (var5 != var1) {
                  var3 = var5;
                  var4 = true;
               }
            }

            if (var2.d.c() && isSupportedServer()) {
               String var8 = hideServerNumber(var3);
               if (var8 != var3) {
                  var3 = var8;
                  var4 = true;
               }
            }

            return var3;
         }
      } else {
         return var1;
      }
   }

   @Unique
   private static boolean isSupportedServer() {
      ServerData var0 = a_ == null ? null : a_.getCurrentServer();
      if (var0 == null) {
         if (cachedServerEntry != null) {
            cachedSupported = false;
            cachedServerEntry = null;
         }

         return false;
      } else if (var0 == cachedServerEntry) {
         return cachedSupported;
      } else {
         String var1 = var0.ip.toLowerCase();
         boolean var2 = var1.contains("holyworld") || var1.contains("funtime");
         cachedSupported = var2;
         cachedServerEntry = var0;
         return var2;
      }
   }

   @Unique
   private static String hideServerNumber(String var0) {
      if (var0.indexOf(1051) >= 0 || var0.indexOf(35) >= 0) {
         Matcher var1 = holyWorldPattern.matcher(var0);
         if (var1.find()) {
            return var1.replaceAll("127.0.0.1");
         }
      }

      if (var0.indexOf(1040) >= 0 && var0.indexOf(45) >= 0) {
         Matcher var2 = funTimePattern.matcher(var0);
         if (var2.find()) {
            return var2.replaceAll("127.0.0.1");
         }
      }

      return var0;
   }
}
