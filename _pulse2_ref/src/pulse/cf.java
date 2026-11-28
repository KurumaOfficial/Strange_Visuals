package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;
import net.minecraft.network.protocol.Packet;

public class cf extends bM {
   private final Packet<?> a;
   private final cf.a b;

   public cf(Packet<?> var1, cf.a var2) {
      this.compiled$init$5e8b4e99$355(var1, var2);
   }

   @Generated
   public native Packet<?> d();

   @Generated
   public native cf.a e();

   static {
      NativeMethodLookup.lookup(cf.class, 314);
   }

   public static enum a {
      a,
      b;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(cf.a.class, 313);
         compiled$clinit$68f21116();
      }
   }
}
