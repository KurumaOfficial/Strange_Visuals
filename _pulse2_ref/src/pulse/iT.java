package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.NativeImage;
import java.awt.Color;
import java.util.Map;
import java.util.Objects;
import net.minecraft.resources.Identifier;

public final class iT {
   private static final iT a;
   private static final int b = 160;
   private static final int c = 64;
   private static final long d = 450L;
   private final iT.b e;
   private final iT.b f;
   private final Map<String, iT.b> g;
   private Color h;
   private Color i;
   private Color j;
   private long k;

   public static native iT a();

   private iT() {
      this.compiled$init$5e8b4f41$1190();
   }

   public native void a(iX var1);

   public native Identifier b();

   public native boolean c();

   public native int d();

   public native Identifier e();

   public native Identifier a(String var1);

   public native Color a(Color var1);

   public static native boolean f();

   private native void b(Color var1);

   private static native iT.a a(byte[] var0, int var1, boolean var2);

   static native Color a(int[] var0);

   static {
      NativeMethodLookup.lookup(iT.class, 1103);
      compiled$clinit$5e8b4f41();
   }

   private record a() {
      private final NativeImage a;
      private final Color b;

      private a(NativeImage var1, Color var2) {
         this.compiled$init$68f487be$1188(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native NativeImage a();

      public native Color b();

      static {
         NativeMethodLookup.lookup(iT.a.class, 1101);
      }
   }

   private final class b {
      private final Identifier b;
      private final int c;
      private final boolean d;
      private byte[] e;
      private Object f;
      private Identifier g;
      private byte[] h;
      private Object i;
      private int j;
      private int k;

      b(String var2, int var3, boolean var4) {
         Objects.requireNonNull(iT.this);
         super();
         this.compiled$init$68f487bf$1189(iT.this, var2, var3, var4);
      }

      native void a(byte[] var1, Object var2);

      native Identifier a();

      native boolean b();

      private native void c();

      private native void a(int var1, iT.a var2, byte[] var3, Object var4);

      static {
         NativeMethodLookup.lookup(iT.b.class, 1102);
      }
   }
}
