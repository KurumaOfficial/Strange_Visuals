package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;

public class eT extends df {
   private static final float a = 1.2F;
   private final int b;
   private final List<String> c;
   private String d;
   private Color e;
   private boolean f;
   private float g;
   private int h;
   private float x;

   public eT(String var1, int var2, Color var3) {
      this.compiled$init$5e8b4ec5$638(var1, var2, var3);
   }

   public native eT a(String var1);

   public native eT a(Color var1);

   public native eT a(float var1);

   public native eT a();

   private native ou b();

   private native float d();

   private native void e();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(eT.class, 589);
   }
}
