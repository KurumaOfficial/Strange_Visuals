package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.hud.HudManagerService;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Mixin для ChatScreen — реализует drag HUD-элементов во время открытого чата.
 *
 * <p>1:1 аналог {@code ChatScreenMixin} из оригинала.
 * Перехватывает {@code mouseClicked} и пробрасывает в {@link HudManagerService}.</p>
 *
 * <p>Остановка drag происходит автоматически в {@code HudManager.onRenderHud()}
 * через GLFW-проверку состояния LMB каждый кадр.</p>
 *
 * <p>NOTE: mouseReleased не инжектируется здесь, т.к. ChatScreen в 1.21.4
 * не объявляет этот метод самостоятельно — он унаследован от Screen.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
@Mixin(ChatScreen.class)
public abstract class MixinChatScreen {

    /**
     * Перехватываем mouseClicked — запускаем drag на HUD-элементе под курсором.
     *
     * <p>1:1 с {@code ChatScreenMixin.onMouseClicked(@TAIL)} из оригинала.</p>
     */
    @Inject(method = "mouseClicked", at = @At("TAIL"))
    private void holo$onMouseClicked(
        double mouseX, double mouseY, int button,
        CallbackInfoReturnable<Boolean> cir
    ) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return;

        core.services()
            .get(HudManagerService.class)
            .ifPresent(hm -> hm.handleMouseClicked(mouseX, mouseY, button));
    }
}
