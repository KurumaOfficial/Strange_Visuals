package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.mainmenu.MainMenuService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.hooks.render.HoloLoadingScreenRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ConnectScreen.class)
public abstract class MixinConnectScreen {

    @Shadow
    private Text status;

    @Unique
    private static volatile boolean holo$coreAbsentLogged = false;
    @Unique
    private static volatile boolean holo$serviceMissingLogged = false;
    @Unique
    private static volatile boolean holo$loadingDisabledLogged = false;

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void holo$renderCustomConnectScreen(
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
                HoloLogger.debug("[MixinConnectScreen] HoloCore not ready - using vanilla ConnectScreen");
            }
            return;
        }

        MainMenuService menuService = core.services().get(MainMenuService.class).orElse(null);
        if (menuService == null) {
            if (!holo$serviceMissingLogged) {
                holo$serviceMissingLogged = true;
                HoloLogger.debug("[MixinConnectScreen] MainMenuService missing - using vanilla ConnectScreen");
            }
            return;
        }

        if (!menuService.isLoadingScreenEnabled()) {
            if (!holo$loadingDisabledLogged) {
                holo$loadingDisabledLogged = true;
                HoloLogger.debug("[MixinConnectScreen] Loading screen disabled - using vanilla ConnectScreen");
            }
            return;
        }

        ci.cancel();
        holo$renderHoloConnectScreen(context);
    }

    @Unique
    private void holo$renderHoloConnectScreen(DrawContext context) {
        ConnectScreen self = (ConnectScreen) (Object) this;
        MinecraftClient client = MinecraftClient.getInstance();
        TextRenderer textRenderer = client.textRenderer;
        String statusText = this.status != null
            ? this.status.getString()
            : Text.translatable("screen.holo_hooks.connect.default_status").getString();
        String cancelHint = Text.translatable("screen.holo_hooks.connect.cancel_hint").getString();
        HoloLoadingScreenRenderer.renderConnectScreen(
            context,
            textRenderer,
            self.width,
            self.height,
            statusText,
            cancelHint
        );
    }
}
