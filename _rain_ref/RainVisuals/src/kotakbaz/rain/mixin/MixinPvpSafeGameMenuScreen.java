package kotakbaz.rain.mixin;

import kotakbaz.rain.integration.FiguraIntegration;
import kotakbaz.rain.module.modules.player.PvpExitGuard;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(GameMenuScreen.class)
public abstract class MixinPvpSafeGameMenuScreen {
    @Unique private boolean rain$disabledByPvpSafe;

    @Inject(method = "tick", at = @At("TAIL"))
    private void rain$updateButtonOnTick(CallbackInfo callbackinfo) {
        this.rain$removeFiguraPauseWidgets();
        this.rain$updateExitButton();
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rain$removeFiguraButtonBeforeRender(
            DrawContext drawcontext, int i, int j, float f, CallbackInfo callbackinfo) {
        this.rain$removeFiguraPauseWidgets();
    }

    @Unique
    private void rain$updateExitButton() {
        ButtonWidget buttonwidget = ((GameMenuScreenAccessor) (Object) this).rain$getExitButton();
        if (buttonwidget != null) {
            boolean flag = PvpExitGuard.INSTANCE.shouldBlockDisconnectButton();
            if (flag) {
                buttonwidget.active = false;
                this.rain$disabledByPvpSafe = true;
            } else {
                if (this.rain$disabledByPvpSafe) {
                    buttonwidget.active = true;
                    this.rain$disabledByPvpSafe = false;
                }
            }
        }
    }

    @Inject(method = "init", at = @At("RETURN"))
    private void rain$updateButtonOnInit(CallbackInfo callbackinfo) {
        this.rain$removeFiguraPauseWidgets();
        this.rain$updateExitButton();
    }

    @Unique
    private void rain$removeFiguraPauseWidgets() {
        GameMenuScreen gamemenuscreen = (GameMenuScreen) (Object) this;

        for (Element element : new ArrayList<Element>(gamemenuscreen.children())) {
            if (FiguraIntegration.isFiguraPauseWidget(element)) {
                ((ScreenWidgetInvoker) (Object) this).rain$invokeRemoveWidget(element);
            }
        }
    }
}
