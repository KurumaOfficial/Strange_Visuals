package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.InteractionHand;

public final class ie {
   private static boolean a;
   private static InteractionHand b;
   private static int c;
   private static String d;

   private ie() {
   }

   public static native void a(InteractionHand var0, int var1);

   public static native void a(InteractionHand var0, int var1, String var2);

   public static native ie.a a();

   public static native void b();

   static {
      NativeMethodLookup.lookup(ie.class, 1025);
      compiled$clinit$5e8b4f52();
   }

   public record a() {
      private final InteractionHand a;
      private final int b;
      private final String c;

      public a(InteractionHand var1, int var2, String var3) {
         this.compiled$init$68f4c78f$1110(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native InteractionHand a();

      public native int b();

      public native String c();

      static {
         NativeMethodLookup.lookup(ie.a.class, 1024);
      }
   }
}
