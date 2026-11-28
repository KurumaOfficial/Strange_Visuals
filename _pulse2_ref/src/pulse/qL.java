package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.util.function.Supplier;

public class qL extends qA {
   public static final String a = "Цвет клиента";
   public static final String b = "Кастомный цвет";
   private final boolean c;
   private boolean d;
   private String e;
   private String f;
   private float g;

   public qL(String var1, Color var2) {
      this(var1, var2, true);
   }

   public qL(String var1, Color var2, boolean var3) {
      super(var1, "", var2);
      this.compiled$init$5e8b5031$1791(var1, var2, var3);
   }

   public native qL a(String var1);

   public native String m();

   public native String n();

   public native boolean o();

   public native void a(boolean var1);

   private native Color u();

   @Override
   public native Color a();

   @Override
   public native int d();

   public native Color t();

   @Override
   public native float i();

   @Override
   public native float j();

   @Override
   public native float k();

   @Override
   public native float l();

   private static native float[] a(Color var0);

   private native void v();

   @Override
   public native void b(Color var1);

   @Override
   public native void a(float var1, float var2, float var3);

   @Override
   public native void a(float var1);

   @Override
   public native void c(float var1);

   @Override
   public native void d(float var1);

   @Override
   public native void b(float var1);

   public native void a(float var1, float var2, float var3, Float var4);

   @Override
   public native void b();

   public native qL c(Supplier<Boolean> var1);

   static {
      NativeMethodLookup.lookup(qL.class, 1668);
   }
}
