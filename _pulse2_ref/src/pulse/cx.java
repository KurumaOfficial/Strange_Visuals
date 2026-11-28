package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.resources.Identifier;

public final class cx {
   private final String a;
   private final String b;
   private final Identifier[] c;
   private final int[] d;
   private final int e;
   private final float f;
   private final int g;

   public cx(String var1, Identifier[] var2, int[] var3, float var4) {
      this(var1, a(var1), var2, var3, var4, -1);
   }

   public cx(String var1, String var2, Identifier[] var3, int[] var4, float var5, int var6) {
      this.compiled$init$5e8b4eab$377(var1, var2, var3, var4, var5, var6);
   }

   private static native String a(String var0);

   public native int a();

   public native String b();

   public native String c();

   public native Identifier d();

   public native Identifier[] e();

   public native boolean f();

   public native float g();

   static {
      NativeMethodLookup.lookup(cx.class, 330);
   }
}
