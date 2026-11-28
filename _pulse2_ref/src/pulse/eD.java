package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.function.IntConsumer;

public class eD extends dc {
   private static final cP a;
   private final List<eI> x;
   private int y;
   private IntConsumer z;

   public eD(String... var1) {
      super();
      this.compiled$init$5e8b4eb5$606(var1);
   }

   public native List<eI> a();

   public native eD a(IntConsumer var1);

   public native int b();

   public native void a(int var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(eD.class, 559);
      compiled$clinit$5e8b4eb5();
   }
}
