package pulse;

import java.util.function.Consumer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public interface gM {
   void a(KeyMapping var1);

   void a(Consumer<Minecraft> var1);

   void a(Identifier var1, Consumer<ResourceManager> var2);
}
