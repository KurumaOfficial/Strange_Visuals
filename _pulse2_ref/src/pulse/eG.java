package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.IntConsumer;

public class eG extends dc {
   private final List<eS> a;
   private IntConsumer x;
   private Runnable y;
   private Runnable z;
   private Runnable A;
   private Runnable B;
   private static final float C = 0.7F;
   private final eI D;
   private final eI E;
   private final eI F;
   private dc G;
   private final ev H;
   private final eG.a I;

   public eG(String... var1) {
      super();
      this.compiled$init$5e8b4eb8$612(var1);
   }

   public native eG a(Runnable var1);

   public native eG b(Runnable var1);

   public native eI a();

   public native void a(boolean var1);

   public native eG c(Runnable var1);

   public native eG d(Runnable var1);

   public native ev b();

   public native void a(String var1);

   public native void a(String... var1);

   public native List<eS> d();

   public native eG a(IntConsumer var1);

   public native void a(int var1);

   public native void b(int var1);

   private native void a(dc var1, String... var2);

   private native eI b(String var1);

   static {
      NativeMethodLookup.lookup(eG.class, 565);
   }

   private class a extends dc {
      private final eJ a;

      a() {
         Objects.requireNonNull(eG.this);
         super();
         this.compiled$init$68f28575$611(eG.this);
      }

      native void a(String var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(eG.a.class, 564);
      }
   }
}
