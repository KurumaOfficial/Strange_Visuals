package ru.pulse.mixin.optimization.models;

import java.util.List;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ModelPart.class})
public interface ModelPartCuboidsAccessor {
   @Accessor("cubes")
   List<Cube> pulse$cuboids();

   @Accessor("children")
   Map<String, ModelPart> pulse$children();
}
