package kotakbaz.rain.mixin;

import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.util.Identifier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(ItemCooldownManager.class)
public interface ItemCooldownManagerAccessor {
    public @Accessor("entries") Map<Identifier, Object> rain$getEntries();

    public @Accessor("tick") int rain$getTick();
}
