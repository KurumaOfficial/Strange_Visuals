package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public final class oA {
   private static final Logger a;
   private static final oA.a[] b;
   private static final oA.a[][] c;
   private static final List<Runnable> d;
   private static final Set<Object> e;
   private static long f;
   private static long g;
   private static boolean h;
   @Nullable
   private static GuiGraphicsExtractor i;
   private static final String[] j;
   private static final oy[] k;
   private static final boolean[] l;

   private oA() {
   }

   public static native void a(oC var0, oB var1);

   public static synchronized native void a(oC var0, int var1, oB var2);

   public static native void a(Runnable var0);

   public static native boolean a();

   @Nullable
   public static native GuiGraphicsExtractor b();

   public static native long c();

   static native void a(oC var0);

   static native void a(oC var0, @Nullable ChunkSectionsToRender var1);

   static native void a(boolean var0);

   static native void a(@Nullable GuiGraphicsExtractor var0);

   static native void d();

   static native void e();

   static {
      NativeMethodLookup.lookup(oA.class, 1495);
      compiled$clinit$5e8b4fe8();
   }

   private record a() {
      private final int a;
      private final long b;
      private final oB c;

      private a(int var1, long var2, oB var4) {
         this.compiled$init$68f6faa5$1594(var1, var2, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native long b();

      public native oB c();

      static {
         NativeMethodLookup.lookup(oA.a.class, 1494);
      }
   }
}
