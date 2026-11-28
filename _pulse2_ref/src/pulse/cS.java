package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.function.Consumer;

final class cS extends df {
   private static final String a = "Чем помочь?";
   private static final String b = "Объясню модули, подберу настройки и применю их, когда вы подтвердите.";
   private final List<cS.a> c;

   cS(Consumer<String> var1) {
      this.compiled$init$5e8b4e86$414(var1);
   }

   native void a(PoseStack var1, ob var2, float var3, float var4, float var5, int var6, float var7);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(cS.class, 366);
   }

   private static final class a extends df {
      private final String a;
      private final String b;
      private final Consumer<String> c;

      a(String var1, String var2, Consumer<String> var3) {
         this.compiled$init$68f1c9c3$413(var1, var2, var3);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(cS.a.class, 365);
      }
   }
}
