package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.joml.Matrix4f;

@io(
   a = true
)
public class iD extends in implements jY {
   private static final int a = 2000;
   private static final double b = 64.0;
   private static final double c = 16.0;
   private static final double d = 4096.0;
   private static final double g = 48.0;
   private static final float h = 0.2F;
   private static final float i = 0.98F;
   private static final float j = 0.2F;
   private static final float k = 0.35F;
   private static final float l = 0.55F;
   private static final float m = 0.75F;
   private static final float n = 0.62F;
   private static final float o = 1.25F;
   private static final int[][] p;
   private static final int[][] q;
   private static final Comparator<iD.c> r;
   private final Deque<iD.b> s;
   private final Object t;
   private long u;
   private final Map<Identifier, List<iD.c>> v;
   private final Map<Identifier, List<iD.c>> w;
   private final Set<RenderType> x;
   private final List<iD.c> y;
   private final float[] z;
   private final float[] A;
   private final int[] B;
   private iD.c[] C;
   private int D;
   private CollisionContext E;

   public iD() {
      this.compiled$init$5e8b4f31$1160();
   }

   public native iD.a d();

   public native void a(Vec3 var1, Vec3 var2, int var3, float var4, Identifier var5, int var6, double var7, String var9);

   public native void a(Vec3 var1, Vec3 var2, int var3, float var4, Identifier var5, int var6, String var7);

   public native void a(Vec3 var1, Vec3 var2, int var3, float var4, Identifier var5, int var6, double var7);

   public native void a(Vec3 var1, Vec3 var2, int var3, float var4, Identifier var5, int var6);

   @Override
   public native void e();

   private native void a(iD.b var1);

   @EventHandler
   public native void a(bW var1);

   @EventHandler
   public native void a(ci var1);

   private native void a(PoseStack var1, Camera var2);

   private native void a(iD.c var1, boolean var2);

   private native void a(int var1, iD.c var2, float var3, float var4, float var5);

   private native void a(iD.c var1, int var2);

   private native void a(VertexConsumer var1, Matrix4f var2, int[][] var3);

   private native void a(VertexConsumer var1, Matrix4f var2, int var3);

   private static native int a(int var0);

   private native iD.c f();

   private static native void a(VertexConsumer var0, Matrix4f var1, List<iD.c> var2, float var3, float var4, float var5, float var6, float var7, float var8);

   private static native int a(int var0, int var1, float var2);

   static {
      NativeMethodLookup.lookup(iD.class, 1074);
      compiled$clinit$5e8b4f31();
   }

   public final class a {
      private Vec3 b;
      private Vec3 c;
      private Identifier d;
      private int e;
      private float f;
      private float g;
      private float h;
      private float i;
      private int j;
      private int k;
      private boolean l;
      private double m;
      private ja n;
      private iY o;
      private float p;

      public a() {
         Objects.requireNonNull(iD.this);
         super();
         this.compiled$init$68f44bae$1157(iD.this);
      }

      public native iD.a a(Vec3 var1);

      public native iD.a a(double var1, double var3, double var5);

      public native iD.a b(Vec3 var1);

      public native iD.a b(double var1, double var3, double var5);

      public native iD.a a(Identifier var1);

      public native iD.a a(int var1);

      public native iD.a a(float var1);

      public native iD.a a(float var1, float var2, float var3);

      public native iD.a b(int var1);

      public native iD.a a(int var1, int var2);

      public native iD.a a(double var1);

      public native iD.a a(ja var1);

      public native iD.a a(iY var1);

      public native iD.a b(float var1);

      public native void a();

      static {
         NativeMethodLookup.lookup(iD.a.class, 1071);
      }
   }

   final class b {
      final int a;
      final float b;
      final Identifier c;
      final int d;
      final int e;
      final boolean f;
      final double g;
      final ja h;
      final float i;
      final float j;
      final float k;
      final float l;
      final float m;
      final Vec3 n;
      final float o;
      final iY p;
      final float q;
      final float r;
      final float s;
      final float t;
      final float u;
      Vec3 v;
      Vec3 w;
      Vec3 x;
      int y;
      float z;
      boolean A;

      b(iD.a var2) {
         Objects.requireNonNull(iD.this);
         super();
         this.compiled$init$68f44baf$1158(iD.this, var2);
      }

      native void a();

      private native void b();

      private native void c();

      private native void d();

      private native void e();

      private native void f();

      private native void g();

      private native void h();

      private native void i();

      private native void j();

      private native boolean k();

      native boolean a(float var1, Vec3 var2, iD.c var3);

      private native float a(float var1);

      static {
         NativeMethodLookup.lookup(iD.b.class, 1072);
      }
   }

   private static final class c {
      float a;
      float b;
      float c;
      float d;
      float e;
      float f;
      int g;
      int h;
      int i;
      int j;
      float k;
      double l;
      iY m;
      float n;
      float o;
      float p;
      float q;
      float r;
      float s;
      float t;
      float u;
      float v;

      private c() {
         this.compiled$init$68f44bb0$1159();
      }

      native void a(float var1, float var2, float var3, float var4);

      static {
         NativeMethodLookup.lookup(iD.c.class, 1073);
      }
   }
}
