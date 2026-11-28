package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.resources.sounds.SoundInstance;

public class cg extends bM {
   private final SoundInstance a;
   private float b;
   private float c;
   private final float d;
   private final float e;
   private boolean f;

   public cg(SoundInstance var1) {
      this.compiled$init$5e8b4e9a$356(var1);
   }

   public native SoundInstance d();

   public native float e();

   public native float f();

   public native float g();

   public native void a(float var1);

   public native boolean h();

   public native float i();

   public native void b(float var1);

   static {
      NativeMethodLookup.lookup(cg.class, 315);
   }
}
