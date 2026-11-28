package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import net.minecraft.client.renderer.SubmitNodeCollector;
import org.joml.Vector3f;

public class bf {
   private static bf a;
   private final Map<Integer, bj> b;
   private final Map<Integer, bf.a> c;
   private final Set<Integer> d;
   private final Map<Long, Long> e;
   private final Map<Integer, bf.b> f;
   private final Map<Integer, Map<String, float[]>> g;
   private final Map<Integer, Map<String, bh>> h;
   private final Map<Integer, Map<String, float[]>> i;
   private final Map<Integer, Long> j;
   private static final float k = 0.5F;
   private static final float[] l;
   private final bg m;
   private final float[] n;
   private static final PoseStack o;
   private final Vector3f p;
   private final Vector3f q;
   private float[] r;
   private final Map<Integer, String> s;

   public bf() {
      this.compiled$init$5e8b4e7a$277();
   }

   public static native bf a();

   public native void a(bp var1, PoseStack var2, SubmitNodeCollector var3, int var4, bf.b var5);

   public native void a(bp var1, PoseStack var2, oK var3, int var4, bf.b var5);

   private native void a(bp var1, PoseStack var2, VertexConsumer var3, int var4, bf.b var5);

   public native void a(bp var1, PoseStack var2, oK var3, int var4);

   private native bj a(bp var1);

   private native void a(int var1, bj var2);

   private native void a(bh var1, Map<String, float[]> var2, Map<String, bh> var3);

   private native void a(bh var1, PoseStack var2, VertexConsumer var3, int var4, int var5, float var6, float var7, float var8, float var9, float var10);

   private native void a(bi var1, PoseStack var2, VertexConsumer var3, int var4, int var5, float var6, float var7, float var8, float var9, float var10);

   private native bf.a b(bp var1);

   private native bf.a a(JsonObject var1);

   private native String a(String var1);

   private native bf.e a(bf.a var1, bf.b var2);

   private native TreeMap<Float, float[]> a(JsonElement var1);

   private native void a(bj var1, bf.a var2, int var3, bf.b var4);

   private native void a(bh var1, Map<String, float[]> var2);

   private static native float a(float var0, float var1, float var2);

   private native void b(bh var1, Map<String, float[]> var2);

   private native bh a(bj var1, String var2);

   private native bh a(bh var1, String var2);

   private native float[] a(bf.d var1, float var2);

   private static native float a(float var0, float var1, float var2, float var3, float var4);

   static {
      NativeMethodLookup.lookup(bf.class, 240);
      compiled$clinit$5e8b4e7a();
   }

   private static class a {
      Map<String, bf.e> a;
      String b;

      private a() {
         this.compiled$init$68f19cb7$271();
      }

      static {
         NativeMethodLookup.lookup(bf.a.class, 235);
      }
   }

   public static enum b {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j;

      final String k;
      final String l;

      private b(String var3) {
         this.compiled$init$68f19cb8$272(var1, var2, var3);
      }

      private b(String var3, String var4) {
         this.compiled$init$68f19cb8$273(var1, var2, var3, var4);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(bf.b.class, 236);
         compiled$clinit$68f19cb8();
      }
   }

   private static class c {
      bf.d a;
      bf.d b;
      bf.d c;

      private c() {
         this.compiled$init$68f19cb9$274();
      }

      static {
         NativeMethodLookup.lookup(bf.c.class, 237);
      }
   }

   private static final class d {
      static final bf.d a;
      final float[] b;
      final float[][] c;

      d(TreeMap<Float, float[]> var1) {
         this.compiled$init$68f19cba$275(var1);
      }

      native boolean a();

      native int a(float var1);

      static {
         NativeMethodLookup.lookup(bf.d.class, 238);
         compiled$clinit$68f19cba();
      }
   }

   private static class e {
      boolean a;
      float b;
      Map<String, bf.c> c;

      private e() {
         this.compiled$init$68f19cbb$276();
      }

      static {
         NativeMethodLookup.lookup(bf.e.class, 239);
      }
   }
}
