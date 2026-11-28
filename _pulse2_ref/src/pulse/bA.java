package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.sounds.ChannelAccess;
import net.minecraft.client.sounds.ChannelAccess.ChannelHandle;
import net.minecraft.world.phys.Vec3;

public final class bA {
   private static final double a = 3.0;
   private static final double b = 5.0;
   private static final int c = 4;
   private static final bA d;
   private final Map<Integer, bA.b> e;
   private boolean f;

   private bA() {
      this.compiled$init$5e8b4e55$311();
   }

   public static native bA a();

   public native void b();

   public native void c();

   private native void a(Minecraft var1, bA.a var2);

   private native void a(Minecraft var1, bA.b var2, bA.a var3);

   private native void a(int var1);

   private native void b(int var1);

   private native void a(bA.b var1, boolean var2);

   private native float b(Minecraft var1, bA.a var2);

   private static native ChannelAccess a(Minecraft var0);

   static {
      NativeMethodLookup.lookup(bA.class, 273);
      compiled$clinit$5e8b4e55();
   }

   private record a() {
      private final int a;
      private final bz.c b;
      private final Vec3 c;
      private final double d;
      private final boolean e;

      private a(int var1, bz.c var2, Vec3 var3, double var4, boolean var6) {
         this.compiled$init$68f111d2$309(var1, var2, var3, var4, var6);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native bz.c b();

      public native Vec3 c();

      public native double d();

      public native boolean e();

      static {
         NativeMethodLookup.lookup(bA.a.class, 271);
      }
   }

   private static final class b {
      final bz.c a;
      volatile ChannelHandle b;
      volatile boolean c;
      volatile boolean d;

      b(bz.c var1) {
         this.compiled$init$68f111d3$310(var1);
      }

      static {
         NativeMethodLookup.lookup(bA.b.class, 272);
      }
   }
}
