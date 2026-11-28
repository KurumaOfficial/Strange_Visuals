package pulse;

import aethereal.NativeMethodLookup;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.world.entity.Entity;

public final class sq implements jY {
   public static native CopyOnWriteArrayList<Entity> a(Predicate<Entity> var0, sr... var1);

   public static native boolean a(Entity var0);

   @Generated
   private sq() {
      this.compiled$init$5e8b5094$1934();
   }

   static {
      NativeMethodLookup.lookup(sq.class, 1804);
   }
}
