package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.player.Player;

public final class fE {
   private static final float b = 0.55F;
   private static final hV c;
   public static final hX a;
   private static final ib d;
   private static final ij e;
   private static final hA f;
   private static final hD g;
   private static final hI h;
   private static final ia i;
   private static final hZ j;
   private static final id k;
   private static final hF l;
   private static final ic m;
   private static final il n;
   private static final hK o;
   private static final hC p;
   private static final hO q;
   private static final hT r;
   private static final hH s;
   private static final hE t;
   private static final hM u;
   private static final hW v;
   private static final hN w;
   private static final hL x;
   private static final hR y;
   private static final hP z;
   private static final ih A;
   private static final hB B;
   private static final ik C;
   private static boolean D;
   private static int E;
   private static String F;
   private static final int G = 20;
   private static final int H = 20;
   private static final int I = 200;
   private static int J;
   private static int K;
   private static Object L;

   private fE() {
   }

   public static native il a();

   public static native hO b();

   public static native hT c();

   public static native hH d();

   public static native boolean a(Player var0);

   private static native boolean b(Player var0);

   public static native boolean a(LocalPlayer var0);

   public static native void e();

   private static native void a(ResourceManager var0);

   private static native void a(ResourceManager var0, boolean var1);

   private static native String b(ResourceManager var0);

   private static native void g();

   public static native void f();

   private static native void h();

   static {
      NativeMethodLookup.lookup(fE.class, 721);
      compiled$clinit$5e8b4ed5();
   }
}
