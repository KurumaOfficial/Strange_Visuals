package me.mioclient;

import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;

public record MioType0717(Direction a, Box b) {
   public static MioType0717 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Direction var0, VoxelShape var1
   ) {
      Direction var2 = var0;
      Direction var10002 = var2.getOpposite();
      VoxelShape var3 = var1;
      return new MioType0717(var10002, var3.getBoundingBox());
   }

   public Direction m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB(int var1) {
      return this.a;
   }

   public Box m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(int var1) {
      return this.b;
   }
}
