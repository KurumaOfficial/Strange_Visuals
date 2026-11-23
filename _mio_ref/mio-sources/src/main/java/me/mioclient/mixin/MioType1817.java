package me.mioclient.mixin;

import me.mioclient.NameProtectModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.TextVisitFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(TextVisitFactory.class)
public class MioType1817 {
   private static NameProtectModule m$$eeiN2jq33Lqn2YZUNhkqEK6BJLqMVjJY9o1sJtkRg5wItpLNa0OT3b48f25Wx7xrLtDmFKLlpYQEwMH73EcMnxwVt2ux8qiwT;
   private static int protectionSeed;

   @ModifyArg(
      method = "visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/text/TextVisitFactory;visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
         ordinal = 0
      ),
      index = 0
   )
   private static String m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(String var0) {
      if (((NameProtectModule)NativeBridge.module(NameProtectModule.class)).isToggled() && MinecraftClient.getInstance().world != null) {
         var0 = ((NameProtectModule)NativeBridge.module(NameProtectModule.class))
            .m$$OAJeKimWntwdeHKCMkJRhNlDq3bhz0P8PPjtKdgUhZokmwQSp1xSM5Sq72dODEerIWrsSccbuhsOvao2ZUU0LGuz90pc9HAZm(
               var0, (1132995985 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535)
            );
      }

      return var0;
   }
}
