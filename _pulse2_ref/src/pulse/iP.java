package pulse;

import java.awt.Color;
import java.util.Map;
import java.util.Set;

public interface iP {
   boolean a(String var1);

   boolean a(String var1, String var2, iN var3);

   Set<String> a();

   Map<String, iO> b();

   String c();

   default iO d() {
      return new iO(new Color(255, 165, 0));
   }

   default void a(iN var1) {
   }
}
