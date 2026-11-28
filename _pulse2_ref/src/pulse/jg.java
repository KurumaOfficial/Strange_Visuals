package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.TextAlignment;
import net.minecraft.client.gui.ActiveTextCollector.ClickableStyleFinder;
import net.minecraft.client.gui.ActiveTextCollector.Parameters;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;

public class jg {
   private static final String[] a;
   private static final String[] b;
   private static final float c;
   private static final float d = 0.56F;
   private static final float e = -0.52F;
   private static final float f = 0.72F;
   private static final float g = 0.3F;
   private static final float h = 0.05F;
   private static final long i = 4200L;
   private static final long j = 1300L;
   private static final long k = 220L;
   private static final Color l;
   private final Minecraft m;
   private final Z[] n;
   private final jg.a[] o;
   private final nT.a p;
   private int q;
   private int r;
   private float s;
   private float t;
   private float u;
   private float v;

   public jg() {
      this.compiled$init$5e8b4f73$1208();
   }

   public native void a(float var1, float var2, float var3, float var4);

   private static native float a(int var0);

   private native float b(int var1);

   public native void a(float var1, float var2, boolean var3);

   private native boolean b(float var1, float var2);

   public native boolean a();

   public native boolean b();

   public native String c();

   public native String d();

   public native boolean a(float var1, float var2, int var3, ji var4);

   public native void a(float var1, float var2);

   public native boolean e();

   public native boolean a(float var1, float var2, double var3, boolean var5);

   public native void f();

   private static native float a(mB var0, boolean var1, float var2);

   private native float a(boolean var1);

   private native float g();

   private static native void a(qH var0, float var1);

   private static native float a(float var0, float var1, float var2);

   static {
      NativeMethodLookup.lookup(jg.class, 1122);
      compiled$clinit$5e8b4f73();
   }

   private static final class a implements jj {
      private final int a;
      private float b;
      private float c;
      private float d;
      private float e;

      private a(int var1) {
         this.compiled$init$68f54370$1206(var1);
      }

      private native void a(float[] var1);

      @Override
      public native float q();

      @Override
      public native float r();

      @Override
      public native float s();

      @Override
      public native float t();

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

      @Override
      public native boolean i_();

      @Override
      public native boolean k_();

      @Override
      public native boolean j_();

      static {
         NativeMethodLookup.lookup(jg.a.class, 1120);
      }
   }

   private static final class b extends ClickableStyleFinder {
      private final Font a;
      private final int b;
      private final int c;
      private Style d;

      b(Font var1, int var2, int var3) {
         super(var1, var2, var3);
         this.compiled$init$68f54371$1207(var1, var2, var3);
      }

      public native void accept(TextAlignment var1, int var2, int var3, Parameters var4, FormattedCharSequence var5);

      static {
         NativeMethodLookup.lookup(jg.b.class, 1121);
      }
   }
}
