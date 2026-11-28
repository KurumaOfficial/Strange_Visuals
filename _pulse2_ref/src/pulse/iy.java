package pulse;

import aethereal.NativeMethodLookup;
import java.io.File;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Consumer;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.apache.logging.log4j.Logger;

@io(
   a = true
)
public class iy extends in implements jY {
   private static final Logger a;
   private static final DateTimeFormatter b;
   private static final DateTimeFormatter c;
   private static final String[] d;
   private static final long g = 500L;
   private static final long h = 8000L;
   private static final long i = 5000L;
   private static final long j = 3000L;
   private volatile boolean k;
   private iy.a l;
   private int m;
   private Consumer<Boolean> n;
   private int o;
   private String p;
   private List<ItemStack> q;
   private int r;
   private int s;
   private int t;
   private boolean u;
   private boolean v;
   private boolean w;
   private volatile boolean x;
   private long y;
   private long z;
   private long A;
   private long B;
   private PrintWriter C;
   private File D;
   private String E;

   public iy() {
      this.compiled$init$5e8b4f66$1151();
   }

   public native boolean d();

   public native boolean a(iy.a var1, int var2);

   public native boolean a(iy.a var1, int var2, boolean var3, Consumer<Boolean> var4);

   @Override
   public native void e();

   private native void b(boolean var1);

   @EventHandler
   public native void a(cr var1);

   private native int f();

   private native boolean a(String var1);

   @EventHandler
   public native void a(cf var1);

   private native int a(int var1);

   private native boolean c(int var1);

   private native boolean h();

   @EventHandler
   public native void a(cs var1);

   private native void i();

   private native void a(long var1);

   private native boolean j();

   private native void b(String var1);

   private native void c(String var1);

   private native void k();

   private native void l();

   private synchronized native void d(String var1);

   private native void e(String var1);

   private native String a(Component var1);

   private native String b(Component var1);

   static {
      NativeMethodLookup.lookup(iy.class, 1064);
      compiled$clinit$5e8b4f66();
   }

   public static enum a {
      a,
      b;

      private final String c;

      private a(String var3) {
         this.compiled$init$68f512a3$1150(var1, var2, var3);
      }

      public native String a();

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(iy.a.class, 1063);
         compiled$clinit$68f512a3();
      }
   }
}
