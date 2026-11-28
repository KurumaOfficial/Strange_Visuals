package ru.pulse.mixin.accessor;

import net.minecraft.client.gui.screens.PauseScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({PauseScreen.class})
public interface GameMenuScreenAccessor {
   @Accessor("showPauseMenu")
   boolean pulse$isShowMenu();
}
