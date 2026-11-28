package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import org.jspecify.annotations.Nullable;

public final class dg {
   @Nullable
   private static GuiGraphicsExtractor a;
   private static long b;
   private static final int c = 16;
   private static long d;
   private static int e;
   private static boolean f;
   private static boolean g;

   private dg() {
   }

   static native void a(@Nullable GuiGraphicsExtractor var0);

   public static native GuiGraphicsExtractor a();

   public static native void b();

   public static native void c();

   public static native boolean d();

   public static native boolean e();

   private static native void a(Object var0);

   private static native boolean a(GuiRenderState var0);

   public static native void a(Consumer<GuiGraphicsExtractor> var0);

   static {
      NativeMethodLookup.lookup(dg.class, 395);
      compiled$clinit$5e8b4eb9();
   }
}
