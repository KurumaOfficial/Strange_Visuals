package kotakbaz.rain.mixin;

import kotakbaz.rain.config.MainMenuSettings;
import kotakbaz.rain.ui.mainmenu.RainMainMenuScreen;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class MixinTitleScreen extends Screen {
    protected MixinTitleScreen(Text text) {
        super(text);
    }

    @Inject(method = "init", at = @At("RETURN"))
    private void rain$openMainMenu(CallbackInfo callbackinfo) {
        MinecraftClient minecraftclient = MinecraftClient.getInstance();
        Screen screen = minecraftclient.currentScreen;
        if (MainMenuSettings.isCustomMenuEnabled()) {
            if (screen instanceof TitleScreen) {
                minecraftclient.setScreen(new RainMainMenuScreen());
            }
        } else {
            this.addDrawableChild(
                    ButtonWidget.builder(
                                    Text.literal("Меню Rain"),
                                    buttonwidget -> {
                                        MainMenuSettings.setCustomMenuEnabled(true);
                                        minecraftclient.setScreen(new RainMainMenuScreen());
                                    })
                            .dimensions(10, this.height - 55, 100, 20)
                            .build());
        }
    }
}
