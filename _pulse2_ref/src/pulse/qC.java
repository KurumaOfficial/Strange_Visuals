package pulse;

import aethereal.NativeMethodLookup;
import java.io.File;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class qC extends qK<String> {
   private static final long b = 1000L;
   private final String c;
   private final String[] d;
   public static final String a = "Папка пуста";
   private List<File> e;
   private long f;
   private qG g;

   public qC(String var1, String var2, String var3, String... var4) {
      super(var1, var2, "");
      this.compiled$init$5e8b5028$1765(var1, var2, var3, var4);
   }

   public native File d();

   public native void e();

   public native List<File> f();

   public native List<String> g();

   public native File h();

   public native String i();

   public native void a(String var1);

   public native qG j();

   private native List<File> k();

   private native boolean b(String var1);

   public native qC a(Supplier<Boolean> var1);

   static {
      NativeMethodLookup.lookup(qC.class, 1657);
   }

   private final class a extends qG {
      a() {
         Objects.requireNonNull(qC.this);
         super(qC.this.p(), qC.this.q(), new String[]{""}, 0);
      }

      @Override
      public native String[] b_();

      @Override
      public native String d();

      public native Integer e();

      public native void a(Integer var1);

      @Override
      public native boolean h_();

      @Override
      public native void b();

      static {
         NativeMethodLookup.lookup(qC.a.class, 1656);
      }
   }
}
