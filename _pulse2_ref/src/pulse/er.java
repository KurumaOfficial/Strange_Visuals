package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;

public class er extends df {
   private final int a;
   private final float b;
   private final List<er.a> c;
   private Color d;

   public er(int var1) {
      this.compiled$init$5e8b4ee3$579(var1);
   }

   public native er a();

   public native er a(String var1, Color var2);

   public native er b(String var1, Color var2);

   public native er a(Color var1);

   private native float b();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(er.class, 532);
   }

   private record a() {
      private final String a;
      private final Color b;

      private a(String var1, Color var2) {
         this.compiled$init$68f326e0$578(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native Color b();

      static {
         NativeMethodLookup.lookup(er.a.class, 531);
      }
   }
}
