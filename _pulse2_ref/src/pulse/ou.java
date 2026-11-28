package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.awt.Color;
import java.awt.Font;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public class ou {
   private static final FontRenderContext a;
   private static final FontRenderContext b;
   private static final int c = 4;
   private final ObjectList<ow> d;
   private ov[] e;
   private float[] f;
   private float[] g;
   private int[] h;
   private int i;
   private static final int j = 4096;
   private final ox<Float> k;
   private final ox<float[]> l;
   private final ox<Float> m;
   private final ox<Float> n;
   private final ox<Float> o;
   private final ox<Rectangle2D> p;
   private float q;
   private Font r;
   private float s;

   public ou(Font var1, float var2) {
      this.compiled$init$5e8b501c$1588(var1, var2);
   }

   public native void a(Font var1);

   private native void e();

   public native Font a();

   private native void a(Font var1, float var2);

   @Contract(
      value = "-> new",
      pure = true
   )
   @NotNull
   public static native Identifier b();

   private static native String f();

   private native ow a(int var1, int var2);

   private native int a(String var1, int var2, int var3);

   private native ov a(int var1);

   private static native int b(int var0);

   public native void a(String var1, double var2, double var4, PoseStack var6);

   public native void a(String var1, double var2, double var4, Color var6, PoseStack var7);

   public native void a(String var1, double var2, double var4, Color var6, Color var7, PoseStack var8);

   public native void b(String var1, double var2, double var4, Color var6, PoseStack var7);

   public native void a(PoseStack var1, String var2, double var3, double var5, int var7);

   public native void a(String var1, double var2, double var4, Color var6, double var7, double var9, PoseStack var11);

   public native void a(PoseStack var1, String var2, double var3, double var5, int var7, double var8, double var10);

   public native void a(String var1, double var2, double var4, Color var6, double var7, double var9, double var11, double var13, PoseStack var15);

   public native void a(String var1, double var2, double var4, Color[] var6, PoseStack var7);

   private native void a(PoseStack var1, String var2, double var3, double var5, int var7, float var8, float var9, float var10, float var11, Color[] var12);

   private static native float a(float var0);

   private static native int a(Color[] var0, float var1);

   private native void a(ov var1, float var2, float var3, int var4);

   public native void a(PoseStack var1, String var2, double var3, double var5, int var7, int var8, float var9);

   private static native int b(int var0, int var1);

   private static native int a(Identifier var0);

   private native void a(oq var1);

   private native float[] f(String var1);

   private native float[] g(String var1);

   public native float a(String var1);

   public native float b(String var1);

   public native float c();

   public native float d();

   public native float c(String var1);

   public native float d(String var1);

   public native Rectangle2D e(String var1);

   private native float b(String var1, int var2, int var3);

   public native float a(char var1);

   public native float a(String var1, int var2);

   public native int a(String var1, float var2);

   public native String a(String var1, int var2, boolean var3);

   public native String b(String var1, int var2);

   private native int d(String var1, int var2);

   public native String c(String var1, int var2);

   static {
      NativeMethodLookup.lookup(ou.class, 1488);
      compiled$clinit$5e8b501c();
   }

   @FunctionalInterface
   public interface a {
      boolean a(int var1, char var2);
   }
}
