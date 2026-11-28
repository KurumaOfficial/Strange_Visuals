package ru.pulse.mixin.accessor;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.Objective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Hud.class})
public interface InGameHudInvoker {
   @Invoker("displayScoreboardSidebar")
   void pulse$renderScoreboardSidebar(GuiGraphicsExtractor var1, Objective var2);

   @Accessor("title")
   Component pulse$getTitle();

   @Accessor("subtitle")
   Component pulse$getSubtitle();

   @Accessor("titleTime")
   int pulse$getTitleRemainTicks();

   @Accessor("overlayMessageString")
   Component pulse$getOverlayMessage();

   @Accessor("overlayMessageTime")
   int pulse$getOverlayRemaining();
}
