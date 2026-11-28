package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public final class rW {
   private static final int a = 90112;
   private static final int b = 500;
   private static volatile rW c;
   private static volatile Thread d;
   private final List<JSONObject> e;
   private final List<JSONObject> f;
   private final List<JSONObject> g;
   private final String[] h;
   private final String[] i;
   private final Map<String, String[]> j;

   private rW() {
      this.compiled$init$5e8b505b$1907();
   }

   public static native void a();

   public static native rW b();

   public static native rW c();

   public native JSONObject d();

   public native String e();

   static {
      NativeMethodLookup.lookup(rW.class, 1778);
   }
}
