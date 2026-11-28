package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class eU extends df {
   private static final long a = 1000L;
   private static final Color b;
   private final de c;
   private final int d;
   private String e;
   private Color f;
   private Color g;
   private Color h;
   private Color x;
   private String y;
   private boolean z;
   private long A;
   private float B;

   public eU(de var1, int var2, String var3) {
      this.compiled$init$5e8b4ec6$639(var1, var2, var3);
   }

   public native eU a(Color var1);

   public native eU b(Color var1);

   public native eU c(Color var1);

   public native eU a(String var1);

   public native eU d(Color var1);

   public native void b(String var1);

   public native void a(boolean var1);

   @Override
   public native void a();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(PoseStack var1, ob var2);

   private native float a(ou var1, String var2, String var3);

   private native boolean b();

   private native ou d();

   static {
      NativeMethodLookup.lookup(eU.class, 590);
      compiled$clinit$5e8b4ec6();
   }
}
