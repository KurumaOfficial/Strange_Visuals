package me.mioclient.mixin;

import net.minecraft.client.gui.screen.ChatInputSuggestor.SuggestionWindow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(SuggestionWindow.class)
public interface MioContract1901 {
   @Accessor("completed")
   boolean isCompleted();

   @Accessor("selection")
   int getSelection();

   @Accessor("typedText")
   String getTypedText();
}
