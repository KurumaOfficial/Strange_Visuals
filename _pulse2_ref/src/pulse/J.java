package pulse;

import aethereal.NativeMethodLookup;
import org.json.JSONObject;

public final class J {
   private static final int b = 60;
   static final String a = "the player already answered the card of this reply - ask them to send a new message";

   static native S a(JSONObject var0, P var1);

   private J() {
   }

   static {
      NativeMethodLookup.lookup(J.class, 75);
   }
}
