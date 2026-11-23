package me.mioclient.mixin;

import me.mioclient.MioType0725;
import me.mioclient.ReachModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FluidBlock.class)
public class MioType1829 {
   private static ReachModule reach;

   @Inject(method = "getOutlineShape", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      BlockState var1, BlockView var2, BlockPos var3, ShapeContext var4, CallbackInfoReturnable var5
   ) {
      MinecraftClient var6 = MinecraftClient.getInstance();
      if (((ReachModule)NativeBridge.module(ReachModule.class)).isToggled()
         && (Boolean)((ReachModule)NativeBridge.module(ReachModule.class))
            .m$$tnEMFazFcaXL54zH2OoXJ8Hyjhy4vTIFizcL9vu22gyc0xCBDpTfBT84eViD68vbvj9KypBkqOwD57IY3RfRcN4YtpoliTRFV
            .getValue()
         && (var6.player.getMainHandStack().getItem() instanceof BlockItem || var6.player.getOffHandStack().getItem() instanceof BlockItem)) {
         boolean var7 = false;

         for (Direction var11 : Direction.values()) {
            if (var2.getBlockState(var3.offset(var11)).isAir()) {
               var7 = true;
               break;
            }
         }

         Box var13 = new Box(var3);
         Vec3d var14 = MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos();
         Vec3d var15 = MioType0725.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var14.multiply(-1.0), var13
         );
         double var16 = var15.squaredDistanceTo(var14);
         if (var13.contains(var14)) {
            return;
         }

         if (var16
               < (Float)((ReachModule)NativeBridge.module(ReachModule.class))
                     .m$$9NSeTP4bPnYOONoyae8QEYzHgktON58Q0O1GrMEGZEGWluEiVUmNjEDNeGcLLAZfAAq8LFsi3PQuBvEfYs7akJu9qJQMigYpN
                     .getValue()
                  * (Float)((ReachModule)NativeBridge.module(ReachModule.class))
                     .m$$9NSeTP4bPnYOONoyae8QEYzHgktON58Q0O1GrMEGZEGWluEiVUmNjEDNeGcLLAZfAAq8LFsi3PQuBvEfYs7akJu9qJQMigYpN
                     .getValue()
            && !var7) {
            return;
         }

         var5.setReturnValue(VoxelShapes.fullCube());
         var5.cancel();
      }
   }
}
