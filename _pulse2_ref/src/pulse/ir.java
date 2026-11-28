package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;

@io(
   a = false
)
public class ir extends in implements jY {
   private ir.c a;
   private ir.b b;
   private final List<ir.a> c;
   private String d;
   private ir.a g;
   private int h;
   private final Set<String> i;
   private boolean j;
   private static final Pattern k;
   private static final Pattern l;
   private static final Pattern m;

   public ir() {
      this.compiled$init$5e8b4f5f$1136();
   }

   @Override
   public native void d();

   private native void e();

   @EventHandler
   public native void a(cs var1);

   @EventHandler
   private native void a(cr var1);

   private native void a(AbstractContainerScreen<?> var1);

   private native boolean a(AbstractContainerScreen<?> var1, Item var2);

   private native MutableComponent a(String var1, Color var2, Color var3);

   private native MutableComponent a(int var1);

   private native MutableComponent a(String var1);

   private native boolean a(Item var1);

   private native void a(AbstractContainerScreen<?> var1, int var2);

   static {
      NativeMethodLookup.lookup(ir.class, 1050);
      compiled$clinit$5e8b4f5f();
   }

   private static class a {
      private String a;
      private int b;
      private String c;

      @Generated
      public native String a();

      @Generated
      public native int b();

      @Generated
      public native String c();

      @Generated
      public a(String var1, int var2, String var3) {
         this.compiled$init$68f4f85c$1133(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(ir.a.class, 1047);
      }
   }

   private static enum b {
      a,
      b;

      private final Item c;

      private b(Item var3) {
         this.compiled$init$68f4f85d$1134(var1, var2, var3);
      }

      @Generated
      public native Item a();

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ir.b.class, 1048);
         compiled$clinit$68f4f85d();
      }
   }

   private static enum c {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j,
      k,
      l,
      m;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ir.c.class, 1049);
         compiled$clinit$68f4f85e();
      }
   }
}
