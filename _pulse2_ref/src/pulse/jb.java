package pulse;

import aethereal.NativeMethodLookup;
import java.util.regex.Pattern;

public final class jb {
   private static final int h = 36935;
   private static final Pattern i;
   private static final Pattern j;
   private static final Pattern k;
   private static final Pattern l;
   private static final Pattern m;
   private static final Pattern n;
   private static final Pattern o;
   public final String a;
   public final String b;
   public final int c;
   public final long d;
   public final int e;
   public final jb.a f;
   public final jb.a g;

   private jb(String var1, String var2, int var3, long var4, int var6) {
      this.compiled$init$5e8b4f6e$1200(var1, var2, var3, var4, var6);
   }

   private static native jb.a d();

   public static native jb a();

   public native String b();

   public native String c();

   private static native String a(String var0);

   private static native String b(String var0);

   private static native long e();

   private static native int f();

   private static native jb.a a(int var0);

   private static native jb.a a(long var0);

   static native jb.a a(String var0, int var1);

   private static native jb.a b(int var0);

   static {
      NativeMethodLookup.lookup(jb.class, 1113);
      compiled$clinit$5e8b4f6e();
   }

   public static enum a {
      a,
      b,
      c;

      public final String d;

      private a(String var3) {
         this.compiled$init$68f530ab$1199(var1, var2, var3);
      }

      native jb.a a(jb.a var1);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(jb.a.class, 1112);
         compiled$clinit$68f530ab();
      }
   }
}
