package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

public final class nI {
   private static final int a = 1024;
   private final Map<Component, FormattedCharSequence> b;
   private int c;

   public nI() {
      this.compiled$init$5e8b4fd1$1539();
   }

   public synchronized native FormattedCharSequence a(Component var1);

   public synchronized native void a(Component var1, FormattedCharSequence var2);

   public static native boolean a();

   private static native boolean a(Component var0, int var1);

   private static native int b();

   static {
      NativeMethodLookup.lookup(nI.class, 1444);
   }
}
