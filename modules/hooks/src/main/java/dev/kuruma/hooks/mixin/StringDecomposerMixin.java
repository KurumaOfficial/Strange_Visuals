package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.util.StringDecomposer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/** Passes every formatted string vanilla turns into characters through the text filter. */
@Mixin(StringDecomposer.class)
abstract class StringDecomposerMixin {

    @ModifyArg(
        method = "iterateFormatted(Ljava/lang/String;ILnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/util/StringDecomposer;iterateFormatted(Ljava/lang/String;ILnet/minecraft/network/chat/Style;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z"),
        index = 0
    )
    private static String kuruma$filter(String text) {
        return RuntimeBridge.filterText(text).toString();
    }
}
