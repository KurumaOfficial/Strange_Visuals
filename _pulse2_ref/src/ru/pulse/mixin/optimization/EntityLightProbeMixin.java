package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nt;
import pulse.nw;

@Mixin({EntityRenderer.class})
public class EntityLightProbeMixin {
   @Unique
   private static final Vec3 PULSE$PROBED = new Vec3(0.0, 0.0, 0.0);
   @Unique
   private static final MutableBlockPos PULSE$PROBE = new MutableBlockPos();

   @WrapOperation(
      method = {"getPackedLightCoords"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;getLightProbePosition(F)Lnet/minecraft/world/phys/Vec3;"
      )}
   )
   private Vec3 pulse$probe(Entity var1, float var2, Operation<Vec3> var3) {
      if (nw.d && RenderSystem.isOnRenderThread() && nt.a(var1)) {
         PULSE$PROBE.set(
            Mth.floor(Mth.lerp(var2, var1.xo, var1.getX())),
            Mth.floor(Mth.lerp(var2, var1.yo, var1.getY()) + var1.getEyeHeight()),
            Mth.floor(Mth.lerp(var2, var1.zo, var1.getZ()))
         );
         return PULSE$PROBED;
      } else {
         return (Vec3)var3.call(new Object[]{var1, var2});
      }
   }

   @WrapOperation(
      method = {"getPackedLightCoords"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/core/BlockPos;containing(Lnet/minecraft/core/Position;)Lnet/minecraft/core/BlockPos;"
      )}
   )
   private BlockPos pulse$probePos(Position var1, Operation<BlockPos> var2) {
      return (BlockPos)(var1 == PULSE$PROBED ? PULSE$PROBE : (BlockPos)var2.call(new Object[]{var1}));
   }
}
