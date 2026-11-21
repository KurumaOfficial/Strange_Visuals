package dev.kuruma.hooks.mixin;

import java.util.List;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/** The chat's message lists, for replacing the last message with a stacked one. */
@Mixin(ChatComponent.class)
public interface ChatComponentAccessor {

    @Accessor("allMessages")
    List<GuiMessage> kuruma$allMessages();

    @Accessor("trimmedMessages")
    List<GuiMessage.Line> kuruma$trimmedMessages();

    @Accessor("chatScrollbarPos")
    int kuruma$scrollbarPos();

    @Invoker("getWidth")
    int kuruma$width();

    @Invoker("getScale")
    double kuruma$scale();

    @Invoker("getLineHeight")
    int kuruma$lineHeight();
}
