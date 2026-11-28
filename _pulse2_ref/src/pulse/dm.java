package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.resources.Identifier;

public final class dm {
   private static final String b = "/assets/pulse/textures/emoji/";
   private static final int c = 8;
   private static final int d = 12;
   private static boolean e;
   private static final Map<String, String> f;
   private static final Set<Character> g;
   private static final List<String> h;
   private static final LinkedList<String> i;
   private static final Map<String, Identifier> j;
   public static dm.a a;
   private static final int[] k;

   private static native void c();

   public static native List<String> a();

   public static native List<String> b();

   public static native void a(String var0);

   public static native int a(String var0, int var1);

   public static native boolean b(String var0);

   public static native List<dm.b> c(String var0);

   public static native float a(int var0);

   public static native float b(String var0, int var1);

   public static native float c(String var0, int var1);

   private static native float d(String var0, int var1);

   public static native List<String> a(String var0, int var1, float var2);

   public static native void a(PoseStack var0, ob var1, String var2, float var3, float var4, int var5, Color var6);

   public static native void a(PoseStack var0, ob var1, String var2, float var3, float var4, float var5, float var6);

   private static native void b(PoseStack var0, ob var1, String var2, float var3, float var4, float var5, float var6);

   private static native int b(int var0);

   private dm() {
   }

   static {
      NativeMethodLookup.lookup(dm.class, 420);
      compiled$clinit$5e8b4ebf();
   }

   public interface a {
      void paint(PoseStack var1, ob var2, String var3, float var4, float var5, float var6, float var7);
   }

   public record b() {
      private final String a;
      private final boolean b;

      public b(String var1, boolean var2) {
         this.compiled$init$68f29fbd$466(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native boolean b();

      static {
         NativeMethodLookup.lookup(dm.b.class, 419);
      }
   }
}
