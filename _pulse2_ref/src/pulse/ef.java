package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class ef extends dc {
   private final eJ a;
   private final eH x;
   private Color y;
   private float z;
   private boolean A;

   private ef(String var1, String var2, Color var3, Color var4) {
      super();
      this.compiled$init$5e8b4ed7$556(var1, var2, var3, var4);
   }

   public static native ef a(String var0, Color var1);

   public static native ef a(String var0, String var1);

   public static native ef a();

   public native ef a(String var1);

   public native ef a(Color var1, Color var2);

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(ef.class, 511);
   }
}
