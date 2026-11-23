package me.mioclient.mixin;

import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PingResultS2CPacket.class)
public interface MioContract1919 {
   @Mutable
   @Accessor("startTime")
   long mio$startTime();

   @Mutable
   @Accessor("startTime")
   void mio$startTime(long var1);
}
