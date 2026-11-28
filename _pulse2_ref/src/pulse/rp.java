package pulse;

import aethereal.NativeMethodLookup;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;

public class rp implements ThreadFactory {
   private static long a;
   private static int b;
   private static long c;
   private static double d;
   private static int e;
   private final Set<String> f;
   private final AtomicInteger g;
   private volatile long h;
   private final Set<String> i;
   private final Set<String> j;
   private volatile ScheduledExecutorService k;
   private ScheduledFuture<?> l;
   private ScheduledFuture<?> m;
   private final AtomicBoolean n;
   private ro o;
   private final Map<UUID, String> p;
   private final rb q;
   private final qZ r;
   private static final Pattern s;

   public rp() {
      this.compiled$init$5e8b5074$1857();
   }

   @Override
   public native Thread newThread(Runnable var1);

   public native void a(ro var1);

   public native void a(ClientboundPlayerInfoUpdatePacket var1);

   public native void a();

   public native void a(Collection<PlayerInfo> var1);

   public native void b(Collection<String> var1);

   public native void b();

   public native void a(int var1, long var2);

   public native void a(long var1, boolean var3);

   public native void a(boolean var1, boolean var2);

   public native void c();

   public native int d();

   public native long e();

   public native Set<String> f();

   public synchronized native void g();

   private synchronized native ScheduledFuture<?> a(Runnable var1, long var2);

   private native void j();

   native void h();

   private native void k();

   private native void l();

   native void i();

   private native void m();

   private native void n();

   private native void o();

   private static native boolean a(String var0);

   static {
      NativeMethodLookup.lookup(rp.class, 1727);
      compiled$clinit$5e8b5074();
   }
}
