package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public final class hi {
   private static final float a = 0.52F;
   private static final float b = -0.15F;
   private static final float c = 0.05F;
   private static final float d = 45.0F;
   private static final float e = 0.65F;
   private static final float f = 0.1F;
   private static final float g = 0.06F;
   private static final int h = 20;
   private static final int i = 4;
   private static final float j = 1.25F;
   private static final float k = 0.0F;
   private static final float l = 0.75F;
   private static final float m = 0.0F;
   private static final float n = 0.62F;
   private static final float o = -0.12F;
   private static final float p = 0.08F;
   private static final float q = 1.0F;
   private static final float r = 0.65F;
   private static final float s = 0.6F;
   private static final float t = 6.0F;
   private static final float u = 0.08F;
   private static final float v = 0.35F;
   private static final Identifier w;
   private static final EnumMap<HumanoidArm, EnchantingTableBlockEntity> x;
   private static BlockState y;
   private static final EnumMap<HumanoidArm, hi.b> z;
   private static final EnumMap<HumanoidArm, hi.c> A;
   private static final EnumMap<HumanoidArm, Vec3> B;
   private static final EnumMap<HumanoidArm, Long> C;
   private static final List<hi.a> D;
   private static long E;

   private hi() {
   }

   public static native boolean a(ItemStack var0, LocalPlayer var1, HumanoidArm var2, PoseStack var3, SubmitNodeCollector var4, int var5, float var6);

   private static native boolean a(LocalPlayer var0, HumanoidArm var1, PoseStack var2, SubmitNodeCollector var3, int var4, float var5);

   private static native boolean a(LocalPlayer var0, HumanoidArm var1, ItemStack var2, PoseStack var3, SubmitNodeCollector var4, int var5);

   private static native boolean a(BlockState var0);

   private static native void a(LocalPlayer var0, hi.b var1, EnchantingTableBlockEntity var2, long var3, Vec3 var5);

   private static native void a(EnchantingTableBlockEntity var0);

   private static native EnchantingTableBlockEntity a(Level var0, BlockPos var1, HumanoidArm var2);

   public static native void a(LocalPlayer var0, HumanoidArm var1, PoseStack var2);

   private static native Vec3 a(HumanoidArm var0, long var1);

   private static native Vec3 a(PoseStack var0, Camera var1);

   private static native Vec3 a(PoseStack var0, Camera var1, Vector3f var2);

   private static native Vector3f a(Vector3f var0, HumanoidArm var1);

   private static native void a(SubmitNodeCollector var0, PoseStack var1, int var2);

   private static native void a(Vec3 var0, Vec3 var1);

   private static native void a(long var0);

   private static native void a(SubmitNodeCollector var0, Camera var1, float var2, int var3, HumanoidArm var4, PoseStack var5, Vector3f var6);

   private static native void a(SubmitNodeCollector var0, PoseStack var1, TextureAtlasSprite var2, float var3, int var4);

   private static native TextureAtlasSprite a(Identifier var0);

   private static native Identifier a();

   static {
      NativeMethodLookup.lookup(hi.class, 919);
      compiled$clinit$5e8b4f37();
   }

   private static final class a {
      private final Vec3 a;
      private final int b;
      private final Identifier c;
      private int d;

      private a(Vec3 var1, int var2) {
         this.compiled$init$68f46234$995(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(hi.a.class, 916);
      }
   }

   private static final class b {
      private long a;
      private long b;
      private long c;
      private float d;
      private boolean e;
      private long f;

      private b() {
         this.compiled$init$68f46235$996();
      }

      private native void a(long var1);

      private native boolean b(long var1);

      private native void a(boolean var1, float var2, float var3);

      static {
         NativeMethodLookup.lookup(hi.b.class, 917);
      }
   }

   private static final class c {
      private boolean a;
      private float b;
      private float c;
      private long d;

      private c() {
         this.compiled$init$68f46236$997();
      }

      private native void a(LocalPlayer var1, Level var2, boolean var3, boolean var4, float var5, float var6);

      static {
         NativeMethodLookup.lookup(hi.c.class, 918);
      }
   }
}
