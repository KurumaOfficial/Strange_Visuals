package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.NativeImage;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public class bc {
   private static final int a = 6;
   private static final int b = 5000;
   private final Map<Integer, Identifier> c;
   private final Map<Integer, bc.b> d;
   private final Map<String, Integer> e;
   private final Map<String, List<Integer>> f;
   private volatile boolean g;
   private final Map<Integer, bc.a> h;

   private static native List<String> c();

   public static native bc a();

   private bc() {
      this.compiled$init$5e8b4e77$266();
   }

   private native Path d();

   private native Path e();

   private native Path f();

   private native String g();

   private native String h();

   private native void a(String var1, String var2);

   public native void b();

   private native void a(String var1);

   private native void c(int var1);

   public native Identifier a(int var1);

   private native DynamicTexture a(Identifier var1, NativeImage var2);

   public native Identifier b(int var1);

   public native void a(int var1, byte[] var2, int var3, int var4, int var5);

   private native NativeImage a(NativeImage var1);

   private native void a(JsonObject var1);

   private native void d(int var1);

   static {
      NativeMethodLookup.lookup(bc.class, 230);
   }

   private record a() {
      private final Identifier[] a;
      private final int b;

      private a(Identifier[] var1, int var2) {
         this.compiled$init$68f19174$263(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Identifier[] a();

      public native int b();

      static {
         NativeMethodLookup.lookup(bc.a.class, 227);
      }
   }

   public static class b {
      private final int a;
      private final String b;
      private final String c;
      private final String d;

      public b(int var1, String var2, String var3, String var4) {
         this.compiled$init$68f19175$264(var1, var2, var3, var4);
      }

      public native int a();

      public native String b();

      public native String c();

      public native boolean d();

      static {
         NativeMethodLookup.lookup(bc.b.class, 228);
      }
   }

   private static class c {
      private static final bc a;

      static {
         NativeMethodLookup.lookup(bc.c.class, 229);
         compiled$clinit$68f19176();
      }
   }
}
