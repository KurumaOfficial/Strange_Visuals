package me.mioclient.mixin;

import java.util.UUID;
import net.minecraft.client.session.Session;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Session.class)
public interface MioContract1893 {
   @Mutable
   @Accessor("username")
   void setUsername(String var1);

   @Mutable
   @Accessor("uuid")
   void setUuid(UUID var1);
}
