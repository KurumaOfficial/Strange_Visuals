package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class ej extends df {
   private final float a;
   private final float b;
   private final eM c;
   private ej.a d;
   private Color e;
   private dL f;
   private dJ g;
   private float h;

   public ej(float var1, float var2) {
      super(var1, var1);
      this.compiled$init$5e8b4edb$564(var1, var2);
   }

   public native ej a(ej.a var1);

   public native ej a(Color var1);

   public native ej a(dL var1);

   public native ej a(dJ var1);

   public native ej a(float var1);

   @Override
   public native void c(float var1, float var2);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(ej.class, 518);
   }

   public static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ej.a.class, 517);
         compiled$clinit$68f308d8();
      }
   }
}
