package pulse;

import aethereal.NativeMethodLookup;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;

final class fP<T> {
   private final Supplier<T> a;
   private final fP.c<T> b;
   private fP<T>.d c;

   fP(fP.e<T> var1, Supplier<T> var2, fP.c<T> var3) {
      this.compiled$init$5e8b4ee0$809(var1, var2, var3);
   }

   native void a(fP.e<T> var1, float var2);

   native void a(fP.e<T> var1);

   native void a(float var1, float var2);

   native void a(float var1);

   native boolean a();

   native Set<String> b();

   native T a(String var1, float var2, float var3, float var4);

   private static native Set<String> a(Set<String> var0, Set<String> var1);

   static {
      NativeMethodLookup.lookup(fP.class, 756);
   }

   private final class a extends fP<T>.d {
      private fP<T>.d c;
      private final fP<T>.d d;
      private final float e;
      private float f;
      private float g;

      a(fP<T>.d var2, fP<T>.d var3, float var4) {
         Objects.requireNonNull(fP.this);
         super(fP.a(var2.b, var3.b));
         this.compiled$init$68f31b9d$803(fP.this, var2, var3, var4);
      }

      @Override
      native T a(String var1, float var2, float var3, float var4);

      @Override
      native fP<T>.d a(float var1);

      @Override
      native boolean a();

      static {
         NativeMethodLookup.lookup(fP.a.class, 750);
      }
   }

   private final class b extends fP<T>.d {
      private final fP.e<T> c;

      b(fP.e<T> var2) {
         Objects.requireNonNull(fP.this);
         super(var2.a());
         this.compiled$init$68f31b9e$804(fP.this, var2);
      }

      @Override
      native T a(String var1, float var2, float var3, float var4);

      static {
         NativeMethodLookup.lookup(fP.b.class, 751);
      }
   }

   @FunctionalInterface
   interface c<T> {
      T mix(T var1, T var2, float var3);
   }

   private abstract class d {
      Set<String> b;

      d(Set<String> var2) {
         Objects.requireNonNull(fP.this);
         super();
         this.compiled$init$68f31ba0$805(fP.this, var2);
      }

      abstract T a(String var1, float var2, float var3, float var4);

      native fP<T>.d a(float var1);

      native boolean a();

      static {
         NativeMethodLookup.lookup(fP.d.class, 752);
      }
   }

   record e<T>() {
      private final Set<String> a;
      private final fP.f<T> b;

      e(Set<String> var1, fP.f<T> var2) {
         this.compiled$init$68f31ba1$806(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Set<String> a();

      public native fP.f<T> b();

      static {
         NativeMethodLookup.lookup(fP.e.class, 753);
      }
   }

   @FunctionalInterface
   interface f<T> {
      T sample(String var1, float var2, float var3);
   }

   private final class g extends fP<T>.d {
      private fP<T>.d a;
      private final float c;
      private final float d;

      g(fP<T>.d var2, float var3, float var4) {
         Objects.requireNonNull(fP.this);
         super(var2.b);
         this.compiled$init$68f31ba3$807(fP.this, var2, var3, var4);
      }

      @Override
      native T a(String var1, float var2, float var3, float var4);

      @Override
      native fP<T>.d a(float var1);

      @Override
      native boolean a();

      static {
         NativeMethodLookup.lookup(fP.g.class, 754);
      }
   }

   private final class h extends fP<T>.d {
      private fP<T>.d a;
      private final fP.e<T> c;

      h(fP<T>.d var2, fP.e<T> var3) {
         Objects.requireNonNull(fP.this);
         super(fP.a(var2.b, var3.a()));
         this.compiled$init$68f31ba4$808(fP.this, var2, var3);
      }

      @Override
      native T a(String var1, float var2, float var3, float var4);

      @Override
      native fP<T>.d a(float var1);

      @Override
      native boolean a();

      static {
         NativeMethodLookup.lookup(fP.h.class, 755);
      }
   }
}
