package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.entity.EquipmentSlot;

public class rD {
   public static final int a = -1;
   private static boolean b;
   private static int c;
   private static EquipmentSlot d;

   public static native void a(boolean var0);

   public static native boolean a();

   public static native void a(int var0);

   public static native int b();

   public static native void a(EquipmentSlot var0);

   public static native EquipmentSlot c();

   public static native void d();

   static {
      NativeMethodLookup.lookup(rD.class, 1751);
      compiled$clinit$5e8b5048();
   }
}
