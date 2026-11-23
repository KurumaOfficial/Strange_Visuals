package kotakbaz.rain.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.suggestion.Suggestions;

import kotakbaz.rain.command.CommandManager;

import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.widget.TextFieldWidget;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.concurrent.CompletableFuture;

@Mixin(ChatInputSuggestor.class)
public abstract class MixinChatInputSuggestor {
    @Shadow private ParseResults<?> parse;
    @Shadow private CompletableFuture<Suggestions> pendingSuggestions;
    @Shadow @Final TextFieldWidget textField;

    @Shadow
    public abstract void show(boolean flag);

    @Inject(
            method = "refresh",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lcom/mojang/brigadier/StringReader;canRead()Z",
                            remap = false),
            cancellable = true)
    private void onRefresh(CallbackInfo callbackinfo, @Local StringReader stringreader) {
        String s = CommandManager.INSTANCE.getPrefix();
        if (stringreader.canRead(s.length())
                && stringreader.getString().startsWith(s, stringreader.getCursor())) {
            stringreader.setCursor(stringreader.getCursor() + s.length());
            ParseResults parseresults = CommandManager.INSTANCE.parse(stringreader);
            if (parseresults != null) {
                this.parse = parseresults;
                int i = this.textField.getCursor();
                if (i >= s.length()) {
                    this.pendingSuggestions = CommandManager.INSTANCE.suggest(this.parse, i);
                    this.pendingSuggestions.thenRun(
                            () -> {
                                if (this.pendingSuggestions.isDone()) {
                                    this.show(false);
                                }
                            });
                }

                callbackinfo.cancel();
            }
        }
    }
}
