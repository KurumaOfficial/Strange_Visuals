package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import net.minecraft.resources.Identifier;

public final class a {
   final Path a;
   String b;
   boolean c;
   ru.pulse.clips.a.a d;
   long e;
   long f;
   int g;
   int h;
   long i;
   String j;
   volatile boolean k;
   volatile Identifier l;
   volatile boolean m;
   boolean n;

   a(Path var1) {
      this.compiled$init$2b98a133$216(var1);
   }

   static native String a(Path var0);

   public native Path a();

   public native String b();

   public native boolean c();

   public native ru.pulse.clips.a.a d();

   public native long e();

   public native long f();

   public native int g();

   public native int h();

   public native long i();

   public native String j();

   public native boolean k();

   public native Identifier l();

   public native boolean m();

   public static native String a(long var0);

   public static native String b(long var0);

   static {
      NativeMethodLookup.lookup(ru.pulse.clips.a.class, 185);
   }

   public static enum a {
      a,
      b,
      c;

      private final String d;

      private a(String var3) {
         this.compiled$init$27f52530$215(var1, var2, var3);
      }

      public native String a();

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ru.pulse.clips.a.a.class, 184);
         compiled$clinit$27f52530();
      }
   }
}
