package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

public class hE {
   private static final String a = "climb";
   private static final float b = 0.25F;
   private static final int c = 6;
   private static final int d = 12;
   private boolean e;
   private boolean f;
   private HumanoidArm g;
   private boolean h;
   private int i;
   private boolean j;
   private boolean k;
   private int l;
   private boolean m;
   private ItemStack n;
   private ItemStack o;
   private boolean p;
   private static boolean q;

   public hE() {
      this.compiled$init$5e8b4f13$1051();
   }

   public native void a(Minecraft var1);

   private native boolean a(Minecraft var1, LocalPlayer var2);

   private native void b();

   private native void c();

   private native boolean b(Minecraft var1);

   private native boolean d();

   private native boolean e();

   private native boolean f();

   private native HumanoidArm g();

   private native void h();

   private native boolean i();

   private native boolean j();

   private native boolean k();

   private native boolean b(Minecraft var1, LocalPlayer var2);

   private native boolean a(ItemStack var1, ItemStack var2);

   private native boolean a(ItemStack var1);

   private native ItemStack b(ItemStack var1);

   public static native boolean a();

   static {
      NativeMethodLookup.lookup(hE.class, 966);
   }
}
