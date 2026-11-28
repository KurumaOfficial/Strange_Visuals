package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;
import org.slf4j.Logger;

public class fL {
   private static final Logger P;
   private static final String Q = "dual_handed";
   private static final String R = "dual_handed_if_has_off_item";
   private static final String S = "start_here_if_off_hand_item";
   private static final String T = "start_if_offhand_item";
   private static final String U = "stop_if_offhand_item";
   public static final fO a;
   public static final fO b;
   public static fQ c;
   public static fQ d;
   public static fQ e;
   public static fQ f;
   public static fQ g;
   public static fQ h;
   public static fQ i;
   public static fQ j;
   public static fQ k;
   public static fQ l;
   public static fQ m;
   public static fQ n;
   public static fQ o;
   public static fQ p;
   public static fQ q;
   public static fQ r;
   public static fQ s;
   public static fQ t;
   public static fQ u;
   public static fQ v;
   public static fQ w;
   public static fQ x;
   public static fQ y;
   public static fQ z;
   public static fQ A;
   public static fQ B;
   public static fQ C;
   public static fQ D;
   public static fQ E;
   public static fQ F;
   public static fQ G;
   public static fQ H;
   public static fQ I;
   public static fQ J;
   public static fQ K;
   public static fQ L;
   public static fQ M;
   public static float N;
   private static final EnumMap<HumanoidArm, fL.c> V;
   private static final EnumMap<HumanoidArm, fL.b> W;
   private static HumanoidArm X;
   private static final fJ Y;
   private static final List<SimpleSoundInstance> Z;
   public static boolean O;
   private static boolean aa;
   private static fQ ab;
   private static final Map<String, fQ> ac;
   private static final Map<String, LinkedHashMap<String, fQ>> ad;
   private static final Map<String, List<String>> ae;
   private static final Map<String, fL.a> af;
   private static final String ag = "left_switch_item_";
   private static final String ah = "right_switch_item_";
   private static final String ai = "hide_left_switch_item_";
   private static final String aj = "hide_right_switch_item_";
   private static final String ak = "show_left_switch_item";
   private static final String al = "show_right_switch_item";
   private static final String am = "show_left_switch_item_";
   private static final String an = "show_right_switch_item_";
   private static final String ao = "hide_item";
   private static final String ap = "hide_opposite_hand_item";
   private static final String aq = "show_opposite_hand_item";
   private static final long ar = 150000000L;
   private static boolean as;
   private static long at;

   public static native void a(ResourceManager var0);

   public static native List<String> a();

   public static native String a(String var0);

   public static native List<fL.d> b(String var0);

   public static native String c(String var0);

   public static native boolean a(String var0, String var1);

   public static native List<String> d(String var0);

   public static native List<String> e(String var0);

   public static native List<fL.d> b(String var0, String var1);

   public static native String c(String var0, String var1);

   public static native boolean d(String var0, String var1);

   public static native boolean a(String var0, String var1, String var2);

   public static native void b();

   public static native void a(Minecraft var0);

   public static native void c();

   private static native void n();

   private static native void f(Minecraft var0);

   private static native void o();

   private static native void p();

   private static native String g(String var0);

   private static native String h(String var0);

   private static native String i(String var0);

   private static native fQ f(String var0, String var1);

   public static native fQ f(String var0);

   public static native fQ a(String var0, Minecraft var1, InteractionHand var2);

   public static native fQ a(String var0, Minecraft var1, InteractionHand var2, String var3);

   public static native fQ b(String var0, Minecraft var1, InteractionHand var2);

   public static native fQ b(String var0, Minecraft var1, InteractionHand var2, String var3);

   public static native fL.a c(String var0, Minecraft var1, InteractionHand var2, String var3);

   public static native fL.a d(String var0, Minecraft var1, InteractionHand var2, String var3);

   public static native fQ c(String var0, Minecraft var1, InteractionHand var2);

   public static native fQ e(String var0, Minecraft var1, InteractionHand var2, String var3);

   public static native fL.a f(String var0, Minecraft var1, InteractionHand var2, String var3);

   public static native boolean e(String var0, String var1);

   private static native fL.a g(String var0, String var1);

   private static native boolean h(String var0, String var1);

   private static native String e(Minecraft var0, InteractionHand var1);

   public static native void a(String var0, String var1, String var2, String var3, fL.a var4);

   public static native String a(fQ var0);

   private static native void q();

   private static native long a(long var0, Vector3f var2);

   private static native long a(long var0, String var2);

   private static native long a(long var0, int var2);

   public static native boolean a(fQ var0, String var1);

   private static native boolean b(String var0, String var1, String var2);

   public static native boolean a(HumanoidArm var0);

   public static native boolean a(Minecraft var0, InteractionHand var1);

   public static native boolean d();

   public static native boolean a(fQ var0, HumanoidArm var1);

   public static native void b(Minecraft var0);

   private static native ItemStack a(Player var0, HumanoidArm var1);

   public static native void a(float var0);

   public static native boolean e();

   public static native boolean b(fQ var0);

   public static native boolean a(fQ var0, float var1);

   public static native boolean a(Minecraft var0, fQ var1, float var2);

   private static native boolean b(Minecraft var0, fQ var1, float var2);

   private static native float b(fQ var0, float var1);

   public static native boolean f();

   public static native boolean g();

   public static native boolean b(float var0);

   public static native boolean b(Minecraft var0, InteractionHand var1);

   public static native void c(Minecraft var0);

   private static native InteractionHand g(Minecraft var0);

   private static native float a(fQ var0, String var1, float var2);

   public static native void d(Minecraft var0);

   public static native void e(Minecraft var0);

   public static native ItemStack a(Player var0, HumanoidArm var1, ItemStack var2);

   private static native boolean b(Player var0, HumanoidArm var1);

   public static native void c(Minecraft var0, InteractionHand var1);

   public static native void h();

   public static native HumanoidArm i();

   public static native void j();

   private static native boolean h(Minecraft var0);

   private static native boolean i(Minecraft var0);

   private static native float d(fQ var0);

   public static native void a(fQ var0, boolean var1);

   public static native boolean k();

   public static native boolean b(HumanoidArm var0);

   private static native void r();

   private static native void a(fQ var0, float var1, float var2, Minecraft var3);

   private static native void a(fQ var0, float var1, Minecraft var2);

   private static native void a(String var0, Minecraft var1);

   private static native void j(Minecraft var0);

   private static native void a(Minecraft var0, boolean var1);

   private static native void k(Minecraft var0);

   public static native void a(HumanoidArm var0, ItemStack var1);

   public static native void c(HumanoidArm var0);

   public static native void l();

   public static native boolean d(HumanoidArm var0);

   public static native boolean e(HumanoidArm var0);

   public static native boolean f(HumanoidArm var0);

   private static native void a(Iterable<String> var0, fL.c var1, fL.c var2);

   private static native void a(String var0, fL.c var1, fL.c var2);

   private static native void a(fL.c var0, fL.c var1);

   private static native void a(fL.c var0, fL.c var1, boolean var2);

   private static native ItemStack j(String var0);

   public static native float c(fQ var0);

   public static native HumanoidArm m();

   public static native HumanoidArm d(Minecraft var0, InteractionHand var1);

   public static native InteractionHand a(Minecraft var0, HumanoidArm var1);

   private static native HumanoidArm g(HumanoidArm var0);

   static {
      NativeMethodLookup.lookup(fL.class, 734);
      compiled$clinit$5e8b4edc();
   }

   private static native Map<String, List<String>> buildTypeClipAliases();

   public record a() {
      private final fQ a;
      private final String b;
      private final String c;

      public a(fQ var1, String var2, String var3) {
         this.compiled$init$68f30c99$778(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fQ a();

      public native String b();

      public native String c();

      static {
         NativeMethodLookup.lookup(fL.a.class, 730);
      }
   }

   private static final class b {
      ItemStack a;
      boolean b;

      private b() {
         this.compiled$init$68f30c9a$779();
      }

      static {
         NativeMethodLookup.lookup(fL.b.class, 731);
      }
   }

   private static final class c {
      ItemStack a;
      boolean b;
      boolean c;

      private c() {
         this.compiled$init$68f30c9b$780();
      }

      static {
         NativeMethodLookup.lookup(fL.c.class, 732);
      }
   }

   public record d() {
      private final String a;
      private final String b;

      public d(String var1, String var2) {
         this.compiled$init$68f30c9c$781(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      static {
         NativeMethodLookup.lookup(fL.d.class, 733);
      }
   }
}
