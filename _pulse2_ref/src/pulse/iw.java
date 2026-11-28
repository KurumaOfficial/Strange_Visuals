package pulse;

import aethereal.NativeMethodLookup;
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
public class iw extends in implements jY {
   private static final Identifier a;

   @Override
   public native void a();

   @EventHandler
   public native void a(bX var1);

   private native void d();

   private native void a(String var1);

   private native void e();

   private static native void a(JSONObject var0);

   private native String f();

   static {
      NativeMethodLookup.lookup(iw.class, 1060);
      compiled$clinit$5e8b4f64();
   }

   public static class a implements CustomPacketPayload {
      public static final Type<iw.a> a;
      public static final StreamCodec<RegistryFriendlyByteBuf, iw.a> b;
      private final String c;

      public a(String var1) {
         this.compiled$init$68f50b21$1146(var1);
      }

      public native String a();

      public native Type<? extends CustomPacketPayload> type();

      static {
         NativeMethodLookup.lookup(iw.a.class, 1059);
         compiled$clinit$68f50b21();
      }
   }
}
