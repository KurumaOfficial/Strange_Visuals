package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class cn extends bM {
   private final Player a;
   private final Level b;
   private final InteractionHand c;

   @Generated
   public native Player d();

   @Generated
   public native Level e();

   @Generated
   public native InteractionHand f();

   @Generated
   public cn(Player var1, Level var2, InteractionHand var3) {
      this.compiled$init$5e8b4ea1$364(var1, var2, var3);
   }

   static {
      NativeMethodLookup.lookup(cn.class, 322);
   }
}
