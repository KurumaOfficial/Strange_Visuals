package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.joml.Vector3f;

public final class hJ {
   private static final String b = "blend_from_current_origin";
   private static final String c = "rebase_blend_in";
   static final float a = 0.95F;

   private hJ() {
   }

   public static native fQ a(Minecraft var0, InteractionHand var1);

   public static native fQ a(Minecraft var0);

   static native gr.g a(ItemStack var0, String var1);

   static native gr.g a(ItemStack var0, String var1, boolean var2);

   static native gr.g a(ItemStack var0, BlockState var1);

   static native gr.g b(ItemStack var0, BlockState var1);

   static native List<gr.g> b(ItemStack var0, String var1);

   static native List<gr.g> b(ItemStack var0, String var1, boolean var2);

   static native gr.c c(ItemStack var0, String var1);

   static native List<gr.c> d(ItemStack var0, String var1);

   static native List<String> a(gr.c var0);

   static native List<String> a(gr.g var0);

   public static native String b(gr.g var0);

   private static native String o(gr.g var0);

   static native gr.b a(gr.g var0, Minecraft var1);

   private static native boolean a(gr.b var0, Minecraft var1);

   private static native boolean a(String var0, Minecraft var1);

   private static native boolean b(String var0, Minecraft var1);

   static native String c(gr.g var0);

   static native String d(gr.g var0);

   static native String e(gr.g var0);

   static native String f(gr.g var0);

   static native boolean g(gr.g var0);

   static native String h(gr.g var0);

   static native void i(gr.g var0);

   static native boolean j(gr.g var0);

   static native boolean k(gr.g var0);

   static native boolean l(gr.g var0);

   static native boolean m(gr.g var0);

   static native boolean a();

   static native boolean a(gr.g var0, fQ var1);

   static native boolean b();

   static native void a(fQ var0, gr.g var1, float var2, boolean var3, boolean var4);

   static native void a(fQ var0, gr.g var1, float var2, boolean var3, boolean var4, hJ.b var5);

   static native hJ.a a(ItemStack var0, String var1, gr.g var2, Minecraft var3, InteractionHand var4);

   static native hJ.a a(ItemStack var0, String var1, Minecraft var2, InteractionHand var3);

   static native void n(gr.g var0);

   private static native float a(fQ var0);

   private static native boolean a(fT var0);

   private static native boolean a(Vector3f var0);

   private static native boolean b(Vector3f var0);

   private static native void a(List<String> var0, String var1);

   private static native String a(String var0);

   private static native boolean b(String var0);

   private static native boolean a(String var0, String var1);

   private static native boolean a(List<String> var0, BlockState var1, JsonObject var2);

   private static native boolean a(List<String> var0, BlockState var1, JsonObject var2, boolean var3);

   private static native boolean a(BlockState var0, JsonObject var1);

   private static native boolean a(BlockState var0, JsonObject var1, boolean var2);

   private static native boolean a(JsonObject var0);

   private static native boolean a(BlockState var0);

   private static native Property<?> a(BlockState var0, String var1);

   private static native int p(gr.g var0);

   private static native int q(gr.g var0);

   private static native boolean r(gr.g var0);

   private static native boolean a(Level var0, Player var1);

   private static native boolean a(gr.B var0, Level var1);

   private static native boolean a(gr.A var0, Level var1);

   private static native boolean a(gr.e var0, Level var1, BlockPos var2);

   private static native boolean a(gr.d var0, Level var1, BlockPos var2);

   private static native boolean a(Level var0, BlockPos var1, List<String> var2);

   private static native boolean a(BlockState var0, List<String> var1);

   private static native boolean a(ItemStack var0, List<String> var1);

   static {
      NativeMethodLookup.lookup(hJ.class, 979);
   }

   record a() {
      private final fQ a;
      private final gr.g b;
      private final String c;
      private final boolean d;

      a(fQ var1, gr.g var2, String var3, boolean var4) {
         this.compiled$init$68f3edd5$1062(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native gr.g b();

      public native String c();

      public native boolean d();

      static {
         NativeMethodLookup.lookup(hJ.a.class, 977);
      }
   }

   static enum b {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(hJ.b.class, 978);
         compiled$clinit$68f3edd6();
      }
   }
}
