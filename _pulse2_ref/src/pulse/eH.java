package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class eH extends df {
   private String a;
   private final int b;
   private Color c;

   public eH(String var1, int var2, Color var3) {
      super(var2 / 2.0F, var2 / 2.0F);
      this.compiled$init$5e8b4eb9$613(var1, var2, var3);
   }

   public native eH a(String var1);

   public native eH a(Color var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   public static native void a(PoseStack var0, String var1, int var2, float var3, float var4, float var5, float var6, Color var7);

   public static native void a(PoseStack var0, String var1, int var2, float var3, float var4, float var5, float var6, Color var7, float var8);

   static {
      NativeMethodLookup.lookup(eH.class, 566);
   }
}
