package me.mioclient.mixin;

import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(QueryPingC2SPacket.class)
public interface MioContract1927 {
   @Accessor("startTime")
   @Mutable
   void mio$startTime(long var1);

   @Accessor("startTime")
   @Mutable
   long mio$startTime();
}
