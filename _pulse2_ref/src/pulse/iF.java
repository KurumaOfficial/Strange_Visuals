package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

final class iF {
   static final float a = 2.0F;
   static final float b = 1.4F;
   private static final double f = 0.6;
   private static final double g = 0.25;
   private static final double h = 0.001;
   private static final AABB i;
   final Vec3 c;
   final Direction d;
   final float e;
   private static final Direction[] j;

   private iF(Vec3 var1, Direction var2, float var3) {
      this.compiled$init$5e8b4f33$1164(var1, var2, var3);
   }

   native Vec3 a();

   native boolean b();

   static native BlockHitResult a(Level var0, Entity var1, Vec3 var2, Vec3 var3);

   private static native boolean a(BlockState var0, BlockGetter var1, BlockPos var2, VoxelShape var3);

   static native iF a(Level var0, BlockHitResult var1);

   private static native AABB a(Level var0, BlockPos var1, Direction var2, Vec3 var3);

   private static native boolean a(AABB var0, Vec3 var1, Axis var2);

   static native iF a(Level var0, Vec3 var1);

   private static native float a(Level var0, Vec3 var1, Direction var2);

   private static native boolean a(Level var0, Vec3 var1, boolean var2);

   static {
      NativeMethodLookup.lookup(iF.class, 1078);
      compiled$clinit$5e8b4f33();
   }
}
