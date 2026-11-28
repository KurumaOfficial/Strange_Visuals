package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.Gson;
import java.nio.file.Path;
import java.util.Map;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class gq {
   private static final Gson e;
   private static final String f = "handanim_config.json";
   public static final float a = 5.5F;
   public static final float b = 0.5F;
   public static final float c = 7.0F;
   public static final float d = 60.0F;
   private static gq.a g;

   private gq() {
   }

   private static native mF P();

   public static native void a();

   public static native boolean b();

   public static native boolean c();

   public static native boolean d();

   public static native boolean e();

   public static native boolean f();

   public static native boolean g();

   public static native float h();

   public static native float i();

   public static native boolean j();

   public static native boolean k();

   public static native boolean l();

   public static native boolean a(ItemStack var0);

   public static native boolean b(ItemStack var0);

   public static native boolean a(Player var0, InteractionHand var1);

   public static native boolean m();

   public static native boolean n();

   public static native boolean o();

   public static native boolean p();

   public static native boolean q();

   public static native boolean r();

   public static native boolean s();

   public static native boolean t();

   public static native boolean u();

   public static native boolean v();

   public static native boolean w();

   public static native boolean x();

   public static native boolean y();

   public static native boolean z();

   public static native boolean A();

   public static native boolean B();

   public static native boolean C();

   public static native float D();

   public static native float E();

   public static native boolean F();

   public static native boolean G();

   public static native boolean H();

   public static native boolean I();

   public static native boolean J();

   public static native boolean K();

   public static native boolean L();

   public static native boolean M();

   public static native gq.a N();

   public static native String a(String var0);

   public static native void a(String var0, String var1);

   public static native String b(String var0, String var1);

   public static native void a(String var0, String var1, String var2);

   public static native void b(String var0);

   public static native void O();

   public static native void a(Map<String, String> var0, Map<String, String> var1, Map<String, Boolean> var2);

   public static native boolean c(String var0);

   public static native void a(String var0, boolean var1);

   public static native void a(gq.a var0);

   private static native void a(Path var0, gq.a var1);

   private static native Path Q();

   private static native gq.a b(gq.a var0);

   static {
      NativeMethodLookup.lookup(gq.class, 820);
      compiled$clinit$5e8b4f20();
   }

   public static final class a {
      public Map<String, String> animationPackSelections;
      public Map<String, String> animationPackTypeSelections;
      public Map<String, Boolean> mixSpecificForceOverride;

      public a() {
         this.compiled$init$68f40bdd$879();
      }

      static {
         NativeMethodLookup.lookup(gq.a.class, 819);
      }
   }
}
