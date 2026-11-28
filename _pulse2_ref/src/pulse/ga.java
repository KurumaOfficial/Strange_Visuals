package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

final class ga {
   private static final Gson a;
   private final Identifier b;
   private final List<String> c;
   private final Identifier d;
   private final Identifier e;
   private final List<Identifier> f;
   private final List<gr.g> g;
   private final List<String> h;
   private final Map<HumanoidArm, ga.c> i;
   private final Map<String, Integer> j;
   private final Map<String, Identifier> k;
   private final Map<String, ga.g> l;
   private final List<ga.d> m;
   private final Map<String, ga.a> n;
   private final Map<String, ga.b> o;
   private final Set<String> p;
   private final Set<String> q;
   private final boolean r;
   private final boolean s;
   private final int t;
   private final int u;
   private final int v;
   private final int w;
   private final boolean x;
   private final String y;
   private final JsonObject z;
   private final List<ga.f> A;
   private final Map<String, JsonObject> B;
   private String C;
   private gc D;
   private final Map<Identifier, gc> E;
   private final Map<String, fQ> F;
   private int G;
   private int H;
   private final Map<Identifier, int[]> I;
   private final Map<String, ga> J;
   private final Map<String, ga> K;
   private ResourceManager L;

   ga(
      Identifier var1,
      List<String> var2,
      Identifier var3,
      Identifier var4,
      List<Identifier> var5,
      List<gr.g> var6,
      List<String> var7,
      Map<String, Integer> var8,
      Map<String, Identifier> var9,
      Map<String, ga.g> var10,
      List<ga.d> var11,
      Map<String, ga.a> var12,
      Map<String, ga.b> var13,
      Set<String> var14,
      Set<String> var15,
      boolean var16,
      boolean var17,
      int var18,
      int var19,
      int var20,
      int var21,
      boolean var22,
      Map<HumanoidArm, ga.c> var23,
      String var24,
      JsonObject var25,
      List<ga.f> var26,
      Map<String, JsonObject> var27,
      String var28
   ) {
      this.compiled$init$5e8b4f10$851(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23,
         var24,
         var25,
         var26,
         var27,
         var28
      );
   }

   static native List<ga> a(ResourceManager var0);

   private static native ga a(Identifier var0, Resource var1);

   private static native ga a(Identifier var0, JsonObject var1);

   private static native List<ga.d> b(JsonElement var0);

   private static native List<ga.f> c(JsonElement var0);

   private static native Map<String, JsonObject> d(JsonElement var0);

   native ga a(ItemStack var1);

   native ga a(String var1);

   native boolean b(String var1);

   private static native void a(JsonObject var0, JsonObject var1);

   private static native boolean c(String var0);

   private static native boolean d(String var0);

   private static native void a(JsonArray var0, JsonElement var1);

   private static native Set<String> e(JsonElement var0);

   static native Map<String, ga.b> a(JsonElement var0);

   private static native void a(Map<String, ga.b> var0, JsonObject var1);

   private static native List<String> a(JsonObject var0);

   private static native void a(List<String> var0, JsonElement var1);

   private static native String e(String var0);

   private static native String b(JsonObject var0);

   private static native boolean f(String var0);

   private static native String f(JsonElement var0);

   private static native void a(StringJoiner var0, JsonObject var1);

   private static native void b(StringJoiner var0, JsonObject var1);

   private static native void a(StringJoiner var0, JsonObject var1, String var2, String... var3);

   private static native boolean a(JsonElement var0, boolean var1);

   private static native Float c(JsonObject var0);

   private static native List<String> g(JsonElement var0);

   private static native ga.c a(JsonObject var0, String var1);

   native Identifier a();

   native List<String> b();

   native Identifier c();

   native Identifier d();

   native List<Identifier> e();

   native List<gr.g> f();

   native List<String> g();

   native Map<String, Integer> h();

   native Map<String, Identifier> i();

   native Map<String, ga.g> j();

   native List<ga.d> k();

   native Map<String, ga.b> l();

   native boolean m();

   native boolean n();

   native Set<String> o();

   native Set<String> p();

   native boolean q();

   native boolean r();

   native int s();

   native int t();

   native int u();

   native int v();

   native boolean w();

   native int x();

   native int y();

   native int[] a(Identifier var1);

   native boolean b(ItemStack var1);

   native boolean z();

   native String A();

   native ga.c a(HumanoidArm var1);

   native void b(ResourceManager var1);

   native gc B();

   native gc b(Identifier var1);

   native Map<String, fQ> C();

   private native void D();

   private native gc a(ResourceManager var1, Identifier var2);

   private static native Identifier c(Identifier var0);

   private static native Identifier d(Identifier var0);

   private native void b(ResourceManager var1, Identifier var2);

   static {
      NativeMethodLookup.lookup(ga.class, 791);
      compiled$clinit$5e8b4f10();
   }

   static final class a {
      final Boolean a;
      final Boolean b;

      private a(Boolean var1, Boolean var2) {
         this.compiled$init$68f3cfcd$844(var1, var2);
      }

      native boolean a();

      static native ga.a a(JsonElement var0);

      static {
         NativeMethodLookup.lookup(ga.a.class, 784);
      }
   }

   record b() {
      private final boolean a;
      private final boolean b;
      private final ht.d c;
      private final ht.e d;
      private final float e;
      private final float f;
      private final float g;
      private final float h;
      private final float i;
      private final float j;
      private static final float k = 100.0F;

      b(boolean var1, boolean var2, ht.d var3, ht.e var4, float var5, float var6, float var7, float var8, float var9, float var10) {
         this.compiled$init$68f3cfce$845(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      }

      native boolean a();

      native float b();

      native float c();

      native float d();

      native float e();

      native float f();

      native float g();

      native ga.b a(ga.b var1);

      static native ga.b a(JsonElement var0);

      private static native float a(float var0, float var1);

      private static native ht.d a(ht.d var0, ht.d var1);

      private static native ht.e a(ht.e var0, ht.e var1);

      private static native float a(JsonObject var0, String... var1);

      private static native ht.d a(JsonObject var0);

      private static native ht.d b(JsonElement var0);

      private static native ht.e b(JsonObject var0);

      private static native boolean a(ht.e var0);

      private static native Float b(JsonObject var0, String... var1);

      private static native Boolean c(JsonObject var0, String... var1);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native boolean h();

      public native boolean i();

      public native ht.d j();

      public native ht.e k();

      public native float l();

      public native float m();

      public native float n();

      public native float o();

      public native float p();

      public native float q();

      static {
         NativeMethodLookup.lookup(ga.b.class, 785);
      }
   }

   static final class c {
      final float a;
      final float b;
      final float c;
      final float d;
      final float e;
      final float f;
      final float g;
      final float h;
      final float i;

      private c(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
         this.compiled$init$68f3cfcf$846(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }

      static native ga.c a(JsonObject var0);

      private static native float[] a(JsonObject var0, String var1, float var2, float var3, float var4);

      static {
         NativeMethodLookup.lookup(ga.c.class, 786);
      }
   }

   record d() {
      private final String d;
      private final String e;
      private final String f;
      private final Identifier g;
      private final Map<String, Identifier> h;
      static final String a = "texture";
      static final String b = "geo";
      static final String c = "axol_variants";

      d(String var1, String var2, String var3, Identifier var4, Map<String, Identifier> var5) {
         this.compiled$init$68f3cfd0$847(var1, var2, var3, var4, var5);
      }

      native boolean a();

      native boolean b();

      native boolean c();

      static native ga.d a(JsonObject var0);

      private static native String a(JsonObject var0, String var1);

      private static native Identifier a(JsonObject var0, String var1, boolean var2);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String d();

      public native String e();

      public native String f();

      public native Identifier g();

      public native Map<String, Identifier> h();

      static {
         NativeMethodLookup.lookup(ga.d.class, 787);
      }
   }

   private record e() {
      private final Identifier a;
      private final int b;
      private final int c;

      private e(Identifier var1, int var2, int var3) {
         this.compiled$init$68f3cfd1$848(var1, var2, var3);
      }

      native boolean a(ItemStack var1);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Identifier a();

      public native int b();

      public native int c();

      static {
         NativeMethodLookup.lookup(ga.e.class, 788);
      }
   }

   private record f() {
      private final List<ga.e> a;
      private final boolean b;
      private final int c;
      private final int d;
      private final JsonObject e;

      private f(List<ga.e> var1, boolean var2, int var3, int var4, JsonObject var5) {
         this.compiled$init$68f3cfd2$849(var1, var2, var3, var4, var5);
      }

      static native ga.f a(JsonObject var0, int var1);

      native boolean a(ItemStack var1);

      private static native int a(JsonObject var0, String var1, String var2, int var3);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native List<ga.e> a();

      public native boolean b();

      public native int c();

      public native int d();

      public native JsonObject e();

      static {
         NativeMethodLookup.lookup(ga.f.class, 789);
      }
   }

   static final class g {
      final int a;
      final int b;
      final int c;

      private g(int var1, int var2, int var3) {
         this.compiled$init$68f3cfd3$850(var1, var2, var3);
      }

      static native ga.g a(JsonObject var0);

      static {
         NativeMethodLookup.lookup(ga.g.class, 790);
      }
   }
}
