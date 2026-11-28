package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class fq extends fz {
   private static final cP z;
   private final qz A;
   private final fq.a B;

   public fq(qz var1) {
      super(var1);
      this.compiled$init$5e8b4f01$738(var1);
   }

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(fq.class, 689);
      compiled$clinit$5e8b4f01();
   }

   private class a extends df {
      private final Z b;
      private Boolean c;
      private final cP d;

      native float a();

      a() {
         Objects.requireNonNull(fq.this);
         super(cJ.eg, cJ.eg);
         this.compiled$init$68f3977e$737(fq.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fq.a.class, 688);
      }
   }
}
