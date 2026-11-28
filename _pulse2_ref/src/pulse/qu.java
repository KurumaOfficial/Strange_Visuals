package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Consumer;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.RepositorySource;

public class qu implements RepositorySource {
   public static final String a = "pulse_rp/";

   public native void loadPacks(Consumer<Pack> var1);

   static {
      NativeMethodLookup.lookup(qu.class, 1646);
   }
}
