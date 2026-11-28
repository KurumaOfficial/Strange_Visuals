package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

public class hI {
   private static final float a = 0.25F;
   private static final float b = 0.05F;
   private boolean c;
   private boolean d;
   private boolean e;
   private boolean f;
   private boolean g;
   private boolean h;
   private boolean i;
   private fQ j;
   private long k;
   private InteractionHand l;
   private ItemStack m;
   private boolean n;
   private fQ o;
   private long p;
   private InteractionHand q;
   private ItemStack r;
   private gr.g s;
   private float t;

   public hI() {
      this.compiled$init$5e8b4f17$1061();
   }

   public native void a(Minecraft var1);

   private native void a(Minecraft var1, InteractionHand var2, ItemStack var3, fQ var4, boolean var5);

   native void a(fO var1, fQ var2, boolean var3, boolean var4);

   native void a(fO var1, fQ var2, boolean var3, boolean var4, HumanoidArm var5);

   native boolean a(fO var1);

   native void b(fO var1);

   native void c(fO var1);

   private native void b(Minecraft var1);

   private static native fQ a(Minecraft var0, InteractionHand var1, ItemStack var2, String var3, gr.g var4);

   private native void a(Minecraft var1, boolean var2, boolean var3);

   native boolean a(InteractionHand var1, boolean var2, boolean var3, boolean var4);

   private native void a(Minecraft var1, InteractionHand var2);

   native void a(fO var1, fQ var2);

   native boolean d(fO var1);

   private native void c(Minecraft var1);

   native boolean b(fO var1, fQ var2);

   private static native void a(fO var0, float var1);

   private static native boolean a(Minecraft var0, InteractionHand var1, ItemStack var2);

   private static native void a(Minecraft var0, InteractionHand var1, fQ var2, float var3);

   private native void a();

   private native void b();

   static {
      NativeMethodLookup.lookup(hI.class, 976);
   }
}
