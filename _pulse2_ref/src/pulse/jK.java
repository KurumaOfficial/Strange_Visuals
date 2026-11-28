package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import net.minecraft.client.Minecraft;

public abstract class jK {
   protected static final Minecraft a;
   protected final Z b;
   protected final Z c;
   protected final Z d;
   protected float e;
   protected float f;
   protected float g;
   protected float h;
   protected long i;
   protected long j;
   protected boolean k;

   public jK() {
      this.compiled$init$5e8b4f57$1254();
   }

   public abstract float a();

   public abstract float b();

   public abstract void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, float var7);

   public native void a(float var1);

   public native float c();

   public native float d();

   public native float e();

   public native void f();

   public native void g();

   public native boolean h();

   public native boolean i();

   public native float j();

   public native float k();

   public native float l();

   public native float m();

   protected native Color a(Color var1, float var2);

   static {
      NativeMethodLookup.lookup(jK.class, 1170);
      compiled$clinit$5e8b4f57();
   }
}
