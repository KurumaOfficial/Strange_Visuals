package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import meteordevelopment.orbit.EventHandler;

public final class jc {
   private static jb a;
   private static jb.a b;
   private static boolean c;

   private jc() {
   }

   public static native jb a();

   public static native jb.a b();

   public static native void a(aW var0);

   public static native void a(jb.a var0);

   private static native Path c();

   private static native void e();

   static {
      NativeMethodLookup.lookup(jc.class, 1115);
   }

   public static final class a {
      private final jb a;

      private a(jb var1) {
         this.compiled$init$68f5346c$1201(var1);
      }

      @EventHandler
      public native void a(cr var1);

      static {
         NativeMethodLookup.lookup(jc.a.class, 1114);
      }
   }
}
