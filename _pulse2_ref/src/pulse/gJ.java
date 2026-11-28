package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Consumer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public class gJ implements gM {
   @Override
   public native void a(KeyMapping var1);

   @Override
   public native void a(Consumer<Minecraft> var1);

   @Override
   public native void a(Identifier var1, Consumer<ResourceManager> var2);

   static {
      NativeMethodLookup.lookup(gJ.class, 870);
   }
}
