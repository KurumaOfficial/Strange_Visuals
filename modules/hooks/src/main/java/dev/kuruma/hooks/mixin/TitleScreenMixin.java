package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.api.start.TitleVersionLine;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Gives vanilla's title screen, when it is shown by choice, a button in its top right corner (110 by
 * 20, 4 from the edges) that goes back to the client's start screens; a title screen of the client's built on it
 * may write its own version line (ADR-0490).
 */
@Mixin(TitleScreen.class)
abstract class TitleScreenMixin extends Screen {

    private TitleScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void kuruma$init(CallbackInfo callback) {
        StartScreens start = RuntimeBridge.startScreens();
        // Only on vanilla's own menu: a style's menu built on vanilla's screen (ADR-0485) has the client's look already.
        if (start == null || start.restorableNameKey() == null || !StartScreens.VANILLA.equals(start.selectedId())) {
            return;
        }
        var services = KurumaRuntime.services();
        String label = String.format(java.util.Locale.ROOT, services.require(LocalizationService.class).get("startscreen.restore"),
            services.require(ClientBranding.class).name());
        addRenderableWidget(Button.builder(Component.literal(label), button -> start.restore())
            .bounds(width - 110 - 4, 4, 110, 20).build());
    }

    @ModifyArg(method = "render", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;III)V"),
        index = 1)
    private String kuruma$versionLine(String vanilla) {
        return (Object) this instanceof TitleVersionLine line ? line.versionLine(vanilla) : vanilla;
    }
}
