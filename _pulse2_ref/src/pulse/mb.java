package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;

public record mb() {
   private final Identifier a;
   private final SoundSource b;
   private final float c;
   private final float d;
   private final Vec3 e;
   private final BlockPos f;
   private final long g;

   public mb(Identifier var1, SoundSource var2, float var3, float var4, Vec3 var5, BlockPos var6, long var7) {
      this.compiled$init$5e8b4fcb$1427(var1, var2, var3, var4, var5, var6, var7);
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Identifier a();

   public native SoundSource b();

   public native float c();

   public native float d();

   public native Vec3 e();

   public native BlockPos f();

   public native long g();

   static {
      NativeMethodLookup.lookup(mb.class, 1338);
   }
}
