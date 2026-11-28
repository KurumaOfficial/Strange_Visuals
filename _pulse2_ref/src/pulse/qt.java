package pulse;

import aethereal.NativeMethodLookup;
import java.io.InputStream;
import java.util.Set;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.AbstractPackMetadataResources;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.resources.IoSupplier;

public class qt extends AbstractPackMetadataResources implements PackResources {
   private final qs a;

   public qt(PackLocationInfo var1, qs var2) {
      super(var1);
      this.compiled$init$5e8b5059$1749(var1, var2);
   }

   private static native IoSupplier<InputStream> a(byte[] var0);

   public native IoSupplier<InputStream> getRootResource(String... var1);

   public native IoSupplier<InputStream> getResource(PackType var1, Identifier var2);

   public native void listResources(PackType var1, String var2, String var3, ResourceOutput var4);

   public native Set<String> getNamespaces(PackType var1);

   public native void close();

   static {
      NativeMethodLookup.lookup(qt.class, 1644);
   }
}
