package ru.pulse.mixin.accessor;

import net.minecraft.client.gui.screens.options.controls.KeyBindsList;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({KeyBindsScreen.class})
public interface KeybindsScreenAccessor {
   @Accessor("keyBindsList")
   KeyBindsList pulse$controlsList();
}
