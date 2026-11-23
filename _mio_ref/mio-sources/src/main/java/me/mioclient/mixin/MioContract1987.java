package me.mioclient.mixin;

import java.util.Optional;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ExplosionS2CPacket.class)
public interface MioContract1987 {
   @Mutable
   @Accessor("playerKnockback")
   void setVelocity(Optional var1);
}
