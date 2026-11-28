package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;
import net.minecraft.world.entity.player.Player;

public class ch extends bN {
   private final Player a;
   private final double b;
   private final double c;
   private final double d;

   @Generated
   public native Player a();

   @Generated
   public native double b();

   @Generated
   public native double c();

   @Generated
   public native double d();

   @Generated
   public ch(Player var1, double var2, double var4, double var6) {
      this.compiled$init$5e8b4e9b$357(var1, var2, var4, var6);
   }

   static {
      NativeMethodLookup.lookup(ch.class, 316);
   }
}
