package ru.pulse.mixin;

import java.util.function.Consumer;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.OptionInstance.UnitDouble;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.options.SoundOptionsScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kh;
import pulse.sa;

@Mixin({SoundOptionsScreen.class})
public abstract class SoundOptionsScreenMixin extends OptionsSubScreen {
   protected SoundOptionsScreenMixin(Screen var1, Options var2, Component var3) {
      super(var1, var2, var3);
   }

   @Inject(
      method = {"addOptions"},
      at = {@At("TAIL")}
   )
   private void pulse$addVolumeSliders(CallbackInfo var1) {
      this.list.addSmall(new OptionInstance[]{pulse$slider("Музыка эмоций", sa.a(), sa::a), pulse$slider("Озвучка фраз", sa.b(), sa::b)});
   }

   @Unique
   private static OptionInstance<Double> pulse$slider(String var0, double var1, Consumer<Double> var3) {
      return new OptionInstance(
         var0,
         OptionInstance.noTooltip(),
         (var1x, var2) -> var2 <= 0.0 ? Component.literal(kh.a("%s: ВЫКЛ.", kh.a(var0))) : Component.literal(kh.a(var0) + ": " + (int)(var2 * 100.0) + "%"),
         UnitDouble.INSTANCE,
         var1,
         var3::accept
      );
   }
}
