package pulse;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;

public interface jY {
   Minecraft a_ = Minecraft.getInstance();
   Window b_ = a_.getWindow();

   static Window e_() {
      return Minecraft.getInstance().getWindow();
   }
}
