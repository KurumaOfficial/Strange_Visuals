package kotakbaz.rain.mixin;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.List;

@Mixin(ChatHud.class)
public interface ChatComponentAccessor {
    public @Accessor("messages") List<ChatHudLine> rain$getAllMessages();

    public @Invoker("refresh") void rain$refreshTrimmedMessages();
}
