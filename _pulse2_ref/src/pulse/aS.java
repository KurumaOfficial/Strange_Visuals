package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.core.BlockPos;

public class aS {
   private static final List<aR> a;
   private static final double b = 500.0;
   private static int c;

   private aS() {
   }

   public static native int a();

   static native void b();

   public static native void a(aR var0);

   public static native void a(int var0, aR var1);

   public static native void b(aR var0);

   public static native List<aR> c();

   public static native void d();

   public static native void e();

   public static native void f();

   public static native void a(int var0, double var1, double var3, double var5);

   public static native boolean g();

   public static native void h();

   public static native boolean c(aR var0);

   public static native BlockPos j();

   public static native List<aR> k();

   public static native List<aR> l();

   static {
      NativeMethodLookup.lookup(aS.class, 182);
      compiled$clinit$5e8b4e48();
   }
}
