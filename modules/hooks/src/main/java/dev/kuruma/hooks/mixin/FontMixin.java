package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.Font;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Filters at font layout, including text that vanilla split and cached before protection was enabled. */
@Mixin(Font.class)
abstract class FontMixin {

    @ModifyVariable(method = {"prepareText(Ljava/lang/String;FFIZI)Lnet/minecraft/client/gui/Font$PreparedText;",
        "width(Ljava/lang/String;)I"}, at = @At("HEAD"), argsOnly = true)
    private String kuruma$filterString(String text) {
        return RuntimeBridge.filterText(text).toString();
    }

    @ModifyVariable(method = {"prepareText(Lnet/minecraft/util/FormattedCharSequence;FFIZZI)Lnet/minecraft/client/gui/Font$PreparedText;",
        "width(Lnet/minecraft/util/FormattedCharSequence;)I"}, at = @At("HEAD"), argsOnly = true)
    private FormattedCharSequence kuruma$filterGlyphs(FormattedCharSequence text) {
        return RuntimeBridge.filterGlyphs(text);
    }
}
