package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Vector3f;

public final class gx {
   private final String a;
   private final int b;
   private final int c;
   private final Map<String, String> d;
   private final List<gx.c> e;
   private final Map<String, gx.a> f;
   private final Map<String, String> g;
   private final Map<String, List<String>> h;
   private final EnumMap<HumanoidArm, gx.e> i;
   private final EnumMap<HumanoidArm, gx.b> j;
   private boolean k;

   public native boolean a();

   public native void a(boolean var1);

   public gx(
      String var1,
      int var2,
      int var3,
      Map<String, String> var4,
      List<gx.c> var5,
      Map<String, gx.a> var6,
      Map<String, String> var7,
      Map<String, List<String>> var8
   ) {
      this.compiled$init$5e8b4f27$923(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public native String b();

   public native int c();

   public native int d();

   public native Map<String, String> e();

   public native List<gx.c> f();

   public native gx.b a(HumanoidArm var1);

   public native void a(HumanoidArm var1, gx.b var2);

   public native gx.e b(HumanoidArm var1);

   private native gx.e g();

   public static native Map<String, List<String>> a(Map<String, String> var0);

   public static native Map<String, String> b(Map<String, String> var0);

   static {
      NativeMethodLookup.lookup(gx.class, 842);
   }

   public static final class a {
      private final String a;
      private final String b;
      private final Vector3f c;
      private final Vector3f d;

      public a(String var1, String var2, Vector3f var3, Vector3f var4) {
         this.compiled$init$68f42624$918(var1, var2, var3, var4);
      }

      public native String a();

      public native String b();

      public native Vector3f c();

      public native Vector3f d();

      static {
         NativeMethodLookup.lookup(gx.a.class, 837);
      }
   }

   public static final class b {
      private final Vector3f a;
      private final Vector3f b;
      private final Vector3f c;

      public b(Vector3f var1, Vector3f var2, Vector3f var3) {
         this.compiled$init$68f42625$919(var1, var2, var3);
      }

      public native Vector3f a();

      public native Vector3f b();

      public native Vector3f c();

      static {
         NativeMethodLookup.lookup(gx.b.class, 838);
      }
   }

   public static final class c {
      private final String a;
      private final Vector3f b;
      private final Vector3f c;
      private final EnumMap<Direction, gx.d> d;
      private final int e;
      private final boolean f;

      public c(String var1, Vector3f var2, Vector3f var3, EnumMap<Direction, gx.d> var4, int var5, boolean var6) {
         this.compiled$init$68f42626$920(var1, var2, var3, var4, var5, var6);
      }

      public native String a();

      public native Vector3f b();

      public native Vector3f c();

      public native EnumMap<Direction, gx.d> d();

      public native int e();

      public native boolean f();

      static {
         NativeMethodLookup.lookup(gx.c.class, 839);
      }
   }

   public static final class d {
      private final float a;
      private final float b;
      private final float c;
      private final float d;
      private final int e;
      private final String f;

      public d(float var1, float var2, float var3, float var4, int var5, String var6) {
         this.compiled$init$68f42627$921(var1, var2, var3, var4, var5, var6);
      }

      public native float a();

      public native float b();

      public native float c();

      public native float d();

      public native int e();

      public native String f();

      static {
         NativeMethodLookup.lookup(gx.d.class, 840);
      }
   }

   public static final class e {
      private final Map<String, ModelPart> a;
      private final Map<String, String> b;

      public e(Map<String, ModelPart> var1, Map<String, String> var2) {
         this.compiled$init$68f42628$922(var1, var2);
      }

      public native Map<String, ModelPart> a();

      public native Map<String, String> b();

      static {
         NativeMethodLookup.lookup(gx.e.class, 841);
      }
   }
}
