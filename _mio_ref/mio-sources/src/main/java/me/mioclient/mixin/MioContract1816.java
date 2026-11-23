package me.mioclient.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerEntity.class)
public interface MioContract1816 {
   @Invoker("applyMovementSpeedFactors")
   Vec2f mio$applyMovementSpeedFactors(Vec2f var1);

   @Accessor("ticksSinceLastPositionPacketSent")
   void mio$setTicksSinceLastPositionPacketSent(int var1);

   @Accessor("ticksSinceLastPositionPacketSent")
   int mio$getTicksSinceLastPositionPacketSent();

   @Accessor("lastOnGround")
   boolean lastOnGround();

   @Accessor("lastYawClient")
   float lastYaw();

   @Accessor("lastSprinting")
   void mio$setLastSprinting(boolean var1);

   @Accessor("lastPlayerInput")
   void mio$setLastPlayerInput(PlayerInput var1);
}
