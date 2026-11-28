package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type;
import net.minecraft.resources.Identifier;
import org.json.JSONObject;

@io(
   a = true
)
public class iI extends in implements jY {
   private static final Identifier b;
   private static final Identifier c;
   private static final Identifier d;
   private static final Identifier g;
   private static final Pattern h;
   public static volatile long a;
   private Set<String> i;
   private boolean j;
   private final Map<String, Boolean> k;
   private final Map<String, String> l;
   private volatile long m;

   public iI() {
      this.compiled$init$5e8b4f36$1174();
   }

   @Override
   public native void a();

   @EventHandler
   public native void a(bX var1);

   private native void d();

   @EventHandler
   public native void a(bY var1);

   private native void e();

   private native void a(JSONObject var1);

   private native void b(JSONObject var1);

   private native void f();

   private native void g();

   private native void h();

   private native void i();

   private native String b(String var1);

   public native boolean a(String var1);

   private native boolean a(String var1, String var2);

   private native void j();

   private native String k();

   private static native void a(CustomPacketPayload var0);

   static {
      NativeMethodLookup.lookup(iI.class, 1088);
      compiled$clinit$5e8b4f36();
   }

   public static class a implements CustomPacketPayload {
      public static final Type<iI.a> a;
      public static final StreamCodec<RegistryFriendlyByteBuf, iI.a> b;
      private final String c;

      public a(String var1) {
         this.compiled$init$68f45e73$1170(var1);
      }

      public native String a();

      public native Type<? extends CustomPacketPayload> type();

      static {
         NativeMethodLookup.lookup(iI.a.class, 1084);
         compiled$clinit$68f45e73();
      }
   }

   public static class b implements CustomPacketPayload {
      public static final Type<iI.b> a;
      public static final StreamCodec<RegistryFriendlyByteBuf, iI.b> b;
      private final String c;

      public b(String var1) {
         this.compiled$init$68f45e74$1171(var1);
      }

      public native String a();

      public native Type<? extends CustomPacketPayload> type();

      static {
         NativeMethodLookup.lookup(iI.b.class, 1085);
         compiled$clinit$68f45e74();
      }
   }

   public static class c implements CustomPacketPayload {
      public static final Type<iI.c> a;
      public static final StreamCodec<RegistryFriendlyByteBuf, iI.c> b;
      private final String c;

      public c(String var1) {
         this.compiled$init$68f45e75$1172(var1);
      }

      public native String a();

      public native Type<? extends CustomPacketPayload> type();

      static {
         NativeMethodLookup.lookup(iI.c.class, 1086);
         compiled$clinit$68f45e75();
      }
   }

   public static class d implements CustomPacketPayload {
      public static final Type<iI.d> a;
      public static final StreamCodec<RegistryFriendlyByteBuf, iI.d> b;
      private final String c;

      public d(String var1) {
         this.compiled$init$68f45e76$1173(var1);
      }

      public native String a();

      public native Type<? extends CustomPacketPayload> type();

      static {
         NativeMethodLookup.lookup(iI.d.class, 1087);
         compiled$clinit$68f45e76();
      }
   }
}
