package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import java.util.function.Consumer;
import pulse.jY;
import pulse.kc;

final class l implements jY {
   private static final Object a;
   private static final float b = 8.0F;
   private static final float c = 8.0F;
   private static final float d = 10.0F;
   private static final float g = 15.0F;
   private static final float h = 14.0F;
   private static final float i = 8.0F;
   private static final float j = 12.0F;
   private static final float k = 1.0F;
   private final k l;
   private final m m;
   private int n;
   private final kc.a o;
   private float p;
   private long q;
   private float r;
   private float s;
   private float t;
   private float u;

   l(k var1) {
      this.compiled$init$2b98a13e$232(var1);
   }

   native boolean a();

   native void a(float var1, float var2, float var3, float var4);

   private native float a(float var1, float var2, float var3, float var4, String var5, String var6);

   private native void a(float var1, float var2, String var3, String var4);

   private native void a(float var1, float var2);

   private native void a(String var1, String var2);

   private native void a(float var1, float var2, float var3, String var4, String var5, float var6, Consumer<Float> var7);

   private native void b();

   native void a(int var1);

   private native void b(int var1);

   native boolean a(float var1, float var2, double var3);

   native boolean a(int var1, int var2);

   static {
      NativeMethodLookup.lookup(l.class, 201);
      compiled$clinit$2b98a13e();
   }
}
