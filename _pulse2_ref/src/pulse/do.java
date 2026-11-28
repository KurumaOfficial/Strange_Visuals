package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class do extends da {
   public static final float a = 128.0F;
   public static final float x = 300.0F;
   private final dl y;
   private static final long z = 3000L;
   private dJ.b A;
   private long B;
   private final ej C;
   private final eJ D;
   private final er E;
   private final eI F;
   private final eI G;
   private final es H;
   private final en I;
   private final eO J;
   private final eh K;
   private final da L;
   private final eJ M;
   private final eT N;
   private final ei O;
   private final ei P;
   private final ei Q;
   private final ei R;
   private final ei S;
   private final ei T;
   private Map<String, df> U;
   private Map<String, df> V;
   private String W;

   public do(dl var1) {
      super();
      this.compiled$init$5e8b4ec1$471(var1);
   }

   public native df a();

   static native void a(er var0, dL var1, boolean var2);

   private native List<dL> a(List<dL> var1);

   private native List<dJ.b> b(List<dJ.b> var1);

   private native String a(List<dJ.b> var1, List<List<dL>> var2);

   private static native String a(dL var0);

   private native void d();

   private native da a(ei var1, List<dL> var2, Function<dL, df> var3);

   private native <T> da a(ei var1, List<T> var2, Function<T, String> var3, Function<T, df> var4);

   private native df b(dL var1);

   private native df a(dJ.b var1);

   private native void b(dJ.b var1);

   private native df c(dL var1);

   private native df d(dL var1);

   private native void a(eq var1, dL var2);

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   static {
      NativeMethodLookup.lookup(do.class, 424);
   }
}
