package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.resources.Identifier;

public class eM extends df implements jY {
   private static final float a = 0.125F;
   private static final float b = 0.625F;
   private static final long c = 1000L;
   private final float d;
   private String g;
   private String h;
   private float x;
   private Identifier y;
   private long z;
   private final Z A;
   private Identifier B;
   private boolean C;

   public eM(float var1, float var2) {
      super(var1, var1);
      this.compiled$init$5e8b4ebe$620(var1, var2);
   }

   public native eM a(String var1);

   public native eM b(String var1);

   public native eM a(float var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(eM.class, 572);
   }
}
