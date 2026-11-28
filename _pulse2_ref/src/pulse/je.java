package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;

public abstract class je implements jj {
   protected final Minecraft a;
   protected float b;
   protected float c;
   protected float d;
   protected float e;
   protected boolean f;
   protected float g;
   protected float h;
   protected boolean i;
   protected boolean j;
   protected boolean k;
   protected int l;
   private final Z n;
   private final jO o;
   private float p;
   private float q;
   private jS r;
   private final jd s;
   private float t;
   private static final float u = 0.0F;
   protected float m;
   private long v;
   private float w;

   public je(float var1, float var2) {
      this.compiled$init$5e8b4f71$1204(var1, var2);
   }

   public abstract void a(PoseStack var1, ob var2, float var3, float var4);

   public native void a(float var1);

   @Override
   public native String a();

   @Override
   public native String b();

   @Override
   public native kA l_();

   @Override
   public native boolean d();

   @Override
   public native void a_(boolean var1);

   protected abstract void e();

   protected final native void f();

   public native void g();

   public native void a(float var1, float var2);

   public native boolean h();

   public native boolean a(double var1, double var3, int var5);

   public native void b(double var1, double var3, int var5);

   public native void a(jS var1, float var2, float var3);

   public native void a(double var1, double var3, float var5, float var6);

   public native void b(float var1, float var2);

   public native void c(float var1, float var2);

   public native void a(double var1, double var3, boolean var5);

   public native void i();

   public native void j();

   public native void a(PoseStack var1, ob var2, int var3, int var4);

   public native void a(double var1, double var3, double var5, double var7);

   public native boolean a(double var1, double var3, double var5);

   public native jd k();

   public native float l();

   public native float m();

   public native void a(ob var1, PoseStack var2);

   public native boolean a(double var1, double var3);

   public native boolean n();

   public native boolean o();

   public native void b(boolean var1);

   public native boolean p();

   @Override
   public native float q();

   public native void b(float var1);

   @Override
   public native float r();

   public native void c(float var1);

   @Override
   public native float s();

   @Override
   public native float t();

   public native int u();

   public native void a(int var1);

   public native float v();

   public native float w();

   public native jO x();

   static {
      NativeMethodLookup.lookup(je.class, 1117);
   }
}
