package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import lombok.Generated;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;

public class cj extends bN {
   private final LivingEntity a;
   private final LivingEntityRenderState b;
   private final PoseStack c;
   private final EntityModel<?> d;
   private final SubmitNodeCollector e;

   public cj(LivingEntity var1, LivingEntityRenderState var2, PoseStack var3, EntityModel<?> var4, SubmitNodeCollector var5) {
      this.compiled$init$5e8b4e9d$360(var1, var2, var3, var4, var5);
   }

   @Generated
   public native LivingEntity a();

   @Generated
   public native LivingEntityRenderState b();

   @Generated
   public native PoseStack c();

   @Generated
   public native EntityModel<?> d();

   @Generated
   public native SubmitNodeCollector e();

   static {
      NativeMethodLookup.lookup(cj.class, 318);
   }
}
