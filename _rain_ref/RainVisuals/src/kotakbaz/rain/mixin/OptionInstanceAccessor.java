package kotakbaz.rain.mixin;

import net.minecraft.client.option.SimpleOption;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(SimpleOption.class)
public interface OptionInstanceAccessor<T> {
    public @Accessor("value") void rain$setValue(T t);
}
