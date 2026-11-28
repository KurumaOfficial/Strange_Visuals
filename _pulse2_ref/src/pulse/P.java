package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;

public record P() {
   private final Minecraft a;
   private final g b;
   private final Consumer<List<e>> c;
   private final BooleanSupplier d;

   public P(Minecraft var1, g var2, Consumer<List<e>> var3, BooleanSupplier var4) {
      this.compiled$init$72889f5a$84(var1, var2, var3, var4);
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Minecraft a();

   public native g b();

   public native Consumer<List<e>> c();

   public native BooleanSupplier d();

   static {
      NativeMethodLookup.lookup(P.class, 83);
   }
}
