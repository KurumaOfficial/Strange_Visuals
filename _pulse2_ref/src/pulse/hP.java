package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;

public final class hP {
   private static final float a = 0.27F;
   private static final Logger b;
   private static final boolean c = false;
   private String d;
   private HumanoidArm e;
   private String f;

   public hP() {
      this.compiled$init$5e8b4f1e$1077();
   }

   public native void a(Minecraft var1);

   private native void a(fO var1, hP.a var2);

   private native boolean b(fO var1, hP.a var2);

   private native hP.a a(Minecraft var1, fO var2);

   private native hP.a a(Minecraft var1, HumanoidArm var2);

   private native void a(fO var1);

   private native boolean a(fO var1, HumanoidArm var2);

   private native boolean b(fO var1);

   private native boolean a(fO var1, hP.a var2, String var3);

   private native ItemStack b(Minecraft var1, HumanoidArm var2);

   private native String c(fO var1);

   private native boolean a(fQ var1);

   private native boolean b(fQ var1);

   private native String c(fQ var1);

   private native void a(String var1, fO var2);

   static {
      NativeMethodLookup.lookup(hP.class, 992);
      compiled$clinit$5e8b4f1e();
   }

   private record a() {
      private final fQ a;
      private final HumanoidArm b;
      private final gr.h c;

      private a(fQ var1, HumanoidArm var2, gr.h var3) {
         this.compiled$init$68f4045b$1076(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native HumanoidArm b();

      public native gr.h c();

      static {
         NativeMethodLookup.lookup(hP.a.class, 991);
      }
   }
}
