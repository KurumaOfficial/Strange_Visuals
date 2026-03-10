package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.mainmenu.MainMenuService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class MixinTitleScreen {

    @Unique
    private static volatile boolean holo$coreAbsentLogged = false;
    @Unique
    private static volatile boolean holo$serviceMissingLogged = false;
    @Unique
    private static volatile boolean holo$mainMenuDisabledLogged = false;
    @Unique
    private static volatile boolean holo$openFailedLogged = false;

    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    private void holo$redirectToHoloMainMenu(CallbackInfo ci) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            if (!holo$coreAbsentLogged) {
                holo$coreAbsentLogged = true;
                HoloLogger.debug("[MixinTitleScreen] HoloCore not ready - using vanilla TitleScreen");
            }
            return;
        }

        MainMenuService menuService = core.services().get(MainMenuService.class).orElse(null);
        if (menuService == null) {
            if (!holo$serviceMissingLogged) {
                holo$serviceMissingLogged = true;
                HoloLogger.debug("[MixinTitleScreen] MainMenuService missing - using vanilla TitleScreen");
            }
            return;
        }

        if (!menuService.isEnabled()) {
            if (!holo$mainMenuDisabledLogged) {
                holo$mainMenuDisabledLogged = true;
                HoloLogger.debug("[MixinTitleScreen] Holo main menu disabled - using vanilla TitleScreen");
            }
            return;
        }

        if (menuService.openMainMenu()) {
            ci.cancel();
        } else if (!holo$openFailedLogged) {
            holo$openFailedLogged = true;
            HoloLogger.debug("[MixinTitleScreen] MainMenuService declined Holo menu open - keeping vanilla TitleScreen");
        }
    }

    @Unique
    private boolean holo$shouldRedirect() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return false;
        }

        return core.services()
            .get(MainMenuService.class)
            .map(MainMenuService::isEnabled)
            .orElse(false);
    }
}
