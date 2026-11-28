package pulse;

import aethereal.NativeMethodLookup;
import java.util.Collection;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;

public class rf {
   private final rm a;
   private volatile int b;
   private volatile String c;
   private volatile String d;
   private volatile String e;
   private volatile boolean f;
   private static volatile rf g;

   private rf() {
      this.compiled$init$5e8b506a$1838();
   }

   public native void a();

   public native void b();

   public native void a(ClientboundPlayerInfoUpdatePacket var1);

   public native boolean a(String var1);

   public native boolean c();

   public native Integer b(String var1);

   public native Integer a(String var1, String var2);

   public native int c(String var1);

   private native Collection<PlayerInfo> e();

   private native String f();

   private native String g();

   public static native rf d();

   static {
      NativeMethodLookup.lookup(rf.class, 1708);
   }
}
