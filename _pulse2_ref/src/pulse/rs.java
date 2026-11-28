package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;

public final class rs {
   private static final rs a;
   private static final float b = -10000.0F;
   private static final long c = 25000L;
   private final rA d;
   private final rw e;
   private final Z f;
   private rs.a g;
   private boolean h;
   private boolean i;
   private List<rz> j;
   private int k;
   private rz l;
   private rz m;
   private long n;
   private long o;
   private boolean p;
   private boolean q;
   private boolean r;
   private boolean s;
   private boolean t;

   public static native rs a();

   private rs() {
      this.compiled$init$5e8b5077$1861();
   }

   public native boolean b();

   native rw c();

   public native boolean a(LivingEntity var1);

   private native void a(Minecraft var1);

   public native void d();

   native void e();

   private native void a(boolean var1);

   public native void a(String var1);

   private native void l();

   native void f();

   native void g();

   private native void m();

   private static native void a(SoundEvent var0, float var1);

   private native void n();

   private native boolean o();

   private native boolean p();

   public native void h();

   private native rz b(Minecraft var1);

   private native void a(Minecraft var1, rz var2);

   private native void a(Minecraft var1, rz var2, float var3, float var4);

   public native boolean i();

   private native void q();

   private native boolean r();

   private native boolean s();

   private static native boolean c(Minecraft var0);

   private static native boolean a(int var0);

   public native boolean a(int var1, int var2);

   public native boolean j();

   public native boolean b(int var1, int var2);

   public native boolean k();

   private native void a(rA.a var1);

   static {
      NativeMethodLookup.lookup(rs.class, 1732);
      compiled$clinit$5e8b5077();
   }

   private static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(rs.a.class, 1731);
         compiled$clinit$68f91374();
      }
   }
}
