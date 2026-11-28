package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;

public record mf() {
   private final Identifier a;
   private final SoundSource b;
   private final float c;
   private final float d;
   private final float e;
   private final float f;
   private static final float g = 0.06F;

   public mf(Identifier var1, SoundSource var2, float var3, float var4) {
      this(var1, var2, var3, var4, 0.06F, 0.06F);
   }

   public mf(Identifier var1, SoundSource var2, float var3, float var4, float var5, float var6) {
      this.compiled$init$5e8b4fcf$1432(var1, var2, var3, var4, var5, var6);
   }

   public native boolean a(mb var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Identifier a();

   public native SoundSource b();

   public native float c();

   public native float d();

   public native float e();

   public native float f();

   static {
      NativeMethodLookup.lookup(mf.class, 1342);
   }
}
