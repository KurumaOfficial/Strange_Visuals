package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.function.Consumer;

public class ft extends fs {
   private final qC z;
   private final ft.a A;

   public ft(qC var1) {
      super(var1.j());
      this.compiled$init$5e8b4f04$746(var1);
   }

   public native qC g();

   @Override
   public native fs a(Consumer<fs> var1);

   private native void j();

   @Override
   public native void c();

   static {
      NativeMethodLookup.lookup(ft.class, 697);
   }

   private static final class a extends dc {
      private static final cP a;
      private static final cP x;
      private final eH y;
      private final eJ z;
      private final Runnable A;
      private boolean B;

      a(String var1, String var2, Runnable var3) {
         super();
         this.compiled$init$68f3a2c1$745(var1, var2, var3);
      }

      native void a(boolean var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ft.a.class, 696);
         compiled$clinit$68f3a2c1();
      }
   }
}
