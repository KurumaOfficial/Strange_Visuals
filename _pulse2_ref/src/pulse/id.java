package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

public class id {
   private static id a;
   private static final int b = 10;
   private static final int c = 12;
   private static int d;
   private boolean e;
   private InteractionHand f;
   private fQ g;
   private boolean h;
   private boolean i;
   private int j;
   private InteractionHand k;
   private ItemStack l;
   private boolean m;
   private boolean n;
   private int o;
   private int p;
   private InteractionHand q;
   private String r;
   private int s;
   private static fQ t;
   private static fQ u;
   private static gr.h v;
   private static InteractionHand w;
   private static boolean x;

   public id() {
      this.compiled$init$5e8b4f51$1109();
   }

   public native void a(Minecraft var1);

   private native void a(Minecraft var1, InteractionHand var2);

   private native void a(Minecraft var1, InteractionHand var2, ItemStack var3);

   private static native void a(fQ var0, gr.g var1, InteractionHand var2, boolean var3);

   public static native gr.h a(fQ var0, HumanoidArm var1);

   private native void c(Minecraft var1);

   private native void b();

   private native boolean d(Minecraft var1);

   private native void c();

   private static native boolean b(fQ var0);

   public static native boolean b(Minecraft var0);

   public static native void a();

   public static native boolean a(fQ var0);

   static {
      NativeMethodLookup.lookup(id.class, 1023);
      compiled$clinit$5e8b4f51();
   }
}
