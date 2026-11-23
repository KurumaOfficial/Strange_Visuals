package ru.method.linkenvisuals.api.mixins;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.screen.overlay.LinkenConnectRenderer;

/**
 * «Загрузка территории» в кастомном окне подключения — прямой миксин, а не общий перехват в
 * {@link ScreenMixin}. {@code DownloadingTerrainScreen} ПЕРЕОПРЕДЕЛЯЕТ {@code render}: вызывает
 * {@code super.render} (который общий перехват отменял) и после него сам дорисовывает свой
 * заголовок {@code drawCenteredTextWithShadow} — отмена базового метода это не останавливала,
 * и ванильный титул печатался поверх нашего окна.
 */
@Mixin(DownloadingTerrainScreen.class)
public abstract class DownloadingTerrainScreenMixin {

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void linkenvisuals$connectFlowSkin(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        Screen self = (Screen) (Object) this;
        if (!LinkenConnectRenderer.covers(self)) return;
        ci.cancel();
        LinkenConnectRenderer.render(context, mouseX, mouseY,
                LinkenConnectRenderer.stageOf(self),
                LinkenConnectRenderer.targetName(),
                LinkenConnectRenderer.targetAddress(),
                false);
    }
}
