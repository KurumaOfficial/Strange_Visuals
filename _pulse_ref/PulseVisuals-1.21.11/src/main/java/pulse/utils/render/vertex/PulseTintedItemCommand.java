package pulse.utils.render.vertex;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public interface PulseTintedItemCommand {
   void pulse$setTint(int var1);

   int pulse$getTint();
}
