package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

public class hB {
   private boolean a;
   private boolean b;
   private hB.a c;
   private HumanoidArm d;

   public hB() {
      this.compiled$init$5e8b4f10$1047();
   }

   public native void a(Minecraft var1);

   private native HumanoidArm b(Minecraft var1);

   private native void a();

   private native void a(Minecraft var1, boolean var2, boolean var3);

   private native void c(Minecraft var1);

   private native void d(Minecraft var1);

   private native fQ a(Minecraft var1, String var2);

   private native InteractionHand a(Minecraft var1, HumanoidArm var2);

   private native HumanoidArm a(fQ var1);

   private native boolean b();

   private native boolean a(String var1);

   private native boolean b(fQ var1);

   private native float c();

   static {
      NativeMethodLookup.lookup(hB.class, 962);
   }

   private static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(hB.a.class, 961);
         compiled$clinit$68f3cfcd();
      }
   }
}
