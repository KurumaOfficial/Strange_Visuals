package pulse;

import aethereal.NativeMethodLookup;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.Level;

public final class hG {
   private static final long a = 5000000000L;
   private static hG.b b;
   private static hG.a c;

   private hG() {
   }

   public static native void a(Minecraft var0, InteractionHand var1, String var2);

   public static native void a();

   public static native void b();

   public static native void a(Minecraft var0, Screen var1, Screen var2);

   public static native void a(Minecraft var0);

   private static native void a(Minecraft var0, Screen var1);

   private static native boolean a(Screen var0);

   static {
      NativeMethodLookup.lookup(hG.class, 973);
   }

   private record a() {
      private final Screen a;
      private final InteractionHand b;
      private final Level c;
      private final UUID d;
      private final String e;

      private a(Screen var1, InteractionHand var2, Level var3, UUID var4, String var5) {
         this.compiled$init$68f3e292$1056(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Screen a();

      public native InteractionHand b();

      public native Level c();

      public native UUID d();

      public native String e();

      static {
         NativeMethodLookup.lookup(hG.a.class, 971);
      }
   }

   private record b() {
      private final InteractionHand a;
      private final Level b;
      private final UUID c;
      private final String d;
      private final long e;

      private b(InteractionHand var1, Level var2, UUID var3, String var4, long var5) {
         this.compiled$init$68f3e293$1057(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native InteractionHand a();

      public native Level b();

      public native UUID c();

      public native String d();

      public native long e();

      static {
         NativeMethodLookup.lookup(hG.b.class, 972);
      }
   }
}
