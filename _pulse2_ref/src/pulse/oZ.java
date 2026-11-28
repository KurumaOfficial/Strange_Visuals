package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayDeque;
import net.minecraft.client.Camera;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class oZ extends oX {
   public static final Identifier i;
   private final int j;
   private final float k;
   private final boolean l;
   private static final int m = 4;
   private final boolean n;
   private final Vector3f o;
   private final ArrayDeque<Vector3f> p;
   private final int q;
   private final Vector3f[] r;
   private static final Quaternionf s;
   private static final Vector3f t;
   private static final Vector3f u;
   private static boolean v;

   private static native void a(Camera var0);

   public oZ(Vector3f var1, Vector3f var2, int var3, float var4, boolean var5, int var6, int var7, int var8) {
      super(var1, var6, var7, var8);
      this.compiled$init$5e8b5001$1628(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public oZ(Vector3f var1, Vector3f var2, int var3, float var4, boolean var5) {
      this(var1, var2, var3, var4, var5, a(50, 70), 6, 20);
   }

   @Override
   public native oX.a a();

   @Override
   public native Identifier b();

   @Override
   protected native void d();

   @Override
   public native void a(VertexConsumer var1, Matrix4f var2, Camera var3, float var4, double var5, double var7, double var9);

   @Override
   public native void b(VertexConsumer var1, Matrix4f var2, Camera var3, float var4, double var5, double var7, double var9);

   private static native void a(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, Vector3f var5, Vector3f var6, float var7, int var8);

   private static native void a(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, int var5);

   static {
      NativeMethodLookup.lookup(oZ.class, 1526);
      compiled$clinit$5e8b5001();
   }
}
