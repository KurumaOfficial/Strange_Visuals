package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

@io(
   a = true
)
public class iE extends in implements jY {
   private static final int d = 8;
   public static volatile boolean a;
   public static volatile double b;
   public static volatile double c;
   private static final float g = 38.0F;
   private static final float h = 2.0F;
   private static final int i = 11;
   private static final int j = 14;
   private final List<Integer> k;
   private final eX l;
   private final eX.a m;
   private static final Map<String, String> n;
   private boolean o;
   private boolean p;

   public iE() {
      this.compiled$init$5e8b4f32$1162();
   }

   private static native String a(nL.b var0);

   @Override
   public native void a();

   private native void d();

   @EventHandler
   public native void a(cs var1);

   private native void e();

   private native void f();

   public native void a(PoseStack var1);

   static {
      NativeMethodLookup.lookup(iE.class, 1076);
      compiled$clinit$5e8b4f32();
   }
}
