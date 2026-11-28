package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class iQ implements iP, jY {
   private static final Set<String> a;
   private static final Pattern b;
   private static final Pattern c;
   private static final Pattern d;
   private static final Pattern g;
   private static final Pattern h;
   private static final Pattern i;
   private static final Map<String, iO> j;
   private String k;
   private int l;

   public iQ() {
      this.compiled$init$5e8b4f3e$1185();
   }

   @Override
   public native boolean a(String var1);

   @Override
   public native boolean a(String var1, String var2, iN var3);

   private native void c(String var1);

   private native String d(String var1);

   @Override
   public native Set<String> a();

   @Override
   public native Map<String, iO> b();

   @Override
   public native String c();

   static {
      NativeMethodLookup.lookup(iQ.class, 1098);
      compiled$clinit$5e8b4f3e();
   }
}
