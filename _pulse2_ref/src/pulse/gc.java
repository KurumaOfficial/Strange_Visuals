package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Direction;
import org.joml.Matrix4f;

final class gc {
   private final ModelPart a;
   private final Map<String, ModelPart> b;
   private int c;
   private int d;
   private final Map<String, String> e;
   private final Map<String, List<gc.a>> f;
   private final Map<String, Matrix4f> g;

   gc(ModelPart var1, Map<String, ModelPart> var2, int var3, int var4, Map<String, String> var5, Map<String, List<gc.a>> var6, Map<String, Matrix4f> var7) {
      this.compiled$init$5e8b4f12$855(var1, var2, var3, var4, var5, var6, var7);
   }

   native ModelPart a();

   native Map<String, ModelPart> b();

   native int c();

   native int d();

   native void a(int var1, int var2);

   native Map<String, String> e();

   native Map<String, List<gc.a>> f();

   native Map<String, Matrix4f> g();

   native void h();

   static {
      NativeMethodLookup.lookup(gc.class, 795);
   }

   static final class a {
      final float a;
      final float b;
      final float c;
      final float d;
      final float e;
      final float f;
      final Map<Direction, gc.b> g;
      final boolean h;
      final float i;
      final float j;
      final float k;
      final float l;
      final float m;
      final float n;
      final boolean o;

      a(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         Map<Direction, gc.b> var7,
         boolean var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13,
         float var14
      ) {
         this.compiled$init$68f3d74f$853(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
      }

      static {
         NativeMethodLookup.lookup(gc.a.class, 793);
      }
   }

   static final class b {
      final float a;
      final float b;
      final float c;
      final float d;
      final int e;

      b(float var1, float var2, float var3, float var4, int var5) {
         this.compiled$init$68f3d750$854(var1, var2, var3, var4, var5);
      }

      static {
         NativeMethodLookup.lookup(gc.b.class, 794);
      }
   }
}
