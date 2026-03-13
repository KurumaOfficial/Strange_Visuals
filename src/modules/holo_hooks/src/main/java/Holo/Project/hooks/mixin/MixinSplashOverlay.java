/**
 * Mixin для SplashOverlay — замена экрана загрузки Mojang.
 *
 * <p>SplashOverlay — это "красный экран" с логотипом Mojang, который показывается
 * при запуске игры во время загрузки ресурсов.</p>
 *
 * <h2>ВАЖНО:</h2>
 * <p>Во время загрузки ресурсов шрифты и текстуры ЕЩЁ НЕ ЗАГРУЖЕНЫ!
 * Поэтому нельзя использовать drawText() или текстуры.
 * Можно использовать только context.fill() для простых прямоугольников.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.mainmenu.MainMenuService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.hooks.render.HoloSplashRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.resource.ResourceReload;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;
import java.util.function.Consumer;

@Mixin(SplashOverlay.class)
public abstract class MixinSplashOverlay {

    @Unique
    private static volatile boolean holo$coreAbsentLogged = false;
    @Unique
    private static volatile boolean holo$serviceMissingLogged = false;

    @Shadow
    @Final
    private MinecraftClient client;

    @Shadow
    @Final
    private ResourceReload reload;

    @Shadow
    @Final
    private Consumer<Optional<Throwable>> exceptionHandler;

    @Shadow
    private long reloadCompleteTime;

    // Константы цвета были перемещены в HoloSplashRenderer (M-6).
    // Splash рендерится здесь намеренно: во время SplashOverlay шрифты и текстуры ещё не загружены,
    // поэтому отдельный Screen-контракт для loading stage не используется.

    /**
     * Перехватываем рендер SplashOverlay и заменяем на наш.
     */
    @Inject(
        method = "render",
        at = @At("HEAD"),
        cancellable = true
    )
    private void holo$renderCustomSplash(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            if (!holo$coreAbsentLogged) {
                holo$coreAbsentLogged = true;
                HoloLogger.warn("[MixinSplashOverlay] HoloCore not ready - using vanilla SplashOverlay");
            }
            return;
        }

        MainMenuService menuService = core.services()
            .get(MainMenuService.class)
            .orElse(null);

        if (menuService == null) {
            if (!holo$serviceMissingLogged) {
                holo$serviceMissingLogged = true;
                HoloLogger.warn("[MixinSplashOverlay] MainMenuService missing - using vanilla SplashOverlay");
            }
            return;
        }

        if (!menuService.isLoadingScreenEnabled()) {
            return;
        }

        ci.cancel();
        holo$renderHoloSplash(context);
    }

    /**
     * Lifecycle-логика splash: делегирует визуал в {@link HoloSplashRenderer},
     * управляет fade-out и завершением overlay.
     */
    @Unique
    private void holo$renderHoloSplash(DrawContext context) {
        int width  = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();

        // Визуальный рендер делегирован в HoloSplashRenderer (M-6)
        HoloSplashRenderer.renderBackground(context, width, height);
        HoloSplashRenderer.renderLogoGeometric(context, width, height);
        HoloSplashRenderer.renderProgressBar(context, width, height, this.reload.getProgress());

        // Lifecycle: завершение загрузки
        if (this.reload.isComplete()) {
            if (this.reloadCompleteTime == -1L) {
                this.reloadCompleteTime = System.currentTimeMillis();
            }

            long timeSinceComplete = System.currentTimeMillis() - this.reloadCompleteTime;

            if (timeSinceComplete >= 500L) {
                this.exceptionHandler.accept(Optional.empty());
                this.client.setOverlay(null);
            }
        }
    }
}
