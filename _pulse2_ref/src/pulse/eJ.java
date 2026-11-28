package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class eJ extends df {
   private static final float a = 1.2F;
   private final int b;
   private final sj c;
   private String d;
   private Color e;
   private Color f;
   private float g;
   private df h;

   public eJ(String var1, int var2, Color var3) {
      this.compiled$init$5e8b4ebb$616(var1, var2, var3);
   }

   public native eJ a(String var1);

   public native eJ a(Color var1);

   public native eJ a(float var1);

   public native eJ c(df var1);

   public native eJ b(Color var1);

   public native String a();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native ou b();

   static {
      NativeMethodLookup.lookup(eJ.class, 568);
   }
}
