package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ia {
   private static final long a = 30L;
   private static final TagKey<Item> b;
   private boolean c;
   private InteractionHand d;
   private int e;
   private fQ f;
   private boolean g;
   private boolean h;
   private long i;
   private int j;
   private int k;
   private String l;
   private String m;

   public ia() {
      this.compiled$init$5e8b4f4e$1106();
   }

   public native void a(Minecraft var1);

   private native boolean b(Minecraft var1);

   private native InteractionHand c(Minecraft var1);

   private native void d(Minecraft var1);

   private native void e(Minecraft var1);

   private native void a(Minecraft var1, ItemStack var2, InteractionHand var3, int var4);

   private native void a();

   private native fQ b(Minecraft var1, ItemStack var2, InteractionHand var3, int var4);

   private native fQ c(Minecraft var1, ItemStack var2, InteractionHand var3, int var4);

   private static native boolean b(ItemStack var0);

   private static native boolean a(gr.g var0);

   private native ia.a a(Minecraft var1, ItemStack var2);

   private native fQ a(Minecraft var1, InteractionHand var2);

   private native fQ a(ItemStack var1, InteractionHand var2, Minecraft var3, gr.g var4, String var5);

   private native void a(String var1, String var2, fL.a var3);

   private native void a(String var1, fL.a var2);

   private native int a(long var1, int var3);

   private native void a(Minecraft var1, InteractionHand var2, fQ var3);

   private native InteractionHand f(Minecraft var1);

   public static native boolean a(ItemStack var0);

   private native long g(Minecraft var1);

   private native boolean c(ItemStack var1);

   static {
      NativeMethodLookup.lookup(ia.class, 1020);
      compiled$clinit$5e8b4f4e();
   }

   private static class a {
      final int a;
      final int b;
      final int c;
      final boolean d;

      private a(int var1, int var2, int var3, boolean var4) {
         this.compiled$init$68f4b88b$1105(var1, var2, var3, var4);
      }

      static {
         NativeMethodLookup.lookup(ia.a.class, 1019);
      }
   }
}
