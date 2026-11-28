package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.Consumer;

public class eQ extends dc {
   private static final cP a;
   private static final cP x;
   private static final cP y;
   private final kA z;
   private final eJ A;
   private final Z B;
   private Boolean C;
   private Consumer<kA> D;
   private Consumer<kA> E;
   private Consumer<kz> F;

   public eQ(kA var1) {
      this(var1, null);
   }

   public eQ(kA var1, String var2) {
      super();
      this.compiled$init$5e8b4ec2$634(var1, var2);
   }

   public native kA a();

   public native eQ a(Consumer<kA> var1);

   public native eQ b(Consumer<kA> var1);

   public native eQ c(Consumer<kz> var1);

   private native float b();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eQ.class, 585);
      compiled$clinit$5e8b4ec2();
   }

   private class a extends df {
      a() {
         Objects.requireNonNull(eQ.this);
         super(cJ.eg, cJ.eg);
         this.compiled$init$68f2aaff$631(eQ.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eQ.a.class, 583);
      }
   }

   private class b extends eJ {
      b() {
         Objects.requireNonNull(eQ.this);
         super(eQ.this.z.j().a(), cJ.ao, cB.v);
         this.compiled$init$68f2ab00$632(eQ.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eQ.b.class, 584);
      }
   }
}
