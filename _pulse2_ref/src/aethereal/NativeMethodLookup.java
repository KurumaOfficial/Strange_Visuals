package aethereal;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;

public final class NativeMethodLookup {
   private NativeMethodLookup() {
   }

   public static native void lookup(Class var0, int var1);

   private static native boolean applyPatches(int var0);

   public static void lookupPatched(Class var0, int var1) {
      lookup(var0, var1);
      patchBound(var0, var1);
   }

   public static void patchBound(Class var0, int var1) {
      LocalMode.prepare(var0);
      if (!applyPatches(var1)) {
         throw new LinkageError();
      }
   }

   public static Lookup lookupIn(String var0) throws Exception {
      return MethodHandles.privateLookupIn(Class.forName(var0.replace('/', '.')), MethodHandles.lookup());
   }

   static {
      LocalMode.install();
      RegionLibrary.load();

      try {
         Class.forName("pulse.b");
      } catch (ClassNotFoundException var1) {
         throw new LinkageError("", var1);
      }
   }
}
