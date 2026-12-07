package dev.kuruma.hooks.mixin;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MouseHandler.class)
public interface QaMouseAccessor {

    @Accessor("xpos")
    void kuruma$sceneX(double x);

    @Accessor("ypos")
    void kuruma$sceneY(double y);
}
