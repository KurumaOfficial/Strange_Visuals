package pulse;

import aethereal.NativeMethodLookup;

public class jO {
   private static final float a = 2.0F;
   private static final float b = 0.25F;
   private float c;
   private float d;
   private jO.a e;
   private jO.a f;
   private boolean g;

   public jO() {
      this.compiled$init$5e8b4f5b$1261();
   }

   public static native jO.a a(float var0, float var1, float var2);

   public native boolean a(float var1, float var2, float var3, float var4, float var5, float var6);

   public native void a(boolean var1);

   public native boolean b(float var1, float var2, float var3, float var4, float var5, float var6);

   private native boolean a(jO.a var1, jO.a var2, float var3, float var4, float var5, float var6, float var7, float var8);

   public native float a(float var1, float var2);

   public native float b(float var1, float var2);

   private static native float c(float var0);

   public native float a();

   public native float b();

   public native void a(float var1);

   public native void b(float var1);

   public native jO.a c();

   public native jO.a d();

   public native void a(jO.a var1);

   public native void b(jO.a var1);

   static {
      NativeMethodLookup.lookup(jO.class, 1177);
   }

   public static enum a {
      a,
      b,
      c;

      private final float d;

      private a(float var3) {
         this.compiled$init$68f4e958$1260(var1, var2, var3);
      }

      public native float a();

      public native jO.a b();

      public static native jO.a a(String var0);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(jO.a.class, 1176);
         compiled$clinit$68f4e958();
      }
   }
}
