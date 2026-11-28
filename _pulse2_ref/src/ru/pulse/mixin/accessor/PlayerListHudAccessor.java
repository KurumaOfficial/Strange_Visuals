package ru.pulse.mixin.accessor;

import java.util.List;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({PlayerTabOverlay.class})
public interface PlayerListHudAccessor {
   @Accessor("header")
   Component getHeader();

   @Accessor("footer")
   Component getFooter();

   @Accessor("visible")
   boolean isVisible();

   @Accessor("visible")
   void setVisible(boolean var1);

   @Invoker("getPlayerInfos")
   List<PlayerInfo> invokeCollectPlayerEntries();
}
