package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class ax {
   private static final ax a;
   private static final int b = 80;
   private static final int c = 150;
   private final Z d;
   private boolean e;
   private boolean f;
   private boolean g;
   private boolean h;
   private boolean i;
   private boolean j;

   private ax() {
      this.compiled$init$5e8b4e6d$164();
   }

   public static native ax a();

   public native void a(boolean var1);

   public native void b(boolean var1);

   public native void c(boolean var1);

   public native void d(boolean var1);

   public native void e(boolean var1);

   public native boolean b();

   public native boolean c();

   public native boolean d();

   public native boolean e();

   private native void h();

   public native void f();

   public native void a(PoseStack var1, ob var2);

   public native float g();

   static {
      NativeMethodLookup.lookup(ax.class, 152);
      compiled$clinit$5e8b4e6d();
   }
}
