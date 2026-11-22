package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.hooks.gui.PauseCosmeticsLayout;
import dev.kuruma.hooks.gui.PauseCosmeticsWidget;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Keeps the vanilla pause actions and adds the active style's cosmetic panel beside them. */
@Mixin(PauseScreen.class)
abstract class PauseScreenMixin extends Screen {

    @Shadow @Final private boolean showPauseMenu;

    private PauseScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void kuruma$cosmetics(CallbackInfo callback) {
        if (!showPauseMenu || !KurumaRuntime.isReady() || minecraft.player == null) {
            return;
        }
        var services = KurumaRuntime.services();
        var layout = PauseCosmeticsLayout.fit(width, height);
        if (layout == null || services.require(Cosmetics.class).categories().isEmpty()) {
            return;
        }
        for (var child : children()) {
            if (child instanceof StringWidget title) {
                title.setX(layout.buttonsX() + (layout.buttonsWidth() - title.getWidth()) / 2);
            } else if (child instanceof AbstractWidget widget) {
                widget.setX(layout.buttonX(widget.getX(), width));
                widget.setWidth(layout.buttonWidth(widget.getWidth()));
            }
        }
        addRenderableWidget(new PauseCosmeticsWidget(layout, services));
    }
}
