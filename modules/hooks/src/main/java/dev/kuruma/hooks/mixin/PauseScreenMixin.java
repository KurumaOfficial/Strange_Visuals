package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.gui.PauseCosmeticsLayout;
import dev.kuruma.hooks.gui.PauseCosmeticsWidget;
import dev.kuruma.hooks.gui.PauseKeysRow;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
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

/**
 * Keeps the vanilla pause actions, leaves through the start screen host (which asks first while the
 * leave guard holds), adds the active GUI style's key manager above the leave button when the style
 * has one, and the active style's cosmetic panel beside them.
 */
@Mixin(PauseScreen.class)
abstract class PauseScreenMixin extends Screen {

    @Shadow @Final private boolean showPauseMenu;
    @Shadow private Button disconnectButton;

    private PauseScreenMixin(Component title) {
        super(title);
    }

    /**
     * The eighth style's pause menu is vanilla's without the feedback and bug report buttons
     * (ADR-0220): that row is not built while the style is chosen.
     */
    @Inject(method = "addFeedbackButtons", at = @At("HEAD"), cancellable = true)
    private static void kuruma$noFeedbackButtons(Screen screen, net.minecraft.client.gui.layouts.GridLayout.RowHelper rows,
                                                 CallbackInfo callback) {
        StartScreens start = RuntimeBridge.startScreens();
        if (start != null && start.selectedId().startsWith("style8")) {
            callback.cancel();
        }
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void kuruma$init(CallbackInfo callback) {
        kuruma$guardLeave();
        kuruma$keys();
        kuruma$cosmetics();
    }

    /**
     * Puts a leave button of the same text and place in front of vanilla's, which leaves through the
     * start screen host: it asks first while the leave guard holds (PvP Safe), then leaves as
     * vanilla's does.
     */
    private void kuruma$guardLeave() {
        StartScreens start = RuntimeBridge.startScreens();
        if (!showPauseMenu || start == null || disconnectButton == null) {
            return;
        }
        Button vanilla = disconnectButton;
        removeWidget(vanilla);
        disconnectButton = addRenderableWidget(Button.builder(vanilla.getMessage(), button -> {
            button.active = false;
            start.leave(this);
        }).bounds(vanilla.getX(), vanilla.getY(), vanilla.getWidth(), vanilla.getHeight()).build());
    }

    private void kuruma$keys() {
        if (!showPauseMenu || !KurumaRuntime.isReady() || disconnectButton == null) {
            return;
        }
        var services = KurumaRuntime.services();
        MenuService menu = services.get(MenuService.class).orElse(null);
        if (menu == null || !menu.hasKeysScreen()) {
            return;
        }
        List<AbstractWidget> widgets = new ArrayList<>();
        for (var child : children()) {
            if (child instanceof AbstractWidget widget) {
                widgets.add(widget);
            }
        }
        int y = PauseKeysRow.makeRoom(widgets, disconnectButton);
        Component label = Component.literal(services.require(LocalizationService.class).get("pause.keys"));
        addRenderableWidget(Button.builder(label, button -> {
            Screen keys = menu.keysScreen(this);
            if (keys != null) {
                minecraft.setScreen(keys);
            }
        }).bounds(disconnectButton.getX(), y, disconnectButton.getWidth(), disconnectButton.getHeight()).build());
    }

    private void kuruma$cosmetics() {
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
