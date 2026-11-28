package ru.pulse.mixin;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import pulse.a;
import pulse.kq;
import pulse.kv;
import ru.pulse.mixin.accessor.GameMenuScreenAccessor;

@Mixin({Gui.class})
public class GameMenuReplaceMixin {
   @ModifyVariable(
      method = {"setScreen"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private Screen pulse$replaceGameMenuScreen(Screen var1) {
      return (Screen)(var1 instanceof PauseScreen && ((GameMenuScreenAccessor)var1).pulse$isShowMenu() && kq.d() && a.j() != null && a.j().n() != null
         ? new kv()
         : var1);
   }
}
