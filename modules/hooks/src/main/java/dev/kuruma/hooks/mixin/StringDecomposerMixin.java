package dev.kuruma.hooks.mixin;

import dev.kuruma.api.text.NameProtectionService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.util.StringDecomposer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Replaces protected player names in every string visited during text rendering.
 */
@Mixin(StringDecomposer.class)
public abstract class StringDecomposerMixin {
    @ModifyVariable(
        method = "iterateFormatted(Ljava/lang/String;ILnet/minecraft/network/chat/Style;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z",
        at = @At("HEAD"),
        argsOnly = true,
        ordinal = 0
    )
    private static String kuruma$protectName(String text) {
        NameProtectionService service = KurumaCore.nameProtectionService();
        return service == null ? text : service.protect(text);
    }
}
