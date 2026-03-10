package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.mainmenu.MainMenuService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.hooks.render.HoloLoadingScreenRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DownloadingTerrainScreen.class)
public abstract class MixinDownloadingTerrainScreen {

    @Unique
    private static volatile boolean holo$coreAbsentLogged = false;
    @Unique
    private static volatile boolean holo$serviceMissingLogged = false;
    @Unique
    private static volatile boolean holo$loadingDisabledLogged = false;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void holo$renderCustomTerrainLoading(
        DrawContext context,
        int mouseX,
        int mouseY,
        float delta,
        CallbackInfo ci
    ) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            if (!holo$coreAbsentLogged) {
                holo$coreAbsentLogged = true;
                HoloLogger.debug("[MixinDownloadingTerrainScreen] HoloCore not ready - using vanilla DownloadingTerrainScreen");
            }
            return;
        }

        MainMenuService menuService = core.services().get(MainMenuService.class).orElse(null);
        if (menuService == null) {
            if (!holo$serviceMissingLogged) {
                holo$serviceMissingLogged = true;
                HoloLogger.debug("[MixinDownloadingTerrainScreen] MainMenuService missing - using vanilla DownloadingTerrainScreen");
            }
            return;
        }

        if (!menuService.isLoadingScreenEnabled()) {
            if (!holo$loadingDisabledLogged) {
                holo$loadingDisabledLogged = true;
                HoloLogger.debug("[MixinDownloadingTerrainScreen] Loading screen disabled - using vanilla DownloadingTerrainScreen");
            }
            return;
        }

        ci.cancel();
        holo$renderHoloTerrainLoading(context);
    }

    @Unique
    private void holo$renderHoloTerrainLoading(DrawContext context) {
        DownloadingTerrainScreen self = (DownloadingTerrainScreen) (Object) this;
        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer textRenderer = client.textRenderer;
        String loadingText = Text.translatable("screen.holo_hooks.loading_terrain").getString();
        HoloLoadingScreenRenderer.renderTerrainLoading(
            context,
            textRenderer,
            self.width,
            self.height,
            loadingText
        );
    }
}
