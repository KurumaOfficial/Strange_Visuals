package kotakbaz.rain.mixin;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.config.MainMenuSettings;
import kotakbaz.rain.integration.DiscordPresence;
import kotakbaz.rain.integration.FiguraIntegration;
import kotakbaz.rain.module.ModuleManager;
import kotakbaz.rain.ui.mainmenu.RainMainMenuScreen;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.world.ClientWorld;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MixinMinecraftClient {
    @Unique private boolean rain$restoreMainMenuAfterResize;

    @Inject(method = "onResolutionChanged", at = @At("TAIL"))
    private void rain$restoreMainMenuAfterResize(CallbackInfo callbackinfo) {
        if (this.rain$restoreMainMenuAfterResize) {
            this.rain$restoreMainMenuAfterResize = false;
            MinecraftClient minecraftclient = (MinecraftClient) (Object) this;
            Screen screen = minecraftclient.currentScreen;
            if (screen == null
                    || screen instanceof TitleScreen
                    || screen instanceof RainMainMenuScreen) {
                minecraftclient.setScreen(
                        (Screen)
                                (MainMenuSettings.isCustomMenuEnabled()
                                        ? new RainMainMenuScreen()
                                        : new TitleScreen()));
            }
        }
    }

    @Inject(method = "onResolutionChanged", at = @At("HEAD"))
    private void rain$rememberMainMenuBeforeResize(CallbackInfo callbackinfo) {
        MinecraftClient minecraftclient = (MinecraftClient) (Object) this;
        Screen screen = minecraftclient.currentScreen;
        this.rain$restoreMainMenuAfterResize =
                minecraftclient.world == null
                        && (screen instanceof RainMainMenuScreen || screen instanceof TitleScreen);
    }

    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen rain$replaceTitleScreen(Screen screen) {
        if (FiguraIntegration.isFiguraScreen(screen)) {
            return null;
        } else {
            return (Screen)
                    (screen instanceof TitleScreen && MainMenuSettings.isCustomMenuEnabled()
                            ? new RainMainMenuScreen()
                            : screen);
        }
    }

    @Inject(method = "joinWorld", at = @At("TAIL"))
    private void rain$syncAvailabilityOnWorldChange(
            ClientWorld clientworld, CallbackInfo callbackinfo) {
        ModuleManager.INSTANCE.syncAvailabilityStates();
        DiscordPresence.refreshPresence();
    }

    @Inject(method = "openGameMenu", at = @At("HEAD"), cancellable = true)
    public void onOpenGameMenu(boolean flag, CallbackInfo callbackinfo) {
        if (RainClient.INSTANCE.getCustomScreen() != null) {
            callbackinfo.cancel();
        }
    }

    @Inject(method = "close", at = @At("HEAD"))
    private void rain$shutdownDiscordRpc(CallbackInfo callbackinfo) {
        DiscordPresence.shutdown();
    }
}
