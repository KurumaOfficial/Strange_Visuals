package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class hH {
   private static final String a = "crawl";
   private boolean b;
   private final fO c;
   private fQ d;
   private float e;
   private float f;

   public hH() {
      this.compiled$init$5e8b4f16$1060();
   }

   public native void a(Minecraft var1);

   private native void a();

   public native void a(Matrix4f var1, float var2, HumanoidArm var3);

   private static native float a(float var0);

   private static native float a(float var0, float var1, float var2, float var3);

   private native boolean b(Minecraft var1);

   static {
      NativeMethodLookup.lookup(hH.class, 975);
   }

   private record a() {
      private final Vector3f a;
      private final Vector3f b;
      private final Vector3f c;

      private a(Vector3f var1, Vector3f var2, Vector3f var3) {
         this.compiled$init$68f3e653$1059(var1, var2, var3);
      }

      private static native hH.a a(fO.d var0);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vector3f a();

      public native Vector3f b();

      public native Vector3f c();

      static {
         NativeMethodLookup.lookup(hH.a.class, 974);
      }
   }
}
