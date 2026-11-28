package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public abstract class oX {
   public final Vector3f a;
   public final Vector3f b;
   public final Vector3f c;
   public final int d;
   public final int e;
   public final int f;
   protected int g;
   public boolean h;

   protected oX(Vector3f var1, int var2, int var3, int var4) {
      this.compiled$init$5e8b4fff$1626(var1, var2, var3, var4);
   }

   public abstract oX.a a();

   public abstract Identifier b();

   public final native void c();

   protected abstract void d();

   public abstract void a(VertexConsumer var1, Matrix4f var2, Camera var3, float var4, double var5, double var7, double var9);

   public native void b(VertexConsumer var1, Matrix4f var2, Camera var3, float var4, double var5, double var7, double var9);

   protected native Vector3f a(float var1, Vector3f var2);

   protected native float a(float var1);

   private static native float b(float var0);

   protected static native float a(float var0, float var1);

   protected static native int a(int var0, int var1);

   static {
      NativeMethodLookup.lookup(oX.class, 1524);
   }

   public static enum a {
      a,
      b;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(oX.a.class, 1523);
         compiled$clinit$68f750fc();
      }
   }
}
