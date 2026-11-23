package me.mioclient.mixin;

import java.util.List;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipPositioner;
import net.minecraft.text.Style;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(DrawContext.class)
public interface MioContract1951 {
   @Invoker("drawTooltipImmediately")
   void drawTooltipsHook(TextRenderer var1, List var2, int var3, int var4, TooltipPositioner var5, Identifier var6);

   @Accessor("clickStyle")
   void mio$clickStyle(Style var1);

   @Accessor("hoverStyle")
   void mio$hoverStyle(Style var1);

   @Accessor("mouseY")
   int mio$mouseY();

   @Accessor("mouseX")
   int mio$mouseX();
}
