package ru.pulse.mixin.handanim.accessor;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.object.boat.AbstractBoatModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({AbstractBoatModel.class})
public interface AbstractBoatModelAccessor {
   @Accessor("leftPaddle")
   ModelPart handanim$getLeftPaddle();

   @Accessor("rightPaddle")
   ModelPart handanim$getRightPaddle();
}
