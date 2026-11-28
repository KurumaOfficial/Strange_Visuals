package ru.pulse.mixin.handanim.accessor;

import java.util.List;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({LivingEntityRenderer.class})
public interface LivingEntityRendererAccessor {
   @Accessor("layers")
   List<Object> handanim$getLayers();
}
