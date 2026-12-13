package dev.kuruma.hooks.mixin;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.hooks.StatusScreens;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** The connecting screen in the chosen start screen style's look: its title and the connection's step; the cancel button stays vanilla's. */
@Mixin(ConnectScreen.class)
abstract class ConnectScreenStatusMixin extends Screen {

    @Shadow
    private Component status;

    protected ConnectScreenStatusMixin(Component title) {
        super(title);
    }

    @Unique
    private static boolean kuruma$confirmed;

    /** Ask before vanilla starts its connection thread, including direct joins and Quick Play. */
    @Inject(method = "startConnecting", at = @At("HEAD"), cancellable = true)
    private static void kuruma$warn(Screen parent, Minecraft client, ServerAddress address, ServerData server,
                                    boolean quickPlay, TransferState transfer, CallbackInfo callback) {
        if (kuruma$confirmed || client.screen instanceof ConnectScreen || !KurumaRuntime.isReady()) {
            return;
        }
        callback.cancel();
        LocalizationService lang = KurumaRuntime.services().require(LocalizationService.class);
        client.setScreen(new ConfirmScreen(accepted -> {
            if (!accepted) {
                client.setScreen(parent);
                return;
            }
            kuruma$confirmed = true;
            try {
                ConnectScreen.startConnecting(parent, client, address, server, quickPlay, transfer);
            } finally {
                kuruma$confirmed = false;
            }
        }, Component.literal(lang.get("connection.risk.title")).withStyle(net.minecraft.ChatFormatting.GOLD),
            Component.literal(lang.get("connection.risk.body")),
            Component.literal(lang.get("connection.risk.join")), CommonComponents.GUI_CANCEL));
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void kuruma$status(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        if (StatusScreens.paint(this, graphics, mouseX, mouseY, partialTick, Component.translatable("connect.connecting"),
            status, -1.0F)) {
            callback.cancel();
        }
    }
}
