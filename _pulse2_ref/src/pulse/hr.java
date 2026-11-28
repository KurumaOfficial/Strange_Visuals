package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;

public final class hr {
   private static final hr a;
   private static final float b = 192.375F;
   private static final float c = 32.90625F;
   private static final float d = -1.8F;
   private static final float e = -9.6F;
   private static final float f = 0.6F;
   private static final float g = 0.6F;
   private static final float h = 6.0F;
   private static final float i = 0.45F;
   private static final float j = 0.6F;
   private static final float k = 0.9F;
   private static final float l = 0.5F;
   private long m;
   private float n;
   private boolean o;
   private boolean p;
   private float q;
   private float r;
   private boolean s;
   private boolean t;
   private long u;
   private final EnumMap<InteractionHand, hr.a> v;

   public static native hr a();

   private hr() {
      this.compiled$init$5e8b4f40$1015();
   }

   public native void a(LocalPlayer var1);

   public native void a(PoseStack var1, InteractionHand var2, float var3);

   public native void b(PoseStack var1, InteractionHand var2, float var3);

   public native float a(InteractionHand var1, float var2);

   public static native float a(float var0);

   public static native float b(float var0);

   private native float b(InteractionHand var1, float var2);

   private native void b();

   public native void a(InteractionHand var1);

   private static native void a(PoseStack var0, float var1, float var2);

   static {
      NativeMethodLookup.lookup(hr.class, 934);
      compiled$clinit$5e8b4f40();
   }

   private static final class a {
      float a;
      float b;
      float c;
      float d;
      float e;
      boolean f;
      long g;

      private a() {
         this.compiled$init$68f483fd$1014();
      }

      native void a();

      native void a(float var1, boolean var2, boolean var3, float var4, float var5, boolean var6);

      static {
         NativeMethodLookup.lookup(hr.a.class, 933);
      }
   }
}
