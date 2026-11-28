package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Options;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bO;
import pulse.bZ;

@Environment(EnvType.CLIENT)
@Mixin({KeyboardInput.class})
public class KeyboardInputMixin extends ClientInput {
   @Shadow
   @Final
   private Options options;

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onTick(CallbackInfo var1) {
      this.keyPresses = new Input(
         this.options.keyUp.isDown(),
         this.options.keyDown.isDown(),
         this.options.keyLeft.isDown(),
         this.options.keyRight.isDown(),
         this.options.keyJump.isDown(),
         this.options.keyShift.isDown(),
         this.options.keySprint.isDown()
      );
      float var2 = getMovementMultiplier(this.keyPresses.forward(), this.keyPresses.backward());
      float var3 = getMovementMultiplier(this.keyPresses.left(), this.keyPresses.right());
      bZ var4 = new bZ(var2, var3, this.keyPresses.jump(), this.keyPresses.shift(), 0.3F);
      bO.a.post(var4);
      if (var4.c()) {
         this.keyPresses = new Input(false, false, false, false, false, false, this.keyPresses.sprint());
         this.moveVector = Vec2.ZERO;
      } else {
         float var5 = var4.d();
         float var6 = var4.e();
         this.keyPresses = new Input(var5 > 0.0F, var5 < 0.0F, var6 > 0.0F, var6 < 0.0F, var4.f(), var4.g(), this.keyPresses.sprint());
         this.moveVector = new Vec2(var6, var5).normalized();
      }

      var1.cancel();
   }

   @Unique
   private static float getMovementMultiplier(boolean var0, boolean var1) {
      if (var0 == var1) {
         return 0.0F;
      } else {
         return var0 ? 1.0F : -1.0F;
      }
   }
}
