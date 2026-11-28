package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class au {
   private static final int a = 50;
   private static final float b = 5.0F;
   private static final float c = 25.0F;
   private int d;
   private float e;
   private float f;
   private Color g;
   private float h;

   public au() {
      this.compiled$init$5e8b4e6a$155();
   }

   public au(int var1, float var2, float var3) {
      this.compiled$init$5e8b4e6a$156(var1, var2, var3);
   }

   public au(int var1, float var2, float var3, Color var4) {
      this.compiled$init$5e8b4e6a$157(var1, var2, var3, var4);
   }

   public native void a(int var1);

   public native void a(float var1);

   public native void b(float var1);

   public native void a(Color var1);

   public native void c(float var1);

   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, float var7);

   static {
      NativeMethodLookup.lookup(au.class, 147);
   }
}
