package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.LivingEntity;

@io
public class iL extends in implements jY {
   private LivingEntity a;
   private final Map<LivingEntity, sm> b;
   private final sm c;
   private boolean d;

   public iL() {
      this.compiled$init$5e8b4f39$1177();
   }

   @EventHandler
   public native void a(cr var1);

   public native boolean d();

   @Override
   public native void e();

   @Generated
   public native LivingEntity f();

   static {
      NativeMethodLookup.lookup(iL.class, 1091);
   }
}
