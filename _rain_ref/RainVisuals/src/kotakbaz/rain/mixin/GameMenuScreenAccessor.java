package kotakbaz.rain.mixin;

import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.widget.ButtonWidget;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GameMenuScreen.class)
public interface GameMenuScreenAccessor {
    public @Accessor("exitButton") ButtonWidget rain$getExitButton();
}
