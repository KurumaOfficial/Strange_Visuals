package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;

public final class gr {
   private static final Logger a;
   private static final boolean b;
   private static final Gson c;
   private static final String d = "handanim_tuning.json";
   private static final String e = "merged_animation_selection.json";
   private static final Identifier f;
   private static final String g = "minecraft/handanim/compat";
   private static final float h = 1.0E-6F;
   private static final String[] i;
   private static final String j = "global";
   private static final String k = "handanim_default";
   private static final String l = "pack:handanim:handanim";
   private static final Set<String> m;
   private static List<String> n;
   private static ResourceManager o;
   private static String p;
   private static ResourceManager q;
   private static long r;
   private static int s;
   private static int t;
   private static int u;
   private static gr.j v;
   private static gr.k w;
   private static gr.j x;
   private static gr.j y;
   private static boolean z;
   private static final Map<String, List<String>> A;
   private static final String B = "related:";
   private static gr.q C;
   private static Set<String> D;
   private static Set<String> E;
   private static final EnumMap<hy.a, gr.p> F;
   private static final Map<Identifier, gr.p> G;
   private static final Set<String> H;
   private static final Set<String> I;
   private static final Set<String> J;
   private static final Map<String, List<String>> K;

   public static native gr.k a();

   private gr() {
   }

   private static native void g(String var0);

   private static native boolean j();

   public static native List<String> b();

   public static native String a(String var0);

   public static native List<String> b(String var0);

   private static native boolean a(gr.s var0, String var1);

   public static native boolean c(String var0);

   private static native boolean h(String var0);

   public static native String d(String var0);

   public static native boolean a(String var0, String var1);

   public static native List<String> e(String var0);

   public static native List<String> f(String var0);

   public static native List<String> b(String var0, String var1);

   public static native String c(String var0, String var1);

   public static native boolean d(String var0, String var1);

   public static native boolean a(String var0, String var1, String var2);

   public static native String a(ItemStack var0);

   public static native String c();

   public static native String a(ItemStack var0, String var1);

   public static native String a(ItemStack var0, gr.g var1);

   private static native gr.s h(ItemStack var0);

   public static native void d();

   public static native void e();

   public static native boolean a(ItemStack var0, List<String> var1);

   private static native List<String> i(String var0);

   private static native void a(List<gr.g> var0, Boolean var1, Boolean var2, Boolean var3);

   private static native void a(hy.a var0, Boolean var1, Boolean var2, Boolean var3, Boolean var4, Boolean var5, Boolean var6);

   private static native void a(Identifier var0, Boolean var1, Boolean var2, Boolean var3, Boolean var4, Boolean var5, Boolean var6);

   public static native boolean b(ItemStack var0);

   public static native boolean c(ItemStack var0);

   public static native boolean d(ItemStack var0);

   public static native boolean e(ItemStack var0);

   public static native boolean f(ItemStack var0);

   public static native boolean g(ItemStack var0);

   private static native List<String> a(gr.z var0);

   private static native List<String> a(gr.o var0);

   private static native List<ht.a> b(gr.z var0);

   private static native void a(List<String> var0, JsonElement var1);

   private static native String j(String var0);

   private static native String a(JsonObject var0);

   private static native boolean k(String var0);

   private static native String a(JsonElement var0);

   private static native void a(StringJoiner var0, JsonObject var1);

   private static native void a(StringJoiner var0, JsonElement var1);

   private static native void b(StringJoiner var0, JsonObject var1);

   private static native void a(StringJoiner var0, JsonArray var1);

   private static native void a(StringJoiner var0, String var1);

   private static native void a(StringJoiner var0, JsonObject var1, String var2, String... var3);

   private static native boolean a(JsonElement var0, boolean var1);

   private static native Float b(JsonObject var0);

   private static native List<String> b(JsonElement var0);

   private static native File k();

   public static native void f();

   public static native boolean a(ResourceManager var0);

   public static native boolean g();

   public static native boolean a(Path var0);

   private static native JsonObject b(ResourceManager var0);

   private static native gr.j a(ResourceManager var0, List<gr.f> var1);

   private static native void a(String var0, String var1, gr.j var2, gr.j var3);

   private static native String a(gr.j var0);

   private static native void a(List<String> var0, String var1, JsonElement var2);

   private static native boolean l(String var0);

   private static native gr.j c(JsonObject var0);

   private static native JsonObject a(JsonObject var0, JsonObject var1);

   private static native gr.w c(JsonElement var0);

   private static native ht.d a(gr.w var0);

   private static native ht.e b(gr.w var0);

   private static native void b(gr.j var0);

   private static native void a(gr.j var0, boolean var1);

   private static native void c(gr.j var0);

   private static native String a(String var0, gr.o var1);

   private static native hy.a b(String var0, gr.o var1);

   private static native boolean a(String var0, Identifier var1, Item var2);

   private static native gr.z a(gr.o var0, hy.a var1);

   private static native void a(Map<String, gr.x> var0);

   private static native void b(Map<String, gr.x> var0);

   private static native void c(Map<String, gr.x> var0);

   private static native void d(Map<String, gr.x> var0);

   public static native boolean a(boolean var0);

   private static native void e(Map<String, gr.x> var0);

   private static native Map<String, gr.x> l();

   private static native Map<String, gr.x> m();

   private static native Map<String, gr.x> n();

   private static native Map<String, gr.x> o();

   private static native Map<String, gr.x> p();

   private static native gX.a m(String var0);

   private static native hd.a n(String var0);

   private static native ha.a o(String var0);

   private static native ho.a p(String var0);

   private static native hc.a q(String var0);

   private static native gr.v r(String var0);

   private static native gr.n s(String var0);

   private static native gr.l t(String var0);

   public static native void h();

   public static native boolean b(Path var0);

   public static native boolean c(Path var0);

   private static native gr.j a(Path var0, gr.j var1);

   private static native boolean b(Path var0, gr.j var1);

   private static native gr.j d(Path var0);

   private static native void d(JsonObject var0);

   private static native void q();

   private static native JsonObject e(Path var0);

   private static native void a(JsonObject var0, gq.a var1);

   private static native LinkedHashMap<String, String> a(JsonObject var0, String var1);

   private static native LinkedHashMap<String, Boolean> b(JsonObject var0, String var1);

   private static native void a(JsonObject var0, String var1, Map<String, String> var2);

   private static native void b(JsonObject var0, String var1, Map<String, Boolean> var2);

   public static native boolean i();

   private static native void d(gr.j var0);

   private static native gr.j r();

   private static native void s();

   private static native boolean a(hx.a var0, boolean var1, hw.a var2);

   public static native hw.a a(hx.a var0, boolean var1);

   public static native hw.a b(boolean var0);

   private static native Map<String, gr.z> t();

   private static native String a(Identifier var0, Integer var1, String var2);

   private static native hy.a a(Identifier var0);

   private static native hx.a a(hy.a var0, hx.a var1);

   private static native hx.a b(Identifier var0);

   private static native gr.y a(hy.a var0);

   private static native gr.y a(hx.a var0);

   private static native boolean a(hy.a var0, boolean var1);

   private static native boolean a(ht.f var0);

   private static native ht.f a(ht.f var0, hy.a var1, boolean var2);

   private static native hw.a a(hw.a var0, hx.a var1, boolean var2);

   private static native gr.y a(ht.f var0, ht.f var1);

   private static native gr.y a(hx.a var0, hw.a var1, hw.a var2);

   private static native hw.a b(hx.a var0, boolean var1, hw.a var2);

   private static native hw.a c(hx.a var0, boolean var1, hw.a var2);

   private static native hw.a a(boolean var0, hw.a var1);

   private static native hw.a d(hx.a var0, boolean var1, hw.a var2);

   private static native hw.a e(hx.a var0, boolean var1, hw.a var2);

   private static native hw.a a(hw.a var0, hw.a var1, hw.a var2);

   private static native hw.a a(hw.a var0, hw.a var1);

   private static native hw.a b(hw.a var0, hw.a var1);

   private static native hw.a b(hw.a var0, hw.a var1, hw.a var2);

   private static native void a(gr.z var0, gr.y var1, ht.f var2, ht.f var3);

   private static native void a(gr.y var0);

   private static native void b(gr.y var0);

   private static native void c(gr.y var0);

   private static native JsonElement b(ht.f var0, ht.f var1);

   private static native boolean c(ht.f var0, ht.f var1);

   private static native gr.j a(gr.j var0, gr.j var1);

   private static native boolean a(String var0, gr.z var1);

   private static native hy.a u(String var0);

   private static native hx.a v(String var0);

   private static native gr.y b(hy.a var0);

   private static native gr.y b(hx.a var0);

   private static native boolean c(gr.z var0);

   private static native gr.y a(gr.y var0, gr.y var1);

   private static native Map<String, gr.x> a(Map<String, gr.x> var0, Map<String, gr.x> var1);

   private static native JsonElement a(JsonElement var0, JsonElement var1);

   private static native JsonElement d(JsonElement var0);

   private static native <T> T a(T var0, T var1);

   private static native gr.z d(gr.z var0);

   private static native ht.f b(ht.f var0);

   private static native gr.x a(gr.x var0, gr.x var1);

   private static native gr.x a(gr.x var0);

   private static native gr.y d(gr.y var0);

   private static native boolean b(gr.x var0, gr.x var1);

   private static native boolean a(float var0, float var1);

   private static native Boolean a(Boolean var0, Boolean var1);

   private static native void e(gr.j var0);

   private static native boolean b(gr.y var0, gr.y var1);

   private static native boolean a(gr.o var0, gr.o var1);

   private static native boolean f(gr.j var0);

   private static native void g(gr.j var0);

   private static native void h(gr.j var0);

   private static native void a(String var0, gr.j var1);

   private static native void a(String var0, Path var1);

   private static native void c(ResourceManager var0);

   private static native void u();

   private static native gr.j v();

   private static native boolean a(gr.k var0);

   private static native boolean b(gr.o var0);

   private static native gr.j d(ResourceManager var0);

   private static native gr.j a(List<gr.f> var0);

   private static native boolean b(List<gr.f> var0);

   private static native boolean a(gr.f var0);

   private static native List<gr.f> e(ResourceManager var0);

   private static native List<gr.f> a(ResourceManager var0, Map<Identifier, String> var1);

   private static native int a(Map<String, Integer> var0, String var1, AtomicInteger var2);

   private static native Map<Identifier, String> f(ResourceManager var0);

   private static native void a(ResourceManager var0, String var1, String var2, String var3, Map<Identifier, String> var4);

   private static native Map<String, Integer> a(ResourceManager var0, Set<Identifier> var1);

   private static native Set<String> b(ResourceManager var0, Set<Identifier> var1);

   private static native Set<String> c(List<gr.f> var0);

   private static native Set<String> c(ResourceManager var0, Set<Identifier> var1);

   private static native List<String> w();

   private static native List<String> x();

   private static native Set<String> y();

   private static native String a(Minecraft var0);

   private static native void z();

   private static native void c(boolean var0);

   private static native String A();

   private static native Set<String> g(ResourceManager var0);

   private static native gr.q d(ResourceManager var0, Set<String> var1);

   private static native void a(ResourceManager var0, gr.q var1, String var2, String var3, String var4);

   private static native void a(gr.q var0, gr.j var1, String var2);

   private static native boolean c(Identifier var0);

   private static native void b(gr.s var0, String var1);

   private static native void a(ResourceManager var0, gr.q var1);

   private static native String a(List<String> var0, gr.r var1);

   private static native gr.r h(ResourceManager var0);

   private static native void a(gr.q var0, gr.r var1, ResourceManager var2);

   private static native void a(gr.s var0, String var1, String var2);

   private static native Set<String> a(gr.s var0);

   private static native void a(gr.s var0, Set<String> var1);

   private static native void a(Set<String> var0, gr.t var1);

   private static native void a(Set<String> var0, List<gr.g> var1);

   private static native void a(Set<String> var0, String var1);

   private static native void a(gr.s var0, String var1, gr.t var2);

   private static native void a(gr.s var0, String var1, Identifier var2, gr.t var3);

   private static native gr.t a(gr.t var0, gr.t var1);

   private static native boolean a(List<gr.g> var0, List<gr.g> var1);

   private static native boolean c(gr.o var0);

   private static native boolean d(gr.o var0);

   private static native boolean b(gr.k var0);

   private static native boolean c(gr.k var0);

   private static native boolean e(gr.z var0);

   private static native boolean f(gr.z var0);

   private static native List<gr.g> a(gr.t var0);

   private static native List<gr.g> b(gr.t var0);

   private static native void a(gr.t var0, List<gr.g> var1);

   private static native void b(gr.t var0, List<gr.g> var1);

   private static native gr.t a(gr.o var0, hy.a var1, String var2);

   private static native gr.t a(gr.k var0, hy.a var1, String var2);

   private static native gr.t a(gr.z var0, hy.a var1, String var2);

   private static native List<gr.g> a(List<gr.g> var0, String var1);

   private static native String d(List<gr.g> var0);

   private static native String e(gr.y var0);

   private static native String e(gr.o var0);

   private static native String d(gr.k var0);

   private static native String g(gr.z var0);

   private static native String c(gr.t var0);

   private static native String i(gr.j var0);

   private static native String w(String var0);

   private static native hy.a x(String var0);

   private static native hy.a d(Identifier var0);

   private static native hy.a i(ItemStack var0);

   private static native String y(String var0);

   private static native String b(gr.s var0);

   private static native String b(gr.s var0, String var1, String var2);

   private static native String a(gr.s var0, String var1, String var2, List<gr.g> var3, Function<String, List<gr.g>> var4);

   private static native String a(gr.s var0, String var1, String var2, boolean var3, Function<String, List<gr.g>> var4);

   private static native boolean c(gr.s var0, String var1, String var2);

   private static native boolean d(gr.s var0, String var1, String var2);

   private static native String z(String var0);

   private static native boolean A(String var0);

   private static native String B(String var0);

   private static native boolean e(String var0, String var1);

   private static native void b(Set<String> var0, List<gr.g> var1);

   private static native boolean a(gr.t var0, String var1);

   private static native boolean b(List<gr.g> var0, String var1);

   private static native List<gr.g> a(gr.s var0, String var1, List<gr.g> var2, Function<String, List<gr.g>> var3);

   private static native gr.t b(gr.s var0, String var1, gr.t var2);

   private static native gr.t b(gr.s var0, String var1, Identifier var2, gr.t var3);

   private static native void a(gr.s var0, String var1, List<gr.g> var2, List<gr.g> var3);

   private static native List<gr.g> c(List<gr.g> var0, String var1);

   private static native List<gr.g> a(List<gr.g> var0, Map<String, List<gr.g>> var1);

   private static native String a(gr.g var0);

   private static native List<gr.g> b(List<gr.g> var0, List<gr.g> var1);

   private static native List<gr.g> c(List<gr.g> var0, List<gr.g> var1);

   private static native boolean c(gr.s var0);

   private static native boolean d(gr.s var0);

   private static native String e(gr.s var0);

   private static native void B();

   private static native void c(gr.s var0, String var1, gr.t var2);

   private static native void C();

   private static native void j(gr.j var0);

   private static native JsonObject b(gr.s var0, Set<String> var1);

   private static native boolean e(gr.s var0, String var1, String var2);

   private static native boolean d(List<gr.g> var0, String var1);

   private static native String e(List<gr.g> var0, String var1);

   private static native List<gr.c> e(List<gr.g> var0);

   private static native List<gr.g> f(List<gr.g> var0);

   private static native boolean C(String var0);

   private static native gr.c b(gr.g var0);

   private static native String f(String var0, String var1);

   private static native boolean a(String... var0);

   private static native String a(gr.j var0, hy.a var1, String var2);

   private static native gr.t c(gr.s var0, String var1);

   private static native gr.t a(gr.s var0, String var1, Identifier var2, hy.a var3);

   private static native gr.t a(Identifier var0, hy.a var1);

   private static native void a(Identifier var0, hy.a var1, gr.t var2);

   private static native gr.t f(gr.s var0);

   private static native void a(gr.s var0, gr.t var1);

   private static native void f(gr.o var0);

   private static native void h(gr.z var0);

   private static native void e(gr.k var0);

   private static native gr.k g(gr.o var0);

   private static native void e(Identifier var0);

   private static native void c(hy.a var0);

   private static native void a(ResourceManager var0, String var1, String var2, String var3, Set<String> var4);

   private static native gr.y k(gr.j var0);

   private static native gr.y l(gr.j var0);

   private static native gr.j a(ResourceManager var0, String var1);

   private static native gr.j a(ResourceManager var0, String var1, String var2, String var3);

   private static native List<Resource> a(ResourceManager var0, Identifier var1);

   private static native Map<Identifier, List<Resource>> b(ResourceManager var0, String var1);

   private static native gr.j a(Resource var0);

   private static native gr.j m(gr.j var0);

   private static native gr.o h(gr.o var0);

   private static native gr.k f(gr.k var0);

   private static native gr.z i(gr.z var0);

   private static native gr.j b(gr.j var0, gr.j var1);

   private static native gr.y c(gr.y var0, gr.y var1);

   private static native gr.k a(gr.k var0, gr.k var1);

   private static native Map<String, gr.y> b(Map<String, gr.y> var0, Map<String, gr.y> var1);

   private static native Map<String, gr.x> c(Map<String, gr.x> var0, Map<String, gr.x> var1);

   private static native Map<String, gr.o> d(Map<String, gr.o> var0, Map<String, gr.o> var1);

   private static native gr.o b(gr.o var0, gr.o var1);

   private static native Map<String, gr.z> a(gr.j var0, Map<String, gr.z> var1, Map<String, gr.z> var2);

   private static native int j(gr.z var0);

   private static native gr.z a(gr.z var0, gr.z var1);

   private static native gr.z a(gr.z var0, gr.z var1, boolean var2, boolean var3);

   private static native List<gr.m> d(List<gr.m> var0, List<gr.m> var1);

   private static native int a(List<gr.m> var0, gr.m var1);

   private static native String a(gr.m var0);

   private static native gr.m a(gr.m var0, gr.m var1);

   private static native boolean a(gr.j var0, Identifier var1);

   private static native boolean b(gr.j var0, Identifier var1);

   private static native gr.o c(gr.j var0, Identifier var1);

   private static native boolean a(gr.j var0, String var1, String var2, Identifier var3);

   private static native List<String> f(List<gr.i> var0, String var1);

   private static native boolean f(gr.y var0);

   private static native List<gr.i> e(List<gr.i> var0, List<gr.i> var1);

   private static native gr.j c(gr.j var0, gr.j var1);

   private static native gr.y d(gr.y var0, gr.y var1);

   private static native gr.k b(gr.k var0, gr.k var1);

   private static native Map<String, gr.y> e(Map<String, gr.y> var0, Map<String, gr.y> var1);

   private static native Map<String, gr.x> f(Map<String, gr.x> var0, Map<String, gr.x> var1);

   private static native Map<String, gr.o> g(Map<String, gr.o> var0, Map<String, gr.o> var1);

   private static native gr.o c(gr.o var0, gr.o var1);

   private static native Map<String, gr.z> h(Map<String, gr.z> var0, Map<String, gr.z> var1);

   private static native gr.z b(gr.z var0, gr.z var1);

   private static native Identifier D(String var0);

   private static native boolean a(String var0, Identifier var1);

   private static native gr.j b(String var0, gr.j var1);

   private static native Path D();

   private static native void E();

   private static native Path F();

   private static native void G();

   private static native void E(String var0);

   private static native InputStream F(String var0);

   static {
      NativeMethodLookup.lookup(gr.class, 831);
      compiled$clinit$5e8b4f21();
   }

   private static native Map<String, List<String>> createMixTypeClipAliases();

   public static final class A {
      public Integer min;
      public Integer max;
      public List<Integer> range;
   }

   public static final class B {
      public Boolean raining;
      public Boolean thundering;
      public Boolean clear;
   }

   public static final class a {
      public String type;
      public String name;
   }

   public static final class b {
      public String name;
      public String state;
      public List<String> states;
      public List<String> not_states;
      public String direction;
      public Integer priority;
      public Float health_below;
      public Float health_above;
      public Float health_percent_below;
      public Integer food_below;
      public Integer food_above;
      public Float min_fall_distance;
      public Boolean in_water;
      public Boolean inside_water;
      public gr.e block_detection;
      public gr.B weather_detection;
      public gr.A time_detection;
      public gr.d biome_detection;
   }

   public static final class c {
      public String type;
      public String attack_1;
      public String attack_2;
      public String attack_3;
      public String attack_4;
      public String attack_5;
      public String attack_6;
   }

   public static final class d {
      public String biome;
      public List<String> biomes;
      public Integer radius;
      public Integer offsetX;
      public Integer offsetY;
      public Integer offsetZ;
   }

   public static final class e {
      public String block;
      public List<String> blocks;
      public Integer radius;
      public Integer offsetX;
      public Integer offsetY;
      public Integer offsetZ;
   }

   private static final class f {
      final Identifier id;
      final String profile;
      final Resource resource;
      final int packPriority;
      final int discoveryOrder;
      final int stackOrder;

      f(Identifier var1, String var2, Resource var3, int var4, int var5, int var6) {
         this.compiled$init$68f40fa3$886(var1, var2, var3, var4, var5, var6);
      }

      static {
         NativeMethodLookup.lookup(gr.f.class, 821);
      }
   }

   public static final class g {
      public String type;
      public List<gr.b> variations;
      public List<gr.c> betterCombat;
      public String key;
      @SerializedName(
         value = "id",
         alternate = {"trigger_id", "triggerId"}
      )
      public String id;
      @SerializedName(
         value = "title",
         alternate = {"display_name", "displayName", "friendly_name", "friendlyName"}
      )
      public String title;
      @SerializedName(
         value = "min_blocks",
         alternate = {"minBlocks", "falling_min_blocks", "trigger_falling_min_blocks"}
      )
      public Float min_blocks;
      public String var_1;
      public String var_2;
      public String var_3;
      public String attack_1;
      public String attack_2;
      public String attack_3;
      public String attack_4;
      public String attack_5;
      public String attack_6;
      public String critical_hit;
      public String name;
      public String animation;
      public Boolean trigger_on_input;
      @SerializedName(
         value = "closeAnimation",
         alternate = {"close_animation", "close"}
      )
      public String close_animation;
      public String start;
      public String looping;
      public String end;
      @SerializedName(
         value = "throw",
         alternate = {"throw_animation", "cast", "start_cast"}
      )
      public String throw_animation;
      @SerializedName(
         value = "pull",
         alternate = {"pull_animation", "reel", "reel_in"}
      )
      public String pull_animation;
      @SerializedName(
         value = "disable_walk_on_water",
         alternate = {"disable_walkonwater", "disable_walk_on_water_v2", "disable_walk_on_water_animation"}
      )
      public Boolean disable_walk_on_water;
      @SerializedName(
         value = "disable_dry_out",
         alternate = {"disable_dryout", "disable_dryout_animation"}
      )
      public Boolean disable_dry_out;
      @SerializedName(
         value = "stage_1",
         alternate = {"stage1"}
      )
      public String stage_1;
      @SerializedName(
         value = "stage_2",
         alternate = {"stage2"}
      )
      public String stage_2;
      @SerializedName(
         value = "stage_3",
         alternate = {"stage3"}
      )
      public String stage_3;
      public String keep_looping;
      public List<String> items;
      public JsonObject blockState;
      public Boolean in_water;
      public Boolean inside_water;
      public gr.e block_detection;
      public gr.B weather_detection;
      public gr.A time_detection;
      public gr.d biome_detection;
      public Boolean skip_blend_in;
      public Boolean skip_blend_out;
      @SerializedName(
         value = "blend_from_current_origin",
         alternate = {"blendFromCurrentOrigin", "rebase_blend_in", "rebaseBlendIn"}
      )
      public Boolean blend_from_current_origin;
      public Boolean disable_swim_animation;
      public Boolean disable_all_particles;
      @SerializedName(
         value = "disable_physics_bones",
         alternate = {"disable_pendulum_bones"}
      )
      public List<String> disable_physics_bones;
      public Float interfaceDelay;
      public Boolean stop_immediate;
      @SerializedName(
         value = "skip_hand_equip",
         alternate = {"disable_hand_equip", "no_hand_equip"}
      )
      public Boolean skip_hand_equip;
      public Float loop_speed_max;
      public Float loop_speed_ramp;
      public Boolean isJavaBlock;
      public transient String mix_pack_option;
      public gr.h customFlags;
   }

   public static final class h {
      @SerializedName(
         value = "sync_procedural_arm_animations",
         alternate = {"syncProceduralArmAnimations"}
      )
      public Boolean syncProceduralArmAnimations;
      @SerializedName(
         value = "walk_and_sprint_force",
         alternate = {"walkAndSprintForce"}
      )
      public Integer walkAndSprintForce;
      @SerializedName(
         value = "remaining_procedural_animations_force",
         alternate = {"remainingProceduralAnimationsForce"}
      )
      public Integer remainingProceduralAnimationsForce;
      @SerializedName(
         value = "movement_influence",
         alternate = {"movementInfluence"}
      )
      public Integer movementInfluence;
      @SerializedName(
         value = "look_down_enter",
         alternate = {"lookDownEnter"}
      )
      public Float lookDownEnter;
      @SerializedName(
         value = "look_down_exit",
         alternate = {"lookDownExit"}
      )
      public Float lookDownExit;
      @SerializedName(
         value = "look_down_forward_offset",
         alternate = {"lookDownForwardOffset"}
      )
      public Float lookDownForwardOffset;
   }

   public static final class i {
      public String name;
      public List<String> items;
   }

   public static final class j {
      public Map<String, gr.o> item;
      @SerializedName(
         value = "default_animations",
         alternate = {"defaultAnimations"}
      )
      public List<gr.g> default_animations;
      public Map<String, gr.y> armMesh;
      public gr.y globalItem;
      public gr.y globalArm;
      public gr.k emptyHand;
      @SerializedName(
         value = "spatialGuiCompat",
         alternate = {"spatial_gui_compat"}
      )
      public gr.k spatialGuiCompat;
      public Map<String, gr.x> chestProxy;
      public Map<String, gr.x> fluidProxy;
      public Map<String, gr.x> enchantParticleProxy;
      public Map<String, gr.x> paddleProxy;
      public Map<String, gr.x> fishingLineProxy;
      public Map<String, gr.z> itemSpecific;
      @SerializedName(
         value = "customGroups",
         alternate = {"custom_groups"}
      )
      public List<gr.i> customGroups;

      public j() {
         this.compiled$init$68f40fa7$890();
      }

      static {
         NativeMethodLookup.lookup(gr.j.class, 822);
      }
   }

   public static final class k {
      @SerializedName(
         value = "disable_mining_animation",
         alternate = {"disableMiningAnimation", "disable_mining"}
      )
      public Boolean disableMiningAnimation;
      public gr.y transforms;
      public JsonElement physics;
      @SerializedName(
         value = "disable_sprint_lateral_tilt",
         alternate = {"disableSprintLateralTilt"}
      )
      public Boolean disableSprintLateralTilt;
      @SerializedName(
         value = "disable_mace_fall_animation",
         alternate = {"disableMaceFallAnimation"}
      )
      public Boolean disableMaceFallAnimation;
      @SerializedName(
         value = "disable_fall_arm_animation",
         alternate = {"disableFallArmAnimation", "disable_fall_animation", "disableFallAnimation"}
      )
      public Boolean disableFallArmAnimation;
      @SerializedName(
         value = "keep_arm_tuning",
         alternate = {"keepArmTuning"}
      )
      public Boolean keepArmTuning;
      @SerializedName(
         value = "keep_trigger_arm_tuning",
         alternate = {"keepTriggerArmTuning", "keep_main_arm_tuning", "keepMainArmTuning"}
      )
      public Boolean keepTriggerArmTuning;
      @SerializedName(
         value = "keep_arm_tuning_l",
         alternate = {"keepArmTuningL"}
      )
      public Boolean keepArmTuningL;
      @SerializedName(
         value = "keep_arm_tuning_r",
         alternate = {"keepArmTuningR"}
      )
      public Boolean keepArmTuningR;
      public gr.y armTransforms;
      public List<gr.g> customAnimation;
      public List<gr.g> customItemAnimations;
      public List<gr.c> betterCombat;
   }

   private static enum l {
      LEFT,
      RIGHT,
      BOTH;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gr.l.class, 823);
         compiled$clinit$68f40fa9();
      }
   }

   public static final class m extends gr.z {
      public JsonElement enchantments;
      public String match;
      public Integer priority;
   }

   private static enum n {
      LEFT,
      RIGHT,
      BOTH;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gr.n.class, 824);
         compiled$clinit$68f40fab();
      }
   }

   public static final class o {
      @SerializedName(
         value = "pattern_matching",
         alternate = {"patternMatching"}
      )
      public String patternMatching;
      public String kind;
      public String armKind;
      public gr.y transforms;
      public gr.y armTransforms;
      public JsonElement physics;
      @SerializedName(
         value = "disable_sprint_lateral_tilt",
         alternate = {"disableSprintLateralTilt"}
      )
      public Boolean disableSprintLateralTilt;
      @SerializedName(
         value = "disable_mining_animation",
         alternate = {"disableMiningAnimation", "disable_mining"}
      )
      public Boolean disableMiningAnimation;
      @SerializedName(
         value = "disable_mace_fall_animation",
         alternate = {"disableMaceFallAnimation"}
      )
      public Boolean disableMaceFallAnimation;
      @SerializedName(
         value = "disable_fall_arm_animation",
         alternate = {"disableFallArmAnimation", "disable_fall_animation", "disableFallAnimation"}
      )
      public Boolean disableFallArmAnimation;
      @SerializedName(
         value = "keep_arm_tuning",
         alternate = {"keepArmTuning"}
      )
      public Boolean keepArmTuning;
      @SerializedName(
         value = "keep_trigger_arm_tuning",
         alternate = {"keepTriggerArmTuning", "keep_main_arm_tuning", "keepMainArmTuning"}
      )
      public Boolean keepTriggerArmTuning;
      @SerializedName(
         value = "keep_arm_tuning_l",
         alternate = {"keepArmTuningL"}
      )
      public Boolean keepArmTuningL;
      @SerializedName(
         value = "keep_arm_tuning_r",
         alternate = {"keepArmTuningR"}
      )
      public Boolean keepArmTuningR;
      public List<gr.g> customAnimation;
      public List<gr.g> customItemAnimations;
      @SerializedName(
         value = "disable_walk_on_water",
         alternate = {"disable_walkonwater", "disable_walk_on_water_v2", "disable_walk_on_water_animation"}
      )
      public Boolean disableWalkOnWater;
      @SerializedName(
         value = "disable_dry_out",
         alternate = {"disable_dryout", "disable_dryout_animation"}
      )
      public Boolean disableDryOut;
      @SerializedName(
         value = "disable_swiming",
         alternate = {"disable_swimming", "disable_swim", "disable_swim_animation"}
      )
      public Boolean disableSwiming;
      @SerializedName(
         value = "particle_emitters",
         alternate = {"particleEmitters"}
      )
      public JsonElement particleEmitters;
      public JsonElement particle;
      public JsonElement particles;
      @SerializedName(
         value = "particle_effects",
         alternate = {"particleEffects"}
      )
      public JsonElement particleEffects;
      @SerializedName(
         value = "particle_emission",
         alternate = {"particleEmission"}
      )
      public JsonElement particleEmission;
      public List<gr.c> betterCombat;
      public gr.x right;
      public gr.x left;
   }

   private static final class p {
      Boolean disableWalkOnWater;
      Boolean disableDryOut;
      Boolean disableSwiming;
      Boolean disableMiningAnimation;
      Boolean disableMaceFallAnimation;
      Boolean disableFallArmAnimation;
   }

   private static final class q {
      final LinkedHashMap<String, gr.s> slots;

      private q() {
         this.compiled$init$68f40fae$897();
      }

      static {
         NativeMethodLookup.lookup(gr.q.class, 825);
      }
   }

   private static final class r {
      final LinkedHashMap<String, Integer> optionPriorities;
      final ArrayList<String> selectedOptionIdsByPriority;

      private r() {
         this.compiled$init$68f40faf$898();
      }

      static {
         NativeMethodLookup.lookup(gr.r.class, 826);
      }
   }

   private static final class s {
      String slotId;
      String label;
      gr.u type;
      hy.a kind;
      Identifier itemId;
      final LinkedHashSet<String> optionOrder;
      final LinkedHashMap<String, gr.t> optionPayloads;
      final LinkedHashSet<Identifier> mergedSpecificItems;
      final LinkedHashMap<String, LinkedHashMap<Identifier, gr.t>> optionSpecificPayloads;
      final LinkedHashMap<String, LinkedHashSet<String>> optionClipNames;
      String resourceOrderOption;

      private s() {
         this.compiled$init$68f40fb0$899();
      }

      static {
         NativeMethodLookup.lookup(gr.s.class, 827);
      }
   }

   private static final class t {
      hy.a kind;
      gr.o groupEntry;
      gr.k emptyHandEntry;
      gr.z specificEntry;
   }

   private static enum u {
      KIND,
      SPECIFIC;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gr.u.class, 828);
         compiled$clinit$68f40fb2();
      }
   }

   private static enum v {
      LEFT,
      RIGHT,
      BOTH;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gr.v.class, 829);
         compiled$clinit$68f40fb3();
      }
   }

   public static final class w {
      public String name;
      public Float limitDeg;
      public Float limitDegUp;
      public Float limitDegDown;
      public Float force;
      public Float speed;
      public Float cameraSens;
      public Float gravity;
      public Float motionSens;
      public Boolean invert;
      public Boolean handSpace;
      public Boolean enableCreaturePhysics;
   }

   public static final class x {
      public float scale;
      public float offX;
      public float offY;
      public float offZ;
      public float rotX;
      public float rotY;
      public float rotZ;
      public float pivotX;
      public float pivotY;
      public float pivotZ;
      public String physics;
      @SerializedName(
         value = "disable_sprint_lateral_tilt",
         alternate = {"disableSprintLateralTilt"}
      )
      public Boolean disableSprintLateralTilt;
      @SerializedName(
         value = "keep_arm_tuning",
         alternate = {"keepArmTuning"}
      )
      public Boolean keepArmTuning;
      @SerializedName(
         value = "keep_trigger_arm_tuning",
         alternate = {"keepTriggerArmTuning", "keep_main_arm_tuning", "keepMainArmTuning"}
      )
      public Boolean keepTriggerArmTuning;
      @SerializedName(
         value = "keep_arm_tuning_l",
         alternate = {"keepArmTuningL"}
      )
      public Boolean keepArmTuningL;
      @SerializedName(
         value = "keep_arm_tuning_r",
         alternate = {"keepArmTuningR"}
      )
      public Boolean keepArmTuningR;

      public x() {
      }

      public x(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         this(var1, var2, var3, var4, var5, var6, var7, 0.0F, 0.0F, 0.0F, null);
      }

      public x(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
         this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, null);
      }

      public x(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, String var11) {
         this.compiled$init$68f40fb5$907(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      }

      public static native gr.x a(ht.f var0);

      public static native gr.x a(hw.a var0);

      public native ht.f a();

      public native hw.a b();

      public static native gr.x a(hv.a var0);

      public native hv.a c();

      public static native gr.x a(gX.b var0);

      public native gX.b d();

      public static native gr.x a(hd.b var0);

      public native hd.b e();

      public static native gr.x a(ha.b var0);

      public native ha.b f();

      public static native gr.x a(ho.b var0);

      public native ho.b g();

      public static native gr.x a(hc.b var0);

      public native hc.b h();

      static {
         NativeMethodLookup.lookup(gr.x.class, 830);
      }
   }

   public static final class y {
      public gr.x right;
      public gr.x left;
   }

   public static class z {
      public String kind;
      public String armKind;
      public String renamed;
      public JsonElement physics;
      @SerializedName(
         value = "disable_sprint_lateral_tilt",
         alternate = {"disableSprintLateralTilt"}
      )
      public Boolean disableSprintLateralTilt;
      @SerializedName(
         value = "disable_mining_animation",
         alternate = {"disableMiningAnimation", "disable_mining"}
      )
      public Boolean disableMiningAnimation;
      @SerializedName(
         value = "disable_mace_fall_animation",
         alternate = {"disableMaceFallAnimation"}
      )
      public Boolean disableMaceFallAnimation;
      @SerializedName(
         value = "disable_fall_arm_animation",
         alternate = {"disableFallArmAnimation", "disable_fall_animation", "disableFallAnimation"}
      )
      public Boolean disableFallArmAnimation;
      @SerializedName(
         value = "keep_arm_tuning",
         alternate = {"keepArmTuning"}
      )
      public Boolean keepArmTuning;
      @SerializedName(
         value = "keep_trigger_arm_tuning",
         alternate = {"keepTriggerArmTuning", "keep_main_arm_tuning", "keepMainArmTuning"}
      )
      public Boolean keepTriggerArmTuning;
      @SerializedName(
         value = "keep_arm_tuning_l",
         alternate = {"keepArmTuningL"}
      )
      public Boolean keepArmTuningL;
      @SerializedName(
         value = "keep_arm_tuning_r",
         alternate = {"keepArmTuningR"}
      )
      public Boolean keepArmTuningR;
      public String model;
      @SerializedName(
         value = "customModelData",
         alternate = {"custom_model_data", "custommodeldata"}
      )
      public Integer customModelData;
      public List<gr.a> animation;
      public List<gr.g> customAnimation;
      public List<gr.g> customItemAnimations;
      @SerializedName(
         value = "disable_walk_on_water",
         alternate = {"disable_walkonwater", "disable_walk_on_water_v2", "disable_walk_on_water_animation"}
      )
      public Boolean disableWalkOnWater;
      @SerializedName(
         value = "disable_dry_out",
         alternate = {"disable_dryout", "disable_dryout_animation"}
      )
      public Boolean disableDryOut;
      @SerializedName(
         value = "disable_swiming",
         alternate = {"disable_swimming", "disable_swim", "disable_swim_animation"}
      )
      public Boolean disableSwiming;
      @SerializedName(
         value = "particle_emitters",
         alternate = {"particleEmitters"}
      )
      public JsonElement particleEmitters;
      public JsonElement particle;
      public JsonElement particles;
      @SerializedName(
         value = "particle_effects",
         alternate = {"particleEffects"}
      )
      public JsonElement particleEffects;
      @SerializedName(
         value = "particle_emission",
         alternate = {"particleEmission"}
      )
      public JsonElement particleEmission;
      @SerializedName(
         value = "bone_physics",
         alternate = {"bonePhysics"}
      )
      public JsonElement bonePhysics;
      public List<gr.c> betterCombat;
      @SerializedName(
         value = "enchantment_variants",
         alternate = {"enchantmentVariants"}
      )
      public List<gr.m> enchantmentVariants;
      public gr.y transforms;
      public gr.y armTransforms;
   }
}
