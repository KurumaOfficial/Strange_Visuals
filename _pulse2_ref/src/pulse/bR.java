package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;

public class bR extends bM {
   private final PoseStack a;
   private final VertexConsumer b;
   private final Entity c;
   private final double d;
   private final double e;
   private final double f;
   private final BlockPos g;
   private final BlockState h;

   @Generated
   public native PoseStack d();

   @Generated
   public native VertexConsumer e();

   @Generated
   public native Entity f();

   @Generated
   public native double g();

   @Generated
   public native double h();

   @Generated
   public native double i();

   @Generated
   public native BlockPos j();

   @Generated
   public native BlockState k();

   @Generated
   public bR(PoseStack var1, VertexConsumer var2, Entity var3, double var4, double var6, double var8, BlockPos var10, BlockState var11) {
      this.compiled$init$5e8b4e66$339(var1, var2, var3, var4, var6, var8, var10, var11);
   }

   static {
      NativeMethodLookup.lookup(bR.class, 300);
   }
}
