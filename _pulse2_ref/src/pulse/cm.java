package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import lombok.Generated;
import net.minecraft.client.Camera;

public class cm extends bN {
   private final PoseStack a;
   private final float b;
   private final Camera c;

   @Generated
   public native PoseStack a();

   @Generated
   public native float b();

   @Generated
   public native Camera c();

   @Generated
   public cm(PoseStack var1, float var2, Camera var3) {
      this.compiled$init$5e8b4ea0$363(var1, var2, var3);
   }

   static {
      NativeMethodLookup.lookup(cm.class, 321);
   }
}
