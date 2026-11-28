package pulse;

import aethereal.NativeMethodLookup;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;

final class ox<V> {
   private final int a;
   private Object2ObjectOpenHashMap<String, V> b;
   private Object2ObjectOpenHashMap<String, V> c;

   ox(int var1) {
      this.compiled$init$5e8b501f$1591(var1);
   }

   native V a(String var1);

   native void a(String var1, V var2);

   native void a();

   static {
      NativeMethodLookup.lookup(ox.class, 1491);
   }
}
