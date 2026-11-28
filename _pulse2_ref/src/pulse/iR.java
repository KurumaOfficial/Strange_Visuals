package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class iR implements iP {
   private static final Set<String> a;
   private static final Pattern b;
   private static final Pattern c;
   private static final Pattern d;
   private static final Pattern e;
   private static final Pattern f;
   private static final Pattern g;
   private static final Pattern h;
   private static final Pattern i;
   private static final Pattern j;
   private static final Pattern k;
   private static final Map<String, iO> l;
   private static final long m = 1000L;
   private static final Pattern n;
   private String o;
   private int p;
   private String q;
   private String r;
   private long s;
   private boolean t;
   private boolean u;
   private String v;
   private int w;
   private int x;
   private boolean y;

   public iR() {
      this.compiled$init$5e8b4f3f$1186();
   }

   @Override
   public native boolean a(String var1);

   @Override
   public native boolean a(String var1, String var2, iN var3);

   private static native boolean d(String var0);

   private native String e(String var1);

   @Override
   public native Set<String> a();

   @Override
   public native Map<String, iO> b();

   @Override
   public native String c();

   @Override
   public native void a(iN var1);

   static {
      NativeMethodLookup.lookup(iR.class, 1099);
      compiled$clinit$5e8b4f3f();
   }
}
