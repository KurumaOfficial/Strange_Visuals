package ru.method.linkenvisuals.punchy.mixin.client.accessor;

import java.util.List;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntityRenderer.class)
public interface LivingEntityRendererAccessor {
  @Accessor("features")
  List<Object> punchy$getLayers();
}
