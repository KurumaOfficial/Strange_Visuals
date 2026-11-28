package pulse;

import aethereal.NativeMethodLookup;
import java.io.File;
import java.util.Properties;
import net.minecraft.client.Minecraft;

public abstract class dR implements dQ {
   private final Properties a;
   private boolean b;
   private boolean c;

   public dR() {
      this.compiled$init$5e8b4ea4$519();
   }

   protected native Minecraft l();

   @Override
   public native float b();

   @Override
   public native float c();

   @Override
   public native float d();

   @Override
   public native float e();

   @Override
   public native boolean f();

   @Override
   public native void g();

   @Override
   public native void a(boolean var1);

   @Override
   public native void b(boolean var1);

   @Override
   public native void c(boolean var1);

   @Override
   public native boolean h();

   @Override
   public native void i();

   @Override
   public native void a(String var1);

   private native File m();

   @Override
   public native String b(String var1);

   @Override
   public native void a(String var1, String var2);

   static {
      NativeMethodLookup.lookup(dR.class, 472);
   }
}
