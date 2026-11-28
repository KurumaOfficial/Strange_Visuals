package ru.pulse.mixin;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import pulse.a;
import pulse.kq;
import pulse.kw;

@Mixin({Gui.class})
public class MainMenuReplaceMixin {
   @ModifyVariable(
      method = {"setScreen"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private Screen pulse$replaceTitleScreen(Screen var1) {
      return (Screen)(var1 instanceof TitleScreen && kq.d() && a.j() != null && a.j().n() != null ? new kw() : var1);
   }
}
