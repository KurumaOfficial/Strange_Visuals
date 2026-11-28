package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import org.joml.Quaternionf;

public final class bK {
   private static final float c = 1.0F;
   static final float a = 16.0F;
   static final float b = 24.0F;

   private bK() {
   }

   public static native void a(PlayerModel var0, bz.a var1);

   public static native void a(HumanoidModel<?> var0, bz.a var1);

   public static native void a(ModelPart var0, bz.a var1);

   private static native void a(ModelPart var0, float[][] var1, int var2);

   private static native void a(ModelPart var0, float[][] var1, bF var2, String var3, String var4);

   private static native void a(ModelPart var0, float[] var1);

   static native Quaternionf a(float[] var0);

   static native void a(ModelPart var0, Quaternionf var1);

   static {
      NativeMethodLookup.lookup(bK.class, 294);
   }
}
