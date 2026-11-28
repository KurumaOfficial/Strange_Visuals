package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.util.function.Supplier;

public class qA extends qK<Color> {
   private float a;
   private float b;
   private float c;
   private float d;
   private Color e;
   private int f;

   private native void m();

   public qA(String var1, String var2, Color var3) {
      super(var1, var2, var3);
      this.compiled$init$5e8b5026$1759(var1, var2, var3);
   }

   public qA(String var1, Color var2) {
      this(var1, "", var2);
   }

   public qA(String var1, int var2, int var3, int var4) {
      this(var1, "", new Color(var2, var3, var4));
   }

   public native Color a();

   public native void b(Color var1);

   public native int d();

   public native float e();

   public native void a(float var1);

   public native float f();

   public native void b(float var1);

   public native float g();

   public native void c(float var1);

   public native float h();

   public native void d(float var1);

   public native void a(float var1, float var2, float var3);

   public native float i();

   public native float j();

   public native float k();

   public native float l();

   protected final native void b(float var1, float var2, float var3);

   protected final native void e(float var1);

   protected final native void c(Color var1);

   @Override
   public native void b();

   private native void n();

   public native qA a(Supplier<Boolean> var1);

   static {
      NativeMethodLookup.lookup(qA.class, 1653);
   }
}
