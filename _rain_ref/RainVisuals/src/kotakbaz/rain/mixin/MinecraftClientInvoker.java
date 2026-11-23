package kotakbaz.rain.mixin;

import net.minecraft.client.MinecraftClient;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MinecraftClient.class)
public interface MinecraftClientInvoker {
    public @Invoker("doAttack") boolean rain$doAttack();

    public @Invoker("doItemUse") void rain$doItemUse();
}
