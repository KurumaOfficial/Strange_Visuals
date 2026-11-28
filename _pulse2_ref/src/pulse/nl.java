package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class nl extends qD {
   private static final String a = "2";
   private final Supplier<String> b;
   private final Supplier<nk> c;
   private final List<nk> d;
   private int e;
   private boolean f;
   private String g;
   private byte[] h;
   private qG i;

   public nl(String var1, Supplier<String> var2, Supplier<nk> var3) {
      super(var1, "");
      this.compiled$init$5e8b4ff4$1507(var1, var2, var3);
   }

   public native List<nk> a();

   public native nk d();

   public native boolean a(nk var1);

   public native void b(nk var1);

   public native nk c(nk var1);

   public native boolean e();

   public native void d(nk var1);

   public native void f();

   private native void t();

   public native String g();

   @Override
   public native void a(String var1);

   @Override
   public native String h();

   @Override
   public native void b();

   public native qG i();

   static {
      NativeMethodLookup.lookup(nl.class, 1413);
   }

   private final class a extends qG {
      a() {
         Objects.requireNonNull(nl.this);
         super("Прицел", new String[]{""}, 0);
      }

      @Override
      public native String[] b_();

      @Override
      public native String d();

      public native Integer e();

      public native void a(Integer var1);

      @Override
      public native void b();

      static {
         NativeMethodLookup.lookup(nl.a.class, 1412);
      }
   }
}
