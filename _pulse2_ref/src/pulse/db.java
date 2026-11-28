package pulse;

import aethereal.NativeMethodLookup;

public abstract class db extends df {
   protected float b;
   protected float c;
   protected float d;
   protected float e;
   protected float f;
   protected db.b g;
   protected db.a h;

   public db() {
      this.compiled$init$5e8b4eb4$438();
   }

   protected abstract boolean d_();

   public native <T extends db> T a(float var1);

   public native <T extends db> T b(float var1);

   public native <T extends db> T d(float var1, float var2);

   public native <T extends db> T a_(float var1, float var2, float var3, float var4);

   public native <T extends db> T a(db.b var1);

   public native <T extends db> T a(db.a var1);

   @Override
   public native void c();

   @Override
   public native void c(float var1, float var2);

   private native float c(df var1);

   private native float d(df var1);

   private native void a(df var1, float var2);

   private native void b(df var1, float var2);

   static {
      NativeMethodLookup.lookup(db.class, 390);
   }

   public static enum a {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(db.a.class, 388);
         compiled$clinit$68f27671();
      }
   }

   public static enum b {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(db.b.class, 389);
         compiled$clinit$68f27672();
      }
   }
}
