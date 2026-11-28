package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class rF implements jY {
   private static final String a = "[pulse] ";

   public static native void a(Component var0);

   public static native void a(String var0);

   public static native void a(Object var0);

   public static native void b(Component var0);

   public static native MutableComponent b(String var0);

   private static native int a();

   private static native Color a(Color var0);

   @Generated
   private rF() {
      this.compiled$init$5e8b504a$1882();
   }

   static {
      NativeMethodLookup.lookup(rF.class, 1753);
   }
}
