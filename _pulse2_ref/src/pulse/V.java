package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.authlib.services.ProfileResult;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;

public final class V {
   private static final List<U> a;
   private static boolean b;
   private static User c;
   private static CompletableFuture<ProfileResult> d;

   private V() {
   }

   public static native List<U> a();

   public static native void b();

   public static native boolean a(U.a var0, String var1);

   public static native void a(U var0);

   public static native void b(U var0);

   public static native void a(U var0, String var1);

   public static native String c(U var0);

   public static native void c();

   private static native void a(Minecraft var0, User var1, CompletableFuture<ProfileResult> var2);

   public static native void a(Minecraft var0);

   private static native void f(U var0);

   public static native U a(Y.d var0);

   public static native boolean d(U var0);

   public static native boolean e(U var0);

   public static native UUID a(String var0);

   private static native UUID c(String var0);

   public static native boolean b(String var0);

   private static native void d();

   private static native U d(String var0);

   private static native void e();

   static {
      NativeMethodLookup.lookup(V.class, 89);
      compiled$clinit$72889f60();
   }
}
