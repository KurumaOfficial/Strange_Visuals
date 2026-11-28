package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import net.minecraft.world.item.Item;

public class qE extends qK<Boolean> {
   private final Item a;
   private final Color b;
   private Color c;

   public qE(String var1, String var2, Item var3, boolean var4, Color var5) {
      super(var1, var2, var4);
      this.compiled$init$5e8b502a$1771(var1, var2, var3, var4, var5);
   }

   public qE(String var1, Item var2, boolean var3, Color var4) {
      this(var1, "", var2, var3, var4);
   }

   public qE(String var1, Item var2, Color var3) {
      this(var1, "", var2, false, var3);
   }

   public native boolean d();

   public native void a(boolean var1);

   public native void e();

   public native Item g();

   public native Color h();

   public native void a(Color var1);

   @Override
   public native void b();

   public native int i();

   static {
      NativeMethodLookup.lookup(qE.class, 1660);
   }
}
