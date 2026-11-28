package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public class iS implements iP, jY {
   private static final Set<String> a;
   private static final Map<String, iO> b;
   private static final Pattern[] c;

   @Override
   public native boolean a(String var1);

   @Override
   public native boolean a(String var1, String var2, iN var3);

   private native String c(String var1);

   @Override
   public native Set<String> a();

   @Override
   public native Map<String, iO> b();

   @Override
   public native String c();

   static {
      NativeMethodLookup.lookup(iS.class, 1100);
      compiled$clinit$5e8b4f40();
   }
}
