package ru.pulse.mixin.render.access;

import net.minecraft.client.renderer.feature.FeatureFrameContext;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedFrame;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({PreparedFrame.class})
public interface PreparedFrameAccessor {
   @Accessor("context")
   @Nullable
   FeatureFrameContext pulse$context();
}
