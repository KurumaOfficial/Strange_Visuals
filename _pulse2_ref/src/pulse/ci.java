package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import lombok.Generated;
import net.minecraft.client.Camera;

public class ci extends bN {
   private final PoseStack a;
   private final float b;
   private final Camera c;

   public ci(PoseStack var1, float var2, Camera var3) {
      this.compiled$init$5e8b4e9c$358(var1, var2, var3);
   }

   public ci(PoseStack var1, float var2) {
      this(var1, var2, null);
   }

   @Generated
   public native PoseStack a();

   @Generated
   public native float b();

   @Generated
   public native Camera c();

   static {
      NativeMethodLookup.lookup(ci.class, 317);
   }
}
