package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.LongConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.slf4j.Logger;

public final class gD {
   private static final Logger a;
   private static final float b = 1.0E-4F;
   private static final float c = (float) (Math.PI * 2);
   private static final float d = 1.08F;
   private static final float e = 0.4F;
   private static final float f = 0.6F;
   private static final long g = 25000000L;
   private static final long h = 0L;
   private static final float i = 0.0015F;
   private static final double j = 0.0015;
   private static final double k = 0.0025;
   private static final double l = 0.0035;
   private static final Vector3f m;
   private static final double n = 0.22;
   private static final double o = 0.01;
   private static final float p = 12.0F;
   private static final int q = 120;
   private static final EnumMap<HumanoidArm, gD.i> r;
   private static final EnumMap<HumanoidArm, List<gD.h>> s;
   private static final EnumMap<HumanoidArm, Long> t;
   private static final EnumMap<HumanoidArm, Long> u;
   private static final EnumMap<HumanoidArm, List<gD.a>> v;
   private static final EnumMap<HumanoidArm, Long> w;
   private static final EnumMap<HumanoidArm, Map<String, gD.g>> x;
   private static final EnumMap<HumanoidArm, Long> y;
   private static final EnumMap<HumanoidArm, gD.l> z;
   private static final EnumMap<HumanoidArm, Long> A;
   private static final EnumMap<HumanoidArm, Long> B;
   private static final EnumMap<HumanoidArm, Long> C;
   private static final EnumMap<HumanoidArm, gD.k> D;
   private static Level E;
   private static LocalPlayer F;
   private static final EnumMap<HumanoidArm, List<gD.j>> G;
   private static final EnumMap<HumanoidArm, gD.b> H;
   private static final EnumMap<HumanoidArm, Matrix4f> I;
   private static final EnumMap<HumanoidArm, Long> J;
   private static final EnumMap<HumanoidArm, Vec3> K;
   private static final EnumMap<HumanoidArm, Quaternionf> L;
   private static final EnumMap<HumanoidArm, Quaternionf> M;
   private static final Map<String, Identifier> N;
   private static final Map<Identifier, Integer> O;
   private static final se P;
   private static final EnumMap<HumanoidArm, Matrix4f> Q;
   private static final EnumMap<HumanoidArm, Matrix4f> R;
   private static final EnumMap<HumanoidArm, Matrix4f> S;
   private static final EnumMap<HumanoidArm, String> T;
   private static Boolean U;
   private static final EnumMap<HumanoidArm, Long> V;
   private static final Identifier W;
   private static final Map<gD.e, RenderType> X;

   private gD() {
   }

   public static native void a(HumanoidArm var0);

   public static native void b(HumanoidArm var0);

   public static native void c(HumanoidArm var0);

   public static native void d(HumanoidArm var0);

   public static native void e(HumanoidArm var0);

   public static native void a();

   private static native void b();

   public static native void a(Minecraft var0);

   public static native void a(HumanoidArm var0, Matrix4f var1);

   public static native void b(HumanoidArm var0, Matrix4f var1);

   public static native void a(Minecraft var0, HumanoidArm var1, fO var2);

   public static native void a(Minecraft var0, HumanoidArm var1, Map<String, ModelPart> var2);

   public static native void b(Minecraft var0, HumanoidArm var1, Map<String, Matrix4f> var2);

   public static native void a(Minecraft var0, HumanoidArm var1, Map<String, Matrix4f> var2, List<String> var3);

   public static native void a(Minecraft var0, HumanoidArm var1, Matrix4f var2, List<String> var3);

   private static native void a(HumanoidArm var0, String var1);

   private static native gD.k a(Minecraft var0, HumanoidArm var1);

   private static native gD.k b(Minecraft var0, HumanoidArm var1);

   private static native boolean a(HitResult var0);

   private static native InteractionHand a(LocalPlayer var0, HumanoidArm var1);

   private static native boolean f(HumanoidArm var0);

   private static native boolean a(Minecraft var0, gD.f var1, gD.k var2);

   private static native boolean a(Minecraft var0, Set<String> var1);

   private static native hU.a a(Minecraft var0, gD.f var1);

   private static native boolean a(gD.f var0);

   private static native boolean a(gD.f var0, hU.a var1);

   private static native boolean a(BlockState var0, Set<String> var1);

   private static native boolean a(BlockState var0, Map<String, String> var1);

   private static native Property<?> a(BlockState var0, String var1);

   private static native boolean b(gD.f var0);

   private static native boolean c(gD.f var0);

   private static native boolean d(gD.f var0);

   private static native boolean a(gD.g var0, HumanoidArm var1, gD.k var2);

   private static native boolean a(gD.g var0, HumanoidArm var1);

   private static native void a(HumanoidArm var0, fQ var1, float var2, fQ var3, float var4);

   private static native boolean a(gD.f var0, gD.g var1, long var2);

   private static native boolean a(gD.f var0, gD.a var1, long var2);

   private static native boolean a(float var0, long var1, long var3, LongConsumer var5);

   private static native void a(Minecraft var0, LocalPlayer var1, HumanoidArm var2, Map<String, Matrix4f> var3);

   public static native void a(Minecraft var0, HumanoidArm var1, SubmitNodeCollector var2, PoseStack var3, int var4);

   public static native void a(Minecraft var0, SubmitNodeCollector var1, PoseStack var2);

   private static native void a(fQ var0, float var1, float var2, List<gD.h> var3);

   private static native void a(Minecraft var0, LocalPlayer var1, HumanoidArm var2, Map<String, ModelPart> var3, gD.h var4);

   private static native void b(Minecraft var0, LocalPlayer var1, HumanoidArm var2, Map<String, Matrix4f> var3, gD.h var4);

   private static native void a(Minecraft var0, LocalPlayer var1, HumanoidArm var2, Matrix4f var3, gD.h var4);

   private static native void a(Minecraft var0, LocalPlayer var1, HumanoidArm var2, gD.h var3, float var4, int var5);

   private static native void a(Minecraft var0, LocalPlayer var1, HumanoidArm var2, Matrix4f var3, gD.h var4, float var5, int var6);

   private static native void a(List<gD.j> var0, gD.j var1, boolean var2, long var3, boolean var5, float var6, boolean var7, boolean var8);

   private static native Vec3 e(gD.f var0);

   private static native Vector3f a(Vector3f var0, String var1, gD.c var2, Matrix4f var3, LocalPlayer var4, HumanoidArm var5, boolean var6);

   private static native Vector3f a(Minecraft var0, Vector3f var1, gD.c var2, float var3);

   private static native Vector3f a(Vector3f var0, String var1, Matrix4f var2, LocalPlayer var3, HumanoidArm var4, boolean var5, boolean var6);

   private static native void c(Minecraft var0, HumanoidArm var1);

   private static native void a(Minecraft var0, gD.j var1, Vec3 var2);

   private static native boolean a(Minecraft var0, HumanoidArm var1, gD.j var2, Matrix4f var3, Vec3 var4, Quaternionf var5, Vector3f var6, boolean var7);

   private static native boolean a(gD.j var0);

   private static native Vec3 a(Vec3 var0, Vector3f var1, Quaternionf var2, boolean var3);

   private static native Vector3f a(Matrix4f var0, Vec3 var1);

   private static native Vector3f a(Matrix4f var0, Vec3 var1, Quaternionf var2, boolean var3);

   private static native Vector3f a(Matrix4f var0, Vector3f var1);

   private static native Vec3 a(Vector4f var0, Quaternionf var1, boolean var2);

   private static native Vec3 a(Vec3 var0, Vec3 var1, float var2, Quaternionf var3);

   private static native boolean a(Minecraft var0, Vec3 var1, Vec3 var2);

   private static native Vec3 d(Minecraft var0, HumanoidArm var1);

   private static native Vec3 a(Minecraft var0, HumanoidArm var1, float var2);

   private static native Vec3 a(Vec3 var0, float var1, float var2);

   private static native Vec3 a(Vec3 var0);

   private static native Vec3 b(Vec3 var0);

   private static native int a(Minecraft var0, gD.j var1, int var2);

   private static native boolean a(Minecraft var0, gD.j var1);

   private static native boolean b(Minecraft var0, gD.j var1);

   private static native float a(Minecraft var0, int var1);

   private static native float a(float var0, float var1);

   private static native float a(Minecraft var0, gD.j var1, int var2, float var3);

   private static native float b(Minecraft var0, gD.j var1, int var2, float var3);

   private static native float b(Minecraft var0, gD.j var1, int var2);

   private static native int a(int var0, int var1, float var2);

   private static native Identifier a(Minecraft var0, gD.j var1, Identifier var2);

   private static native int a(Minecraft var0, Identifier var1);

   private static native int b(Minecraft var0, Identifier var1);

   private static native int a(Minecraft var0, gD.j var1, HumanoidArm var2, Vec3 var3, Vector3f var4, int var5);

   private static native Vec3 a(Minecraft var0, LocalPlayer var1, HumanoidArm var2, hU.a var3);

   private static native Vec3 a(Minecraft var0, LocalPlayer var1, HumanoidArm var2, hU.a var3, boolean var4);

   private static native void a(Pose var0, VertexConsumer var1, Vector3f var2, float var3, float var4, int var5, float var6, float var7, float var8);

   private static native Identifier f(gD.f var0);

   private static native Identifier a(Identifier var0);

   private static native Identifier a(String var0);

   private static native Identifier b(String var0);

   private static native boolean b(Identifier var0);

   private static native Vector3f g(gD.f var0);

   private static native int a(float var0);

   private static native double a(Minecraft var0, double var1);

   private static native Vec3 a(LocalPlayer var0, HumanoidArm var1, Map<String, ModelPart> var2, String var3);

   private static native Vec3 a(LocalPlayer var0, HumanoidArm var1, Vector3f var2);

   private static native Vec3 a(Minecraft var0, LocalPlayer var1, Vec3 var2, Matrix4f var3, Matrix4f var4, HumanoidArm var5, String var6);

   private static native Vec3 a(
      Minecraft var0,
      Matrix4f var1,
      Matrix4f var2,
      Vector3f var3,
      LocalPlayer var4,
      HumanoidArm var5,
      String var6,
      boolean var7,
      Vec3 var8,
      String var9,
      boolean var10
   );

   private static native Vector3f a(Matrix4f var0, Vector3f var1, String var2, boolean var3, boolean var4);

   private static native void b(Matrix4f var0, Vector3f var1);

   private static native Vector3f a(Vector3f var0, Vector3f var1);

   private static native Vector3f a(Vector3f var0);

   private static native Matrix4f a(Matrix4f var0, Matrix4f var1);

   private static native boolean h(gD.f var0);

   private static native boolean i(gD.f var0);

   private static native boolean j(gD.f var0);

   private static native boolean k(gD.f var0);

   private static native Vec3 a(Vector3f var0, String var1, gD.c var2, LocalPlayer var3, HumanoidArm var4);

   private static native Vec3 a(Minecraft var0, Vector3f var1, gD.c var2, double var3);

   private static native gD.d a(hU.a var0);

   private static native Direction a(String var0, Direction var1);

   private static native gD.c a(BlockPos var0, Direction var1);

   private static native gD.c a(Direction var0);

   private static native String a(String var0, boolean var1);

   private static native Vec3 a(Minecraft var0, LocalPlayer var1, HumanoidArm var2);

   private static native Vec3 b(LocalPlayer var0, HumanoidArm var1);

   private static native Vec3 e(Minecraft var0, HumanoidArm var1);

   private static native Vec3 a(Minecraft var0, Vector3f var1);

   private static native Vec3 a(Minecraft var0, Vector3f var1, HumanoidArm var2, Vec3 var3);

   private static native Vec3 a(Minecraft var0, HumanoidArm var1, Vec3 var2);

   private static native Vector3f g(HumanoidArm var0);

   private static native Vector3f a(HumanoidArm var0, Quaternionf var1, boolean var2);

   private static native Vector3f h(HumanoidArm var0);

   private static native Vec3 b(Minecraft var0, Vector3f var1, HumanoidArm var2, Vec3 var3);

   private static native Vector3f a(Vector3f var0, Camera var1, HumanoidArm var2, Vec3 var3);

   private static native boolean c(Vec3 var0);

   private static native boolean b(Vector3f var0);

   private static native String d(Vec3 var0);

   private static native String c(Vector3f var0);

   private static native String a(Quaternionf var0);

   private static native String a(Matrix4f var0);

   private static native boolean c();

   private static native void a(boolean var0);

   private static native void a(HumanoidArm var0, boolean var1);

   private static native int i(HumanoidArm var0);

   private static native RenderType a(Identifier var0, boolean var1, boolean var2, boolean var3);

   private static native RenderType a(Identifier var0, boolean var1, boolean var2);

   private static native float a(int var0);

   private static native float b(int var0);

   private static native float b(Matrix4f var0);

   private static native String a(Map<String, Matrix4f> var0, String var1, HumanoidArm var2);

   private static native String b(Map<String, ModelPart> var0, String var1, HumanoidArm var2);

   private static native Matrix4f a(Map<String, ModelPart> var0, String var1);

   private static native Matrix4f a(Map<String, ModelPart> var0, Map<String, String> var1, String var2, Map<String, Matrix4f> var3);

   private static native float a(gD.f var0, fQ var1, float var2);

   private static native ParticleOptions c(String var0);

   private static native gD.f d(String var0);

   private static native String l(gD.f var0);

   private static native float a(String var0, float var1);

   private static native Vector3f a(gD.f var0, HumanoidArm var1, String var2);

   private static native int a(String var0, int var1);

   private static native float b(String var0, float var1);

   private static native int a(int var0, int var1, int var2);

   private static native float c(String var0, float var1);

   private static native boolean b(String var0, boolean var1);

   private static native String a(String var0, String var1);

   private static native String b(String var0, String var1);

   private static native String c(String var0, String var1);

   private static native Vector3f a(String var0, Vector3f var1);

   private static native Vector3f b(String var0, Vector3f var1);

   private static native void m(gD.f var0);

   private static native boolean e(String var0);

   private static native Set<String> f(String var0);

   private static native Map<String, String> g(String var0);

   private static native void a(gD.f var0, String var1);

   private static native String d(String var0, String var1);

   private static native void b(gD.f var0, String var1);

   private static native void c(gD.f var0, String var1);

   private static native String e(String var0, String var1);

   static {
      NativeMethodLookup.lookup(gD.class, 862);
      compiled$clinit$5e8b4ef3();
   }

   private static final class a {
      private final gD.f a;
      private final int b;
      private float c;
      private double d;
      private long e;

      private a(gD.f var1, int var2) {
         this.compiled$init$68f362f0$930(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(gD.a.class, 850);
      }
   }

   private static final class b {
      private long a;
      private boolean b;
      private boolean c;
      private boolean d;
      private String e;
      private float f;
      private float g;
      private float h;

      private b() {
         this.compiled$init$68f362f1$931();
      }

      static {
         NativeMethodLookup.lookup(gD.b.class, 851);
      }
   }

   private record c() {
      private final Vec3 a;
      private final Vec3 b;
      private final Vec3 c;
      private final Vec3 d;

      private c(Vec3 var1, Vec3 var2, Vec3 var3, Vec3 var4) {
         this.compiled$init$68f362f2$932(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vec3 a();

      public native Vec3 b();

      public native Vec3 c();

      public native Vec3 d();

      static {
         NativeMethodLookup.lookup(gD.c.class, 852);
      }
   }

   private record d() {
      private final double a;
      private final double b;

      private d(double var1, double var3) {
         this.compiled$init$68f362f3$933(var1, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native double a();

      public native double b();

      static {
         NativeMethodLookup.lookup(gD.d.class, 853);
      }
   }

   private record e() {
      private final Identifier a;
      private final boolean b;
      private final boolean c;

      private e(Identifier var1, boolean var2, boolean var3) {
         this.compiled$init$68f362f4$934(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Identifier a();

      public native boolean b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(gD.e.class, 854);
      }
   }

   private static final class f {
      private String a;
      private String b;
      private String c;
      private int d;
      private float e;
      private Vector3f f;
      private Vector3f g;
      private Vector3f h;
      private String i;
      private float j;
      private float k;
      private float l;
      private String m;
      private boolean n;
      private float o;
      private float p;
      private float q;
      private float r;
      private float s;
      private float t;
      private float u;
      private float v;
      private boolean w;
      private boolean x;
      private boolean y;
      private boolean z;
      private float A;
      private int B;
      private boolean C;
      private boolean D;
      private boolean E;
      private boolean F;
      private boolean G;
      private Vector3f H;
      private String I;
      private String J;
      private String K;
      private boolean L;
      private boolean M;
      private boolean N;
      private float O;
      private boolean P;
      private String Q;
      private String R;
      private float S;
      private float T;
      private Vector3f U;
      private float V;
      private Vector3f W;
      private String X;
      private float Y;
      private float Z;
      private float aa;
      private float ab;
      private boolean ac;
      private boolean ad;
      private boolean ae;
      private boolean af;
      private boolean ag;
      private boolean ah;
      private boolean ai;
      private float aj;
      private boolean ak;
      private boolean al;
      private boolean am;
      private Set<String> an;
      private Map<String, String> ao;
      private String ap;
      private float aq;
      private Set<String> ar;
      private boolean as;
      private String at;
      private boolean au;
      private String av;
      private String aw;

      private f() {
         this.compiled$init$68f362f5$935();
      }

      private native boolean a();

      static {
         NativeMethodLookup.lookup(gD.f.class, 855);
      }
   }

   private static final class g {
      private final gD.f a;
      private float b;
      private double c;
      private long d;
      private long e;
      private long f;
      private long g;
      private long h;
      private long i;
      private long j;
      private long k;

      private g(gD.f var1) {
         this.compiled$init$68f362f6$936(var1);
      }

      static {
         NativeMethodLookup.lookup(gD.g.class, 856);
      }
   }

   private record h() {
      private final gD.f a;
      private final float b;
      private final float c;

      private h(gD.f var1, float var2, float var3) {
         this.compiled$init$68f362f7$937(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native gD.f a();

      public native float b();

      public native float c();

      static {
         NativeMethodLookup.lookup(gD.h.class, 857);
      }
   }

   private static final class i {
      private fQ a;
      private float b;
      private long c;

      private i() {
         this.compiled$init$68f362f8$938();
      }

      static {
         NativeMethodLookup.lookup(gD.i.class, 858);
      }
   }

   private static final class j {
      private Vec3 a;
      private Vec3 b;
      private final int c;
      private float d;
      private final String e;
      private final float f;
      private final float g;
      private final float h;
      private final float i;
      private final float j;
      private final float k;
      private final boolean l;
      private final boolean m;
      private final boolean n;
      private final boolean o;
      private final float p;
      private final int q;
      private final boolean r;
      private final boolean s;
      private final Identifier t;
      private final float u;
      private final float v;
      private final float w;
      private final boolean x;
      private final boolean y;
      private final String z;
      private boolean A;
      private boolean B;
      private long C;
      private long D;
      private boolean E;
      private boolean F;
      private float G;
      private boolean H;
      private boolean I;
      private boolean J;
      private Vec3 K;
      private Vec3 L;
      private Vec3 M;
      private Vec3 N;
      private Vec3 O;
      private float P;
      private float Q;
      private final String R;
      private Vec3 S;
      private Vec3 T;
      private final float U;
      private float V;
      private final float W;

      private j(
         Vec3 var1,
         Vec3 var2,
         int var3,
         String var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         boolean var11,
         boolean var12,
         boolean var13,
         boolean var14,
         float var15,
         int var16,
         boolean var17,
         boolean var18,
         Identifier var19,
         float var20,
         float var21,
         float var22,
         boolean var23,
         boolean var24,
         String var25,
         boolean var26,
         String var27,
         Vec3 var28,
         Vec3 var29,
         float var30,
         float var31,
         float var32
      ) {
         this.compiled$init$68f362f9$939(
            var1,
            var2,
            var3,
            var4,
            var5,
            var6,
            var7,
            var8,
            var9,
            var10,
            var11,
            var12,
            var13,
            var14,
            var15,
            var16,
            var17,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23,
            var24,
            var25,
            var26,
            var27,
            var28,
            var29,
            var30,
            var31,
            var32
         );
      }

      private native boolean a();

      private native void a(long var1);

      private native void a(float var1);

      private native void b();

      private native void c();

      static {
         NativeMethodLookup.lookup(gD.j.class, 859);
      }
   }

   private record k() {
      private final boolean a;
      private final boolean b;
      private final boolean c;
      private final boolean d;
      private final boolean e;
      private final boolean f;
      private final float g;
      private final boolean h;
      private final boolean i;
      private final boolean j;
      private final long k;
      private final long l;
      private final long m;
      private final long n;
      private final long o;
      private static final gD.k p;

      private k(
         boolean var1,
         boolean var2,
         boolean var3,
         boolean var4,
         boolean var5,
         boolean var6,
         float var7,
         boolean var8,
         boolean var9,
         boolean var10,
         long var11,
         long var13,
         long var15,
         long var17,
         long var19
      ) {
         this.compiled$init$68f362fa$940(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var13, var15, var17, var19);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native boolean a();

      public native boolean b();

      public native boolean c();

      public native boolean d();

      public native boolean e();

      public native boolean f();

      public native float g();

      public native boolean h();

      public native boolean i();

      public native boolean j();

      public native long k();

      public native long l();

      public native long m();

      public native long n();

      public native long o();

      static {
         NativeMethodLookup.lookup(gD.k.class, 860);
         compiled$clinit$68f362fa();
      }
   }

   private static final class l {
      private boolean a;
      private boolean b;
      private boolean c;
      private boolean d;
      private int e;
      private int f;
      private long g;
      private long h;
      private long i;
      private long j;

      private l() {
         this.compiled$init$68f362fb$941();
      }

      static {
         NativeMethodLookup.lookup(gD.l.class, 861);
      }
   }
}
