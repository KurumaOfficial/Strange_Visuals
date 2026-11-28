package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import lombok.Generated;
import org.json.JSONObject;

public class rd {
   private static final rd a;
   private volatile String b;
   private volatile int c;
   private volatile long d;
   private volatile List<re> e;
   private volatile JSONObject f;
   private final Map<String, rc> g;
   private final AtomicLong h;

   public rd() {
      this.compiled$init$5e8b5068$1836();
   }

   public static native rd a();

   public native long b();

   public native boolean c();

   public native List<re> d();

   public native void a(String var1, int var2, long var3, List<re> var5);

   public native void a(String var1, int var2, long var3, List<re> var5, JSONObject var6);

   public native void a(String var1, String var2);

   public native void e();

   public native void a(String var1, int var2, String var3);

   public native void a(String var1);

   public native List<rc> f();

   @Generated
   public native String g();

   @Generated
   public native int h();

   @Generated
   public native long i();

   @Generated
   public native JSONObject j();

   static {
      NativeMethodLookup.lookup(rd.class, 1706);
      compiled$clinit$5e8b5068();
   }
}
